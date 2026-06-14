package com.kpadplayer.sdk.ads.internal.html_view;

import android.content.Context;
import com.kpadplayer.sdk.server.APIManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HtmlManager {
    private static final String ERROR_ILLEGAL_AD_TYPE = "Error: HtmlManager got an unknown adType.";
    private static final String TAG = "HtmlManager";
    private static Map<String, HtmlViewWrapper> htmlViewsMap = new HashMap();

    public static HtmlViewWrapper getIntrstDefaultHtmlView(String str) {
        return htmlViewsMap.remove(str);
    }

    public static HtmlViewWrapper initIntrstDefaultHtmlView(Context context, String str, APIManager aPIManager) {
        HtmlViewWrapper htmlViewWrapper = new HtmlViewWrapper(context, aPIManager, false);
        htmlViewsMap.put(str, htmlViewWrapper);
        return htmlViewWrapper;
    }
}
