import { defineConfig } from 'vite'
import { fileURLToPath, URL } from 'node:url'
import vue from '@vitejs/plugin-vue'
import { createSvgIconsPlugin } from "vite-plugin-svg-icons";
import path from 'path'
import autoprefixer from "autoprefixer";
const timestamp = new Date().getTime();

export default defineConfig({
    base: '/',
    plugins: [
        vue(),
        createSvgIconsPlugin({
            iconDirs: [path.resolve(process.cwd(), "src/assets/icons")],
            symbolId: "icon-[dir]-[name]",
            inject: "body-last",
            customDomId: "__svg__icons__dom__",
        }),
    ],
    css: {
        preprocessorOptions: {
            scss: {
                api: "modern-compiler",
            },
        },
        postcss: {
            plugins: [autoprefixer()],
        }
    },
    resolve: {
        alias: {
            "@": fileURLToPath(new URL("./src", import.meta.url)),
        },
    },
    server: {
        host: '0.0.0.0',
        port: 5173,
        strictPort: false,
        // ✅ 允许所有主机访问（支持内网穿透和本地访问）
        allowedHosts: true,
        hmr: true,
        proxy: {
            "/api": {
                target: "http://localhost:9002",
                changeOrigin: true,
                rewrite: (path) => path.replace(/^\/api/, ""),
            }
        }
    },
    build: {
        chunkSizeWarningLimit: 1500,
        rollupOptions: {
            output: {
                manualChunks(id) {
                    if (id.includes("node_modules")) {
                        return id.toString().split("node_modules/")[1].split("/")[0].toString();
                    }
                },
                entryFileNames: `js/${timestamp}.[hash].tecgui.lin.min.js`,
                assetFileNames: `[ext]/${timestamp}.[hash].tecgui.lin.min.[ext]`,
                chunkFileNames: `js/${timestamp}.[hash].tecgui.lin.min.js`,
            },
        },
    },
});