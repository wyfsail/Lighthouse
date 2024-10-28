const PAGES_JSON_MAPPING_FILE = "pages.interface.uts";

const fs$1 = require("fs");
const path$1 = require("path");
function removeLastPipe(input) {
  const lastPipeIndex = input.lastIndexOf(" | ");
  if (lastPipeIndex !== -1) {
    return input.slice(0, lastPipeIndex);
  } else {
    return input;
  }
}
function toPascalCase(str) {
  const parts = str.split(/[\s_/-]+/);
  const pascalCased = parts.map((part) => {
    return part.charAt(0).toUpperCase() + part.slice(1);
  }).join("");
  return pascalCased;
}
const getNowDate = () => {
  const timestamp = Date.now();
  return new Date(timestamp);
};
function formatTime(date = getNowDate()) {
  const year = date.getFullYear();
  const month = date.getMonth() + 1;
  const day = date.getDate();
  const hours = date.getHours();
  const minutes = date.getMinutes();
  const seconds = date.getSeconds();
  const formattedMonth = month < 10 ? `0${month}` : month.toString();
  const formattedDay = day < 10 ? `0${day}` : day.toString();
  const formattedHours = hours < 10 ? `0${hours}` : hours.toString();
  const formattedMinutes = minutes < 10 ? `0${minutes}` : minutes.toString();
  const formattedSeconds = seconds < 10 ? `0${seconds}` : seconds.toString();
  return `${year}-${formattedMonth}-${formattedDay} ${formattedHours}:${formattedMinutes}:${formattedSeconds}`;
}
function isDir(path2) {
  try {
    return fs$1.statSync(path2).isDirectory();
  } catch (e) {
    return false;
  }
}
function resolvePath(fileName) {
  return path$1.resolve(process.env.UNI_INPUT_DIR, fileName);
}
function autoMkdir(pathString) {
  if (isDir(path$1) && !fs$1.existsSync(dir)) {
    fs$1.mkdirSync(path$1, { recursive: true });
  } else {
    const dir2 = path$1.dirname(pathString);
    if (!fs$1.existsSync(dir2)) {
      fs$1.mkdirSync(dir2, { recursive: true });
    }
  }
}
function resolvePagesJsonOutputPath(option, isModulePath = false) {
  let outputPath = PAGES_JSON_MAPPING_FILE;
  if (option?.pagesJsonMappingFile && option.pagesJsonMappingFile != PAGES_JSON_MAPPING_FILE) {
    if (isModulePath) {
      if (isDir(resolvePath(option.pagesJsonMappingFile))) {
        outputPath = `${option.pagesJsonMappingFile}/${PAGES_JSON_MAPPING_FILE}`;
      } else {
        outputPath = option.pagesJsonMappingFile;
      }
    } else {
      if (isDir(resolvePath(option.pagesJsonMappingFile))) {
        outputPath = resolvePath(`${option.pagesJsonMappingFile}/${PAGES_JSON_MAPPING_FILE}`);
      } else {
        outputPath = resolvePath(option.pagesJsonMappingFile);
      }
    }
  } else {
    if (!isModulePath) {
      outputPath = resolvePath(PAGES_JSON_MAPPING_FILE);
    }
  }
  return outputPath;
}

