package com.unity3d.ads.core.domain.billing;

import com.android.billingclient.api.BillingClient;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes8.dex */
public final class IsBillingClientAvailable {
    public final boolean invoke() {
        Object objM8231constructorimpl;
        try {
            objM8231constructorimpl = Result.m8231constructorimpl(BillingClient.class);
        } catch (Throwable th) {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m8237isSuccessimpl(objM8231constructorimpl);
    }
}
