package coil.network;

import androidx.webkit.ProxyConfig;
import coil.util.Time;
import coil.util.Utils;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0124a f5624c = new C0124a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f5625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheResponse f5626b;

    /* JADX INFO: renamed from: coil.network.a$a, reason: collision with other inner class name */
    public static final class C0124a {
        public /* synthetic */ C0124a(l lVar) {
            this();
        }

        private final boolean a(String str) {
            return j.equals("Content-Length", str, true) || j.equals("Content-Encoding", str, true) || j.equals("Content-Type", str, true);
        }

        private final boolean b(String str) {
            return (j.equals("Connection", str, true) || j.equals("Keep-Alive", str, true) || j.equals("Proxy-Authenticate", str, true) || j.equals("Proxy-Authorization", str, true) || j.equals("TE", str, true) || j.equals("Trailers", str, true) || j.equals("Transfer-Encoding", str, true) || j.equals("Upgrade", str, true)) ? false : true;
        }

        @NotNull
        public final Headers combineHeaders(@NotNull Headers headers, @NotNull Headers headers2) {
            Headers.a aVar = new Headers.a();
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                String strValue = headers.value(i10);
                if ((!j.equals("Warning", strName, true) || !j.startsWith$default(strValue, "1", false, 2, (Object) null)) && (a(strName) || !b(strName) || headers2.get(strName) == null)) {
                    aVar.add(strName, strValue);
                }
            }
            int size2 = headers2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strName2 = headers2.name(i11);
                if (!a(strName2) && b(strName2)) {
                    aVar.add(strName2, headers2.value(i11));
                }
            }
            return aVar.build();
        }

        public final boolean isCacheable(@NotNull Request request, @NotNull Response response) {
            return (request.cacheControl().noStore() || response.cacheControl().noStore() || Intrinsics.areEqual(response.headers().get("Vary"), ProxyConfig.MATCH_ALL_SCHEMES)) ? false : true;
        }

        private C0124a() {
        }

        public final boolean isCacheable(@NotNull Request request, @NotNull CacheResponse cacheResponse) {
            return (request.cacheControl().noStore() || cacheResponse.getCacheControl().noStore() || Intrinsics.areEqual(cacheResponse.getResponseHeaders().get("Vary"), ProxyConfig.MATCH_ALL_SCHEMES)) ? false : true;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Request f5627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CacheResponse f5628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Date f5629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Date f5631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f5632f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Date f5633g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f5634h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5635i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f5636j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f5637k;

        public b(@NotNull Request request, @Nullable CacheResponse cacheResponse) {
            this.f5627a = request;
            this.f5628b = cacheResponse;
            this.f5637k = -1;
            if (cacheResponse != null) {
                this.f5634h = cacheResponse.getSentRequestAtMillis();
                this.f5635i = cacheResponse.getReceivedResponseAtMillis();
                Headers responseHeaders = cacheResponse.getResponseHeaders();
                int size = responseHeaders.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strName = responseHeaders.name(i10);
                    if (j.equals(strName, "Date", true)) {
                        this.f5629c = responseHeaders.getDate("Date");
                        this.f5630d = responseHeaders.value(i10);
                    } else if (j.equals(strName, "Expires", true)) {
                        this.f5633g = responseHeaders.getDate("Expires");
                    } else if (j.equals(strName, "Last-Modified", true)) {
                        this.f5631e = responseHeaders.getDate("Last-Modified");
                        this.f5632f = responseHeaders.value(i10);
                    } else if (j.equals(strName, Command.HTTP_HEADER_ETAG, true)) {
                        this.f5636j = responseHeaders.value(i10);
                    } else if (j.equals(strName, "Age", true)) {
                        this.f5637k = Utils.toNonNegativeInt(responseHeaders.value(i10), -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f5629c;
            long jMax = date != null ? Math.max(0L, this.f5635i - date.getTime()) : 0L;
            int i10 = this.f5637k;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            return jMax + (this.f5635i - this.f5634h) + (Time.f5847a.currentMillis() - this.f5635i);
        }

        private final long b() {
            CacheResponse cacheResponse = this.f5628b;
            Intrinsics.checkNotNull(cacheResponse);
            if (cacheResponse.getCacheControl().maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.maxAgeSeconds());
            }
            Date date = this.f5633g;
            if (date != null) {
                Date date2 = this.f5629c;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f5635i);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f5631e == null || this.f5627a.url().query() != null) {
                return 0L;
            }
            Date date3 = this.f5629c;
            long time2 = date3 != null ? date3.getTime() : this.f5634h;
            Date date4 = this.f5631e;
            Intrinsics.checkNotNull(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / ((long) 10);
            }
            return 0L;
        }

        private final boolean c(Request request) {
            return (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final a compute() {
            String str;
            CacheResponse cacheResponse = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            if (this.f5628b == null) {
                return new a(this.f5627a, cacheResponse, objArr12 == true ? 1 : 0);
            }
            if (this.f5627a.isHttps() && !this.f5628b.isTls()) {
                return new a(this.f5627a, objArr11 == true ? 1 : 0, objArr10 == true ? 1 : 0);
            }
            CacheControl cacheControl = this.f5628b.getCacheControl();
            if (!a.f5624c.isCacheable(this.f5627a, this.f5628b)) {
                return new a(this.f5627a, objArr9 == true ? 1 : 0, objArr8 == true ? 1 : 0);
            }
            CacheControl cacheControl2 = this.f5627a.cacheControl();
            if (cacheControl2.noCache() || c(this.f5627a)) {
                return new a(this.f5627a, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
            long jA = a();
            long jB = b();
            if (cacheControl2.maxAgeSeconds() != -1) {
                jB = Math.min(jB, TimeUnit.SECONDS.toMillis(cacheControl2.maxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = cacheControl2.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl2.minFreshSeconds()) : 0L;
            if (!cacheControl.mustRevalidate() && cacheControl2.maxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControl2.maxStaleSeconds());
            }
            if (!cacheControl.noCache() && jA + millis2 < jB + millis) {
                return new a(objArr7 == true ? 1 : 0, this.f5628b, objArr6 == true ? 1 : 0);
            }
            String str2 = this.f5636j;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                str = "If-None-Match";
            } else {
                str = "If-Modified-Since";
                if (this.f5631e != null) {
                    str2 = this.f5632f;
                    Intrinsics.checkNotNull(str2);
                } else {
                    if (this.f5629c == null) {
                        return new a(this.f5627a, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0);
                    }
                    str2 = this.f5630d;
                    Intrinsics.checkNotNull(str2);
                }
            }
            return new a(this.f5627a.newBuilder().addHeader(str, str2).build(), this.f5628b, objArr5 == true ? 1 : 0);
        }
    }

    public /* synthetic */ a(Request request, CacheResponse cacheResponse, l lVar) {
        this(request, cacheResponse);
    }

    @Nullable
    public final CacheResponse getCacheResponse() {
        return this.f5626b;
    }

    @Nullable
    public final Request getNetworkRequest() {
        return this.f5625a;
    }

    private a(Request request, CacheResponse cacheResponse) {
        this.f5625a = request;
        this.f5626b = cacheResponse;
    }
}
