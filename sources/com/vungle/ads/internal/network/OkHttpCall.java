package com.vungle.ads.internal.network;

import com.vungle.ads.internal.util.Logger;
import java.io.IOException;
import java.util.Objects;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.Okio;
import okio.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class OkHttpCall implements com.vungle.ads.internal.network.a {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "OkHttpCall";
    private volatile boolean canceled;

    @NotNull
    private final okhttp3.c rawCall;

    @NotNull
    private final com.vungle.ads.internal.network.converters.a responseConverter;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void throwIfFatal(Throwable th) throws Throwable {
            if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof LinkageError)) {
                throw th;
            }
        }

        private Companion() {
        }
    }

    public static final class a extends ResponseBody {

        @NotNull
        private final ResponseBody delegate;

        @NotNull
        private final okio.e delegateSource;

        @Nullable
        private IOException thrownException;

        /* JADX INFO: renamed from: com.vungle.ads.internal.network.OkHttpCall$a$a, reason: collision with other inner class name */
        public static final class C0761a extends j {
            C0761a(okio.e eVar) {
                super(eVar);
            }

            @Override // okio.j, okio.z
            public long read(@NotNull Buffer sink, long j10) throws IOException {
                Intrinsics.checkNotNullParameter(sink, "sink");
                try {
                    return super.read(sink, j10);
                } catch (IOException e10) {
                    a.this.setThrownException(e10);
                    throw e10;
                }
            }
        }

        public a(@NotNull ResponseBody delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.delegate = delegate;
            this.delegateSource = Okio.buffer(new C0761a(delegate.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.delegate.contentLength();
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            return this.delegate.contentType();
        }

        @Nullable
        public final IOException getThrownException() {
            return this.thrownException;
        }

        public final void setThrownException(@Nullable IOException iOException) {
            this.thrownException = iOException;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public okio.e source() {
            return this.delegateSource;
        }

        public final void throwIfCaught() throws IOException {
            IOException iOException = this.thrownException;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    public static final class b extends ResponseBody {
        private final long contentLength;

        @Nullable
        private final MediaType contentType;

        public b(@Nullable MediaType mediaType, long j10) {
            this.contentType = mediaType;
            this.contentLength = j10;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.contentLength;
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            return this.contentType;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public okio.e source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public static final class c implements okhttp3.d {
        final /* synthetic */ com.vungle.ads.internal.network.b $callback;

        c(com.vungle.ads.internal.network.b bVar) {
            this.$callback = bVar;
        }

        private final void callFailure(Throwable th) throws Throwable {
            try {
                this.$callback.onFailure(OkHttpCall.this, th);
            } catch (Throwable th2) {
                OkHttpCall.Companion.throwIfFatal(th2);
                Logger.Companion.e(OkHttpCall.TAG, "Cannot pass failure to callback", th2);
            }
        }

        @Override // okhttp3.d
        public void onFailure(@NotNull okhttp3.c call, @NotNull IOException e10) throws Throwable {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            callFailure(e10);
        }

        @Override // okhttp3.d
        public void onResponse(@NotNull okhttp3.c call, @NotNull Response response) throws Throwable {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                try {
                    this.$callback.onResponse(OkHttpCall.this, OkHttpCall.this.parseResponse(response));
                } catch (Throwable th) {
                    OkHttpCall.Companion.throwIfFatal(th);
                    Logger.Companion.e(OkHttpCall.TAG, "Cannot pass response to callback", th);
                }
            } catch (Throwable th2) {
                OkHttpCall.Companion.throwIfFatal(th2);
                callFailure(th2);
            }
        }
    }

    public OkHttpCall(@NotNull okhttp3.c rawCall, @NotNull com.vungle.ads.internal.network.converters.a responseConverter) {
        Intrinsics.checkNotNullParameter(rawCall, "rawCall");
        Intrinsics.checkNotNullParameter(responseConverter, "responseConverter");
        this.rawCall = rawCall;
        this.responseConverter = responseConverter;
    }

    private final ResponseBody buffer(ResponseBody responseBody) throws IOException {
        Buffer buffer = new Buffer();
        responseBody.source().readAll(buffer);
        return ResponseBody.Companion.create(buffer, responseBody.contentType(), responseBody.contentLength());
    }

    @Override // com.vungle.ads.internal.network.a
    public void cancel() {
        okhttp3.c cVar;
        this.canceled = true;
        synchronized (this) {
            cVar = this.rawCall;
            m mVar = m.f77947a;
        }
        cVar.cancel();
    }

    @Override // com.vungle.ads.internal.network.a
    public void enqueue(@NotNull com.vungle.ads.internal.network.b callback) {
        okhttp3.c cVar;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            cVar = this.rawCall;
            m mVar = m.f77947a;
        }
        if (this.canceled) {
            cVar.cancel();
        }
        cVar.enqueue(new c(callback));
    }

    @Override // com.vungle.ads.internal.network.a
    @Nullable
    public com.vungle.ads.internal.network.c execute() throws IOException {
        okhttp3.c cVar;
        synchronized (this) {
            cVar = this.rawCall;
            m mVar = m.f77947a;
        }
        if (this.canceled) {
            cVar.cancel();
        }
        return parseResponse(cVar.execute());
    }

    @Override // com.vungle.ads.internal.network.a
    public boolean isCanceled() {
        boolean zIsCanceled;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            zIsCanceled = this.rawCall.isCanceled();
        }
        return zIsCanceled;
    }

    @Nullable
    public final com.vungle.ads.internal.network.c parseResponse(@NotNull Response rawResp) throws IOException {
        Intrinsics.checkNotNullParameter(rawResp, "rawResp");
        ResponseBody responseBodyBody = rawResp.body();
        if (responseBodyBody == null) {
            return null;
        }
        Response responseBuild = rawResp.newBuilder().body(new b(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode >= 200 && iCode < 300) {
            if (iCode == 204 || iCode == 205) {
                responseBodyBody.close();
                return com.vungle.ads.internal.network.c.Companion.success(null, responseBuild);
            }
            a aVar = new a(responseBodyBody);
            try {
                return com.vungle.ads.internal.network.c.Companion.success(this.responseConverter.convert(aVar), responseBuild);
            } catch (Throwable th) {
                aVar.throwIfCaught();
                throw th;
            }
        }
        try {
            com.vungle.ads.internal.network.c cVarError = com.vungle.ads.internal.network.c.Companion.error(buffer(responseBodyBody), responseBuild);
            CloseableKt.closeFinally(responseBodyBody, null);
            return cVarError;
        } finally {
        }
    }
}
