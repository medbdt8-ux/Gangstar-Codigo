package io.odeeo.internal.q2;

import io.odeeo.internal.q2.c;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c.a f74042a = new e();

    public static final class a<R> implements c<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f74043a;

        /* JADX INFO: renamed from: io.odeeo.internal.q2.e$a$a, reason: collision with other inner class name */
        public class C1001a extends CompletableFuture<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ io.odeeo.internal.q2.b f74044a;

            public C1001a(io.odeeo.internal.q2.b bVar) {
                this.f74044a = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f74044a.cancel();
                }
                return super.cancel(z10);
            }
        }

        public class b implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CompletableFuture f74046a;

            public b(CompletableFuture completableFuture) {
                this.f74046a = completableFuture;
            }

            @Override // io.odeeo.internal.q2.d
            public void onFailure(io.odeeo.internal.q2.b<R> bVar, Throwable th) {
                this.f74046a.completeExceptionally(th);
            }

            @Override // io.odeeo.internal.q2.d
            public void onResponse(io.odeeo.internal.q2.b<R> bVar, r<R> rVar) {
                if (rVar.isSuccessful()) {
                    this.f74046a.complete(rVar.body());
                } else {
                    this.f74046a.completeExceptionally(new h(rVar));
                }
            }
        }

        public a(Type type) {
            this.f74043a = type;
        }

        @Override // io.odeeo.internal.q2.c
        public Type responseType() {
            return this.f74043a;
        }

        @Override // io.odeeo.internal.q2.c
        public CompletableFuture<R> adapt(io.odeeo.internal.q2.b<R> bVar) {
            C1001a c1001a = new C1001a(bVar);
            bVar.enqueue(new b(c1001a));
            return c1001a;
        }
    }

    public static final class b<R> implements c<R, CompletableFuture<r<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f74048a;

        public class a extends CompletableFuture<r<R>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ io.odeeo.internal.q2.b f74049a;

            public a(io.odeeo.internal.q2.b bVar) {
                this.f74049a = bVar;
            }

            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                if (z10) {
                    this.f74049a.cancel();
                }
                return super.cancel(z10);
            }
        }

        /* JADX INFO: renamed from: io.odeeo.internal.q2.e$b$b, reason: collision with other inner class name */
        public class C1002b implements d<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CompletableFuture f74051a;

            public C1002b(CompletableFuture completableFuture) {
                this.f74051a = completableFuture;
            }

            @Override // io.odeeo.internal.q2.d
            public void onFailure(io.odeeo.internal.q2.b<R> bVar, Throwable th) {
                this.f74051a.completeExceptionally(th);
            }

            @Override // io.odeeo.internal.q2.d
            public void onResponse(io.odeeo.internal.q2.b<R> bVar, r<R> rVar) {
                this.f74051a.complete(rVar);
            }
        }

        public b(Type type) {
            this.f74048a = type;
        }

        @Override // io.odeeo.internal.q2.c
        public Type responseType() {
            return this.f74048a;
        }

        @Override // io.odeeo.internal.q2.c
        public CompletableFuture<r<R>> adapt(io.odeeo.internal.q2.b<R> bVar) {
            a aVar = new a(bVar);
            bVar.enqueue(new C1002b(aVar));
            return aVar;
        }
    }

    @Override // io.odeeo.internal.q2.c.a
    public c<?, ?> get(Type type, Annotation[] annotationArr, s sVar) {
        if (c.a.a(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeA = c.a.a(0, (ParameterizedType) type);
        if (c.a.a(typeA) != r.class) {
            return new a(typeA);
        }
        if (typeA instanceof ParameterizedType) {
            return new b(c.a.a(0, (ParameterizedType) typeA));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
