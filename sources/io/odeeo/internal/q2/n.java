package io.odeeo.internal.q2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes10.dex */
public abstract class n<T> {

    public class a extends n<Iterable<T>> {
        public a() {
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                n.this.a(pVar, it.next());
            }
        }
    }

    public class b extends n<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                n.this.a(pVar, Array.get(obj, i10));
            }
        }
    }

    public static final class c<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, RequestBody> f74110c;

        public c(Method method, int i10, io.odeeo.internal.q2.f<T, RequestBody> fVar) {
            this.f74108a = method;
            this.f74109b = i10;
            this.f74110c = fVar;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) {
            if (t10 == null) {
                throw w.a(this.f74108a, this.f74109b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                pVar.a(this.f74110c.convert(t10));
            } catch (IOException e10) {
                throw w.a(this.f74108a, e10, this.f74109b, "Unable to convert " + t10 + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class d<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f74113c;

        public d(String str, io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74111a = (String) w.a(str, "name == null");
            this.f74112b = fVar;
            this.f74113c = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f74112b.convert(t10)) == null) {
                return;
            }
            pVar.a(this.f74111a, strConvert, this.f74113c);
        }
    }

    public static final class e<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f74117d;

        public e(Method method, int i10, io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74114a = method;
            this.f74115b = i10;
            this.f74116c = fVar;
            this.f74117d = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.a(this.f74114a, this.f74115b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.a(this.f74114a, this.f74115b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.a(this.f74114a, this.f74115b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f74116c.convert(value);
                if (strConvert == null) {
                    throw w.a(this.f74114a, this.f74115b, "Field map value '" + value + "' converted to null by " + this.f74116c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                pVar.a(key, strConvert, this.f74117d);
            }
        }
    }

    public static final class f<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74119b;

        public f(String str, io.odeeo.internal.q2.f<T, String> fVar) {
            this.f74118a = (String) w.a(str, "name == null");
            this.f74119b = fVar;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f74119b.convert(t10)) == null) {
                return;
            }
            pVar.a(this.f74118a, strConvert);
        }
    }

    public static final class g<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74122c;

        public g(Method method, int i10, io.odeeo.internal.q2.f<T, String> fVar) {
            this.f74120a = method;
            this.f74121b = i10;
            this.f74122c = fVar;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.a(this.f74120a, this.f74121b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.a(this.f74120a, this.f74121b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.a(this.f74120a, this.f74121b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                pVar.a(key, this.f74122c.convert(value));
            }
        }
    }

    public static final class h extends n<Headers> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74124b;

        public h(Method method, int i10) {
            this.f74123a = method;
            this.f74124b = i10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Headers headers) {
            if (headers == null) {
                throw w.a(this.f74123a, this.f74124b, "Headers parameter must not be null.", new Object[0]);
            }
            pVar.a(headers);
        }
    }

    public static final class i<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Headers f74127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, RequestBody> f74128d;

        public i(Method method, int i10, Headers headers, io.odeeo.internal.q2.f<T, RequestBody> fVar) {
            this.f74125a = method;
            this.f74126b = i10;
            this.f74127c = headers;
            this.f74128d = fVar;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) {
            if (t10 == null) {
                return;
            }
            try {
                pVar.a(this.f74127c, this.f74128d.convert(t10));
            } catch (IOException e10) {
                throw w.a(this.f74125a, this.f74126b, "Unable to convert " + t10 + " to RequestBody", e10);
            }
        }
    }

    public static final class j<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, RequestBody> f74131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f74132d;

        public j(Method method, int i10, io.odeeo.internal.q2.f<T, RequestBody> fVar, String str) {
            this.f74129a = method;
            this.f74130b = i10;
            this.f74131c = fVar;
            this.f74132d = str;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.a(this.f74129a, this.f74130b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.a(this.f74129a, this.f74130b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.a(this.f74129a, this.f74130b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                pVar.a(Headers.of("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f74132d), this.f74131c.convert(value));
            }
        }
    }

    public static final class k<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f74135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f74137e;

        public k(Method method, int i10, String str, io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74133a = method;
            this.f74134b = i10;
            this.f74135c = (String) w.a(str, "name == null");
            this.f74136d = fVar;
            this.f74137e = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException {
            if (t10 != null) {
                pVar.b(this.f74135c, this.f74136d.convert(t10), this.f74137e);
                return;
            }
            throw w.a(this.f74133a, this.f74134b, "Path parameter \"" + this.f74135c + "\" value must not be null.", new Object[0]);
        }
    }

    public static final class l<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f74138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f74140c;

        public l(String str, io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74138a = (String) w.a(str, "name == null");
            this.f74139b = fVar;
            this.f74140c = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException {
            String strConvert;
            if (t10 == null || (strConvert = this.f74139b.convert(t10)) == null) {
                return;
            }
            pVar.c(this.f74138a, strConvert, this.f74140c);
        }
    }

    public static final class m<T> extends n<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f74144d;

        public m(Method method, int i10, io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74141a = method;
            this.f74142b = i10;
            this.f74143c = fVar;
            this.f74144d = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw w.a(this.f74141a, this.f74142b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw w.a(this.f74141a, this.f74142b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw w.a(this.f74141a, this.f74142b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strConvert = this.f74143c.convert(value);
                if (strConvert == null) {
                    throw w.a(this.f74141a, this.f74142b, "Query map value '" + value + "' converted to null by " + this.f74143c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                pVar.c(key, strConvert, this.f74144d);
            }
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.q2.n$n, reason: collision with other inner class name */
    public static final class C1005n<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.q2.f<T, String> f74145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f74146b;

        public C1005n(io.odeeo.internal.q2.f<T, String> fVar, boolean z10) {
            this.f74145a = fVar;
            this.f74146b = z10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException {
            if (t10 == null) {
                return;
            }
            pVar.c(this.f74145a.convert(t10), null, this.f74146b);
        }
    }

    public static final class o extends n<MultipartBody.Part> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f74147a = new o();

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, MultipartBody.Part part) {
            if (part != null) {
                pVar.a(part);
            }
        }
    }

    public static final class p extends n<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f74148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74149b;

        public p(Method method, int i10) {
            this.f74148a = method;
            this.f74149b = i10;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, Object obj) {
            if (obj == null) {
                throw w.a(this.f74148a, this.f74149b, "@Url parameter is null.", new Object[0]);
            }
            pVar.a(obj);
        }
    }

    public static final class q<T> extends n<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f74150a;

        public q(Class<T> cls) {
            this.f74150a = cls;
        }

        @Override // io.odeeo.internal.q2.n
        public void a(io.odeeo.internal.q2.p pVar, T t10) {
            pVar.a(this.f74150a, t10);
        }
    }

    public final n<Object> a() {
        return new b();
    }

    public abstract void a(io.odeeo.internal.q2.p pVar, T t10) throws IOException;

    public final n<Iterable<T>> b() {
        return new a();
    }
}
