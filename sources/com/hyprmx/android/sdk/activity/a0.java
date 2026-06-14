package com.hyprmx.android.sdk.activity;

import android.webkit.WebView;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31355b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(HyprMXBaseViewController hyprMXBaseViewController, String str, jc.c cVar) {
        super(2, cVar);
        this.f31354a = hyprMXBaseViewController;
        this.f31355b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a0(this.f31354a, this.f31355b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("startOMSession");
        HyprMXBaseViewController hyprMXBaseViewController = this.f31354a;
        com.hyprmx.android.sdk.om.a aVar = hyprMXBaseViewController.f31311f;
        if (aVar != null) {
            String sessionData = this.f31355b;
            WebView webView = hyprMXBaseViewController.f31323r.getWebView();
            Intrinsics.checkNotNullParameter(sessionData, "sessionData");
            Intrinsics.checkNotNullParameter(webView, "webView");
            if (aVar.f32015c != null) {
                HyprMXLog.d("Existing Ad Session already exists.");
            } else {
                try {
                    com.hyprmx.android.sdk.om.c cVar = new com.hyprmx.android.sdk.om.c(aVar.f32013a, sessionData);
                    aVar.f32015c = cVar;
                    cVar.a(webView);
                } catch (JSONException e10) {
                    HyprMXLog.d("Error starting js om ad session - " + e10.getLocalizedMessage());
                }
            }
        }
        return kotlin.m.f77947a;
    }
}
