package com.hyprmx.android.sdk.overlay;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBrowserActivity f32105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f32108e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(HyprMXBrowserActivity hyprMXBrowserActivity, int i10, int i11, Intent intent, jc.c cVar) {
        super(2, cVar);
        this.f32105b = hyprMXBrowserActivity;
        this.f32106c = i10;
        this.f32107d = i11;
        this.f32108e = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new s(this.f32105b, this.f32106c, this.f32107d, this.f32108e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32104a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXBrowserActivity hyprMXBrowserActivity = this.f32105b;
            int i11 = this.f32106c;
            int i12 = this.f32107d;
            Intent intent = this.f32108e;
            j0 j0Var = hyprMXBrowserActivity.f32025d;
            Intrinsics.checkNotNull(j0Var, "null cannot be cast to non-null type com.hyprmx.android.sdk.core.ImageCaptureInterface");
            this.f32104a = 1;
            if (hyprMXBrowserActivity.f32023b.a(hyprMXBrowserActivity, i11, i12, intent, j0Var, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return kotlin.m.f77947a;
    }
}
