package com.hyprmx.android.sdk.webview;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f32328b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32327a = str;
        this.f32328b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new t(this.f32328b, this.f32327a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String data = this.f32327a;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject(data);
        String data2 = jSONObject.optString("data");
        Intrinsics.checkNotNullExpressionValue(data2, "this.optString(DATA_KEY)");
        String url = jSONObject.optString("baseUrl");
        Intrinsics.checkNotNullExpressionValue(url, "this.optString(BASE_URL_KEY)");
        String mimeType = jSONObject.optString("mimeType");
        Intrinsics.checkNotNullExpressionValue(mimeType, "this.optString(MIME_TYPE_KEY)");
        String encoding = jSONObject.optString("encoding");
        Intrinsics.checkNotNullExpressionValue(encoding, "this.optString(ENCODING_KEY)");
        Intrinsics.checkNotNullParameter(data2, "data");
        Intrinsics.checkNotNullParameter(url, "baseUrl");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        w wVar = this.f32328b;
        i iVar = wVar.f32333a;
        if (iVar != null) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(data2, "data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            HyprMXLog.d("loadData " + data2);
            ((d) iVar).f32304a.loadDataWithBaseURL(url, data2, mimeType, encoding, null);
        }
        wVar.f32336d.e();
        return kotlin.m.f77947a;
    }
}
