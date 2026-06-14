package io.ktor.http;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpStatusCode implements Comparable<HttpStatusCode> {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final List f69452f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final Map f69454g0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f69446c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HttpStatusCode f69449e = new HttpStatusCode(100, "Continue");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HttpStatusCode f69451f = new HttpStatusCode(101, "Switching Protocols");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HttpStatusCode f69453g = new HttpStatusCode(102, "Processing");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final HttpStatusCode f69455h = new HttpStatusCode(200, "OK");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final HttpStatusCode f69456i = new HttpStatusCode(201, "Created");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HttpStatusCode f69457j = new HttpStatusCode(202, "Accepted");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HttpStatusCode f69458k = new HttpStatusCode(203, "Non-Authoritative Information");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HttpStatusCode f69459l = new HttpStatusCode(204, "No Content");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HttpStatusCode f69460m = new HttpStatusCode(205, "Reset Content");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HttpStatusCode f69461n = new HttpStatusCode(206, "Partial Content");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HttpStatusCode f69462o = new HttpStatusCode(207, "Multi-Status");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HttpStatusCode f69463p = new HttpStatusCode(300, "Multiple Choices");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final HttpStatusCode f69464q = new HttpStatusCode(301, "Moved Permanently");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final HttpStatusCode f69465r = new HttpStatusCode(302, "Found");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final HttpStatusCode f69466s = new HttpStatusCode(303, "See Other");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final HttpStatusCode f69467t = new HttpStatusCode(304, "Not Modified");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final HttpStatusCode f69468u = new HttpStatusCode(305, "Use Proxy");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final HttpStatusCode f69469v = new HttpStatusCode(306, "Switch Proxy");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final HttpStatusCode f69470w = new HttpStatusCode(307, "Temporary Redirect");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final HttpStatusCode f69471x = new HttpStatusCode(308, "Permanent Redirect");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final HttpStatusCode f69472y = new HttpStatusCode(400, "Bad Request");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final HttpStatusCode f69473z = new HttpStatusCode(401, "Unauthorized");
    private static final HttpStatusCode A = new HttpStatusCode(402, "Payment Required");
    private static final HttpStatusCode B = new HttpStatusCode(403, "Forbidden");
    private static final HttpStatusCode C = new HttpStatusCode(404, "Not Found");
    private static final HttpStatusCode D = new HttpStatusCode(405, "Method Not Allowed");
    private static final HttpStatusCode E = new HttpStatusCode(406, "Not Acceptable");
    private static final HttpStatusCode F = new HttpStatusCode(407, "Proxy Authentication Required");
    private static final HttpStatusCode G = new HttpStatusCode(408, "Request Timeout");
    private static final HttpStatusCode H = new HttpStatusCode(409, "Conflict");
    private static final HttpStatusCode I = new HttpStatusCode(410, "Gone");
    private static final HttpStatusCode J = new HttpStatusCode(411, "Length Required");
    private static final HttpStatusCode K = new HttpStatusCode(412, "Precondition Failed");
    private static final HttpStatusCode L = new HttpStatusCode(TTAdConstant.VIDEO_INFO_CODE, "Payload Too Large");
    private static final HttpStatusCode M = new HttpStatusCode(TTAdConstant.VIDEO_URL_CODE, "Request-URI Too Long");
    private static final HttpStatusCode N = new HttpStatusCode(TTAdConstant.VIDEO_COVER_URL_CODE, "Unsupported Media Type");
    private static final HttpStatusCode O = new HttpStatusCode(416, "Requested Range Not Satisfiable");
    private static final HttpStatusCode P = new HttpStatusCode(TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, "Expectation Failed");
    private static final HttpStatusCode Q = new HttpStatusCode(TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, "Unprocessable Entity");
    private static final HttpStatusCode R = new HttpStatusCode(TypedValues.CycleType.TYPE_WAVE_PERIOD, "Locked");
    private static final HttpStatusCode S = new HttpStatusCode(TypedValues.CycleType.TYPE_WAVE_OFFSET, "Failed Dependency");
    private static final HttpStatusCode T = new HttpStatusCode(TypedValues.CycleType.TYPE_WAVE_PHASE, "Too Early");
    private static final HttpStatusCode U = new HttpStatusCode(426, "Upgrade Required");
    private static final HttpStatusCode V = new HttpStatusCode(CommonGatewayClient.CODE_TOO_MANY_REQUESTS, "Too Many Requests");
    private static final HttpStatusCode W = new HttpStatusCode(431, "Request Header Fields Too Large");
    private static final HttpStatusCode X = new HttpStatusCode(500, "Internal Server Error");
    private static final HttpStatusCode Y = new HttpStatusCode(501, "Not Implemented");
    private static final HttpStatusCode Z = new HttpStatusCode(502, "Bad Gateway");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final HttpStatusCode f69444a0 = new HttpStatusCode(503, "Service Unavailable");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final HttpStatusCode f69445b0 = new HttpStatusCode(504, "Gateway Timeout");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final HttpStatusCode f69447c0 = new HttpStatusCode(505, "HTTP Version Not Supported");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final HttpStatusCode f69448d0 = new HttpStatusCode(506, "Variant Also Negotiates");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final HttpStatusCode f69450e0 = new HttpStatusCode(507, "Insufficient Storage");

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final HttpStatusCode fromValue(int i10) {
            HttpStatusCode httpStatusCode = (HttpStatusCode) HttpStatusCode.f69454g0.get(Integer.valueOf(i10));
            return httpStatusCode == null ? new HttpStatusCode(i10, "Unknown Status Code") : httpStatusCode;
        }

        @NotNull
        public final HttpStatusCode getAccepted() {
            return HttpStatusCode.f69457j;
        }

        @NotNull
        public final List<HttpStatusCode> getAllStatusCodes() {
            return HttpStatusCode.f69452f0;
        }

        @NotNull
        public final HttpStatusCode getBadGateway() {
            return HttpStatusCode.Z;
        }

        @NotNull
        public final HttpStatusCode getBadRequest() {
            return HttpStatusCode.f69472y;
        }

        @NotNull
        public final HttpStatusCode getConflict() {
            return HttpStatusCode.H;
        }

        @NotNull
        public final HttpStatusCode getContinue() {
            return HttpStatusCode.f69449e;
        }

        @NotNull
        public final HttpStatusCode getCreated() {
            return HttpStatusCode.f69456i;
        }

        @NotNull
        public final HttpStatusCode getExpectationFailed() {
            return HttpStatusCode.P;
        }

        @NotNull
        public final HttpStatusCode getFailedDependency() {
            return HttpStatusCode.S;
        }

        @NotNull
        public final HttpStatusCode getForbidden() {
            return HttpStatusCode.B;
        }

        @NotNull
        public final HttpStatusCode getFound() {
            return HttpStatusCode.f69465r;
        }

        @NotNull
        public final HttpStatusCode getGatewayTimeout() {
            return HttpStatusCode.f69445b0;
        }

        @NotNull
        public final HttpStatusCode getGone() {
            return HttpStatusCode.I;
        }

        @NotNull
        public final HttpStatusCode getInsufficientStorage() {
            return HttpStatusCode.f69450e0;
        }

        @NotNull
        public final HttpStatusCode getInternalServerError() {
            return HttpStatusCode.X;
        }

        @NotNull
        public final HttpStatusCode getLengthRequired() {
            return HttpStatusCode.J;
        }

        @NotNull
        public final HttpStatusCode getLocked() {
            return HttpStatusCode.R;
        }

        @NotNull
        public final HttpStatusCode getMethodNotAllowed() {
            return HttpStatusCode.D;
        }

        @NotNull
        public final HttpStatusCode getMovedPermanently() {
            return HttpStatusCode.f69464q;
        }

        @NotNull
        public final HttpStatusCode getMultiStatus() {
            return HttpStatusCode.f69462o;
        }

        @NotNull
        public final HttpStatusCode getMultipleChoices() {
            return HttpStatusCode.f69463p;
        }

        @NotNull
        public final HttpStatusCode getNoContent() {
            return HttpStatusCode.f69459l;
        }

        @NotNull
        public final HttpStatusCode getNonAuthoritativeInformation() {
            return HttpStatusCode.f69458k;
        }

        @NotNull
        public final HttpStatusCode getNotAcceptable() {
            return HttpStatusCode.E;
        }

        @NotNull
        public final HttpStatusCode getNotFound() {
            return HttpStatusCode.C;
        }

        @NotNull
        public final HttpStatusCode getNotImplemented() {
            return HttpStatusCode.Y;
        }

        @NotNull
        public final HttpStatusCode getNotModified() {
            return HttpStatusCode.f69467t;
        }

        @NotNull
        public final HttpStatusCode getOK() {
            return HttpStatusCode.f69455h;
        }

        @NotNull
        public final HttpStatusCode getPartialContent() {
            return HttpStatusCode.f69461n;
        }

        @NotNull
        public final HttpStatusCode getPayloadTooLarge() {
            return HttpStatusCode.L;
        }

        @NotNull
        public final HttpStatusCode getPaymentRequired() {
            return HttpStatusCode.A;
        }

        @NotNull
        public final HttpStatusCode getPermanentRedirect() {
            return HttpStatusCode.f69471x;
        }

        @NotNull
        public final HttpStatusCode getPreconditionFailed() {
            return HttpStatusCode.K;
        }

        @NotNull
        public final HttpStatusCode getProcessing() {
            return HttpStatusCode.f69453g;
        }

        @NotNull
        public final HttpStatusCode getProxyAuthenticationRequired() {
            return HttpStatusCode.F;
        }

        @NotNull
        public final HttpStatusCode getRequestHeaderFieldTooLarge() {
            return HttpStatusCode.W;
        }

        @NotNull
        public final HttpStatusCode getRequestTimeout() {
            return HttpStatusCode.G;
        }

        @NotNull
        public final HttpStatusCode getRequestURITooLong() {
            return HttpStatusCode.M;
        }

        @NotNull
        public final HttpStatusCode getRequestedRangeNotSatisfiable() {
            return HttpStatusCode.O;
        }

        @NotNull
        public final HttpStatusCode getResetContent() {
            return HttpStatusCode.f69460m;
        }

        @NotNull
        public final HttpStatusCode getSeeOther() {
            return HttpStatusCode.f69466s;
        }

        @NotNull
        public final HttpStatusCode getServiceUnavailable() {
            return HttpStatusCode.f69444a0;
        }

        @NotNull
        public final HttpStatusCode getSwitchProxy() {
            return HttpStatusCode.f69469v;
        }

        @NotNull
        public final HttpStatusCode getSwitchingProtocols() {
            return HttpStatusCode.f69451f;
        }

        @NotNull
        public final HttpStatusCode getTemporaryRedirect() {
            return HttpStatusCode.f69470w;
        }

        @NotNull
        public final HttpStatusCode getTooEarly() {
            return HttpStatusCode.T;
        }

        @NotNull
        public final HttpStatusCode getTooManyRequests() {
            return HttpStatusCode.V;
        }

        @NotNull
        public final HttpStatusCode getUnauthorized() {
            return HttpStatusCode.f69473z;
        }

        @NotNull
        public final HttpStatusCode getUnprocessableEntity() {
            return HttpStatusCode.Q;
        }

        @NotNull
        public final HttpStatusCode getUnsupportedMediaType() {
            return HttpStatusCode.N;
        }

        @NotNull
        public final HttpStatusCode getUpgradeRequired() {
            return HttpStatusCode.U;
        }

        @NotNull
        public final HttpStatusCode getUseProxy() {
            return HttpStatusCode.f69468u;
        }

        @NotNull
        public final HttpStatusCode getVariantAlsoNegotiates() {
            return HttpStatusCode.f69448d0;
        }

        @NotNull
        public final HttpStatusCode getVersionNotSupported() {
            return HttpStatusCode.f69447c0;
        }

        private a() {
        }
    }

    static {
        List<HttpStatusCode> listAllStatusCodes = HttpStatusCodeKt.allStatusCodes();
        f69452f0 = listAllStatusCodes;
        List<HttpStatusCode> list = listAllStatusCodes;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((HttpStatusCode) obj).f69474a), obj);
        }
        f69454g0 = linkedHashMap;
    }

    public HttpStatusCode(int i10, @NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.f69474a = i10;
        this.f69475b = description;
    }

    public static /* synthetic */ HttpStatusCode copy$default(HttpStatusCode httpStatusCode, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = httpStatusCode.f69474a;
        }
        if ((i11 & 2) != 0) {
            str = httpStatusCode.f69475b;
        }
        return httpStatusCode.copy(i10, str);
    }

    public final int component1() {
        return this.f69474a;
    }

    @NotNull
    public final String component2() {
        return this.f69475b;
    }

    @NotNull
    public final HttpStatusCode copy(int i10, @NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new HttpStatusCode(i10, description);
    }

    @NotNull
    public final HttpStatusCode description(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return copy$default(this, 0, value, 1, null);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof HttpStatusCode) && ((HttpStatusCode) obj).f69474a == this.f69474a;
    }

    @NotNull
    public final String getDescription() {
        return this.f69475b;
    }

    public final int getValue() {
        return this.f69474a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f69474a);
    }

    @NotNull
    public String toString() {
        return this.f69474a + ' ' + this.f69475b;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull HttpStatusCode other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f69474a - other.f69474a;
    }
}
