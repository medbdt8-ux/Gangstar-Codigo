package io.bidmachine.util.network;

import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import com.mbridge.msdk.foundation.download.Command;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkRequest<ResponseType> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f64949u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ca.d f64950v = new io.bidmachine.util.taskmanager.coroutine.a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ca.d f64951w = new CoroutineTaskManager(new CoroutineName("NetworkTimeOutTaskManager").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(Dispatchers.getIO()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f64953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f64954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f64955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Redirect f64956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f64957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f64958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f64959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final f f64960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f64961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Duration f64962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f64963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f64964m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f64965n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f64966o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ca.d f64967p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ca.b f64968q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ca.b f64969r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f64970s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f64971t;

    public static final class Builder<ResponseType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f64972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f64973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f64974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map f64975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Redirect f64976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f64977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f64978g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f64979h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f64980i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private b f64981j;

        public Builder(@NotNull String url, @NotNull Method method) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(method, "method");
            this.f64972a = url;
            this.f64973b = method;
            this.f64974c = new HashMap();
            this.f64975d = new HashMap();
            this.f64976e = Redirect.Manual;
        }

        public static /* synthetic */ NetworkRequest send$default(Builder builder, ca.d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                dVar = NetworkRequest.f64950v;
            }
            return builder.send(dVar);
        }

        @NotNull
        public final Builder<ResponseType> addHeader(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f64974c.put(key, value);
            return this;
        }

        @NotNull
        public final Builder<ResponseType> addQueryParameter(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f64975d.put(key, value);
            return this;
        }

        @NotNull
        public final NetworkRequest<ResponseType> build() {
            return new NetworkRequest<>(this.f64972a, this.f64973b, this.f64974c, this.f64975d, this.f64976e, this.f64977f, this.f64978g, this.f64979h, null, this.f64980i, this.f64981j);
        }

        @NotNull
        public final NetworkRequest<ResponseType> send() {
            return send$default(this, null, 1, null);
        }

        @NotNull
        public final NetworkRequest<ResponseType> sendSync() {
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.sendSync();
            return networkRequestBuild;
        }

        @NotNull
        public final Builder<ResponseType> setConnectTimeoutMs(@Nullable Integer num) {
            this.f64978g = num;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setHeaders(@Nullable Map<String, String> map) {
            UtilsKt.setSafely(this.f64974c, map);
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setListener(@Nullable b bVar) {
            this.f64981j = bVar;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setQueryParameters(@Nullable Map<String, String> map) {
            UtilsKt.setSafely(this.f64975d, map);
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setReadTimeoutMs(@Nullable Integer num) {
            this.f64979h = num;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setRedirect(@NotNull Redirect redirect) {
            Intrinsics.checkNotNullParameter(redirect, "redirect");
            this.f64976e = redirect;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setRequestProcessor(@Nullable e eVar) {
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setResponseProcessor(@Nullable f fVar) {
            this.f64980i = fVar;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setTimeoutMs(@Nullable Long l10) {
            this.f64977f = l10;
            return this;
        }

        @NotNull
        public final Builder<ResponseType> setUserAgentHeader(@Nullable String str) {
            if (str != null && str.length() > 0) {
                addHeader(Command.HTTP_HEADER_USER_AGENT, str);
            }
            return this;
        }

        @NotNull
        public final NetworkRequest<ResponseType> send(@NotNull ca.d taskManager) {
            Intrinsics.checkNotNullParameter(taskManager, "taskManager");
            NetworkRequest<ResponseType> networkRequestBuild = build();
            networkRequestBuild.send(taskManager);
            return networkRequestBuild;
        }
    }

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        void onError(@NotNull io.bidmachine.util.network.c cVar);

        void onSuccess(@Nullable Object obj);
    }

    private final class c extends ca.b {
        public c() {
        }

        @Override // ca.b
        public void runTask() {
            NetworkRequest.this.i();
        }
    }

    private final class d extends ca.b {
        public d() {
        }

        @Override // ca.b
        public void runTask() {
            NetworkRequest.this.g();
        }
    }

    public NetworkRequest(@NotNull String url, @NotNull Method method, @NotNull Map<String, String> headers, @NotNull Map<String, String> queryParameters, @NotNull Redirect redirect, @Nullable Long l10, @Nullable Integer num, @Nullable Integer num2, @Nullable e eVar, @Nullable f fVar, @Nullable b bVar) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        this.f64952a = url;
        this.f64953b = method;
        this.f64954c = headers;
        this.f64955d = queryParameters;
        this.f64956e = redirect;
        this.f64957f = l10;
        this.f64958g = num;
        this.f64959h = num2;
        this.f64960i = fVar;
        this.f64961j = bVar;
        this.f64963l = new AtomicBoolean(false);
        this.f64964m = new AtomicBoolean(false);
        this.f64965n = new AtomicBoolean(false);
        this.f64966o = new AtomicBoolean(false);
    }

    private final void b(boolean z10, io.bidmachine.util.network.c cVar) {
        b listener;
        if (this.f64964m.compareAndSet(false, true) || z10) {
            if ((!isDestroyed() || z10) && (listener = getListener()) != null) {
                listener.onError(cVar);
            }
        }
    }

    private final void c(boolean z10, Throwable th) {
        b(z10, new io.bidmachine.util.network.c(th));
    }

    static /* synthetic */ void d(NetworkRequest networkRequest, boolean z10, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        networkRequest.c(z10, th);
    }

    private final void e(Object obj) {
        b listener;
        if (!this.f64964m.compareAndSet(false, true) || isDestroyed() || (listener = getListener()) == null) {
            return;
        }
        listener.onSuccess(obj);
    }

    private final HttpURLConnection f(URL url) throws Throwable {
        int i10 = this.f64971t + 1;
        this.f64971t = i10;
        if (i10 > 20) {
            throw new IllegalStateException("The maximum number of connections for one request has been reached");
        }
        if (isDestroyed()) {
            throw new RequestInDestroyedStateException();
        }
        HttpURLConnection httpURLConnection = null;
        try {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(this.f64956e == Redirect.Native);
            httpURLConnection2.setDoInput(true);
            httpURLConnection2.setUseCaches(false);
            httpURLConnection2.setAllowUserInteraction(false);
            try {
                httpURLConnection2.setRequestMethod(this.f64953b.getNetworkName());
                for (Map.Entry entry : this.f64954c.entrySet()) {
                    httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                Integer num = this.f64958g;
                if (num != null && num.intValue() >= 0) {
                    httpURLConnection2.setConnectTimeout(this.f64958g.intValue());
                }
                Integer num2 = this.f64959h;
                if (num2 != null && num2.intValue() >= 0) {
                    httpURLConnection2.setReadTimeout(this.f64959h.intValue());
                }
                if (this.f64966o.compareAndSet(false, true)) {
                    this.f64970s = null;
                }
                byte[] bArr = this.f64970s;
                if (bArr != null) {
                    httpURLConnection2.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    Intrinsics.checkNotNullExpressionValue(outputStream, "httpURLConnection.outputStream");
                    BufferedOutputStream bufferedOutputStream = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
                    try {
                        bufferedOutputStream.write(bArr);
                        m mVar = m.f77947a;
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                    } finally {
                    }
                }
                if (isDestroyed()) {
                    throw new RequestInDestroyedStateException();
                }
                if (this.f64956e == Redirect.Manual) {
                    int responseCode = httpURLConnection2.getResponseCode();
                    switch (responseCode) {
                        case 301:
                        case 302:
                        case 303:
                        case 305:
                        case 307:
                        case 308:
                            String headerField = httpURLConnection2.getHeaderField("Location");
                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                            if (headerField == null || headerField.length() == 0) {
                                throw new IllegalArgumentException("Location header url could not be null or empty when server responds with " + responseCode + " code");
                            }
                            URL url2 = new URL(url, headerField);
                            if (NetworkUtilsKt.isHttp(url2)) {
                                return f(url2);
                            }
                            throw new IllegalArgumentException("Location header url is not http or https, but has " + url2.getProtocol() + " protocol");
                    }
                }
                return httpURLConnection2;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                NetworkUtilsKt.disconnectSafely(httpURLConnection);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        if (isDestroyed()) {
            return;
        }
        destroy();
        ca.d dVar = this.f64967p;
        if (dVar == null) {
            dVar = f64950v;
        }
        dVar.executeSafely(new Runnable() { // from class: io.bidmachine.util.network.d
            @Override // java.lang.Runnable
            public final void run() {
                NetworkRequest.h(this.f64993a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(NetworkRequest this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b(true, new io.bidmachine.util.network.c(new TimeoutException("NetworkRequest timeout reached")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        HttpURLConnection httpURLConnectionF;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        oc.a aVar = new oc.a() { // from class: io.bidmachine.util.network.NetworkRequest$sendInternal$finishAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8050invoke();
                return m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8050invoke() {
                if (this.this$0.m8049getExecutionTimeFghU774() == null) {
                    NetworkRequest<ResponseType> networkRequest = this.this$0;
                    Duration.Companion companion = Duration.f78311b;
                    ((NetworkRequest) networkRequest).f64962k = Duration.m8696boximpl(DurationKt.toDuration(SystemClock.elapsedRealtime() - jElapsedRealtime, DurationUnit.f78320c));
                }
            }
        };
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionF = f(new URL(NetworkUtils.appendQueryParameters(this.f64952a, this.f64955d)));
            try {
            } catch (RequestInDestroyedStateException unused) {
                httpURLConnection = httpURLConnectionF;
                return;
            } catch (Throwable th) {
                th = th;
                try {
                    d(this, false, th, 1, null);
                } finally {
                    aVar.invoke();
                    NetworkUtilsKt.disconnectSafely(httpURLConnectionF);
                }
            }
        } catch (RequestInDestroyedStateException unused2) {
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionF = null;
        }
        if (!isDestroyed()) {
            int responseCode = httpURLConnectionF.getResponseCode();
            if (!isDestroyed()) {
                if (responseCode == 200) {
                    f fVar = this.f64960i;
                    Object objProcess = fVar != null ? fVar.process(httpURLConnectionF) : null;
                    aVar.invoke();
                    e(objProcess);
                } else if (responseCode != 204) {
                    aVar.invoke();
                    d(this, false, new IllegalResponseException(responseCode), 1, null);
                } else {
                    aVar.invoke();
                    e(null);
                }
            }
        }
    }

    private final void j() {
        k();
        Long l10 = this.f64957f;
        if (l10 == null || l10.longValue() <= 0) {
            return;
        }
        try {
            d dVar = new d();
            f64951w.scheduleSafely(dVar, this.f64957f.longValue());
            this.f64969r = dVar;
            m mVar = m.f77947a;
        } catch (Throwable unused) {
        }
    }

    private final void k() {
        ca.b bVar = this.f64969r;
        if (bVar != null) {
            f64951w.cancel(bVar);
        }
        this.f64969r = null;
    }

    public static /* synthetic */ void send$default(NetworkRequest networkRequest, ca.d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = f64950v;
        }
        networkRequest.send(dVar);
    }

    public final void destroy() {
        ca.d dVar;
        this.f64965n.set(true);
        k();
        ca.b bVar = this.f64968q;
        if (bVar != null && (dVar = this.f64967p) != null) {
            dVar.cancel(bVar);
        }
        this.f64967p = null;
        this.f64968q = null;
        this.f64970s = null;
    }

    @Nullable
    public final Integer getConnectTimeoutMs() {
        return this.f64958g;
    }

    @Nullable
    /* JADX INFO: renamed from: getExecutionTime-FghU774, reason: not valid java name */
    public final Duration m8049getExecutionTimeFghU774() {
        return this.f64962k;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.f64954c;
    }

    @Nullable
    public final b getListener() {
        return this.f64961j;
    }

    @NotNull
    public final Method getMethod() {
        return this.f64953b;
    }

    @NotNull
    public final Map<String, String> getQueryParameters() {
        return this.f64955d;
    }

    @Nullable
    public final Integer getReadTimeoutMs() {
        return this.f64959h;
    }

    @NotNull
    public final Redirect getRedirect() {
        return this.f64956e;
    }

    @Nullable
    public final e getRequestProcessor() {
        return null;
    }

    @Nullable
    public final f getResponseProcessor() {
        return this.f64960i;
    }

    @Nullable
    public final Long getTimeoutMs() {
        return this.f64957f;
    }

    @NotNull
    public final String getUrl() {
        return this.f64952a;
    }

    public final boolean isDestroyed() {
        return this.f64965n.get();
    }

    @AnyThread
    public final void send() {
        send$default(this, null, 1, null);
    }

    @WorkerThread
    public final void sendSync() {
        if (isDestroyed()) {
            c(true, new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"));
            return;
        }
        if (this.f64963l.compareAndSet(false, true)) {
            j();
            try {
                c cVar = new c();
                cVar.run();
                this.f64968q = cVar;
            } catch (Throwable th) {
                d(this, false, th, 1, null);
            }
        }
    }

    @AnyThread
    public final void send(@NotNull ca.d taskManager) {
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        if (isDestroyed()) {
            c(true, new IllegalStateException("The Send method was called, but NetworkRequest has already been destroyed"));
            return;
        }
        if (this.f64963l.compareAndSet(false, true)) {
            j();
            try {
                c cVar = new c();
                taskManager.execute(cVar);
                this.f64967p = taskManager;
                this.f64968q = cVar;
            } catch (Throwable th) {
                d(this, false, th, 1, null);
            }
        }
    }

    public /* synthetic */ NetworkRequest(String str, Method method, Map map, Map map2, Redirect redirect, Long l10, Integer num, Integer num2, e eVar, f fVar, b bVar, int i10, l lVar) {
        this(str, method, (i10 & 4) != 0 ? new HashMap() : map, (i10 & 8) != 0 ? new HashMap() : map2, (i10 & 16) != 0 ? Redirect.Manual : redirect, (i10 & 32) != 0 ? null : l10, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? null : num2, (i10 & 256) != 0 ? null : eVar, (i10 & 512) != 0 ? null : fVar, (i10 & 1024) != 0 ? null : bVar);
    }
}
