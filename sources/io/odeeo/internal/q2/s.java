package io.odeeo.internal.q2;

import io.odeeo.internal.q2.a;
import io.odeeo.internal.q2.c;
import io.odeeo.internal.q2.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.c;

/* JADX INFO: loaded from: classes10.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Method, t<?>> f74207a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.a f74208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HttpUrl f74209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<f.a> f74210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<c.a> f74211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f74212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f74213g;

    public class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f74214a = o.e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object[] f74215b = new Object[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Class f74216c;

        public a(Class cls) {
            this.f74216c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (this.f74214a.a(method)) {
                return this.f74214a.a(method, this.f74216c, obj, objArr);
            }
            t<?> tVarA = s.this.a(method);
            if (objArr == null) {
                objArr = this.f74215b;
            }
            return tVarA.a(objArr);
        }
    }

    public s(c.a aVar, HttpUrl httpUrl, List<f.a> list, List<c.a> list2, Executor executor, boolean z10) {
        this.f74208b = aVar;
        this.f74209c = httpUrl;
        this.f74210d = list;
        this.f74211e = list2;
        this.f74212f = executor;
        this.f74213g = z10;
    }

    public final void a(Class<?> cls) {
        o oVarE = o.e();
        for (Method method : cls.getDeclaredMethods()) {
            if (!oVarE.a(method) && !Modifier.isStatic(method.getModifiers())) {
                a(method);
            }
        }
    }

    public HttpUrl baseUrl() {
        return this.f74209c;
    }

    public c<?, ?> callAdapter(Type type, Annotation[] annotationArr) {
        return nextCallAdapter(null, type, annotationArr);
    }

    public List<c.a> callAdapterFactories() {
        return this.f74211e;
    }

    public c.a callFactory() {
        return this.f74208b;
    }

    public Executor callbackExecutor() {
        return this.f74212f;
    }

    public List<f.a> converterFactories() {
        return this.f74210d;
    }

    public <T> T create(Class<T> cls) {
        w.a((Class) cls);
        if (this.f74213g) {
            a((Class<?>) cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    public b newBuilder() {
        return new b(this);
    }

    public c<?, ?> nextCallAdapter(c.a aVar, Type type, Annotation[] annotationArr) {
        w.a(type, "returnType == null");
        w.a(annotationArr, "annotations == null");
        int iIndexOf = this.f74211e.indexOf(aVar) + 1;
        int size = this.f74211e.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            c<?, ?> cVar = this.f74211e.get(i10).get(type, annotationArr, this);
            if (cVar != null) {
                return cVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f74211e.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f74211e.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f74211e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> nextRequestBodyConverter(f.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        w.a(type, "type == null");
        w.a(annotationArr, "parameterAnnotations == null");
        w.a(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f74210d.indexOf(aVar) + 1;
        int size = this.f74210d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            f<T, RequestBody> fVar = (f<T, RequestBody>) this.f74210d.get(i10).requestBodyConverter(type, annotationArr, annotationArr2, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f74210d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f74210d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f74210d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<ResponseBody, T> nextResponseBodyConverter(f.a aVar, Type type, Annotation[] annotationArr) {
        w.a(type, "type == null");
        w.a(annotationArr, "annotations == null");
        int iIndexOf = this.f74210d.indexOf(aVar) + 1;
        int size = this.f74210d.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            f<ResponseBody, T> fVar = (f<ResponseBody, T>) this.f74210d.get(i10).responseBodyConverter(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i11 = 0; i11 < iIndexOf; i11++) {
                sb2.append("\n   * ");
                sb2.append(this.f74210d.get(i11).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f74210d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f74210d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> f<T, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return nextRequestBodyConverter(null, type, annotationArr, annotationArr2);
    }

    public <T> f<ResponseBody, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        return nextResponseBodyConverter(null, type, annotationArr);
    }

    public <T> f<T, String> stringConverter(Type type, Annotation[] annotationArr) {
        w.a(type, "type == null");
        w.a(annotationArr, "annotations == null");
        int size = this.f74210d.size();
        for (int i10 = 0; i10 < size; i10++) {
            f<T, String> fVar = (f<T, String>) this.f74210d.get(i10).stringConverter(type, annotationArr, this);
            if (fVar != null) {
                return fVar;
            }
        }
        return a.d.f74039a;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f74218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f74219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public HttpUrl f74220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<f.a> f74221d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<c.a> f74222e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f74223f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f74224g;

        public b(o oVar) {
            this.f74221d = new ArrayList();
            this.f74222e = new ArrayList();
            this.f74218a = oVar;
        }

        public b addCallAdapterFactory(c.a aVar) {
            this.f74222e.add((c.a) w.a(aVar, "factory == null"));
            return this;
        }

        public b addConverterFactory(f.a aVar) {
            this.f74221d.add((f.a) w.a(aVar, "factory == null"));
            return this;
        }

        public b baseUrl(URL url) {
            w.a(url, "baseUrl == null");
            return baseUrl(HttpUrl.get(url.toString()));
        }

        public s build() {
            if (this.f74220c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            c.a okHttpClient = this.f74219b;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            c.a aVar = okHttpClient;
            Executor executorDefaultCallbackExecutor = this.f74223f;
            if (executorDefaultCallbackExecutor == null) {
                executorDefaultCallbackExecutor = this.f74218a.defaultCallbackExecutor();
            }
            Executor executor = executorDefaultCallbackExecutor;
            ArrayList arrayList = new ArrayList(this.f74222e);
            arrayList.addAll(this.f74218a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.f74221d.size() + 1 + this.f74218a.c());
            arrayList2.add(new io.odeeo.internal.q2.a());
            arrayList2.addAll(this.f74221d);
            arrayList2.addAll(this.f74218a.b());
            return new s(aVar, this.f74220c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.f74224g);
        }

        public List<c.a> callAdapterFactories() {
            return this.f74222e;
        }

        public b callFactory(c.a aVar) {
            this.f74219b = (c.a) w.a(aVar, "factory == null");
            return this;
        }

        public b callbackExecutor(Executor executor) {
            this.f74223f = (Executor) w.a(executor, "executor == null");
            return this;
        }

        public b client(OkHttpClient okHttpClient) {
            return callFactory((c.a) w.a(okHttpClient, "client == null"));
        }

        public List<f.a> converterFactories() {
            return this.f74221d;
        }

        public b validateEagerly(boolean z10) {
            this.f74224g = z10;
            return this;
        }

        public b baseUrl(String str) {
            w.a(str, "baseUrl == null");
            return baseUrl(HttpUrl.get(str));
        }

        public b() {
            this(o.e());
        }

        public b baseUrl(HttpUrl httpUrl) {
            w.a(httpUrl, "baseUrl == null");
            if ("".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
                this.f74220c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public b(s sVar) {
            this.f74221d = new ArrayList();
            this.f74222e = new ArrayList();
            o oVarE = o.e();
            this.f74218a = oVarE;
            this.f74219b = sVar.f74208b;
            this.f74220c = sVar.f74209c;
            int size = sVar.f74210d.size() - oVarE.c();
            for (int i10 = 1; i10 < size; i10++) {
                this.f74221d.add(sVar.f74210d.get(i10));
            }
            int size2 = sVar.f74211e.size() - this.f74218a.a();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f74222e.add(sVar.f74211e.get(i11));
            }
            this.f74223f = sVar.f74212f;
            this.f74224g = sVar.f74213g;
        }
    }

    public t<?> a(Method method) {
        t<?> tVarA;
        t<?> tVar = this.f74207a.get(method);
        if (tVar != null) {
            return tVar;
        }
        synchronized (this.f74207a) {
            try {
                tVarA = this.f74207a.get(method);
                if (tVarA == null) {
                    tVarA = t.a(this, method);
                    this.f74207a.put(method, tVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVarA;
    }
}
