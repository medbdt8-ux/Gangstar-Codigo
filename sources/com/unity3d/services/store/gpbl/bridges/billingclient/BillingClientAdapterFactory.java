package com.unity3d.services.store.gpbl.bridges.billingclient;

import android.content.Context;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBuilderBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v8.QueryProductDetailsResultsBridge;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BillingClientAdapterFactory {
    private final BillingClientAdapter createV6Adapter(Context context, int i10) {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            BillingClientBuilderBridge builder = BillingClientBridge.newBuilder(context);
            Intrinsics.checkNotNullExpressionValue(builder, "builder");
            objM8231constructorimpl = Result.m8231constructorimpl(new com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientAdapter(builder, i10));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = null;
        }
        return (BillingClientAdapter) objM8231constructorimpl;
    }

    static /* synthetic */ BillingClientAdapter createV6Adapter$default(BillingClientAdapterFactory billingClientAdapterFactory, Context context, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 6;
        }
        return billingClientAdapterFactory.createV6Adapter(context, i10);
    }

    /* JADX INFO: renamed from: createV8Adapter-IoAF18A, reason: not valid java name */
    private final Object m7801createV8AdapterIoAF18A(Context context) {
        try {
            Result.a aVar = Result.f77513a;
            com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter billingClientAdapter = new com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter(com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientBridge.Companion.newBuilder(context));
            if (new QueryProductDetailsResultsBridge(new Object()).exists()) {
                return Result.m8231constructorimpl(billingClientAdapter);
            }
            throw new FallbackException(7);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Nullable
    public final BillingClientAdapter createBillingClientAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM7801createV8AdapterIoAF18A = m7801createV8AdapterIoAF18A(context);
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM7801createV8AdapterIoAF18A);
        if (thM8234exceptionOrNullimpl != null) {
            objM7801createV8AdapterIoAF18A = thM8234exceptionOrNullimpl instanceof FallbackException ? createV6Adapter(context, ((FallbackException) thM8234exceptionOrNullimpl).getDetectedVersion()) : createV6Adapter$default(this, context, 0, 2, null);
        }
        return (BillingClientAdapter) objM7801createV8AdapterIoAF18A;
    }
}
