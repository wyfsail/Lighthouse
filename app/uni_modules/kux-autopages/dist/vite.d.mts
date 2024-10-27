/**
 * vite插件注册的配置项
 */
interface VitePluginOption {
    /**
     * pages.json映射文件路径
     */
    pagesJsonMappingFile?: string;
}

declare function kuxAutoPages(option: VitePluginOption): {
    name: string;
    config(): Promise<void>;
    transform(code: any, id: any): void;
};

export { kuxAutoPages as default };
