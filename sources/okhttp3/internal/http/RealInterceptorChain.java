package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.f;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.c;
import okhttp3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RealInterceptorChain implements m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RealCall f80738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f80739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f80741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Request f80742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f80743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f80744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f80745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80746i;

    public RealInterceptorChain(@NotNull RealCall call, @NotNull List<? extends m> interceptors, int i10, @Nullable c cVar, @NotNull Request request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f80738a = call;
        this.f80739b = interceptors;
        this.f80740c = i10;
        this.f80741d = cVar;
        this.f80742e = request;
        this.f80743f = i11;
        this.f80744g = i12;
        this.f80745h = i13;
    }

    public static /* synthetic */ RealInterceptorChain copy$okhttp$default(RealInterceptorChain realInterceptorChain, int i10, c cVar, Request request, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = realInterceptorChain.f80740c;
        }
        if ((i14 & 2) != 0) {
            cVar = realInterceptorChain.f80741d;
        }
        c cVar2 = cVar;
        if ((i14 & 4) != 0) {
            request = realInterceptorChain.f80742e;
        }
        Request request2 = request;
        if ((i14 & 8) != 0) {
            i11 = realInterceptorChain.f80743f;
        }
        int i15 = i11;
        if ((i14 & 16) != 0) {
            i12 = realInterceptorChain.f80744g;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = realInterceptorChain.f80745h;
        }
        return realInterceptorChain.copy$okhttp(i10, cVar2, request2, i15, i16, i13);
    }

    @Override // okhttp3.m.a
    @NotNull
    public okhttp3.c call() {
        return this.f80738a;
    }

    @Override // okhttp3.m.a
    public int connectTimeoutMillis() {
        return this.f80743f;
    }

    @Override // okhttp3.m.a
    @Nullable
    public f connection() {
        c cVar = this.f80741d;
        if (cVar == null) {
            return null;
        }
        return cVar.getConnection$okhttp();
    }

    @NotNull
    public final RealInterceptorChain copy$okhttp(int i10, @Nullable c cVar, @NotNull Request request, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealInterceptorChain(this.f80738a, this.f80739b, i10, cVar, request, i11, i12, i13);
    }

    @NotNull
    public final RealCall getCall$okhttp() {
        return this.f80738a;
    }

    public final int getConnectTimeoutMillis$okhttp() {
        return this.f80743f;
    }

    @Nullable
    public final c getExchange$okhttp() {
        return this.f80741d;
    }

    public final int getReadTimeoutMillis$okhttp() {
        return this.f80744g;
    }

    @NotNull
    public final Request getRequest$okhttp() {
        return this.f80742e;
    }

    public final int getWriteTimeoutMillis$okhttp() {
        return this.f80745h;
    }

    @Override // okhttp3.m.a
    @NotNull
    public Response proceed(@NotNull Request request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f80740c >= this.f80739b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f80746i++;
        c cVar = this.f80741d;
        if (cVar != null) {
            if (!cVar.getFinder$okhttp().sameHostAndPort(request.url())) {
                throw new IllegalStateException(("network interceptor " + this.f80739b.get(this.f80740c - 1) + " must retain the same host and port").toString());
            }
            if (this.f80746i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f80739b.get(this.f80740c - 1) + " must call proceed() exactly once").toString());
            }
        }
        RealInterceptorChain realInterceptorChainCopy$okhttp$default = copy$okhttp$default(this, this.f80740c + 1, null, request, 0, 0, 0, 58, null);
        m mVar = (m) this.f80739b.get(this.f80740c);
        Response responseIntercept = mVar.intercept(realInterceptorChainCopy$okhttp$default);
        if (responseIntercept == null) {
            throw new NullPointerException("interceptor " + mVar + " returned null");
        }
        if (this.f80741d != null && this.f80740c + 1 < this.f80739b.size() && realInterceptorChainCopy$okhttp$default.f80746i != 1) {
            throw new IllegalStateException(("network interceptor " + mVar + " must call proceed() exactly once").toString());
        }
        if (responseIntercept.body() != null) {
            return responseIntercept;
        }
        throw new IllegalStateException(("interceptor " + mVar + " returned a response with no body").toString());
    }

    @Override // okhttp3.m.a
    public int readTimeoutMillis() {
        return this.f80744g;
    }

    @Override // okhttp3.m.a
    @NotNull
    public Request request() {
        return this.f80742e;
    }

    @Override // okhttp3.m.a
    @NotNull
    public m.a withConnectTimeout(int i10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.f80741d == null) {
            return copy$okhttp$default(this, 0, null, null, Util.checkDuration("connectTimeout", i10, unit), 0, 0, 55, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.m.a
    @NotNull
    public m.a withReadTimeout(int i10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.f80741d == null) {
            return copy$okhttp$default(this, 0, null, null, 0, Util.checkDuration("readTimeout", i10, unit), 0, 47, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.m.a
    @NotNull
    public m.a withWriteTimeout(int i10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.f80741d == null) {
            return copy$okhttp$default(this, 0, null, null, 0, 0, Util.checkDuration("writeTimeout", i10, unit), 31, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.m.a
    public int writeTimeoutMillis() {
        return this.f80745h;
    }
}
