package com.hyprmx.android.sdk.core;

import android.content.SharedPreferences;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes7.dex */
public final class w0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f31750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f31752c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(d1 d1Var, jc.c cVar) {
        super(2, cVar);
        this.f31752c = d1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new w0(this.f31752c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SharedPreferences sharedPreferences;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31751b;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            SharedPreferences sharedPreferences2 = this.f31752c.f31689a.getSharedPreferences("hyprmx_prefs_internal", 0);
            if (sharedPreferences2.getInt("sdk_build_version", 0) != 451) {
                d1 d1Var = this.f31752c;
                this.f31750a = sharedPreferences2;
                this.f31751b = 1;
                if (BuildersKt.withContext(d1Var.f31690b, new v0(d1Var, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sharedPreferences = sharedPreferences2;
            }
            return kotlin.m.f77947a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sharedPreferences = this.f31750a;
        ResultKt.throwOnFailure(obj);
        sharedPreferences.edit().putInt("sdk_build_version", 451).apply();
        return kotlin.m.f77947a;
    }
}
