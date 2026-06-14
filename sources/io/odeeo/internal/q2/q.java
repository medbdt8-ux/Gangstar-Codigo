package io.odeeo.internal.q2;

import io.odeeo.internal.q2.n;
import io.odeeo.internal.s2.x;
import io.odeeo.internal.s2.y;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;

/* JADX INFO: loaded from: classes10.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f74168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HttpUrl f74169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Headers f74172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MediaType f74173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f74174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f74175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f74176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n<?>[] f74177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f74178k;

    public q(a aVar) {
        this.f74168a = aVar.f74182b;
        this.f74169b = aVar.f74181a.f74209c;
        this.f74170c = aVar.f74194n;
        this.f74171d = aVar.f74198r;
        this.f74172e = aVar.f74199s;
        this.f74173f = aVar.f74200t;
        this.f74174g = aVar.f74195o;
        this.f74175h = aVar.f74196p;
        this.f74176i = aVar.f74197q;
        this.f74177j = aVar.f74202v;
        this.f74178k = aVar.f74203w;
    }

    public static q a(s sVar, Method method) {
        return new a(sVar, method).a();
    }

    public Request a(Object[] objArr) throws IOException {
        n<?>[] nVarArr = this.f74177j;
        int length = objArr.length;
        if (length != nVarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + nVarArr.length + ")");
        }
        p pVar = new p(this.f74170c, this.f74169b, this.f74171d, this.f74172e, this.f74173f, this.f74174g, this.f74175h, this.f74176i);
        if (this.f74178k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            nVarArr[i10].a(pVar, objArr[i10]);
        }
        return pVar.a().tag(j.class, new j(this.f74168a, arrayList)).build();
    }

    public static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final Pattern f74179x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final Pattern f74180y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f74181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f74182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Annotation[] f74183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Annotation[][] f74184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Type[] f74185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f74186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f74187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f74188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f74189i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f74190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f74191k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f74192l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f74193m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f74194n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f74195o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f74196p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f74197q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f74198r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public Headers f74199s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public MediaType f74200t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Set<String> f74201u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public n<?>[] f74202v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f74203w;

        public a(s sVar, Method method) {
            this.f74181a = sVar;
            this.f74182b = method;
            this.f74183c = method.getAnnotations();
            this.f74185e = method.getGenericParameterTypes();
            this.f74184d = method.getParameterAnnotations();
        }

        public q a() {
            for (Annotation annotation : this.f74183c) {
                a(annotation);
            }
            if (this.f74194n == null) {
                throw w.a(this.f74182b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f74195o) {
                if (this.f74197q) {
                    throw w.a(this.f74182b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f74196p) {
                    throw w.a(this.f74182b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f74184d.length;
            this.f74202v = new n[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.f74202v[i11] = a(i11, this.f74185e[i11], this.f74184d[i11], i11 == i10);
                i11++;
            }
            if (this.f74198r == null && !this.f74193m) {
                throw w.a(this.f74182b, "Missing either @%s URL or @Url parameter.", this.f74194n);
            }
            boolean z10 = this.f74196p;
            if (!z10 && !this.f74197q && !this.f74195o && this.f74188h) {
                throw w.a(this.f74182b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f74186f) {
                throw w.a(this.f74182b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f74197q || this.f74187g) {
                return new q(this);
            }
            throw w.a(this.f74182b, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        public final void a(Annotation annotation) {
            if (annotation instanceof io.odeeo.internal.s2.b) {
                a("DELETE", ((io.odeeo.internal.s2.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.f) {
                a("GET", ((io.odeeo.internal.s2.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.g) {
                a("HEAD", ((io.odeeo.internal.s2.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.n) {
                a("PATCH", ((io.odeeo.internal.s2.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.o) {
                a("POST", ((io.odeeo.internal.s2.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.p) {
                a("PUT", ((io.odeeo.internal.s2.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.m) {
                a("OPTIONS", ((io.odeeo.internal.s2.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.h) {
                io.odeeo.internal.s2.h hVar = (io.odeeo.internal.s2.h) annotation;
                a(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof io.odeeo.internal.s2.k) {
                String[] strArrValue = ((io.odeeo.internal.s2.k) annotation).value();
                if (strArrValue.length != 0) {
                    this.f74199s = a(strArrValue);
                    return;
                }
                throw w.a(this.f74182b, "@Headers annotation is empty.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.l) {
                if (!this.f74196p) {
                    this.f74197q = true;
                    return;
                }
                throw w.a(this.f74182b, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.e) {
                if (!this.f74197q) {
                    this.f74196p = true;
                    return;
                }
                throw w.a(this.f74182b, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        public final void a(String str, String str2, boolean z10) {
            String str3 = this.f74194n;
            if (str3 == null) {
                this.f74194n = str;
                this.f74195o = z10;
                if (str2.isEmpty()) {
                    return;
                }
                int iIndexOf = str2.indexOf(63);
                if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                    String strSubstring = str2.substring(iIndexOf + 1);
                    if (f74179x.matcher(strSubstring).find()) {
                        throw w.a(this.f74182b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                    }
                }
                this.f74198r = str2;
                this.f74201u = a(str2);
                return;
            }
            throw w.a(this.f74182b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        public final Headers a(String[] strArr) {
            Headers.a aVar = new Headers.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf != -1 && iIndexOf != 0 && iIndexOf != str.length() - 1) {
                    String strSubstring = str.substring(0, iIndexOf);
                    String strTrim = str.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            this.f74200t = MediaType.get(strTrim);
                        } catch (IllegalArgumentException e10) {
                            throw w.a(this.f74182b, e10, "Malformed content type: %s", strTrim);
                        }
                    } else {
                        aVar.add(strSubstring, strTrim);
                    }
                } else {
                    throw w.a(this.f74182b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
            }
            return aVar.build();
        }

        public final n<?> a(int i10, Type type, Annotation[] annotationArr, boolean z10) {
            n<?> nVar;
            if (annotationArr != null) {
                nVar = null;
                for (Annotation annotation : annotationArr) {
                    n<?> nVarA = a(i10, type, annotationArr, annotation);
                    if (nVarA != null) {
                        if (nVar != null) {
                            throw w.a(this.f74182b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        nVar = nVarA;
                    }
                }
            } else {
                nVar = null;
            }
            if (nVar != null) {
                return nVar;
            }
            if (z10) {
                try {
                    if (w.b(type) == jc.c.class) {
                        this.f74203w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw w.a(this.f74182b, i10, "No Retrofit annotation found.", new Object[0]);
        }

        public final n<?> a(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof y) {
                a(i10, type);
                if (!this.f74193m) {
                    if (!this.f74189i) {
                        if (!this.f74190j) {
                            if (!this.f74191k) {
                                if (!this.f74192l) {
                                    if (this.f74198r == null) {
                                        this.f74193m = true;
                                        if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                            throw w.a(this.f74182b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                        }
                                        return new n.p(this.f74182b, i10);
                                    }
                                    throw w.a(this.f74182b, i10, "@Url cannot be used with @%s URL", this.f74194n);
                                }
                                throw w.a(this.f74182b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            throw w.a(this.f74182b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                        }
                        throw w.a(this.f74182b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "Multiple @Url method annotations found.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.s) {
                a(i10, type);
                if (!this.f74190j) {
                    if (!this.f74191k) {
                        if (!this.f74192l) {
                            if (!this.f74193m) {
                                if (this.f74198r != null) {
                                    this.f74189i = true;
                                    io.odeeo.internal.s2.s sVar = (io.odeeo.internal.s2.s) annotation;
                                    String strValue = sVar.value();
                                    a(i10, strValue);
                                    return new n.k(this.f74182b, i10, strValue, this.f74181a.stringConverter(type, annotationArr), sVar.encoded());
                                }
                                throw w.a(this.f74182b, i10, "@Path can only be used with relative url on @%s", this.f74194n);
                            }
                            throw w.a(this.f74182b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                        }
                        throw w.a(this.f74182b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.t) {
                a(i10, type);
                io.odeeo.internal.s2.t tVar = (io.odeeo.internal.s2.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsB = w.b(type);
                this.f74190j = true;
                if (Iterable.class.isAssignableFrom(clsB)) {
                    if (type instanceof ParameterizedType) {
                        return new n.l(strValue2, this.f74181a.stringConverter(w.b(0, (ParameterizedType) type), annotationArr), zEncoded).b();
                    }
                    throw w.a(this.f74182b, i10, clsB.getSimpleName() + " must include generic type (e.g., " + clsB.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsB.isArray()) {
                    return new n.l(strValue2, this.f74181a.stringConverter(a(clsB.getComponentType()), annotationArr), zEncoded).a();
                }
                return new n.l(strValue2, this.f74181a.stringConverter(type, annotationArr), zEncoded);
            }
            if (annotation instanceof io.odeeo.internal.s2.v) {
                a(i10, type);
                boolean zEncoded2 = ((io.odeeo.internal.s2.v) annotation).encoded();
                Class<?> clsB2 = w.b(type);
                this.f74191k = true;
                if (Iterable.class.isAssignableFrom(clsB2)) {
                    if (type instanceof ParameterizedType) {
                        return new n.C1005n(this.f74181a.stringConverter(w.b(0, (ParameterizedType) type), annotationArr), zEncoded2).b();
                    }
                    throw w.a(this.f74182b, i10, clsB2.getSimpleName() + " must include generic type (e.g., " + clsB2.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsB2.isArray()) {
                    return new n.C1005n(this.f74181a.stringConverter(a(clsB2.getComponentType()), annotationArr), zEncoded2).a();
                }
                return new n.C1005n(this.f74181a.stringConverter(type, annotationArr), zEncoded2);
            }
            if (annotation instanceof io.odeeo.internal.s2.u) {
                a(i10, type);
                Class<?> clsB3 = w.b(type);
                this.f74192l = true;
                if (Map.class.isAssignableFrom(clsB3)) {
                    Type typeB = w.b(type, clsB3, Map.class);
                    if (typeB instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) typeB;
                        Type typeB2 = w.b(0, parameterizedType);
                        if (String.class == typeB2) {
                            return new n.m(this.f74182b, i10, this.f74181a.stringConverter(w.b(1, parameterizedType), annotationArr), ((io.odeeo.internal.s2.u) annotation).encoded());
                        }
                        throw w.a(this.f74182b, i10, "@QueryMap keys must be of type String: " + typeB2, new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.i) {
                a(i10, type);
                String strValue3 = ((io.odeeo.internal.s2.i) annotation).value();
                Class<?> clsB4 = w.b(type);
                if (Iterable.class.isAssignableFrom(clsB4)) {
                    if (type instanceof ParameterizedType) {
                        return new n.f(strValue3, this.f74181a.stringConverter(w.b(0, (ParameterizedType) type), annotationArr)).b();
                    }
                    throw w.a(this.f74182b, i10, clsB4.getSimpleName() + " must include generic type (e.g., " + clsB4.getSimpleName() + "<String>)", new Object[0]);
                }
                if (clsB4.isArray()) {
                    return new n.f(strValue3, this.f74181a.stringConverter(a(clsB4.getComponentType()), annotationArr)).a();
                }
                return new n.f(strValue3, this.f74181a.stringConverter(type, annotationArr));
            }
            if (annotation instanceof io.odeeo.internal.s2.j) {
                if (type == Headers.class) {
                    return new n.h(this.f74182b, i10);
                }
                a(i10, type);
                Class<?> clsB5 = w.b(type);
                if (Map.class.isAssignableFrom(clsB5)) {
                    Type typeB3 = w.b(type, clsB5, Map.class);
                    if (typeB3 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) typeB3;
                        Type typeB4 = w.b(0, parameterizedType2);
                        if (String.class == typeB4) {
                            return new n.g(this.f74182b, i10, this.f74181a.stringConverter(w.b(1, parameterizedType2), annotationArr));
                        }
                        throw w.a(this.f74182b, i10, "@HeaderMap keys must be of type String: " + typeB4, new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.c) {
                a(i10, type);
                if (this.f74196p) {
                    io.odeeo.internal.s2.c cVar = (io.odeeo.internal.s2.c) annotation;
                    String strValue4 = cVar.value();
                    boolean zEncoded3 = cVar.encoded();
                    this.f74186f = true;
                    Class<?> clsB6 = w.b(type);
                    if (Iterable.class.isAssignableFrom(clsB6)) {
                        if (type instanceof ParameterizedType) {
                            return new n.d(strValue4, this.f74181a.stringConverter(w.b(0, (ParameterizedType) type), annotationArr), zEncoded3).b();
                        }
                        throw w.a(this.f74182b, i10, clsB6.getSimpleName() + " must include generic type (e.g., " + clsB6.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (clsB6.isArray()) {
                        return new n.d(strValue4, this.f74181a.stringConverter(a(clsB6.getComponentType()), annotationArr), zEncoded3).a();
                    }
                    return new n.d(strValue4, this.f74181a.stringConverter(type, annotationArr), zEncoded3);
                }
                throw w.a(this.f74182b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.d) {
                a(i10, type);
                if (this.f74196p) {
                    Class<?> clsB7 = w.b(type);
                    if (Map.class.isAssignableFrom(clsB7)) {
                        Type typeB5 = w.b(type, clsB7, Map.class);
                        if (typeB5 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) typeB5;
                            Type typeB6 = w.b(0, parameterizedType3);
                            if (String.class == typeB6) {
                                f fVarStringConverter = this.f74181a.stringConverter(w.b(1, parameterizedType3), annotationArr);
                                this.f74186f = true;
                                return new n.e(this.f74182b, i10, fVarStringConverter, ((io.odeeo.internal.s2.d) annotation).encoded());
                            }
                            throw w.a(this.f74182b, i10, "@FieldMap keys must be of type String: " + typeB6, new Object[0]);
                        }
                        throw w.a(this.f74182b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.q) {
                a(i10, type);
                if (this.f74197q) {
                    io.odeeo.internal.s2.q qVar = (io.odeeo.internal.s2.q) annotation;
                    this.f74187g = true;
                    String strValue5 = qVar.value();
                    Class<?> clsB8 = w.b(type);
                    if (strValue5.isEmpty()) {
                        if (Iterable.class.isAssignableFrom(clsB8)) {
                            if (type instanceof ParameterizedType) {
                                if (MultipartBody.Part.class.isAssignableFrom(w.b(w.b(0, (ParameterizedType) type)))) {
                                    return n.o.f74147a.b();
                                }
                                throw w.a(this.f74182b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            throw w.a(this.f74182b, i10, clsB8.getSimpleName() + " must include generic type (e.g., " + clsB8.getSimpleName() + "<String>)", new Object[0]);
                        }
                        if (clsB8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsB8.getComponentType())) {
                                return n.o.f74147a.a();
                            }
                            throw w.a(this.f74182b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsB8)) {
                            return n.o.f74147a;
                        }
                        throw w.a(this.f74182b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    Headers headersOf = Headers.of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding());
                    if (Iterable.class.isAssignableFrom(clsB8)) {
                        if (type instanceof ParameterizedType) {
                            Type typeB7 = w.b(0, (ParameterizedType) type);
                            if (!MultipartBody.Part.class.isAssignableFrom(w.b(typeB7))) {
                                return new n.i(this.f74182b, i10, headersOf, this.f74181a.requestBodyConverter(typeB7, annotationArr, this.f74183c)).b();
                            }
                            throw w.a(this.f74182b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        throw w.a(this.f74182b, i10, clsB8.getSimpleName() + " must include generic type (e.g., " + clsB8.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (clsB8.isArray()) {
                        Class<?> clsA = a(clsB8.getComponentType());
                        if (!MultipartBody.Part.class.isAssignableFrom(clsA)) {
                            return new n.i(this.f74182b, i10, headersOf, this.f74181a.requestBodyConverter(clsA, annotationArr, this.f74183c)).a();
                        }
                        throw w.a(this.f74182b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    if (!MultipartBody.Part.class.isAssignableFrom(clsB8)) {
                        return new n.i(this.f74182b, i10, headersOf, this.f74181a.requestBodyConverter(type, annotationArr, this.f74183c));
                    }
                    throw w.a(this.f74182b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.r) {
                a(i10, type);
                if (this.f74197q) {
                    this.f74187g = true;
                    Class<?> clsB9 = w.b(type);
                    if (Map.class.isAssignableFrom(clsB9)) {
                        Type typeB8 = w.b(type, clsB9, Map.class);
                        if (typeB8 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) typeB8;
                            Type typeB9 = w.b(0, parameterizedType4);
                            if (String.class == typeB9) {
                                Type typeB10 = w.b(1, parameterizedType4);
                                if (!MultipartBody.Part.class.isAssignableFrom(w.b(typeB10))) {
                                    return new n.j(this.f74182b, i10, this.f74181a.requestBodyConverter(typeB10, annotationArr, this.f74183c), ((io.odeeo.internal.s2.r) annotation).encoding());
                                }
                                throw w.a(this.f74182b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw w.a(this.f74182b, i10, "@PartMap keys must be of type String: " + typeB9, new Object[0]);
                        }
                        throw w.a(this.f74182b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw w.a(this.f74182b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof io.odeeo.internal.s2.a) {
                a(i10, type);
                if (!this.f74196p && !this.f74197q) {
                    if (!this.f74188h) {
                        try {
                            f fVarRequestBodyConverter = this.f74181a.requestBodyConverter(type, annotationArr, this.f74183c);
                            this.f74188h = true;
                            return new n.c(this.f74182b, i10, fVarRequestBodyConverter);
                        } catch (RuntimeException e10) {
                            throw w.a(this.f74182b, e10, i10, "Unable to create @Body converter for %s", type);
                        }
                    }
                    throw w.a(this.f74182b, i10, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw w.a(this.f74182b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (!(annotation instanceof x)) {
                return null;
            }
            a(i10, type);
            Class<?> clsB10 = w.b(type);
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                n<?> nVar = this.f74202v[i11];
                if ((nVar instanceof n.q) && ((n.q) nVar).f74150a.equals(clsB10)) {
                    throw w.a(this.f74182b, i10, "@Tag type " + clsB10.getName() + " is duplicate of parameter #" + (i11 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new n.q(clsB10);
        }

        public final void a(int i10, Type type) {
            if (w.c(type)) {
                throw w.a(this.f74182b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        public final void a(int i10, String str) {
            if (f74180y.matcher(str).matches()) {
                if (!this.f74201u.contains(str)) {
                    throw w.a(this.f74182b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f74198r, str);
                }
                return;
            }
            throw w.a(this.f74182b, i10, "@Path parameter name must match %s. Found: %s", f74179x.pattern(), str);
        }

        public static Set<String> a(String str) {
            Matcher matcher = f74179x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }
    }
}
