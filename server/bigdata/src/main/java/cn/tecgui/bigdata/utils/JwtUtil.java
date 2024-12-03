package cn.tecgui.bigdata.utils;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.Key;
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
     * @return 返回生成的JWT token字符串。
     * @throws RuntimeException 如果生成token失败，则抛出运行时异常。
     */
    public String generateToken() {
        try {
            Resource resource = new ClassPathResource(pemPath);
            byte[] key =Files.readAllBytes(resource.getFile().toPath());
            long time=System.currentTimeMillis();
            long expirationTime=time+1000*60*60*24*7;
            String privateKeyPEM = new String(key);

            // 去除PEM字符串中的头尾标识
            privateKeyPEM = privateKeyPEM.replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");

            // Base64解码
            byte[] decoded = Base64.getDecoder().decode(privateKeyPEM);

            // 生成PrivateKey对象
            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
            KeyFactory kf = KeyFactory.getInstance("RSA");
            PrivateKey privateKey = kf.generatePrivate(spec);
            final JWTSigner signer = JWTSignerUtil.rs256(privateKey);
            return JWT.create()
                    .setHeader("alg","RS256")
                    .setHeader("type","JWT")
                    .setHeader("kid",kid)
                    .setPayload("iss", "1188683029313")
                    .setPayload("aud", "api.coze.cn")
                    .setPayload("iat", time/1000)
                    .setPayload("exp", expirationTime/1000)
                    .setPayload("jti", UUID.randomUUID().toString().replace("-",""))
                    .setSigner(signer)
                    .sign();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate JWT token", e);
        }
    }
}
