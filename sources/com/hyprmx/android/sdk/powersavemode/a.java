package com.hyprmx.android.sdk.powersavemode;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultPowerSaveModeListener f32151a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(DefaultPowerSaveModeListener defaultPowerSaveModeListener, jc.c cVar) {
        super(2, cVar);
        this.f32151a = defaultPowerSaveModeListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a(this.f32151a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DefaultPowerSaveModeListener defaultPowerSaveModeListener = this.f32151a;
        boolean zIsPowerSaveMode = defaultPowerSaveModeListener.f32145b.isPowerSaveMode();
        HyprMXLog.d("isPowerSaveMode set to " + zIsPowerSaveMode);
        defaultPowerSaveModeListener.f32150g = zIsPowerSaveMode;
        return m.f77947a;
    }
}
