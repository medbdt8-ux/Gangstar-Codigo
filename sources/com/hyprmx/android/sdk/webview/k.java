package com.hyprmx.android.sdk.webview;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f32314a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(w wVar, jc.c cVar) {
        super(2, cVar);
        this.f32314a = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new k(this.f32314a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        i iVar = this.f32314a.f32333a;
        if (iVar != null) {
            d dVar = (d) iVar;
            HyprMXLog.d("Attaching JS Interfaces");
            w wVar = dVar.f32305b;
            if (wVar != null) {
                dVar.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.a(wVar), "AndroidOfferViewerJavascriptInterface");
                dVar.f32304a.addJavascriptInterface(new com.hyprmx.android.sdk.jsinterface.b(wVar), "mraidJSInterface");
            }
        }
        return kotlin.m.f77947a;
    }
}
