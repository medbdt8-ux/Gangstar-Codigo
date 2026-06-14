package io.ktor.http;

import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpHeaders {
    private static final String[] V0;
    private static final List W0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HttpHeaders f69372a = new HttpHeaders();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f69374b = "Accept";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f69376c = "Accept-Charset";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f69378d = "Accept-Encoding";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f69380e = "Accept-Language";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f69382f = "Accept-Ranges";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f69384g = "Age";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f69386h = "Allow";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f69388i = "ALPN";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f69390j = "Authentication-Info";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f69392k = "Authorization";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f69394l = "Cache-Control";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f69396m = "Connection";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f69398n = "Content-Disposition";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f69400o = "Content-Encoding";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f69402p = "Content-Language";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f69404q = "Content-Length";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f69406r = "Content-Location";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f69408s = "Content-Range";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f69410t = "Content-Type";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f69412u = "Cookie";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f69414v = "DASL";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f69416w = "Date";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f69418x = "DAV";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f69420y = "Depth";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f69422z = "Destination";
    private static final String A = Command.HTTP_HEADER_ETAG;
    private static final String B = "Expect";
    private static final String C = "Expires";
    private static final String D = "From";
    private static final String E = "Forwarded";
    private static final String F = "Host";
    private static final String G = "HTTP2-Settings";
    private static final String H = "If";
    private static final String I = "If-Match";
    private static final String J = "If-Modified-Since";
    private static final String K = "If-None-Match";
    private static final String L = "If-Range";
    private static final String M = "If-Schedule-Tag-Match";
    private static final String N = "If-Unmodified-Since";
    private static final String O = "Last-Modified";
    private static final String P = "Location";
    private static final String Q = "Lock-Token";
    private static final String R = "Link";
    private static final String S = "Max-Forwards";
    private static final String T = "MIME-Version";
    private static final String U = "Ordering-Type";
    private static final String V = "Origin";
    private static final String W = "Overwrite";
    private static final String X = "Position";
    private static final String Y = "Pragma";
    private static final String Z = "Prefer";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f69373a0 = "Preference-Applied";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f69375b0 = "Proxy-Authenticate";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f69377c0 = "Proxy-Authentication-Info";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f69379d0 = "Proxy-Authorization";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f69381e0 = "Public-Key-Pins";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f69383f0 = "Public-Key-Pins-Report-Only";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f69385g0 = Command.HTTP_HEADER_RANGE;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f69387h0 = "Referer";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f69389i0 = CommonGatewayClient.HEADER_RETRY_AFTER;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f69391j0 = "Schedule-Reply";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f69393k0 = "Schedule-Tag";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f69395l0 = "Sec-WebSocket-Accept";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f69397m0 = "Sec-WebSocket-Extensions";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final String f69399n0 = "Sec-WebSocket-Key";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final String f69401o0 = "Sec-WebSocket-Protocol";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f69403p0 = "Sec-WebSocket-Version";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final String f69405q0 = "Server";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final String f69407r0 = "Set-Cookie";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f69409s0 = "SLUG";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final String f69411t0 = "Strict-Transport-Security";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final String f69413u0 = "TE";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final String f69415v0 = AndroidInitializeBoldSDK.MSG_TIMEOUT;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final String f69417w0 = "Trailer";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f69419x0 = "Transfer-Encoding";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f69421y0 = "Upgrade";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final String f69423z0 = Command.HTTP_HEADER_USER_AGENT;
    private static final String A0 = "Vary";
    private static final String B0 = "Via";
    private static final String C0 = "Warning";
    private static final String D0 = "WWW-Authenticate";
    private static final String E0 = "Access-Control-Allow-Origin";
    private static final String F0 = "Access-Control-Allow-Methods";
    private static final String G0 = "Access-Control-Allow-Credentials";
    private static final String H0 = "Access-Control-Allow-Headers";
    private static final String I0 = "Access-Control-Request-Method";
    private static final String J0 = "Access-Control-Request-Headers";
    private static final String K0 = "Access-Control-Expose-Headers";
    private static final String L0 = "Access-Control-Max-Age";
    private static final String M0 = "X-Http-Method-Override";
    private static final String N0 = "X-Forwarded-Host";
    private static final String O0 = "X-Forwarded-Server";
    private static final String P0 = "X-Forwarded-Proto";
    private static final String Q0 = "X-Forwarded-For";
    private static final String R0 = "X-Forwarded-Port";
    private static final String S0 = "X-Request-ID";
    private static final String T0 = "X-Correlation-ID";
    private static final String U0 = "X-Total-Count";

    static {
        String[] strArr = {"Transfer-Encoding", "Upgrade"};
        V0 = strArr;
        W0 = n.asList(strArr);
    }

    private HttpHeaders() {
    }

    public static /* synthetic */ void getUnsafeHeaders$annotations() {
    }

    public final void checkHeaderName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i10 = 0;
        int i11 = 0;
        while (i10 < name.length()) {
            char cCharAt = name.charAt(i10);
            int i12 = i11 + 1;
            if (Intrinsics.compare((int) cCharAt, 32) <= 0 || HttpHeadersKt.a(cCharAt)) {
                throw new IllegalHeaderNameException(name, i11);
            }
            i10++;
            i11 = i12;
        }
    }

    public final void checkHeaderValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = 0;
        int i11 = 0;
        while (i10 < value.length()) {
            char cCharAt = value.charAt(i10);
            int i12 = i11 + 1;
            if (Intrinsics.compare((int) cCharAt, 32) < 0 && cCharAt != '\t') {
                throw new IllegalHeaderValueException(value, i11);
            }
            i10++;
            i11 = i12;
        }
    }

    @NotNull
    public final String getALPN() {
        return f69388i;
    }

    @NotNull
    public final String getAccept() {
        return f69374b;
    }

    @NotNull
    public final String getAcceptCharset() {
        return f69376c;
    }

    @NotNull
    public final String getAcceptEncoding() {
        return f69378d;
    }

    @NotNull
    public final String getAcceptLanguage() {
        return f69380e;
    }

    @NotNull
    public final String getAcceptRanges() {
        return f69382f;
    }

    @NotNull
    public final String getAccessControlAllowCredentials() {
        return G0;
    }

    @NotNull
    public final String getAccessControlAllowHeaders() {
        return H0;
    }

    @NotNull
    public final String getAccessControlAllowMethods() {
        return F0;
    }

    @NotNull
    public final String getAccessControlAllowOrigin() {
        return E0;
    }

    @NotNull
    public final String getAccessControlExposeHeaders() {
        return K0;
    }

    @NotNull
    public final String getAccessControlMaxAge() {
        return L0;
    }

    @NotNull
    public final String getAccessControlRequestHeaders() {
        return J0;
    }

    @NotNull
    public final String getAccessControlRequestMethod() {
        return I0;
    }

    @NotNull
    public final String getAge() {
        return f69384g;
    }

    @NotNull
    public final String getAllow() {
        return f69386h;
    }

    @NotNull
    public final String getAuthenticationInfo() {
        return f69390j;
    }

    @NotNull
    public final String getAuthorization() {
        return f69392k;
    }

    @NotNull
    public final String getCacheControl() {
        return f69394l;
    }

    @NotNull
    public final String getConnection() {
        return f69396m;
    }

    @NotNull
    public final String getContentDisposition() {
        return f69398n;
    }

    @NotNull
    public final String getContentEncoding() {
        return f69400o;
    }

    @NotNull
    public final String getContentLanguage() {
        return f69402p;
    }

    @NotNull
    public final String getContentLength() {
        return f69404q;
    }

    @NotNull
    public final String getContentLocation() {
        return f69406r;
    }

    @NotNull
    public final String getContentRange() {
        return f69408s;
    }

    @NotNull
    public final String getContentType() {
        return f69410t;
    }

    @NotNull
    public final String getCookie() {
        return f69412u;
    }

    @NotNull
    public final String getDASL() {
        return f69414v;
    }

    @NotNull
    public final String getDAV() {
        return f69418x;
    }

    @NotNull
    public final String getDate() {
        return f69416w;
    }

    @NotNull
    public final String getDepth() {
        return f69420y;
    }

    @NotNull
    public final String getDestination() {
        return f69422z;
    }

    @NotNull
    public final String getETag() {
        return A;
    }

    @NotNull
    public final String getExpect() {
        return B;
    }

    @NotNull
    public final String getExpires() {
        return C;
    }

    @NotNull
    public final String getForwarded() {
        return E;
    }

    @NotNull
    public final String getFrom() {
        return D;
    }

    @NotNull
    public final String getHTTP2Settings() {
        return G;
    }

    @NotNull
    public final String getHost() {
        return F;
    }

    @NotNull
    public final String getIf() {
        return H;
    }

    @NotNull
    public final String getIfMatch() {
        return I;
    }

    @NotNull
    public final String getIfModifiedSince() {
        return J;
    }

    @NotNull
    public final String getIfNoneMatch() {
        return K;
    }

    @NotNull
    public final String getIfRange() {
        return L;
    }

    @NotNull
    public final String getIfScheduleTagMatch() {
        return M;
    }

    @NotNull
    public final String getIfUnmodifiedSince() {
        return N;
    }

    @NotNull
    public final String getLastModified() {
        return O;
    }

    @NotNull
    public final String getLink() {
        return R;
    }

    @NotNull
    public final String getLocation() {
        return P;
    }

    @NotNull
    public final String getLockToken() {
        return Q;
    }

    @NotNull
    public final String getMIMEVersion() {
        return T;
    }

    @NotNull
    public final String getMaxForwards() {
        return S;
    }

    @NotNull
    public final String getOrderingType() {
        return U;
    }

    @NotNull
    public final String getOrigin() {
        return V;
    }

    @NotNull
    public final String getOverwrite() {
        return W;
    }

    @NotNull
    public final String getPosition() {
        return X;
    }

    @NotNull
    public final String getPragma() {
        return Y;
    }

    @NotNull
    public final String getPrefer() {
        return Z;
    }

    @NotNull
    public final String getPreferenceApplied() {
        return f69373a0;
    }

    @NotNull
    public final String getProxyAuthenticate() {
        return f69375b0;
    }

    @NotNull
    public final String getProxyAuthenticationInfo() {
        return f69377c0;
    }

    @NotNull
    public final String getProxyAuthorization() {
        return f69379d0;
    }

    @NotNull
    public final String getPublicKeyPins() {
        return f69381e0;
    }

    @NotNull
    public final String getPublicKeyPinsReportOnly() {
        return f69383f0;
    }

    @NotNull
    public final String getRange() {
        return f69385g0;
    }

    @NotNull
    public final String getReferrer() {
        return f69387h0;
    }

    @NotNull
    public final String getRetryAfter() {
        return f69389i0;
    }

    @NotNull
    public final String getSLUG() {
        return f69409s0;
    }

    @NotNull
    public final String getScheduleReply() {
        return f69391j0;
    }

    @NotNull
    public final String getScheduleTag() {
        return f69393k0;
    }

    @NotNull
    public final String getSecWebSocketAccept() {
        return f69395l0;
    }

    @NotNull
    public final String getSecWebSocketExtensions() {
        return f69397m0;
    }

    @NotNull
    public final String getSecWebSocketKey() {
        return f69399n0;
    }

    @NotNull
    public final String getSecWebSocketProtocol() {
        return f69401o0;
    }

    @NotNull
    public final String getSecWebSocketVersion() {
        return f69403p0;
    }

    @NotNull
    public final String getServer() {
        return f69405q0;
    }

    @NotNull
    public final String getSetCookie() {
        return f69407r0;
    }

    @NotNull
    public final String getStrictTransportSecurity() {
        return f69411t0;
    }

    @NotNull
    public final String getTE() {
        return f69413u0;
    }

    @NotNull
    public final String getTimeout() {
        return f69415v0;
    }

    @NotNull
    public final String getTrailer() {
        return f69417w0;
    }

    @NotNull
    public final String getTransferEncoding() {
        return f69419x0;
    }

    @NotNull
    public final String[] getUnsafeHeaders() {
        String[] strArr = V0;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        return (String[]) objArrCopyOf;
    }

    @NotNull
    public final List<String> getUnsafeHeadersList() {
        return W0;
    }

    @NotNull
    public final String getUpgrade() {
        return f69421y0;
    }

    @NotNull
    public final String getUserAgent() {
        return f69423z0;
    }

    @NotNull
    public final String getVary() {
        return A0;
    }

    @NotNull
    public final String getVia() {
        return B0;
    }

    @NotNull
    public final String getWWWAuthenticate() {
        return D0;
    }

    @NotNull
    public final String getWarning() {
        return C0;
    }

    @NotNull
    public final String getXCorrelationId() {
        return T0;
    }

    @NotNull
    public final String getXForwardedFor() {
        return Q0;
    }

    @NotNull
    public final String getXForwardedHost() {
        return N0;
    }

    @NotNull
    public final String getXForwardedPort() {
        return R0;
    }

    @NotNull
    public final String getXForwardedProto() {
        return P0;
    }

    @NotNull
    public final String getXForwardedServer() {
        return O0;
    }

    @NotNull
    public final String getXHttpMethodOverride() {
        return M0;
    }

    @NotNull
    public final String getXRequestId() {
        return S0;
    }

    @NotNull
    public final String getXTotalCount() {
        return U0;
    }

    public final boolean isUnsafe(@NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        for (String str : V0) {
            if (j.equals(str, header, true)) {
                return true;
            }
        }
        return false;
    }
}
