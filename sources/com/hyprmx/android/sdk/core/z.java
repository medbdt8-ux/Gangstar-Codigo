package com.hyprmx.android.sdk.core;

import android.content.Context;
import com.hyprmx.android.sdk.core.HyprMXIf;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f31772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f31773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HyprMXIf.HyprMXInitializationListener f31775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c0 c0Var, Context context, String str, HyprMXIf.HyprMXInitializationListener hyprMXInitializationListener, jc.c cVar) {
        super(2, cVar);
        this.f31772b = c0Var;
        this.f31773c = context;
        this.f31774d = str;
        this.f31775e = hyprMXInitializationListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new z(this.f31772b, this.f31773c, this.f31774d, this.f31775e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InitResult initResult;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31771a;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                c0 c0Var = this.f31772b;
                Context context = this.f31773c;
                String str = this.f31774d;
                this.f31771a = 1;
                obj = c0Var.a(context, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            initResult = (InitResult) obj;
        } catch (Exception unused) {
            this.f31772b.getClass();
            HyprMXLog.i("HyprMX Initialization Failed recently, please wait before trying again.");
            initResult = new InitResult(false, "HyprMX Initialization Failed recently, please wait before trying again.");
        }
        c0 c0Var2 = this.f31772b;
        HyprMXIf.HyprMXInitializationListener hyprMXInitializationListener = this.f31775e;
        c0Var2.f31665l = initResult.isSuccess() ? 0 : c0Var2.f31665l + 1;
        hyprMXInitializationListener.onInitialized(initResult);
        return kotlin.m.f77947a;
    }
}
