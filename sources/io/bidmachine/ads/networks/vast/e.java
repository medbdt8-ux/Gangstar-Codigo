package io.bidmachine.ads.networks.vast;

import aa.k;
import aa.o;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.measurer.OMSDKSettings;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class e extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f55818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CacheControl f55819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f55820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f55821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f55822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f55823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f55824h;

    e(k kVar) {
        super(kVar);
        this.f55818b = kVar.getStringOrNull("creativeAdm");
        this.f55819c = IabUtils.toCacheControl(kVar.getObjectOrNull("cacheControl"));
        this.f55820d = kVar.getFloat("placeholderTimeoutSec");
        this.f55821e = kVar.getInteger("skipOffset");
        this.f55822f = kVar.getInteger("companionSkipOffset");
        this.f55823g = kVar.getBoolean("useNativeClose");
        this.f55824h = kVar.getBoolean("omsdk_enabled", true) && OMSDKSettings.isInitialized();
    }

    @Override // aa.o
    public boolean isValid(@NonNull aa.c cVar) {
        if (!TextUtils.isEmpty(this.f55818b)) {
            return true;
        }
        cVar.onAdLoadFailed(BMError.notFound("creativeAdm"));
        return false;
    }
}
