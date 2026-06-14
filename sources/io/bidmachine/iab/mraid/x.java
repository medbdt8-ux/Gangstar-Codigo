package io.bidmachine.iab.mraid;

import android.net.Uri;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes9.dex */
final class x {
    x() {
    }

    String a(String str) {
        try {
            return new Uri.Builder().scheme("calendar").authority(CampaignEx.JSON_KEY_MRAID).appendQueryParameter("eventJson", str).build().toString();
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlFactory", e10);
            return null;
        }
    }

    String b(String str) {
        try {
            return new Uri.Builder().scheme("storePicture").authority(CampaignEx.JSON_KEY_MRAID).appendQueryParameter("url", str).build().toString();
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlFactory", e10);
            return null;
        }
    }
}
