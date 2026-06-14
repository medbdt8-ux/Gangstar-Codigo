package io.odeeo.internal.q2;

import io.odeeo.internal.q2.f;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74035a = true;

    /* JADX INFO: renamed from: io.odeeo.internal.q2.a$a, reason: collision with other inner class name */
    public static final class C1000a implements io.odeeo.internal.q2.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1000a f74036a = new C1000a();

        @Override // io.odeeo.internal.q2.f
        public ResponseBody convert(ResponseBody responseBody) throws IOException {
            try {
                return w.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    public static final class b implements io.odeeo.internal.q2.f<RequestBody, RequestBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f74037a = new b();

        @Override // io.odeeo.internal.q2.f
        public RequestBody convert(RequestBody requestBody) {
            return requestBody;
        }
    }

    public static final class c implements io.odeeo.internal.q2.f<ResponseBody, ResponseBody> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f74038a = new c();

        @Override // io.odeeo.internal.q2.f
        public ResponseBody convert(ResponseBody responseBody) {
            return responseBody;
        }
    }

    public static final class d implements io.odeeo.internal.q2.f<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f74039a = new d();

        @Override // io.odeeo.internal.q2.f
        public String convert(Object obj) {
            return obj.toString();
        }
    }

    public static final class e implements io.odeeo.internal.q2.f<ResponseBody, kotlin.m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f74040a = new e();

        @Override // io.odeeo.internal.q2.f
        public kotlin.m convert(ResponseBody responseBody) {
            responseBody.close();
            return kotlin.m.f77947a;
        }
    }

    public static final class f implements io.odeeo.internal.q2.f<ResponseBody, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f74041a = new f();

        @Override // io.odeeo.internal.q2.f
        public Void convert(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Override // io.odeeo.internal.q2.f.a
    public io.odeeo.internal.q2.f<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, s sVar) {
        if (RequestBody.class.isAssignableFrom(w.b(type))) {
            return b.f74037a;
        }
        return null;
    }

    @Override // io.odeeo.internal.q2.f.a
    public io.odeeo.internal.q2.f<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, s sVar) {
        if (type == ResponseBody.class) {
            return w.a(annotationArr, (Class<? extends Annotation>) io.odeeo.internal.s2.w.class) ? c.f74038a : C1000a.f74036a;
        }
        if (type == Void.class) {
            return f.f74041a;
        }
        if (!this.f74035a || type != kotlin.m.class) {
            return null;
        }
        try {
            return e.f74040a;
        } catch (NoClassDefFoundError unused) {
            this.f74035a = false;
            return null;
        }
    }
}
