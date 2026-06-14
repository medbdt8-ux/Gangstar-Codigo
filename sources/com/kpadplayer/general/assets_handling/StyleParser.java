package com.kpadplayer.general.assets_handling;

import android.content.Context;
import com.kpadplayer.general.database.ServerConfigStorage;
import com.kpadplayer.general.parentalLock.ParentalLockDialog;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.ads.banner.KPBannerPresenter;
import com.kpadplayer.sdk.ads.fullscreen.FullScreenAdManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class StyleParser {
    public static final String BANNER_HTML_URL = "html_url";
    public static final String CHILD_LOCK_DEFAULT_STATE = "enableParentalLockByDefault";
    public static final String STYLE_ID = "style_id";

    public static boolean parseBannerData(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            boolean zLoadAsset = AssetUtil.loadAsset(context, ServerConfigStorage.getInstance().loadProperties(KPBannerPresenter.TAG), jSONObject, "html_url");
            if (zLoadAsset) {
                ServerConfigStorage.getInstance().insertProperties(KPBannerPresenter.TAG, jSONObject);
            }
            return zLoadAsset;
        } catch (Exception e10) {
            KPLogger.e(KPBannerPresenter.TAG, "Error when trying to parse banner properties: " + e10.getMessage());
            return false;
        }
    }

    public static boolean parseGlobalStyleData(Context context, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(CHILD_LOCK_DEFAULT_STATE) && !ParentalLockDialog.isLockStateChanged(context)) {
                    ParentalLockDialog.saveParentalLockState(context, jSONObject.optInt(CHILD_LOCK_DEFAULT_STATE, 0) == 1);
                }
            } catch (Exception e10) {
                KPLogger.e("", "Error when trying to parse global style properties" + e10.getMessage());
            }
        }
        return true;
    }

    public static boolean parseInterstitialData(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            FullScreenAdManager.Companion companion = FullScreenAdManager.Companion;
            ServerConfigStorage.getInstance().insertProperties(FullScreenAdManager.TAG, jSONObject);
            return true;
        } catch (Exception e10) {
            KPLogger.e("", "Error when trying to parse interstitial view properties" + e10.getMessage());
            return false;
        }
    }
}
