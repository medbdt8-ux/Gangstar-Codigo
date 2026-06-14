package com.moloco.sdk.internal.services;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.moloco.sdk.internal.services.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49458a;

    public u(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49458a = context;
    }

    @Override // com.moloco.sdk.internal.services.r
    @NotNull
    public c a() {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(this.f49458a));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        c aVar3 = null;
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = null;
        }
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) objM8231constructorimpl;
        if (info != null) {
            if (info.isLimitAdTrackingEnabled()) {
                aVar3 = c.b.f49291a;
            } else {
                String id2 = info.getId();
                if (id2 != null) {
                    aVar3 = new c.a(id2);
                }
            }
            if (aVar3 != null) {
                return aVar3;
            }
        }
        return c.b.f49291a;
    }
}
