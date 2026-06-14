package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31454e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(int i10, HyprMXWebTrafficViewController hyprMXWebTrafficViewController, String str, String str2, jc.c cVar) {
        super(2, cVar);
        this.f31451b = i10;
        this.f31452c = hyprMXWebTrafficViewController;
        this.f31453d = str;
        this.f31454e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new u0(this.f31451b, this.f31452c, this.f31453d, this.f31454e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31450a;
        com.hyprmx.android.sdk.footer.e eVar = null;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXLog.d("Open Web Page: " + this.f31451b);
            com.hyprmx.android.sdk.header.f fVar = this.f31452c.D;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
                fVar = null;
            }
            fVar.f31915b.setPageCountState(this.f31451b, com.hyprmx.android.sdk.utility.z.a(fVar.f31914a.f31909m));
            HyprMXWebTrafficViewController hyprMXWebTrafficViewController = this.f31452c;
            this.f31450a = 1;
            if (HyprMXWebTrafficViewController.a(hyprMXWebTrafficViewController, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f31453d;
        if (str != null) {
            this.f31452c.f31323r.setUserAgent(str);
        }
        this.f31452c.f31323r.b(this.f31454e, null);
        com.hyprmx.android.sdk.webview.w wVar = this.f31452c.f31323r.f32305b;
        if (wVar != null && wVar.f32336d.f()) {
            this.f31452c.f31323r.requestFocus();
        }
        com.hyprmx.android.sdk.header.f fVar2 = this.f31452c.D;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
            fVar2 = null;
        }
        fVar2.f31915b.hideCountDown();
        fVar2.f31915b.hideFinishButton();
        fVar2.f31915b.hideNextButton();
        String str2 = fVar2.f31914a.f31913q;
        if (str2 == null) {
            fVar2.f31915b.showProgressSpinner();
        } else {
            fVar2.f31915b.showProgressSpinner(com.hyprmx.android.sdk.utility.z.a(str2));
        }
        HyprMXWebTrafficViewController hyprMXWebTrafficViewController2 = this.f31452c;
        if (hyprMXWebTrafficViewController2.f31348x.f31535b.f31786f) {
            com.hyprmx.android.sdk.footer.e eVar2 = hyprMXWebTrafficViewController2.B;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("footerPresenter");
            } else {
                eVar = eVar2;
            }
            eVar.f31795c.setVisible(false);
        }
        return kotlin.m.f77947a;
    }
}
