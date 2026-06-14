package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.powersavemode.DefaultPowerSaveModeListener;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31439a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31439a = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new r(this.f31439a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("Reporting power state to webview");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31439a;
        com.hyprmx.android.sdk.powersavemode.d dVar = hyprMXBaseViewController.f31310e;
        com.hyprmx.android.sdk.webview.d webview = hyprMXBaseViewController.f31323r;
        DefaultPowerSaveModeListener defaultPowerSaveModeListener = (DefaultPowerSaveModeListener) dVar;
        defaultPowerSaveModeListener.getClass();
        Intrinsics.checkNotNullParameter(webview, "webview");
        BuildersKt__Builders_commonKt.launch$default(defaultPowerSaveModeListener, null, null, new com.hyprmx.android.sdk.powersavemode.c(defaultPowerSaveModeListener, webview, null), 3, null);
        return kotlin.m.f77947a;
    }
}
