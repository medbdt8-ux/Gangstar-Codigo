package io.odeeo.internal.q2;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.c;
import okio.Buffer;
import okio.Okio;
import okio.z;

/* JADX INFO: loaded from: classes10.dex */
public final class l<T> implements io.odeeo.internal.q2.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f74088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f74089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f74090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f<ResponseBody, T> f74091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f74092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public okhttp3.c f74093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f74094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74095h;

    public class a implements okhttp3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f74096a;

        public a(d dVar) {
            this.f74096a = dVar;
        }

        public final void a(Throwable th) {
            try {
                this.f74096a.onFailure(l.this, th);
            } catch (Throwable th2) {
                w.a(th2);
                th2.printStackTrace();
            }
        }

        @Override // okhttp3.d
        public void onFailure(okhttp3.c cVar, IOException iOException) {
            a(iOException);
        }

        @Override // okhttp3.d
        public void onResponse(okhttp3.c cVar, Response response) {
            try {
                try {
                    this.f74096a.onResponse(l.this, l.this.a(response));
                } catch (Throwable th) {
                    w.a(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                w.a(th2);
                a(th2);
            }
        }
    }

    public static final class b extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResponseBody f74098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final okio.e f74099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public IOException f74100c;

        public class a extends okio.j {
            public a(z zVar) {
                super(zVar);
            }

            @Override // okio.j, okio.z
            public long read(Buffer buffer, long j10) throws IOException {
                try {
                    return super.read(buffer, j10);
                } catch (IOException e10) {
                    b.this.f74100c = e10;
                    throw e10;
                }
            }
        }

        public b(ResponseBody responseBody) {
            this.f74098a = responseBody;
            this.f74099b = Okio.buffer(new a(responseBody.source()));
        }

        public void a() throws IOException {
            IOException iOException = this.f74100c;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f74098a.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f74098a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f74098a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public okio.e source() {
            return this.f74099b;
        }
    }

    public static final class c extends ResponseBody {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaType f74102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74103b;

        public c(MediaType mediaType, long j10) {
            this.f74102a = mediaType;
            this.f74103b = j10;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.f74103b;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.f74102a;
        }

        @Override // okhttp3.ResponseBody
        public okio.e source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public l(q qVar, Object[] objArr, c.a aVar, f<ResponseBody, T> fVar) {
        this.f74088a = qVar;
        this.f74089b = objArr;
        this.f74090c = aVar;
        this.f74091d = fVar;
    }

    public final okhttp3.c a() throws IOException {
        okhttp3.c cVarNewCall = this.f74090c.newCall(this.f74088a.a(this.f74089b));
        if (cVarNewCall != null) {
            return cVarNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // io.odeeo.internal.q2.b
    public void cancel() {
        okhttp3.c cVar;
        this.f74092e = true;
        synchronized (this) {
            cVar = this.f74093f;
        }
        if (cVar != null) {
            cVar.cancel();
        }
    }

    @Override // io.odeeo.internal.q2.b
    public void enqueue(d<T> dVar) {
        okhttp3.c cVar;
        Throwable th;
        w.a(dVar, "callback == null");
        synchronized (this) {
            try {
                if (this.f74095h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f74095h = true;
                cVar = this.f74093f;
                th = this.f74094g;
                if (cVar == null && th == null) {
                    try {
                        okhttp3.c cVarA = a();
                        this.f74093f = cVarA;
                        cVar = cVarA;
                    } catch (Throwable th2) {
                        th = th2;
                        w.a(th);
                        this.f74094g = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            dVar.onFailure(this, th);
            return;
        }
        if (this.f74092e) {
            cVar.cancel();
        }
        cVar.enqueue(new a(dVar));
    }

    @Override // io.odeeo.internal.q2.b
    public r<T> execute() throws IOException {
        okhttp3.c cVarA;
        synchronized (this) {
            try {
                if (this.f74095h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f74095h = true;
                Throwable th = this.f74094g;
                if (th != null) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    throw ((Error) th);
                }
                cVarA = this.f74093f;
                if (cVarA == null) {
                    try {
                        cVarA = a();
                        this.f74093f = cVarA;
                    } catch (IOException | Error | RuntimeException e10) {
                        w.a(e10);
                        this.f74094g = e10;
                        throw e10;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f74092e) {
            cVarA.cancel();
        }
        return a(cVarA.execute());
    }

    @Override // io.odeeo.internal.q2.b
    public boolean isCanceled() {
        boolean z10 = true;
        if (this.f74092e) {
            return true;
        }
        synchronized (this) {
            try {
                okhttp3.c cVar = this.f74093f;
                if (cVar == null || !cVar.isCanceled()) {
                    z10 = false;
                }
            } finally {
            }
        }
        return z10;
    }

    @Override // io.odeeo.internal.q2.b
    public synchronized boolean isExecuted() {
        return this.f74095h;
    }

    @Override // io.odeeo.internal.q2.b
    public synchronized Request request() {
        okhttp3.c cVar = this.f74093f;
        if (cVar != null) {
            return cVar.request();
        }
        Throwable th = this.f74094g;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", this.f74094g);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.c cVarA = a();
            this.f74093f = cVarA;
            return cVarA.request();
        } catch (IOException e10) {
            this.f74094g = e10;
            throw new RuntimeException("Unable to create request.", e10);
        } catch (Error e11) {
            e = e11;
            w.a(e);
            this.f74094g = e;
            throw e;
        } catch (RuntimeException e12) {
            e = e12;
            w.a(e);
            this.f74094g = e;
            throw e;
        }
    }

    public r<T> a(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new c(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return r.error(w.a(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode != 204 && iCode != 205) {
            b bVar = new b(responseBodyBody);
            try {
                return r.success(this.f74091d.convert(bVar), responseBuild);
            } catch (RuntimeException e10) {
                bVar.a();
                throw e10;
            }
        }
        responseBodyBody.close();
        return r.success((Object) null, responseBuild);
    }

    @Override // io.odeeo.internal.q2.b
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public l<T> m8206clone() {
        return new l<>(this.f74088a, this.f74089b, this.f74090c, this.f74091d);
    }
}
