package okhttp3.internal.cache;

import com.mbridge.msdk.foundation.download.Command;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f80579c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f80580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Response f80581b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean isCacheable(@org.jetbrains.annotations.NotNull okhttp3.Response r5, @org.jetbrains.annotations.NotNull okhttp3.Request r6) {
            /*
                r4 = this;
                java.lang.String r0 = "response"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                int r0 = r5.code()
                r1 = 200(0xc8, float:2.8E-43)
                r2 = 0
                if (r0 == r1) goto L65
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto L65
                r1 = 414(0x19e, float:5.8E-43)
                if (r0 == r1) goto L65
                r1 = 501(0x1f5, float:7.02E-43)
                if (r0 == r1) goto L65
                r1 = 203(0xcb, float:2.84E-43)
                if (r0 == r1) goto L65
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L65
                r1 = 307(0x133, float:4.3E-43)
                if (r0 == r1) goto L3b
                r1 = 308(0x134, float:4.32E-43)
                if (r0 == r1) goto L65
                r1 = 404(0x194, float:5.66E-43)
                if (r0 == r1) goto L65
                r1 = 405(0x195, float:5.68E-43)
                if (r0 == r1) goto L65
                switch(r0) {
                    case 300: goto L65;
                    case 301: goto L65;
                    case 302: goto L3b;
                    default: goto L3a;
                }
            L3a:
                return r2
            L3b:
                java.lang.String r0 = "Expires"
                r1 = 2
                r3 = 0
                java.lang.String r0 = okhttp3.Response.header$default(r5, r0, r3, r1, r3)
                if (r0 != 0) goto L65
                okhttp3.CacheControl r0 = r5.cacheControl()
                int r0 = r0.maxAgeSeconds()
                r1 = -1
                if (r0 != r1) goto L65
                okhttp3.CacheControl r0 = r5.cacheControl()
                boolean r0 = r0.isPublic()
                if (r0 != 0) goto L65
                okhttp3.CacheControl r0 = r5.cacheControl()
                boolean r0 = r0.isPrivate()
                if (r0 != 0) goto L65
                return r2
            L65:
                okhttp3.CacheControl r5 = r5.cacheControl()
                boolean r5 = r5.noStore()
                if (r5 != 0) goto L7a
                okhttp3.CacheControl r5 = r6.cacheControl()
                boolean r5 = r5.noStore()
                if (r5 != 0) goto L7a
                r2 = 1
            L7a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.b.a.isCacheable(okhttp3.Response, okhttp3.Request):boolean");
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.cache.b$b, reason: collision with other inner class name */
    public static final class C1101b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f80582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Request f80583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Response f80584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f80585d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f80586e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f80587f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f80588g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f80589h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f80590i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f80591j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f80592k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f80593l;

        public C1101b(long j10, @NotNull Request request, @Nullable Response response) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f80582a = j10;
            this.f80583b = request;
            this.f80584c = response;
            this.f80593l = -1;
            if (response != null) {
                this.f80590i = response.sentRequestAtMillis();
                this.f80591j = response.receivedResponseAtMillis();
                Headers headers = response.headers();
                int size = headers.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = i10 + 1;
                    String strName = headers.name(i10);
                    String strValue = headers.value(i10);
                    if (j.equals(strName, "Date", true)) {
                        this.f80585d = DatesKt.toHttpDateOrNull(strValue);
                        this.f80586e = strValue;
                    } else if (j.equals(strName, "Expires", true)) {
                        this.f80589h = DatesKt.toHttpDateOrNull(strValue);
                    } else if (j.equals(strName, "Last-Modified", true)) {
                        this.f80587f = DatesKt.toHttpDateOrNull(strValue);
                        this.f80588g = strValue;
                    } else if (j.equals(strName, Command.HTTP_HEADER_ETAG, true)) {
                        this.f80592k = strValue;
                    } else if (j.equals(strName, "Age", true)) {
                        this.f80593l = Util.toNonNegativeInt(strValue, -1);
                    }
                    i10 = i11;
                }
            }
        }

        private final long a() {
            Date date = this.f80585d;
            long jMax = date != null ? Math.max(0L, this.f80591j - date.getTime()) : 0L;
            int i10 = this.f80593l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f80591j;
            return jMax + (j10 - this.f80590i) + (this.f80582a - j10);
        }

        private final b b() {
            String str;
            if (this.f80584c == null) {
                return new b(this.f80583b, null);
            }
            if (this.f80583b.isHttps() && this.f80584c.handshake() == null) {
                return new b(this.f80583b, null);
            }
            if (!b.f80579c.isCacheable(this.f80584c, this.f80583b)) {
                return new b(this.f80583b, null);
            }
            CacheControl cacheControl = this.f80583b.cacheControl();
            if (cacheControl.noCache() || d(this.f80583b)) {
                return new b(this.f80583b, null);
            }
            CacheControl cacheControl2 = this.f80584c.cacheControl();
            long jA = a();
            long jC = c();
            if (cacheControl.maxAgeSeconds() != -1) {
                jC = Math.min(jC, TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds()));
            }
            long millis = 0;
            long millis2 = cacheControl.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl.minFreshSeconds()) : 0L;
            if (!cacheControl2.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
                millis = TimeUnit.SECONDS.toMillis(cacheControl.maxStaleSeconds());
            }
            if (!cacheControl2.noCache()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jC) {
                    Response.a aVarNewBuilder = this.f80584c.newBuilder();
                    if (j10 >= jC) {
                        aVarNewBuilder.addHeader("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > SignalManager.TWENTY_FOUR_HOURS_MILLIS && e()) {
                        aVarNewBuilder.addHeader("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new b(null, aVarNewBuilder.build());
                }
            }
            String str2 = this.f80592k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f80587f != null) {
                    str2 = this.f80588g;
                } else {
                    if (this.f80585d == null) {
                        return new b(this.f80583b, null);
                    }
                    str2 = this.f80586e;
                }
                str = "If-Modified-Since";
            }
            Headers.a aVarNewBuilder2 = this.f80583b.headers().newBuilder();
            Intrinsics.checkNotNull(str2);
            aVarNewBuilder2.addLenient$okhttp(str, str2);
            return new b(this.f80583b.newBuilder().headers(aVarNewBuilder2.build()).build(), this.f80584c);
        }

        private final long c() {
            Long lValueOf;
            Response response = this.f80584c;
            Intrinsics.checkNotNull(response);
            if (response.cacheControl().maxAgeSeconds() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.maxAgeSeconds());
            }
            Date date = this.f80589h;
            if (date != null) {
                Date date2 = this.f80585d;
                lValueOf = date2 != null ? Long.valueOf(date2.getTime()) : null;
                long time = date.getTime() - (lValueOf == null ? this.f80591j : lValueOf.longValue());
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f80587f == null || this.f80584c.request().url().query() != null) {
                return 0L;
            }
            Date date3 = this.f80585d;
            lValueOf = date3 != null ? Long.valueOf(date3.getTime()) : null;
            long jLongValue = lValueOf == null ? this.f80590i : lValueOf.longValue();
            Date date4 = this.f80587f;
            Intrinsics.checkNotNull(date4);
            long time2 = jLongValue - date4.getTime();
            if (time2 > 0) {
                return time2 / ((long) 10);
            }
            return 0L;
        }

        private final boolean d(Request request) {
            return (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) ? false : true;
        }

        private final boolean e() {
            Response response = this.f80584c;
            Intrinsics.checkNotNull(response);
            return response.cacheControl().maxAgeSeconds() == -1 && this.f80589h == null;
        }

        @NotNull
        public final b compute() {
            b bVarB = b();
            return (bVarB.getNetworkRequest() == null || !this.f80583b.cacheControl().onlyIfCached()) ? bVarB : new b(null, null);
        }

        @NotNull
        public final Request getRequest$okhttp() {
            return this.f80583b;
        }
    }

    public b(@Nullable Request request, @Nullable Response response) {
        this.f80580a = request;
        this.f80581b = response;
    }

    @Nullable
    public final Response getCacheResponse() {
        return this.f80581b;
    }

    @Nullable
    public final Request getNetworkRequest() {
        return this.f80580a;
    }
}
