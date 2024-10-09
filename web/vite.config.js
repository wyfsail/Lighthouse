import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { createSvgIconsPlugin } from "vite-plugin-svg-icons";
import path from 'path'
const timestamp = new Date().getTime();

/**
 * @description vite配置文件
 */
export default defineConfig({
  plugins: [vue(),
    /**
     * @description 注册所有的svg文件生成svg雪碧图
     **/
    createSvgIconsPlugin({
      iconDirs: [path.resolve(process.cwd(), "src/assets/icons")], //svg图片存放的目录
      symbolId: "icon-[name]", // symbol的id
      inject: "body-last", // 插入的位置
      customDomId: "__svg__icons__dom__" // svg的id
    })
  ],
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
        target: "http://127.0.0.1:9000",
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
        entryFileNames: `js/${timestamp}.[hash].[name].js`,
        assetFileNames: `[ext]/${timestamp}.[hash].[name].[ext]`,
        chunkFileNames: () => {
          return `js/${timestamp}.[hash].[name].js`;
        },
      },
    },
  }
});
