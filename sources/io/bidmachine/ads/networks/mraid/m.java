package io.bidmachine.ads.networks.mraid;

import aa.o;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.measurer.OMSDKSettings;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.IabUtils;

/* JADX INFO: loaded from: classes9.dex */
class m extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f55779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f55780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f55781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f55782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f55783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final CacheControl f55784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f55785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f55786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f55787j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f55788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final String f55789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final int f55790m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final IabElementStyle f55791n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final IabElementStyle f55792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final IabElementStyle f55793p;

    m(aa.k kVar) {
        super(kVar);
        this.f55779b = kVar.getStringOrNull("creativeAdm");
        this.f55780c = kVar.getInteger("width");
        this.f55781d = kVar.getInteger("height");
        this.f55784g = IabUtils.toCacheControl(kVar.getObjectOrNull("cacheControl"));
        this.f55785h = kVar.getFloat("placeholderTimeoutSec");
        this.f55786i = kVar.getInteger("skipOffset");
        this.f55782e = kVar.getBoolean("useNativeClose");
        this.f55783f = kVar.getBoolean("omsdk_enabled", true) && OMSDKSettings.isInitialized();
        this.f55787j = kVar.getBoolean("r1");
        this.f55788k = kVar.getBoolean("r2");
        this.f55789l = kVar.getStringOrNull("store_url");
        this.f55790m = kVar.getInteger("progress_duration");
        Object objectOrNull = kVar.getObjectOrNull("close_button_control_asset");
        this.f55791n = objectOrNull instanceof AdExtension.ControlAsset ? IabUtils.transform((AdExtension.ControlAsset) objectOrNull) : null;
        Object objectOrNull2 = kVar.getObjectOrNull("countdown_control_asset");
        this.f55792o = objectOrNull2 instanceof AdExtension.ControlAsset ? IabUtils.transform((AdExtension.ControlAsset) objectOrNull2) : null;
        Object objectOrNull3 = kVar.getObjectOrNull("progress_control_asset");
        this.f55793p = objectOrNull3 instanceof AdExtension.ControlAsset ? IabUtils.transform((AdExtension.ControlAsset) objectOrNull3) : null;
    }

    @Override // aa.o
    public boolean isValid(@NonNull aa.c cVar) {
        if (TextUtils.isEmpty(this.f55779b)) {
            cVar.onAdLoadFailed(BMError.notFound("creativeAdm"));
            return false;
        }
        if (this.f55780c == 0) {
            cVar.onAdLoadFailed(BMError.notFound("width"));
            return false;
        }
        if (this.f55781d != 0) {
            return true;
        }
        cVar.onAdLoadFailed(BMError.notFound("height"));
        return false;
    }
}
