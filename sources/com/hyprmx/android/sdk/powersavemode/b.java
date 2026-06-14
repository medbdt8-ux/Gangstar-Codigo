package com.hyprmx.android.sdk.powersavemode;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.webview.i;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultPowerSaveModeListener f32152a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(DefaultPowerSaveModeListener defaultPowerSaveModeListener, jc.c cVar) {
        super(2, cVar);
        this.f32152a = defaultPowerSaveModeListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b(this.f32152a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DefaultPowerSaveModeListener defaultPowerSaveModeListener = this.f32152a;
        boolean zIsPowerSaveMode = defaultPowerSaveModeListener.f32145b.isPowerSaveMode();
        HyprMXLog.d("isPowerSaveMode set to " + zIsPowerSaveMode);
        defaultPowerSaveModeListener.f32150g = zIsPowerSaveMode;
        DefaultPowerSaveModeListener defaultPowerSaveModeListener2 = this.f32152a;
        i webview = defaultPowerSaveModeListener2.f32149f;
        if (webview != null) {
            Intrinsics.checkNotNullParameter(webview, "webview");
            BuildersKt__Builders_commonKt.launch$default(defaultPowerSaveModeListener2, null, null, new c(defaultPowerSaveModeListener2, webview, null), 3, null);
        }
        return m.f77947a;
    }
}
