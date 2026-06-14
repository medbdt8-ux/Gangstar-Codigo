package com.hyprmx.android.sdk.banner;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31573b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(HyprMXBannerView hyprMXBannerView, jc.c cVar) {
        super(2, cVar);
        this.f31573b = hyprMXBannerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new e0(this.f31573b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31572a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f31572a = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.hyprmx.android.sdk.webview.d dVar = this.f31573b.webView;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            dVar = null;
        }
        dVar.a();
        return kotlin.m.f77947a;
    }
}
