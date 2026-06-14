package io.odeeo.internal.q2;

import io.odeeo.internal.q2.c;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f74053a;

    public class a implements c<Object, io.odeeo.internal.q2.b<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Type f74054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Executor f74055b;

        public a(Type type, Executor executor) {
            this.f74054a = type;
            this.f74055b = executor;
        }

        @Override // io.odeeo.internal.q2.c
        public Type responseType() {
            return this.f74054a;
        }

        @Override // io.odeeo.internal.q2.c
        /* JADX INFO: renamed from: adapt, reason: merged with bridge method [inline-methods] */
        public io.odeeo.internal.q2.b<?> adapt2(io.odeeo.internal.q2.b<Object> bVar) {
            Executor executor = this.f74055b;
            return executor == null ? bVar : new b(executor, bVar);
        }
    }

    public static final class b<T> implements io.odeeo.internal.q2.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f74057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.q2.b<T> f74058b;

        public class a implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f74059a;

            /* JADX INFO: renamed from: io.odeeo.internal.q2.g$b$a$a, reason: collision with other inner class name */
            public class RunnableC1003a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ r f74061a;

                public RunnableC1003a(r rVar) {
                    this.f74061a = rVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f74058b.isCanceled()) {
                        a aVar = a.this;
                        aVar.f74059a.onFailure(b.this, new IOException("Canceled"));
                    } else {
                        a aVar2 = a.this;
                        aVar2.f74059a.onResponse(b.this, this.f74061a);
                    }
                }
            }

            /* JADX INFO: renamed from: io.odeeo.internal.q2.g$b$a$b, reason: collision with other inner class name */
            public class RunnableC1004b implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Throwable f74063a;

                public RunnableC1004b(Throwable th) {
                    this.f74063a = th;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a aVar = a.this;
                    aVar.f74059a.onFailure(b.this, this.f74063a);
                }
            }

            public a(d dVar) {
                this.f74059a = dVar;
            }

            @Override // io.odeeo.internal.q2.d
            public void onFailure(io.odeeo.internal.q2.b<T> bVar, Throwable th) {
                b.this.f74057a.execute(new RunnableC1004b(th));
            }

            @Override // io.odeeo.internal.q2.d
            public void onResponse(io.odeeo.internal.q2.b<T> bVar, r<T> rVar) {
                b.this.f74057a.execute(new RunnableC1003a(rVar));
            }
        }

        public b(Executor executor, io.odeeo.internal.q2.b<T> bVar) {
            this.f74057a = executor;
            this.f74058b = bVar;
        }

        @Override // io.odeeo.internal.q2.b
        public void cancel() {
            this.f74058b.cancel();
        }

        @Override // io.odeeo.internal.q2.b
        public void enqueue(d<T> dVar) {
            w.a(dVar, "callback == null");
            this.f74058b.enqueue(new a(dVar));
        }

        @Override // io.odeeo.internal.q2.b
        public r<T> execute() throws IOException {
            return this.f74058b.execute();
        }

        @Override // io.odeeo.internal.q2.b
        public boolean isCanceled() {
            return this.f74058b.isCanceled();
        }

        @Override // io.odeeo.internal.q2.b
        public boolean isExecuted() {
            return this.f74058b.isExecuted();
        }

        @Override // io.odeeo.internal.q2.b
        public Request request() {
            return this.f74058b.request();
        }

        @Override // io.odeeo.internal.q2.b
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public io.odeeo.internal.q2.b<T> m8205clone() {
            return new b(this.f74057a, this.f74058b.m8205clone());
        }
    }

    public g(Executor executor) {
        this.f74053a = executor;
    }

    @Override // io.odeeo.internal.q2.c.a
    public c<?, ?> get(Type type, Annotation[] annotationArr, s sVar) {
        if (c.a.a(type) != io.odeeo.internal.q2.b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(w.b(0, (ParameterizedType) type), w.a(annotationArr, (Class<? extends Annotation>) u.class) ? null : this.f74053a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
