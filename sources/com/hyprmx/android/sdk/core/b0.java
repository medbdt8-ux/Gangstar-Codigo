package com.hyprmx.android.sdk.core;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f31644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f31645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f31647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f31648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f31649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Context context, String str, jc.c cVar) {
        super(2, cVar);
        this.f31647d = c0Var;
        this.f31648e = context;
        this.f31649f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b0(this.f31647d, this.f31648e, this.f31649f, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws com.hyprmx.android.sdk.exceptions.a {
        c0 c0Var;
        x xVar;
        InitResult initResult;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31646c;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            c0 c0Var2 = this.f31647d;
            g gVar = c0Var2.f31654a;
            Context context = this.f31648e.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.applicationContext");
            String distributorId = this.f31649f;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(distributorId, "distributorId");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            c0Var2.f31662i = new x(applicationContext, distributorId);
            c0Var = this.f31647d;
            x xVar2 = c0Var.f31662i;
            if (xVar2 == null) {
                return null;
            }
            this.f31644a = c0Var;
            this.f31645b = xVar2;
            this.f31646c = 1;
            Object objA = xVar2.a((String) null, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            xVar = xVar2;
            obj = objA;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = this.f31645b;
            c0Var = this.f31644a;
            ResultKt.throwOnFailure(obj);
        }
        m mVar = (m) obj;
        if (mVar instanceof l) {
            c0Var.f31662i = ((l) mVar).f31708a;
            initResult = new InitResult(true, null, 2, null);
        } else {
            if (!(mVar instanceof k)) {
                if (!(mVar instanceof j)) {
                    throw new NoWhenBranchMatchedException();
                }
                c0Var.f31662i = null;
                throw new com.hyprmx.android.sdk.exceptions.a();
            }
            c0Var.f31662i = xVar;
            initResult = new InitResult(true, null, 2, null);
        }
        return initResult;
    }
}
