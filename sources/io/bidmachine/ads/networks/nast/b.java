package io.bidmachine.ads.networks.nast;

import aa.c;
import aa.k;
import aa.n;
import aa.o;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.Function;
import io.bidmachine.LabelData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.nativead.g;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public class b extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f55794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f55795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f55796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Float f55797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f55798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f55799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f55800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f55801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final String f55802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final LabelData f55803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final PrivacySheetData f55804l;

    b(k kVar) {
        super(kVar);
        this.f55794b = kVar.getStringOrNull("title");
        this.f55795c = kVar.getStringOrNull("description");
        this.f55796d = kVar.getStringOrNull("cta");
        this.f55797e = kVar.getFloatOrNull(CampaignEx.JSON_KEY_STAR);
        this.f55798f = kVar.getStringOrNull("iconUrl");
        this.f55799g = kVar.getStringOrNull("imageUrl");
        this.f55800h = kVar.getStringOrNull("videoUrl");
        this.f55801i = kVar.getStringOrNull("videoAdm");
        this.f55802j = kVar.getStringOrNull(com.vungle.ads.internal.b.CLICK_URL);
        this.f55803k = (LabelData) kVar.getOrNullSafely("adLabel", new Function() { // from class: z6.a
            @Override // io.bidmachine.Function
            public final Object apply(Object obj) {
                return io.bidmachine.ads.networks.nast.b.d(obj);
            }
        });
        this.f55804l = (PrivacySheetData) kVar.getOrNullSafely("privacySheet", new Function() { // from class: z6.b
            @Override // io.bidmachine.Function
            public final Object apply(Object obj) {
                return io.bidmachine.ads.networks.nast.b.e(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ LabelData d(Object obj) {
        return (LabelData) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PrivacySheetData e(Object obj) {
        return (PrivacySheetData) obj;
    }

    boolean c(n nVar, c cVar) {
        if (!isValid(cVar)) {
            return false;
        }
        g adRequestParameters = nVar.getAdRequestParameters();
        if (adRequestParameters.isValidateAssets() && adRequestParameters.containsAssetType(MediaAssetType.Icon) && TextUtils.isEmpty(this.f55798f)) {
            cVar.onAdLoadFailed(BMError.notFound("iconUrl"));
            return false;
        }
        if (adRequestParameters.isValidateAssets() && adRequestParameters.containsAssetType(MediaAssetType.Image) && TextUtils.isEmpty(this.f55799g)) {
            cVar.onAdLoadFailed(BMError.notFound("imageUrl"));
            return false;
        }
        if (!adRequestParameters.isValidateAssets() || !adRequestParameters.containsAssetType(MediaAssetType.Video) || !TextUtils.isEmpty(this.f55801i) || !TextUtils.isEmpty(this.f55800h)) {
            return true;
        }
        cVar.onAdLoadFailed(BMError.notFound("videoAdm or videoUrl"));
        return false;
    }

    @Override // aa.o
    public boolean isValid(@NonNull c cVar) {
        if (TextUtils.isEmpty(this.f55794b)) {
            cVar.onAdLoadFailed(BMError.notFound("title"));
            return false;
        }
        if (!TextUtils.isEmpty(this.f55796d)) {
            return true;
        }
        cVar.onAdLoadFailed(BMError.notFound("cta"));
        return false;
    }
}
