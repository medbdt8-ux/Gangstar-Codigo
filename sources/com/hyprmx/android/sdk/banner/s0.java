package com.hyprmx.android.sdk.banner;

import android.graphics.Rect;
import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f31613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f31614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f31615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f31616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f31617f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(View view, t0 t0Var, int i10, v0 v0Var, long j10, jc.c cVar) {
        super(2, cVar);
        this.f31613b = view;
        this.f31614c = t0Var;
        this.f31615d = i10;
        this.f31616e = v0Var;
        this.f31617f = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new s0(this.f31613b, this.f31614c, this.f31615d, this.f31616e, this.f31617f, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j10;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31612a;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            Rect rect = new Rect();
            this.f31613b.getGlobalVisibleRect(rect);
            int i11 = rect.right - rect.left;
            int i12 = rect.bottom - rect.top;
            int measuredHeight = this.f31613b.getMeasuredHeight();
            int measuredWidth = this.f31613b.getMeasuredWidth();
            boolean z10 = i12 == measuredHeight;
            boolean z11 = 1 <= i12 && i12 < measuredHeight;
            boolean z12 = i12 < measuredHeight && i12 <= 0;
            int[] iArr = new int[2];
            this.f31613b.getLocationOnScreen(iArr);
            this.f31616e.a(this.f31613b.isShown(), i12, i11, measuredHeight, measuredWidth, z10, z11, z12, iArr[0], iArr[1], this.f31613b.getAlpha(), t0.a(this.f31614c, this.f31613b, this.f31615d));
            j10 = this.f31617f;
            this.f31612a = 1;
        } while (DelayKt.delay(j10, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
