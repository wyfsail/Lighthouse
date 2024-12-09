import {defineConfig} from 'vite'
import vue from '@vitejs/plugin-vue'
import {fileURLToPath, URL} from 'node:url'

// https://vite.dev/config/
export default defineConfig({
    plugins: [
        vue(),
        {
            name: 'babel',
            configPath: './.babelrc',
        },
    ],
    /**
     * @description 处理'@'符号
     */
    resolve: {
        alias: {
            "@": fileURLToPath(new URL("./src", import.meta.url)),
        },
    },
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
                entryFileNames: `js/[hash].cn.tecgui.lin.min.js`,
                assetFileNames: `[ext]/[hash].cn.tecgui.lin.min.[ext]`,
                chunkFileNames: () => {
                    return `js/[hash].cn.tecgui.lin.min.js`;
                },
            },
        },
    },
})
