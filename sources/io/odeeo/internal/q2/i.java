package io.odeeo.internal.q2;

import io.odeeo.internal.q2.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.c;

/* JADX INFO: loaded from: classes10.dex */
public abstract class i<ResponseT, ReturnT> extends t<ReturnT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f74068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.a f74069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f<ResponseBody, ResponseT> f74070c;

    public static final class a<ResponseT, ReturnT> extends i<ResponseT, ReturnT> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.q2.c<ResponseT, ReturnT> f74071d;

        public a(q qVar, c.a aVar, f<ResponseBody, ResponseT> fVar, io.odeeo.internal.q2.c<ResponseT, ReturnT> cVar) {
            super(qVar, aVar, fVar);
            this.f74071d = cVar;
        }

        @Override // io.odeeo.internal.q2.i
        public ReturnT a(io.odeeo.internal.q2.b<ResponseT> bVar, Object[] objArr) {
            return this.f74071d.adapt2(bVar);
        }
    }

    public static final class b<ResponseT> extends i<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.q2.c<ResponseT, io.odeeo.internal.q2.b<ResponseT>> f74072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f74073e;

        public b(q qVar, c.a aVar, f<ResponseBody, ResponseT> fVar, io.odeeo.internal.q2.c<ResponseT, io.odeeo.internal.q2.b<ResponseT>> cVar, boolean z10) {
            super(qVar, aVar, fVar);
            this.f74072d = cVar;
            this.f74073e = z10;
        }

        @Override // io.odeeo.internal.q2.i
        public Object a(io.odeeo.internal.q2.b<ResponseT> bVar, Object[] objArr) {
            io.odeeo.internal.q2.b<ResponseT> bVarAdapt2 = this.f74072d.adapt2(bVar);
            jc.c cVar = (jc.c) objArr[objArr.length - 1];
            try {
                return this.f74073e ? k.awaitNullable(bVarAdapt2, cVar) : k.await(bVarAdapt2, cVar);
            } catch (Exception e10) {
                return k.suspendAndThrow(e10, cVar);
            }
        }
    }

    public static final class c<ResponseT> extends i<ResponseT, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.q2.c<ResponseT, io.odeeo.internal.q2.b<ResponseT>> f74074d;

        public c(q qVar, c.a aVar, f<ResponseBody, ResponseT> fVar, io.odeeo.internal.q2.c<ResponseT, io.odeeo.internal.q2.b<ResponseT>> cVar) {
            super(qVar, aVar, fVar);
            this.f74074d = cVar;
        }

        @Override // io.odeeo.internal.q2.i
        public Object a(io.odeeo.internal.q2.b<ResponseT> bVar, Object[] objArr) {
            io.odeeo.internal.q2.b<ResponseT> bVarAdapt2 = this.f74074d.adapt2(bVar);
            jc.c cVar = (jc.c) objArr[objArr.length - 1];
            try {
                return k.awaitResponse(bVarAdapt2, cVar);
            } catch (Exception e10) {
                return k.suspendAndThrow(e10, cVar);
            }
        }
    }

    public i(q qVar, c.a aVar, f<ResponseBody, ResponseT> fVar) {
        this.f74068a = qVar;
        this.f74069b = aVar;
        this.f74070c = fVar;
    }

    public static <ResponseT, ReturnT> i<ResponseT, ReturnT> a(s sVar, Method method, q qVar) {
        Type genericReturnType;
        boolean z10;
        boolean z11 = qVar.f74178k;
        Annotation[] annotations = method.getAnnotations();
        if (z11) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeA = w.a(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (w.b(typeA) == r.class && (typeA instanceof ParameterizedType)) {
                typeA = w.b(0, (ParameterizedType) typeA);
                z10 = true;
            } else {
                z10 = false;
            }
            genericReturnType = new w.b(null, io.odeeo.internal.q2.b.class, typeA);
            annotations = v.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z10 = false;
        }
        io.odeeo.internal.q2.c cVarA = a(sVar, method, genericReturnType, annotations);
        Type typeResponseType = cVarA.responseType();
        if (typeResponseType == Response.class) {
            throw w.a(method, "'" + w.b(typeResponseType).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeResponseType == r.class) {
            throw w.a(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (qVar.f74170c.equals("HEAD") && !Void.class.equals(typeResponseType)) {
            throw w.a(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        f fVarA = a(sVar, method, typeResponseType);
        c.a aVar = sVar.f74208b;
        return !z11 ? new a(qVar, aVar, fVarA, cVarA) : z10 ? new c(qVar, aVar, fVarA, cVarA) : new b(qVar, aVar, fVarA, cVarA, false);
    }

    public abstract ReturnT a(io.odeeo.internal.q2.b<ResponseT> bVar, Object[] objArr);

    public static <ResponseT, ReturnT> io.odeeo.internal.q2.c<ResponseT, ReturnT> a(s sVar, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (io.odeeo.internal.q2.c<ResponseT, ReturnT>) sVar.callAdapter(type, annotationArr);
        } catch (RuntimeException e10) {
            throw w.a(method, e10, "Unable to create call adapter for %s", type);
        }
    }

    public static <ResponseT> f<ResponseBody, ResponseT> a(s sVar, Method method, Type type) {
        try {
            return sVar.responseBodyConverter(type, method.getAnnotations());
        } catch (RuntimeException e10) {
            throw w.a(method, e10, "Unable to create converter for %s", type);
        }
    }

    @Override // io.odeeo.internal.q2.t
    public final ReturnT a(Object[] objArr) {
        return a(new l(this.f74068a, objArr, this.f74069b, this.f74070c), objArr);
    }
}
