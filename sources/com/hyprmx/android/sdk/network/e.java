package com.hyprmx.android.sdk.network;

import android.webkit.WebSettings;
import com.mbridge.msdk.foundation.download.Command;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$IntRef f31983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HttpURLConnection f31984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f31988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f31989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f31990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f31991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ oc.p f31992j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String str, a aVar, String str2, f fVar, String str3, oc.p pVar, jc.c cVar) {
        super(2, cVar);
        this.f31987e = str;
        this.f31988f = aVar;
        this.f31989g = str2;
        this.f31990h = fVar;
        this.f31991i = str3;
        this.f31992j = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new e(this.f31987e, this.f31988f, this.f31989g, this.f31990h, this.f31991i, this.f31992j, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [int, kotlin.jvm.internal.Ref$IntRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$IntRef ref$IntRef;
        HttpURLConnection httpURLConnection;
        Throwable th;
        int responseCode;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ?? r22 = this.f31986d;
        try {
            if (r22 == 0) {
                ResultKt.throwOnFailure(obj);
                ref$IntRef = new Ref$IntRef();
                URLConnection uRLConnectionOpenConnection = new URL(this.f31987e).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
                a aVar = this.f31988f;
                String str = this.f31989g;
                f fVar = this.f31990h;
                String str2 = this.f31991i;
                oc.p pVar = this.f31992j;
                try {
                    httpURLConnection2.setInstanceFollowRedirects(aVar.f31974a);
                    httpURLConnection2.setReadTimeout(aVar.f31975b);
                    httpURLConnection2.setConnectTimeout(aVar.f31976c);
                    httpURLConnection2.setRequestMethod(str);
                    if (Intrinsics.areEqual(str, "PATCH")) {
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setRequestProperty("X-HTTP-Method-Override", "PATCH");
                    }
                    httpURLConnection2.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, WebSettings.getDefaultUserAgent(fVar.f31993a));
                    httpURLConnection2.setRequestProperty("Accept", "*/*");
                    httpURLConnection2.setRequestProperty("Accept-Language", "en-us");
                    for (Map.Entry entry : aVar.f31977d.entrySet()) {
                        httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                    if ((Intrinsics.areEqual(str, "POST") || Intrinsics.areEqual(str, "PUT") || Intrinsics.areEqual(str, "PATCH")) && str2 != null) {
                        Charset charset = kotlin.text.c.f78271b;
                        byte[] bytes = str2.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                        httpURLConnection2.setDoOutput(true);
                        OutputStream outputStream = httpURLConnection2.getOutputStream();
                        Intrinsics.checkNotNullExpressionValue(outputStream, "outputStream");
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, charset);
                        try {
                            outputStreamWriter.write(str2);
                            kotlin.m mVar = kotlin.m.f77947a;
                            CloseableKt.closeFinally(outputStreamWriter, null);
                        } finally {
                        }
                    }
                    httpURLConnection2.getContentLengthLong();
                    responseCode = httpURLConnection2.getResponseCode();
                    InputStream inputStream = httpURLConnection2.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "inputStream");
                    this.f31983a = ref$IntRef;
                    this.f31984b = httpURLConnection2;
                    this.f31985c = responseCode;
                    this.f31986d = 1;
                    Object objInvoke = pVar.invoke(inputStream, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpURLConnection = httpURLConnection2;
                    obj = objInvoke;
                } catch (Throwable th2) {
                    httpURLConnection = httpURLConnection2;
                    th = th2;
                    ref$IntRef.element = httpURLConnection.getResponseCode();
                    httpURLConnection.disconnect();
                    throw th;
                }
            } else {
                if (r22 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseCode = this.f31985c;
                httpURLConnection = this.f31984b;
                ref$IntRef = this.f31983a;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    ref$IntRef.element = httpURLConnection.getResponseCode();
                    httpURLConnection.disconnect();
                    throw th;
                }
            }
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            Intrinsics.checkNotNullExpressionValue(headerFields, "headerFields");
            p pVar2 = new p(responseCode, obj, headerFields);
            ref$IntRef.element = httpURLConnection.getResponseCode();
            httpURLConnection.disconnect();
            return pVar2;
        } catch (Exception e10) {
            return new o(e10.toString(), r22.element);
        }
    }
}
