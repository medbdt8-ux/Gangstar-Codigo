package io.bidmachine.ads.networks.gam;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.singular.sdk.internal.Constants;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class p extends aa.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f55590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f55591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f55592d;

    p(aa.k kVar) {
        super(kVar);
        this.f55590b = kVar.getStringOrNull(Constants.ADMON_AD_UNIT_ID);
        this.f55591c = kVar.getStringOrNull("score");
        this.f55592d = kVar.getStringOrNull("price");
    }

    @Override // aa.o
    public boolean isValid(@NonNull aa.c cVar) {
        if (TextUtils.isEmpty(this.f55590b)) {
            cVar.onAdLoadFailed(BMError.notFound(Constants.ADMON_AD_UNIT_ID));
            return false;
        }
        if (TextUtils.isEmpty(this.f55591c)) {
            cVar.onAdLoadFailed(BMError.notFound("score"));
            return false;
        }
        if (!TextUtils.isEmpty(this.f55592d)) {
            return true;
        }
        cVar.onAdLoadFailed(BMError.notFound("price"));
        return false;
    }
}
