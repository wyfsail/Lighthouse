import { defineConfig } from 'vite';
import uni from "@dcloudio/vite-plugin-uni";
import autopages from './uni_modules/kux-autopages'; 
import kuxgen from './uni_modules/kux-router/vite/vite-plugin-kux-gen'; 

export default defineConfig({
	plugins: [
		uni(),
		autopages(), 
        kuxgen(), 
	],
})