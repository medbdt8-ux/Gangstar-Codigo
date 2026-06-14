package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;
import okhttp3.internal.connection.g;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.k;
import okhttp3.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f80703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.a f80704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RealCall f80705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f80706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g.b f80707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f80708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f80710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private n f80712j;

    public d(@NotNull e connectionPool, @NotNull okhttp3.a address, @NotNull RealCall call, @NotNull k eventListener) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f80703a = connectionPool;
        this.f80704b = address;
        this.f80705c = call;
        this.f80706d = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final okhttp3.internal.connection.RealConnection a(int r15, int r16, int r17, int r18, boolean r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.d.a(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    private final RealConnection b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws IOException {
        while (true) {
            RealConnection realConnectionA = a(i10, i11, i12, i13, z10);
            if (realConnectionA.isHealthy(z11)) {
                return realConnectionA;
            }
            realConnectionA.noNewExchanges$okhttp();
            if (this.f80712j == null) {
                g.b bVar = this.f80707e;
                if (bVar == null ? true : bVar.hasNext()) {
                    continue;
                } else {
                    g gVar = this.f80708f;
                    if (!(gVar != null ? gVar.hasNext() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    private final n c() {
        RealConnection connection;
        if (this.f80709g > 1 || this.f80710h > 1 || this.f80711i > 0 || (connection = this.f80705c.getConnection()) == null) {
            return null;
        }
        synchronized (connection) {
            if (connection.getRouteFailureCount$okhttp() != 0) {
                return null;
            }
            if (Util.canReuseConnectionFor(connection.route().address().url(), getAddress$okhttp().url())) {
                return connection.route();
            }
            return null;
        }
    }

    @NotNull
    public final jd.c find(@NotNull OkHttpClient client, @NotNull RealInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            return b(chain.getConnectTimeoutMillis$okhttp(), chain.getReadTimeoutMillis$okhttp(), chain.getWriteTimeoutMillis$okhttp(), client.pingIntervalMillis(), client.retryOnConnectionFailure(), !Intrinsics.areEqual(chain.getRequest$okhttp().method(), "GET")).newCodec$okhttp(client, chain);
        } catch (IOException e10) {
            trackFailure(e10);
            throw new RouteException(e10);
        } catch (RouteException e11) {
            trackFailure(e11.getLastConnectException());
            throw e11;
        }
    }

    @NotNull
    public final okhttp3.a getAddress$okhttp() {
        return this.f80704b;
    }

    public final boolean retryAfterFailure() {
        g gVar;
        if (this.f80709g == 0 && this.f80710h == 0 && this.f80711i == 0) {
            return false;
        }
        if (this.f80712j != null) {
            return true;
        }
        n nVarC = c();
        if (nVarC != null) {
            this.f80712j = nVarC;
            return true;
        }
        g.b bVar = this.f80707e;
        if ((bVar != null && bVar.hasNext()) || (gVar = this.f80708f) == null) {
            return true;
        }
        return gVar.hasNext();
    }

    public final boolean sameHostAndPort(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrlUrl = this.f80704b.url();
        return url.port() == httpUrlUrl.port() && Intrinsics.areEqual(url.host(), httpUrlUrl.host());
    }

    public final void trackFailure(@NotNull IOException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f80712j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f80709g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.f80710h++;
        } else {
            this.f80711i++;
        }
    }
}
