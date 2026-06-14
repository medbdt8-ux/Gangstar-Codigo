package okhttp3;

import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CipherSuite {
    public static final CipherSuite A;
    public static final CipherSuite A0;
    public static final CipherSuite B;
    public static final CipherSuite B0;
    public static final CipherSuite C;
    public static final CipherSuite C0;
    public static final CipherSuite D;
    public static final CipherSuite D0;
    public static final CipherSuite E;
    public static final CipherSuite E0;
    public static final CipherSuite F;
    public static final CipherSuite F0;
    public static final CipherSuite G;
    public static final CipherSuite G0;
    public static final CipherSuite H;
    public static final CipherSuite H0;
    public static final CipherSuite I;
    public static final CipherSuite I0;
    public static final CipherSuite J;
    public static final CipherSuite J0;
    public static final CipherSuite K;
    public static final CipherSuite K0;
    public static final CipherSuite L;
    public static final CipherSuite L0;
    public static final CipherSuite M;
    public static final CipherSuite M0;
    public static final CipherSuite N;
    public static final CipherSuite N0;
    public static final CipherSuite O;
    public static final CipherSuite O0;
    public static final CipherSuite P;
    public static final CipherSuite P0;
    public static final CipherSuite Q;
    public static final CipherSuite Q0;
    public static final CipherSuite R;
    public static final CipherSuite R0;
    public static final CipherSuite S;
    public static final CipherSuite S0;
    public static final CipherSuite T;
    public static final CipherSuite T0;
    public static final CipherSuite U;
    public static final CipherSuite U0;
    public static final CipherSuite V;
    public static final CipherSuite V0;
    public static final CipherSuite W;
    public static final CipherSuite W0;
    public static final CipherSuite X;
    public static final CipherSuite X0;
    public static final CipherSuite Y;
    public static final CipherSuite Y0;
    public static final CipherSuite Z;
    public static final CipherSuite Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final CipherSuite f80191a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final CipherSuite f80192a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f80193b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final CipherSuite f80194b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final CipherSuite f80195b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f80196c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final CipherSuite f80197c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final CipherSuite f80198c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f80199d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final CipherSuite f80200d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final CipherSuite f80201d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CipherSuite f80202e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final CipherSuite f80203e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final CipherSuite f80204e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CipherSuite f80205f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final CipherSuite f80206f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final CipherSuite f80207f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CipherSuite f80208g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final CipherSuite f80209g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final CipherSuite f80210g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CipherSuite f80211h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final CipherSuite f80212h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final CipherSuite f80213h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CipherSuite f80214i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final CipherSuite f80215i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final CipherSuite f80216i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CipherSuite f80217j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final CipherSuite f80218j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final CipherSuite f80219j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CipherSuite f80220k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final CipherSuite f80221k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final CipherSuite f80222k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final CipherSuite f80223l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final CipherSuite f80224l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final CipherSuite f80225l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CipherSuite f80226m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final CipherSuite f80227m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final CipherSuite f80228m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final CipherSuite f80229n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final CipherSuite f80230n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final CipherSuite f80231n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CipherSuite f80232o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final CipherSuite f80233o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final CipherSuite f80234o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final CipherSuite f80235p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final CipherSuite f80236p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final CipherSuite f80237p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final CipherSuite f80238q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final CipherSuite f80239q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final CipherSuite f80240q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final CipherSuite f80241r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final CipherSuite f80242r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final CipherSuite f80243r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final CipherSuite f80244s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final CipherSuite f80245s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final CipherSuite f80246s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final CipherSuite f80247t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final CipherSuite f80248t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final CipherSuite f80249u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final CipherSuite f80250u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final CipherSuite f80251v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final CipherSuite f80252v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final CipherSuite f80253w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final CipherSuite f80254w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final CipherSuite f80255x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final CipherSuite f80256x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final CipherSuite f80257y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final CipherSuite f80258y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final CipherSuite f80259z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final CipherSuite f80260z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80261a;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CipherSuite a(String str, int i10) {
            CipherSuite cipherSuite = new CipherSuite(str, null);
            CipherSuite.f80199d.put(str, cipherSuite);
            return cipherSuite;
        }

        private final String b(String str) {
            if (kotlin.text.j.startsWith$default(str, "TLS_", false, 2, (Object) null)) {
                String strSubstring = str.substring(4);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                return Intrinsics.stringPlus("SSL_", strSubstring);
            }
            if (!kotlin.text.j.startsWith$default(str, "SSL_", false, 2, (Object) null)) {
                return str;
            }
            String strSubstring2 = str.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            return Intrinsics.stringPlus("TLS_", strSubstring2);
        }

        @NotNull
        public final synchronized CipherSuite forJavaName(@NotNull String javaName) {
            CipherSuite cipherSuite;
            try {
                Intrinsics.checkNotNullParameter(javaName, "javaName");
                cipherSuite = (CipherSuite) CipherSuite.f80199d.get(javaName);
                if (cipherSuite == null) {
                    cipherSuite = (CipherSuite) CipherSuite.f80199d.get(b(javaName));
                    if (cipherSuite == null) {
                        cipherSuite = new CipherSuite(javaName, null);
                    }
                    CipherSuite.f80199d.put(javaName, cipherSuite);
                }
            } catch (Throwable th) {
                throw th;
            }
            return cipherSuite;
        }

        @NotNull
        public final Comparator<String> getORDER_BY_NAME$okhttp() {
            return CipherSuite.f80196c;
        }

        private Companion() {
        }
    }

    public static final class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(@NotNull String a10, @NotNull String b10) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            int iMin = Math.min(a10.length(), b10.length());
            for (int i10 = 4; i10 < iMin; i10++) {
                char cCharAt = a10.charAt(i10);
                char cCharAt2 = b10.charAt(i10);
                if (cCharAt != cCharAt2) {
                    return Intrinsics.compare((int) cCharAt, (int) cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = a10.length();
            int length2 = b10.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    static {
        Companion companion = new Companion(null);
        f80193b = companion;
        f80196c = new a();
        f80199d = new LinkedHashMap();
        f80202e = companion.a("SSL_RSA_WITH_NULL_MD5", 1);
        f80205f = companion.a("SSL_RSA_WITH_NULL_SHA", 2);
        f80208g = companion.a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        f80211h = companion.a("SSL_RSA_WITH_RC4_128_MD5", 4);
        f80214i = companion.a("SSL_RSA_WITH_RC4_128_SHA", 5);
        f80217j = companion.a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        f80220k = companion.a("SSL_RSA_WITH_DES_CBC_SHA", 9);
        f80223l = companion.a("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        f80226m = companion.a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        f80229n = companion.a("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        f80232o = companion.a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        f80235p = companion.a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        f80238q = companion.a("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        f80241r = companion.a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        f80244s = companion.a("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        f80247t = companion.a("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        f80249u = companion.a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        f80251v = companion.a("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        f80253w = companion.a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        f80255x = companion.a("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        f80257y = companion.a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        f80259z = companion.a("TLS_KRB5_WITH_RC4_128_SHA", 32);
        A = companion.a("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        B = companion.a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        C = companion.a("TLS_KRB5_WITH_RC4_128_MD5", 36);
        D = companion.a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        E = companion.a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        F = companion.a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        G = companion.a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        H = companion.a("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        I = companion.a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        J = companion.a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        K = companion.a("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        L = companion.a("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        M = companion.a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        N = companion.a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        O = companion.a("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        P = companion.a("TLS_RSA_WITH_NULL_SHA256", 59);
        Q = companion.a("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        R = companion.a("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        S = companion.a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        T = companion.a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        U = companion.a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        V = companion.a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        W = companion.a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        X = companion.a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        Y = companion.a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE);
        Z = companion.a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        f80191a0 = companion.a("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        f80194b0 = companion.a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        f80197c0 = companion.a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        f80200d0 = companion.a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
        f80203e0 = companion.a("TLS_PSK_WITH_RC4_128_SHA", 138);
        f80206f0 = companion.a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        f80209g0 = companion.a("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        f80212h0 = companion.a("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        f80215i0 = companion.a("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        f80218j0 = companion.a("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        f80221k0 = companion.a("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        f80224l0 = companion.a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        f80227m0 = companion.a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        f80230n0 = companion.a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        f80233o0 = companion.a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        f80236p0 = companion.a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        f80239q0 = companion.a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        f80242r0 = companion.a("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        f80245s0 = companion.a("TLS_FALLBACK_SCSV", 22016);
        f80248t0 = companion.a("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        f80250u0 = companion.a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        f80252v0 = companion.a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        f80254w0 = companion.a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        f80256x0 = companion.a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        f80258y0 = companion.a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        f80260z0 = companion.a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        A0 = companion.a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        B0 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        C0 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        D0 = companion.a("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        E0 = companion.a("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        F0 = companion.a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        G0 = companion.a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        H0 = companion.a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        I0 = companion.a("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        J0 = companion.a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        K0 = companion.a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        L0 = companion.a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        M0 = companion.a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        N0 = companion.a("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        O0 = companion.a("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        P0 = companion.a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        Q0 = companion.a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        R0 = companion.a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        S0 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        T0 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        U0 = companion.a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        V0 = companion.a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        W0 = companion.a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        X0 = companion.a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        Y0 = companion.a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        Z0 = companion.a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        f80192a1 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        f80195b1 = companion.a("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        f80198c1 = companion.a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        f80201d1 = companion.a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        f80204e1 = companion.a("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f80207f1 = companion.a("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        f80210g1 = companion.a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        f80213h1 = companion.a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        f80216i1 = companion.a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        f80219j1 = companion.a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        f80222k1 = companion.a("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        f80225l1 = companion.a("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        f80228m1 = companion.a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        f80231n1 = companion.a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        f80234o1 = companion.a("TLS_AES_128_GCM_SHA256", 4865);
        f80237p1 = companion.a("TLS_AES_256_GCM_SHA384", 4866);
        f80240q1 = companion.a("TLS_CHACHA20_POLY1305_SHA256", 4867);
        f80243r1 = companion.a("TLS_AES_128_CCM_SHA256", 4868);
        f80246s1 = companion.a("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public /* synthetic */ CipherSuite(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @NotNull
    public static final synchronized CipherSuite forJavaName(@NotNull String str) {
        return f80193b.forJavaName(str);
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_javaName, reason: not valid java name */
    public final String m8925deprecated_javaName() {
        return this.f80261a;
    }

    @NotNull
    public final String javaName() {
        return this.f80261a;
    }

    @NotNull
    public String toString() {
        return this.f80261a;
    }

    private CipherSuite(String str) {
        this.f80261a = str;
    }
}
