package com.hyprmx.android.sdk.powersavemode;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.webview.i;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultPowerSaveModeListener f32154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f32155c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(DefaultPowerSaveModeListener defaultPowerSaveModeListener, i iVar, jc.c cVar) {
        super(2, cVar);
        this.f32154b = defaultPowerSaveModeListener;
        this.f32155c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f32154b, this.f32155c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32153a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f32154b.f32148e) {
                HyprMXLog.d("sending hyprDevicePowerState event...");
                DefaultPowerSaveModeListener defaultPowerSaveModeListener = this.f32154b;
                i iVar = this.f32155c;
                defaultPowerSaveModeListener.f32149f = iVar;
                String str = defaultPowerSaveModeListener.f32150g ? "low_power_mode_on" : "low_power_mode_off";
                this.f32153a = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new com.hyprmx.android.sdk.utility.b(iVar, "hyprDevicePowerState", str, null), this);
                if (objWithContext != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    objWithContext = m.f77947a;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return m.f77947a;
    }
}
