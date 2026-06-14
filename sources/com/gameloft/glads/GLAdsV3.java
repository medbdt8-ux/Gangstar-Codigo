package com.gameloft.glads;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public class GLAdsV3 {
    public static void Initialize(Activity activity, ViewGroup viewGroup) {
        Utils.SetActivity(activity);
        Utils.SetParentView(viewGroup);
        OmSDK.StartAnalytics();
    }

    public static boolean onActivityResult(int i10, int i11, Intent intent) {
        return WebViewFileChooser.onActivityResult(i10, i11, intent);
    }
}
