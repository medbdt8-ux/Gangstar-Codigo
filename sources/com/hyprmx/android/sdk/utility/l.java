package com.hyprmx.android.sdk.utility;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.hyprmx.android.R;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32266a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, jc.c cVar) {
        super(2, cVar);
        this.f32266a = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new l(this.f32266a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        AdvertisingIdClient.Info advertisingIdInfo = null;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f32266a);
        } catch (GooglePlayServicesNotAvailableException unused) {
            str = "Google Play Services not available on device.";
            HyprMXLog.d(str);
        } catch (NoClassDefFoundError unused2) {
            str = "Google Play Services not linked.";
            HyprMXLog.d(str);
        } catch (Throwable th) {
            str = "There was a problem retrieving GAID: " + th + ' ';
            HyprMXLog.d(str);
        }
        Context context = this.f32266a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (advertisingIdInfo == null) {
            return o.f32269a;
        }
        String id2 = advertisingIdInfo.getId();
        if (id2 == null) {
            id2 = context.getString(R.string.hyprmx_gaid_fallback);
        }
        Intrinsics.checkNotNullExpressionValue(id2, "adInfo.id ?: context.get…ing.hyprmx_gaid_fallback)");
        return new p(advertisingIdInfo.isLimitAdTrackingEnabled(), id2);
    }
}
