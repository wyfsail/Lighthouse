<script lang="ts">
// #ifdef APP-PLUS || H5
import { TUIChatKit } from './TUIKit';
TUIChatKit.init();
// #endif

let vueVersion = 2;
// #ifdef VUE3
vueVersion = 3;
// #endif

// Required information
// You can get userSig from TencentCloud chat console for Testing TUIKit.
// Deploy production environment please get it from your server.
// View https://cloud.tencent.com/document/product/269/32688
uni.$SDKAppID = 1600058067; // Your SDKAppID
uni.$userID = 'administrator'; // Your userID
uni.$userSig = 'eJwtjNEKgjAYRt9l1yFz9LsldJGBFogL0hDvhM34idmaK4Lo3TP18jvn43xImZ*Dl3YkJiygZDVtVLr32OGEW2Wwx8G71t-dchjUrbUWFYnDiFIKgkZ8Nvpt0emRAwAb1Uw9mj-jbCM4C4EtFbyOfVkJXjR73QmAdDhKW8kU0meZZ4-MyMPJ1BdWJE295rst*f4APa4zuw__'; // Your userSig

export default {
  onLaunch: function () {
	 
  }
};
</script>
<style lang="scss">
	@import 'uview-plus/theme.scss';
/* common css for page */
uni-page-body,html,body,page {
  width: 100% !important;
  height: 100% !important;
  overflow: hidden;
}
</style>