import {defineConfig} from 'vite'
import {fileURLToPath, URL} from 'node:url'
import vue from '@vitejs/plugin-vue'

const timestamp = new Date().getTime();

/**
 * @description vite配置文件
 */
export default defineConfig({
    base: '/static/servers',
    plugins: [
        vue()
    ],
    /**
     * @description css预编译处理
     */
    css: {
        /**
         * @description scss配置
         */
        preprocessorOptions: {
            scss: {
                api: "modern-compiler",
            },
        },
    },
    /**
     * @description 处理'@'符号
     */
    resolve: {
        alias: {
            "@": fileURLToPath(new URL("./src", import.meta.url)),
        },
    },
    /**
     * @description 开发服务器代理
     */
    server: {
        proxy: {
            "/api": {
                target: "http://localhost:9000",
                changeOrigin: true,
                rewrite: (path) => path.replace(/^\/api/, ""),
            },
        },
    },
    /**
     * @description 配置打包，分包，重命名
     */
    build: {
        chunkSizeWarningLimit: 1500,
        rollupOptions: {
            output: {
                manualChunks(id) {
                    if (id.includes("node_modules")) {
                        return id
                            .toString()
                            .split("node_modules/")[1]
                            .split("/")[0]
                            .toString();
                    }
                },
                entryFileNames: `js/${timestamp}.[hash].tecgui.lin.min.js`,
                assetFileNames: `[ext]/${timestamp}.[hash].tecgui.lin.min.[ext]`,
                chunkFileNames: () => {
                    return `js/${timestamp}.[hash].tecgui.lin.min.js`;
                },
            },
        },
    },
});
