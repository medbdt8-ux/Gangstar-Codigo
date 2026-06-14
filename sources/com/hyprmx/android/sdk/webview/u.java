package com.hyprmx.android.sdk.webview;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f32330b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32329a = str;
        this.f32330b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new u(this.f32330b, this.f32329a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String data = this.f32329a;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject(data);
        String url = jSONObject.optString("url", "");
        Intrinsics.checkNotNullExpressionValue(url, "this.optString(URL_KEY, \"\")");
        String params = jSONObject.optString("params", "");
        Intrinsics.checkNotNullExpressionValue(params, "this.optString(PARAMS_KEY, \"\")");
        String query = jSONObject.optString("query", "");
        Intrinsics.checkNotNullExpressionValue(query, "this.optString(QUERY_KEY, \"\")");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(query, "query");
        i iVar = this.f32330b.f32333a;
        if (iVar != null) {
            byte[] postData = params.getBytes(kotlin.text.c.f78271b);
            Intrinsics.checkNotNullExpressionValue(postData, "this as java.lang.String).getBytes(charset)");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(postData, "postData");
            ((d) iVar).f32304a.postUrl(url, postData);
        }
        return kotlin.m.f77947a;
    }
}
