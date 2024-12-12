package cn.tecgui.bigdata.utils;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.UUID;

@Service
public class JwtUtil {

    @Value("${coze.kid}")
    private String kid;

    @Value("${coze.pem}")
    private String pemPath;

    /**
     * 生成JWT token。
     *
     * @return 返回生成的JWT token字符串。
     * @throws RuntimeException 如果生成token失败，则抛出运行时异常。
     */
    public String generateToken() {
        try (InputStream inputStream = new ClassPathResource(pemPath).getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {

            int nRead;
            byte[] data = new byte[16384]; // 16KB chunks

            while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }

            buffer.flush();
            byte[] keyBytes = buffer.toByteArray();

            // 将字节数组转换为字符串并去除PEM格式的头尾标识
            String privateKeyPEM = new String(keyBytes)
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");

            // Base64解码
            byte[] decoded = Base64.getDecoder().decode(privateKeyPEM);

            // 生成PrivateKey对象
            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
            KeyFactory kf = KeyFactory.getInstance("RSA");
            PrivateKey privateKey = kf.generatePrivate(spec);
            final JWTSigner signer = JWTSignerUtil.rs256(privateKey);

            long time = System.currentTimeMillis();
            long expirationTime = time + 1000 * 60 * 60 * 24 * 7; // 7 days

            return JWT.create()
                    .setHeader("alg", "RS256")
                    .setHeader("type", "JWT")
                    .setHeader("kid", kid)
                    .setPayload("iss", "1111650631407")
                    .setPayload("aud", "api.coze.cn")
                    .setPayload("iat", time / 1000)
                    .setPayload("exp", expirationTime / 1000)
                    .setPayload("jti", UUID.randomUUID().toString().replace("-", ""))
                    .setSigner(signer)
                    .sign();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate JWT token", e);
        }
    }
}