const fs = require("fs");
const path = require("path");
function genPageType(routerContent) {
  routerContent += `/**
`;
  routerContent += `* \u9875\u9762\u6837\u5F0F\u7C7B\u578B\u6620\u5C04
`;
  routerContent += `*/
`;
  routerContent += `export type NavigationBarTextStyle = 'white' | 'black'
`;
  routerContent += `export type NavigationBarShadowColorType = 'grey' | 'blue' | 'green' | 'orange' | 'red' | 'yellow'
`;
  routerContent += `export type NavigationBarShadow = {
`;
  routerContent += `	colorType: NavigationBarShadowColorType
`;
  routerContent += `}
`;
  routerContent += `export type NavigationStyle = 'default' | 'custom'
`;
  routerContent += `export type PageOrientation = 'auto' | 'portrait' | 'landscape'
`;
  routerContent += `export type TransparentTitle = 'always' | 'auto' | 'none'
`;
  routerContent += `export type TitlePenetrate = 'YES' | 'NO'
`;
  routerContent += `export type CustomButtonType = 'forward' | 'back' | 'share' | 'favorite' | 'home' | 'menu' | 'close' | 'none'
`;
  routerContent += `export type CustomButton = {
`;
  routerContent += `	type?: CustomButtonType
`;
  routerContent += `	color?: string
`;
  routerContent += `	background?: string
`;
  routerContent += `	badgeText?: string
`;
  routerContent += `	colorPressed?: string
`;
  routerContent += `	float?: string
`;
  routerContent += `	fontWeight?: string
`;
  routerContent += `	fontSize?: string
`;
  routerContent += `	fontSrc?: string
`;
  routerContent += `	select?: string
`;
  routerContent += `	text?: string
`;
  routerContent += `	width?: string
`;
  routerContent += `}
`;
  routerContent += `export type SearchInput = {
`;
  routerContent += `	autoFocus?: boolean
`;
  routerContent += `	align?: string
`;
  routerContent += `	backgroundColor?: string
`;
  routerContent += `	borderRadius?: string
`;
  routerContent += `	placeholder?: string
`;
  routerContent += `	placeholderColor?: string
`;
  routerContent += `	disabled?: boolean
`;
  routerContent += `}
`;
  routerContent += `export type TitleNView = {
`;
  routerContent += `	backgroundColor?: string
`;
  routerContent += `	buttons?: CustomButton[]
`;
  routerContent += `	titleColor?: string
`;
  routerContent += `	titleText?: string
`;
  routerContent += `	titleSize?: string
`;
  routerContent += `	type?: string
`;
  routerContent += `	searchInput?: SearchInput
`;
  routerContent += `}
`;
  routerContent += `export type PullToRefreshType = 'defaultValue' | 'circle'
`;
  routerContent += `export type PullToRefreshContentcommon = {
`;
  routerContent += `	caption?: string
`;
  routerContent += `}
`;
  routerContent += `export type PullToRefresh = {
`;
  routerContent += `	support?: boolean
`;
  routerContent += `	color?: string
`;
  routerContent += `	type?: PullToRefreshType
`;
  routerContent += `	height?: string
`;
  routerContent += `	range?: string
`;
  routerContent += `	offset?: string
`;
  routerContent += `	contentdown?: PullToRefreshContentcommon
`;
  routerContent += `	contentover?: PullToRefreshContentcommon
`;
  routerContent += `	contentrefresh?: PullToRefreshContentcommon
`;
  routerContent += `}
`;
  routerContent += `export type H5 = {
`;
  routerContent += `	titleNView?: TitleNView
`;
  routerContent += `	pullToRefresh?: PullToRefresh
`;
  routerContent += `}
`;
  routerContent += `export type PageStyle = {
`;
  routerContent += `	navigationBarBackgroundColor?: string
`;
  routerContent += `	navigationBarTextStyle?: NavigationBarTextStyle
`;
  routerContent += `	navigationBarTitleText?: string
`;
  routerContent += `	navigationBarShadow?: NavigationBarShadow
`;
  routerContent += `	navigationStyle?: NavigationStyle
`;
  routerContent += `	backgroundColor?: string
`;
  routerContent += `	backgroundColorContent?: string
`;
  routerContent += `	enablePullDownRefresh?: boolean
`;
  routerContent += `	onReachBottomDistance?: number
`;
  routerContent += `	pageOrientation?: PageOrientation
`;
  routerContent += `	disableSwipeBack?: boolean
`;
  routerContent += `	titleImage?: string
`;
  routerContent += `	transparentTitle?: TransparentTitle
`;
  routerContent += `	titlePenetrate?: TitlePenetrate
`;
  routerContent += `	h5?: H5
`;
  routerContent += `	usingComponents?: UTSJSONObject
`;
  routerContent += `	leftWindow?: boolean
`;
  routerContent += `	topWindow?: boolean
`;
  routerContent += `	rightWindow?: boolean
`;
  routerContent += `	maxWidth?: number
`;
  routerContent += `}
`;
  routerContent += `export type AnimationType = 'slide-in-right' | 'slide-in-left' | 'slide-in-top' | 'slide-in-bottom' | 'fade-in' | 'zoom-out' | 'zoom-fade-out' | 'pop-in'
`;
  routerContent += `export type GlobalStyle = {
`;
  routerContent += `	navigationBarBackgroundColor?: string
`;
  routerContent += `	navigationBarTextStyle?: NavigationBarTextStyle
`;
  routerContent += `	navigationBarTitleText?: string
`;
  routerContent += `	navigationStyle?: NavigationStyle
`;
  routerContent += `	backgroundColor?: string
`;
  routerContent += `	backgroundColorContent?: string
`;
  routerContent += `	enablePullDownRefresh?: boolean
`;
  routerContent += `	onReachBottomDistance?: number
`;
  routerContent += `	titleImage?: string
`;
  routerContent += `	transparentTitle?: TransparentTitle
`;
  routerContent += `	titlePenetrate?: TitlePenetrate
`;
  routerContent += `	pageOrientation?: PageOrientation
`;
  routerContent += `	animationType?: AnimationType
`;
  routerContent += `	usingComponents?: UTSJSONObject
`;
  routerContent += `	leftWindow?: boolean
`;
  routerContent += `	topWindow?: boolean
`;
  routerContent += `	rightWindow?: boolean
`;
  routerContent += `	rpxCalcMaxDeviceWidth?: number
`;
  routerContent += `	rpxCalcBaseDeviceWidth?: number
`;
  routerContent += `	rpxCalcIncludeWidth?: number
`;
  routerContent += `	maxWidth?: number
`;
  routerContent += `	h5?: UTSJSONObject
`;
  routerContent += `}

`;
  routerContent += `export type IconFont = {
`;
  routerContent += `	text?: string
`;
  routerContent += `	selectedText?: string
`;
  routerContent += `	fontSize?: string
`;
  routerContent += `	color?: string
`;
  routerContent += `	selectedColor?: string
`;
  routerContent += `}
`;
  routerContent += `export type TabbarItem = {
`;
  routerContent += `	iconfont?: IconFont
`;
  routerContent += `	pagePath?: string
`;
  routerContent += `	text?: string
`;
  routerContent += `	iconPath?: string
`;
  routerContent += `	selectedIconPath?: string
`;
  routerContent += `	visible?: boolean
`;
  routerContent += `}
`;
  routerContent += `export type TabbarMidButton = {
`;
  routerContent += `	width?: string
`;
  routerContent += `	height?: string
`;
  routerContent += `	text?: string
`;
  routerContent += `	iconPath?: string
`;
  routerContent += `	iconWidth?: string
`;
  routerContent += `	backgroundImage?: string
`;
  routerContent += `}
`;
  routerContent += `export type Tabbar = {
`;
  routerContent += `	color?: string
`;
  routerContent += `	selectedColor?: string
`;
  routerContent += `	backgroundColor?: string
`;
  routerContent += `	borderStyle?: string
`;
  routerContent += `	blurEffect?: string
`;
  routerContent += `	list: TabbarItem[]
`;
  routerContent += `	fontSize?: string
`;
  routerContent += `	iconWith?: string
`;
  routerContent += `	spacing?: string
`;
  routerContent += `	height?: string
`;
  routerContent += `	midButton?: TabbarMidButton
`;
  routerContent += `	iconfontSrc?: string
`;
  routerContent += `	backgroundImage?: string
`;
  routerContent += `	backgroundRepeat?: string
`;
  routerContent += `	redDotColor?: string
`;
  routerContent += `}
`;
  routerContent += `export type MatchMedia = {
`;
  routerContent += `	minWidth?: number
`;
  routerContent += `}
`;
  routerContent += `export type CommonWindow = {
`;
  routerContent += `	path?: string
`;
  routerContent += `	style?: UTSJSONObject
`;
  routerContent += `	matchMedia?: MatchMedia
`;
  routerContent += `}
`;
  routerContent += `export type ConditionItem = {
`;
  routerContent += `	name: string
`;
  routerContent += `	path: string
`;
  routerContent += `	query?: string
`;
  routerContent += `}
`;
  routerContent += `export type Condition = {
`;
  routerContent += `	current: number
`;
  routerContent += `	list: ConditionItem[]
`;
  routerContent += `}
`;
  routerContent += `export type Easycom = {
`;
  routerContent += `	autoscan?: boolean
`;
  routerContent += `	custom?: UTSJSONObject
`;
  routerContent += `}
`;
  routerContent += `export type UniIdRouter = {
`;
  routerContent += `	loginPage?: string
`;
  routerContent += `	resToLogin?: boolean
`;
  routerContent += `	needLogin?: string[]
`;
  routerContent += `}
`;
  return routerContent;
}
function genPages(option) {
  const pagesJsonPath = path.resolve(process.env.UNI_INPUT_DIR, "./", "pages.json");
  const pagesJsonContent = fs.readFileSync(pagesJsonPath, "utf-8");
  const jsonWithoutComments = pagesJsonContent.replace(/\/\/.*|\/\*[\s\S]*?\*\//g, "");
  const pagesJson = JSON.parse(jsonWithoutComments);
  try {
    let routerContent = genComment("pages.json\u6620\u5C04\u6587\u4EF6\uFF0C\u8BE5\u6587\u4EF6\u6BCF\u6B21\u91CD\u65B0\u7F16\u8BD1\u65F6\u90FD\u4F1A\u7531\u63D2\u4EF6\u81EA\u52A8\u751F\u6210\uFF0C\u4E0D\u8981\u76F4\u63A5\u5728\u8BE5\u6587\u4EF6\u5185\u7F16\u8F91\uFF01\uFF01\uFF01");
    // routerContent += `* @license MIT License\n`;
    let Path = "";
    let Name = "";
    let Meta = {};
    pagesJson.pages.map((page) => {
      Path += `'/${page.path}' | `;
      Name += `'${page.name ?? toPascalCase(page.path)}' | `;
    });
    routerContent += `export type PagePath = ${removeLastPipe(Path)};

`;
    routerContent += `export type PageName = ${removeLastPipe(Name)};

`;
    routerContent += `export type PageItem = {
`;
    routerContent += `	path: PagePath
`;
    routerContent += `	name?: string
`;
    routerContent += `	needLogin?: boolean
`;
    routerContent += `	meta?: UTSJSONObject
`;
    routerContent += `	query?: UTSJSONObject
`;
    routerContent += `	data?: UTSJSONObject
`;
    routerContent += `	style?: UTSJSONObject
`;
    routerContent += `};

`;
    routerContent = genPageType(routerContent);
    routerContent += `export const pages: PageItem[] = [
`;
    pagesJson.pages.map((page) => {
      routerContent += `	{
`;
      routerContent += `		path: '/${page.path}',
`;
      routerContent += `		name: '${page.name ?? toPascalCase(page.path)}',
`;
      routerContent += `		needLogin: ${page.needLogin || false},
`;
      routerContent += `		meta: ${JSON.stringify(page.meta) ?? "{}"},
`;
      routerContent += `		query: ${JSON.stringify(page.query) ?? "{}"},
`;
      routerContent += `		data: ${JSON.stringify(page.data) ?? "{}"},
`;
      routerContent += `		style: ${JSON.stringify(page.style) ?? "{}"}
`;
      routerContent += `	},
`;
      Path += `'/${page.path}' | `;
    });
    routerContent += `];

`;
    if (pagesJson.globalStyle) {
      const pagesJsonGlobalStyle = pagesJson.globalStyle;
      routerContent += `export const globalStyle = {
`;
      if (pagesJsonGlobalStyle.navigationBarBackgroundColor) {
        routerContent += `	navigationBarBackgroundColor: '${pagesJsonGlobalStyle.navigationBarBackgroundColor}',
`;
      }
      if (pagesJsonGlobalStyle.navigationBarTextStyle) {
        routerContent += `	navigationBarTextStyle: '${pagesJsonGlobalStyle.navigationBarTextStyle}',
`;
      }
      if (pagesJsonGlobalStyle.navigationStyle) {
        routerContent += `	navigationStyle: '${pagesJsonGlobalStyle.navigationStyle}',
`;
      }
      if (pagesJsonGlobalStyle.backgroundColor) {
        routerContent += `	backgroundColor: '${pagesJsonGlobalStyle.backgroundColor}',
`;
      }
      if (pagesJsonGlobalStyle.backgroundColorContent) {
        routerContent += `	backgroundColorContent: '${pagesJsonGlobalStyle.backgroundColorContent}',
`;
      }
      if (pagesJsonGlobalStyle.enablePullDownRefresh) {
        routerContent += `	enablePullDownRefresh: ${pagesJsonGlobalStyle.enablePullDownRefresh},
`;
      }
      if (pagesJsonGlobalStyle.onReachBottomDistance) {
        routerContent += `	onReachBottomDistance: ${pagesJsonGlobalStyle.onReachBottomDistance},
`;
      }
      if (pagesJsonGlobalStyle.titleImage) {
        routerContent += `	titleImage: '${pagesJsonGlobalStyle.titleImage}',
`;
      }
      if (pagesJsonGlobalStyle.transparentTitle) {
        routerContent += `	transparentTitle: '${pagesJsonGlobalStyle.transparentTitle}',
`;
      }
      if (pagesJsonGlobalStyle.titlePenetrate) {
        routerContent += `	titlePenetrate: '${pagesJsonGlobalStyle.titlePenetrate}',
`;
      }
      if (pagesJsonGlobalStyle.pageOrientation) {
        routerContent += `	pageOrientation: '${pagesJsonGlobalStyle.pageOrientation}',
`;
      }
      if (pagesJsonGlobalStyle.animationType) {
        routerContent += `	animationType: '${pagesJsonGlobalStyle.animationType}',
`;
      }
      if (pagesJsonGlobalStyle.usingComponents) {
        routerContent += `	usingComponents: ${JSON.stringify(pagesJsonGlobalStyle.usingComponents)},
`;
      }
      if (pagesJsonGlobalStyle.leftWindow) {
        routerContent += `	leftWindow: ${pagesJsonGlobalStyle.leftWindow},
`;
      }
      if (pagesJsonGlobalStyle.topWindow) {
        routerContent += `	topWindow: ${pagesJsonGlobalStyle.topWindow},
`;
      }
      if (pagesJsonGlobalStyle.rightWindow) {
        routerContent += `	rightWindow: ${pagesJsonGlobalStyle.rightWindow},
`;
      }
      if (pagesJsonGlobalStyle.rpxCalcMaxDeviceWidth) {
        routerContent += `	rpxCalcMaxDeviceWidth: ${pagesJsonGlobalStyle.rpxCalcMaxDeviceWidth},
`;
      }
      if (pagesJsonGlobalStyle.rpxCalcBaseDeviceWidth) {
        routerContent += `	rpxCalcBaseDeviceWidth: ${pagesJsonGlobalStyle.rpxCalcBaseDeviceWidth},
`;
      }
      if (pagesJsonGlobalStyle.rpxCalcIncludeWidth) {
        routerContent += `	rpxCalcIncludeWidth: ${pagesJsonGlobalStyle.rpxCalcIncludeWidth},
`;
      }
      if (pagesJsonGlobalStyle.maxWidth) {
        routerContent += `	maxWidth: ${pagesJsonGlobalStyle.maxWidth},
`;
      }
      if (pagesJsonGlobalStyle.h5) {
        routerContent += `h5: ${JSON.stringify(pagesJsonGlobalStyle.h5)}
`;
      }
      routerContent += `} as GlobalStyle

`;
    }
    routerContent += `export const hasTabBar = ${pagesJson.tabBar ? true : false}
`;
    if (pagesJson.tabBar) {
      const pageTabBar = pagesJson.tabBar;
      routerContent += `export const tabBar = {
`;
      if (pageTabBar.color) {
        routerContent += `	color: '${pageTabBar.color}',
`;
      }
      if (pageTabBar.selectedColor) {
        routerContent += `	selectedColor: '${pageTabBar.selectedColor}',
`;
      }
      if (pageTabBar.backgroundColor) {
        routerContent += `	backgroundColor: '${pageTabBar.backgroundColor}',
`;
      }
      if (pageTabBar.borderStyle) {
        routerContent += `	borderStyle: '${pageTabBar.borderStyle}',
`;
      }
      if (pageTabBar.blurEffect) {
        routerContent += `	blurEffect: '${pageTabBar.blurEffect}',
`;
      }
      if (pageTabBar.list) {
        routerContent += `	list: [
`;
        pageTabBar.list.map((tabbar) => {
          routerContent += `		{
`;
          if (tabbar.iconfont) {
            const iconfont = tabbar.iconfont;
            routerContent += `			iconfont: {
`;
            if (iconfont.text) {
              routerContent += `				text: '${iconfont.text}',
`;
            }
            if (iconfont.selectedText) {
              routerContent += `				selectedText: '${iconfont.selectedText}',
`;
            }
            if (iconfont.fontSize) {
              routerContent += `				fontSize: '${iconfont.fontSize}',
`;
            }
            if (iconfont.color) {
              routerContent += `				color: '${iconfont.color}',
`;
            }
            if (iconfont.selectedColor) {
              routerContent += `				selectedColor: '${iconfont.selectedColor}'
`;
            }
            routerContent += `			} as IconFont,
`;
          }
          if (tabbar.pagePath) {
            routerContent += `			pagePath: '${tabbar.pagePath}',
`;
          }
          if (tabbar.text) {
            routerContent += `			text: '${tabbar.text}',
`;
          }
          if (tabbar.iconPath) {
            routerContent += `			iconPath: '${tabbar.iconPath}',
`;
          }
          if (tabbar.selectedIconPath) {
            routerContent += `			selectedIconPath: '${tabbar.selectedIconPath}',
`;
          }
          if (tabbar.visible) {
            routerContent += `			visible: ${tabbar.visible}
`;
          }
          routerContent += `		},
`;
        });
        routerContent += `	] as TabbarItem[],
`;
      }
      if (pageTabBar.fontSize) {
        routerContent += `	fontSize: '${pageTabBar.fontSize}',
`;
      }
      if (pageTabBar.iconWidth) {
        routerContent += `	iconWidth: '${pageTabBar.iconWidth}',
`;
      }
      if (pageTabBar.spacing) {
        routerContent += `	spacing: '${pageTabBar.spacing}',
`;
      }
      if (pageTabBar.height) {
        routerContent += `	height: '${pageTabBar.height}',
`;
      }
      if (pageTabBar.midButton) {
        const midButton = pageTabBar.midButton;
        routerContent += `	midButton: {
`;
        if (midButton.width) {
          routerContent += `		width: '${midButton.width}',
`;
          routerContent += `		height: '${midButton.height}',
`;
          routerContent += `		text: '${midButton.text}',
`;
          routerContent += `		iconPath: '${midButton.iconPath}',
`;
          routerContent += `		iconWidth: '${midButton.iconWidth}',
`;
          routerContent += `		backgroundImage: '${midButton.backgroundImage}'
`;
        }
        routerContent += `	} as TabbarMidButton,
`;
      }
      if (pageTabBar.iconfontSrc) {
        routerContent += `	iconfontSrc: '${pageTabBar.iconfontSrc}',
`;
      }
      if (pageTabBar.backgroundImage) {
        routerContent += `	backgroundImage: '${pageTabBar.backgroundImage}',
`;
      }
      if (pageTabBar.backgroundRepeat) {
        routerContent += `	backgroundRepeat: '${pageTabBar.backgroundRepeat}',
`;
      }
      if (pageTabBar.redDotColor) {
        routerContent += `	redDotColor: '${pageTabBar.redDotColor}'
`;
      }
      routerContent += `} as Tabbar

`;
    }
    routerContent += `export const hasTopWindow = ${pagesJson.topWindow ? true : false}
`;
    if (pagesJson.topWindow) {
      const topWindow = pagesJson.topWindow;
      routerContent += `export const topWindow = {
`;
      if (topWindow.path) {
        routerContent += `	path: '${topWindow.path}',
`;
      }
      if (topWindow.style) {
        routerContent += `	style: ${JSON.stringify(topWindow.style)},
`;
      }
      if (topWindow.matchMedia) {
        routerContent += `	matchMedia: {
`;
        routerContent += `		minWidth: ${topWindow.matchMedia.minWidth ?? 768},
`;
        routerContent += `	} as MatchMedia
`;
      }
      routerContent += `} as CommonWindow

`;
    }
    routerContent += `export const hasLeftWindow = ${pagesJson.leftWindow ? true : false}
`;
    if (pagesJson.leftWindow) {
      const leftWindow = pagesJson.leftWindow;
      routerContent += `export const leftWindow = {
`;
      if (leftWindow.path) {
        routerContent += `	path: '${leftWindow.path}',
`;
      }
      if (leftWindow.style) {
        routerContent += `	style: ${JSON.stringify(leftWindow.style)},
`;
      }
      if (leftWindow.matchMedia) {
        routerContent += `	matchMedia: {
`;
        routerContent += `		minWidth: ${leftWindow.matchMedia.minWidth ?? 768},
`;
        routerContent += `	} as MatchMedia
`;
      }
      routerContent += `} as CommonWindow

`;
    }
    routerContent += `export const hasRightWindow = ${pagesJson.rightWindow ? true : false}
`;
    if (pagesJson.rightWindow) {
      const rightWindow = pagesJson.rightWindow;
      routerContent += `export const rightWindow = {
`;
      if (rightWindow.path) {
        routerContent += `	path: '${rightWindow.path}',
`;
      }
      if (rightWindow.style) {
        routerContent += `	style: ${JSON.stringify(rightWindow.style)},
`;
      }
      if (rightWindow.matchMedia) {
        routerContent += `	matchMedia: {
`;
        routerContent += `		minWidth: ${rightWindow.matchMedia.minWidth ?? 768},
`;
        routerContent += `	} as MatchMedia
`;
      }
      routerContent += `} as CommonWindow

`;
    }
    routerContent += `export const hasCondition = ${pagesJson.condition ? true : false}
`;
    if (pagesJson.condition) {
      const condition = pagesJson.condition;
      routerContent += `export const condition = {
`;
      routerContent += `	current: ${condition.current},
`;
      routerContent += `	list: [
`;
      condition.list.map((conditionItem) => {
        routerContent += `		{
`;
        routerContent += `			name: '${conditionItem.name}',
`;
        routerContent += `			path: '${conditionItem.path}',
`;
        if (conditionItem.query) {
          routerContent += `			query: '${conditionItem.query}
'`;
        }
        routerContent += `		}
`;
      });
      routerContent += `	] as ConditionItem[]
`;
      routerContent += `} as Condition

`;
    }
    routerContent += `export const hasEasycom = ${pagesJson.easycom ? true : false}
`;
    if (pagesJson.easycom) {
      const easycom = pagesJson.easycom;
      routerContent += `export const easycom = {
`;
      if (easycom.autoscan) {
        routerContent += `	autoscan: ${easycom.autoscan},
`;
      }
      if (easycom.custom) {
        routerContent += `	custom: ${JSON.stringify(easycom.custom)}
`;
      }
      routerContent += `} as Easycom

`;
    }
    routerContent += `export const hasUniIdRouter = ${pagesJson.uniIdRouter ? true : false}
`;
    if (pagesJson.uniIdRouter) {
      const uniIdRouter = pagesJson.uniIdRouter;
      routerContent += `export const uniIdRouter = {
`;
      if (uniIdRouter.loginPage) {
        routerContent += `	loginPage: '${uniIdRouter.loginPage}',
`;
      }
      if (uniIdRouter.resToLogin) {
        routerContent += `	resToLogin: ${uniIdRouter.resToLogin},
`;
      }
      if (uniIdRouter.needLogin) {
        routerContent += `	needLogin: ${JSON.stringify(uniIdRouter.needLogin)}
`;
      }
      routerContent += `} as UniIdRouter
`;
    }
    const outputPath = resolvePagesJsonOutputPath(option);
    autoMkdir(outputPath);
    fs.access(outputPath, fs.constants.F_OK | fs.constants.W_OK, (err) => {
      if (err) {
        if (err.code === "ENOENT") {
          fs.writeFileSync(outputPath, routerContent);
          console.info("pages write complete");
        } else if (err.code === "EACCES") {
          fs.chmod(outputPath, 438, (chmodErr) => {
            if (chmodErr) {
              throw chmodErr;
            }
            fs.writeFileSync(outputPath, routerContent);
            console.info("pages write complete");
          });
        } else {
          throw err;
        }
      } else {
        fs.writeFileSync(outputPath, routerContent);
        console.info("pages write complete");
      }
    });
  } catch (error) {
    console.error("Error parsing JSON:", error);
    throw error;
  }
}
function genComment(title) {
  const packageJson = require("../package.json");
  const version = packageJson.version;
  const nowDate = getNowDate();
  let content = `/**
`;
  content += `* ${title}
`;
  content += `* @author kux <kviewui@163.com>
`;
  content += `* @created ${formatTime()}
`;
  content += `* @version ${version}
`;
  content += `* @copyright Copyright (c) ${nowDate.getFullYear()} The Authors.
`;
  content += `* @license MIT License
`;
  content += `* Permission is hereby granted, free of charge, to any person obtaining a copy
`;
  content += `* of this software and associated documentation files (the "Software"), to deal
`;
  content += `* in the Software without restriction, including without limitation the rights
`;
  content += `* to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
`;
  content += `* copies of the Software, and to permit persons to whom the Software is
`;
  content += `* furnished to do so, subject to the following conditions:

`;
  content += `* The above copyright notice and this permission notice shall be included in all
`;
  content += `* copies or substantial portions of the Software.

`;
  content += `* THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
`;
  content += `* IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
`;
  content += `* FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
`;
  content += `* AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
`;
  content += `* LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
`;
  content += `* OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
`;
  content += `* SOFTWARE.
`;
  content += `*/

`;
  return content;
}

function kuxAutoPages(option) {
  return {
    name: "kux-autopages",
    async config() {
      genPages(option);
    },
    transform(code, id) {
      if (id.endsWith("pages-json-uts") || id.endsWith("pages-json-js")) {
        genPages(option);
      }
    }
  };
}

export { kuxAutoPages as default };
