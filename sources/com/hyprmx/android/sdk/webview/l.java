package com.hyprmx.android.sdk.webview;

import android.net.Uri;
import android.webkit.ValueCallback;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f32316b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(w wVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32315a = str;
        this.f32316b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new l(this.f32316b, this.f32315a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (kotlin.text.j.isBlank(this.f32315a)) {
            HyprMXLog.d("Image capture returned with empty path.");
            ValueCallback valueCallback = this.f32316b.f32340h;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } else {
            ValueCallback valueCallback2 = this.f32316b.f32340h;
            if (valueCallback2 != null) {
                Uri uri = Uri.parse(this.f32315a);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                valueCallback2.onReceiveValue(new Uri[]{uri});
            }
        }
        this.f32316b.f32340h = null;
        return kotlin.m.f77947a;
    }
}
