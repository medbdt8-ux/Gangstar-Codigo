package com.google.firebase.dynamiclinks.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.singular.sdk.internal.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class DynamicLinkUTMParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicLinkData f29607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f29608b;

    public DynamicLinkUTMParams(DynamicLinkData dynamicLinkData) {
        this.f29607a = dynamicLinkData;
        this.f29608b = b(dynamicLinkData);
    }

    private static void a(String str, String str2, Bundle bundle, Bundle bundle2) {
        String string = bundle.getString(str);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        bundle2.putString(str2, string);
    }

    private static Bundle b(DynamicLinkData dynamicLinkData) {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        if (dynamicLinkData == null || dynamicLinkData.getExtensionBundle() == null || (bundle = dynamicLinkData.getExtensionBundle().getBundle("scionData")) == null || (bundle2 = bundle.getBundle("_cmp")) == null) {
            return bundle3;
        }
        a(Constants.MEDIUM, "utm_medium", bundle2, bundle3);
        a("source", "utm_source", bundle2, bundle3);
        a(MBInterstitialActivity.INTENT_CAMAPIGN, "utm_campaign", bundle2, bundle3);
        return bundle3;
    }

    @NonNull
    public Bundle asBundle() {
        return new Bundle(this.f29608b);
    }
}
