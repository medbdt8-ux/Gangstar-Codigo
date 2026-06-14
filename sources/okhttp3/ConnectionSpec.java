package okhttp3;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ConnectionSpec {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f80262e = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CipherSuite[] f80263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final CipherSuite[] f80264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConnectionSpec f80265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConnectionSpec f80266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ConnectionSpec f80267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ConnectionSpec f80268k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f80269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f80270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f80271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f80272d;

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    static {
        CipherSuite cipherSuite = CipherSuite.f80234o1;
        CipherSuite cipherSuite2 = CipherSuite.f80237p1;
        CipherSuite cipherSuite3 = CipherSuite.f80240q1;
        CipherSuite cipherSuite4 = CipherSuite.f80192a1;
        CipherSuite cipherSuite5 = CipherSuite.f80204e1;
        CipherSuite cipherSuite6 = CipherSuite.f80195b1;
        CipherSuite cipherSuite7 = CipherSuite.f80207f1;
        CipherSuite cipherSuite8 = CipherSuite.f80225l1;
        CipherSuite cipherSuite9 = CipherSuite.f80222k1;
        CipherSuite[] cipherSuiteArr = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9};
        f80263f = cipherSuiteArr;
        CipherSuite[] cipherSuiteArr2 = {cipherSuite, cipherSuite2, cipherSuite3, cipherSuite4, cipherSuite5, cipherSuite6, cipherSuite7, cipherSuite8, cipherSuite9, CipherSuite.L0, CipherSuite.M0, CipherSuite.f80218j0, CipherSuite.f80221k0, CipherSuite.H, CipherSuite.L, CipherSuite.f80223l};
        f80264g = cipherSuiteArr2;
        a aVarCipherSuites = new a(true).cipherSuites((CipherSuite[]) Arrays.copyOf(cipherSuiteArr, cipherSuiteArr.length));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f80265h = aVarCipherSuites.tlsVersions(tlsVersion, tlsVersion2).supportsTlsExtensions(true).build();
        f80266i = new a(true).cipherSuites((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, cipherSuiteArr2.length)).tlsVersions(tlsVersion, tlsVersion2).supportsTlsExtensions(true).build();
        f80267j = new a(true).cipherSuites((CipherSuite[]) Arrays.copyOf(cipherSuiteArr2, cipherSuiteArr2.length)).tlsVersions(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).supportsTlsExtensions(true).build();
        f80268k = new a(false).build();
    }

    public ConnectionSpec(boolean z10, boolean z11, @Nullable String[] strArr, @Nullable String[] strArr2) {
        this.f80269a = z10;
        this.f80270b = z11;
        this.f80271c = strArr;
        this.f80272d = strArr2;
    }

    private final ConnectionSpec a(SSLSocket sSLSocket, boolean z10) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f80271c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = Util.intersect(enabledCipherSuites, this.f80271c, CipherSuite.f80193b.getORDER_BY_NAME$okhttp());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f80272d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            Intrinsics.checkNotNullExpressionValue(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = Util.intersect(enabledProtocols, this.f80272d, kotlin.comparisons.a.naturalOrder());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
        int iIndexOf = Util.indexOf(supportedCipherSuites, "TLS_FALLBACK_SCSV", CipherSuite.f80193b.getORDER_BY_NAME$okhttp());
        if (z10 && iIndexOf != -1) {
            Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iIndexOf];
            Intrinsics.checkNotNullExpressionValue(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = Util.concat(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarCipherSuites = aVar.cipherSuites((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarCipherSuites.tlsVersions((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).build();
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_cipherSuites, reason: not valid java name */
    public final List<CipherSuite> m8926deprecated_cipherSuites() {
        return cipherSuites();
    }

    /* JADX INFO: renamed from: -deprecated_supportsTlsExtensions, reason: not valid java name */
    public final boolean m8927deprecated_supportsTlsExtensions() {
        return this.f80270b;
    }

    @Nullable
    /* JADX INFO: renamed from: -deprecated_tlsVersions, reason: not valid java name */
    public final List<TlsVersion> m8928deprecated_tlsVersions() {
        return tlsVersions();
    }

    public final void apply$okhttp(@NotNull SSLSocket sslSocket, boolean z10) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        ConnectionSpec connectionSpecA = a(sslSocket, z10);
        if (connectionSpecA.tlsVersions() != null) {
            sslSocket.setEnabledProtocols(connectionSpecA.f80272d);
        }
        if (connectionSpecA.cipherSuites() != null) {
            sslSocket.setEnabledCipherSuites(connectionSpecA.f80271c);
        }
    }

    @Nullable
    public final List<CipherSuite> cipherSuites() {
        String[] strArr = this.f80271c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(CipherSuite.f80193b.forJavaName(str));
        }
        return b0.toList(arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f80269a;
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        if (z10 != connectionSpec.f80269a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f80271c, connectionSpec.f80271c) && Arrays.equals(this.f80272d, connectionSpec.f80272d) && this.f80270b == connectionSpec.f80270b);
    }

    public int hashCode() {
        if (!this.f80269a) {
            return 17;
        }
        String[] strArr = this.f80271c;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.f80272d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f80270b ? 1 : 0);
    }

    public final boolean isCompatible(@NotNull SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.f80269a) {
            return false;
        }
        String[] strArr = this.f80272d;
        if (strArr != null && !Util.hasIntersection(strArr, socket.getEnabledProtocols(), kotlin.comparisons.a.naturalOrder())) {
            return false;
        }
        String[] strArr2 = this.f80271c;
        return strArr2 == null || Util.hasIntersection(strArr2, socket.getEnabledCipherSuites(), CipherSuite.f80193b.getORDER_BY_NAME$okhttp());
    }

    public final boolean isTls() {
        return this.f80269a;
    }

    public final boolean supportsTlsExtensions() {
        return this.f80270b;
    }

    @Nullable
    public final List<TlsVersion> tlsVersions() {
        String[] strArr = this.f80272d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.f80476a.forJavaName(str));
        }
        return b0.toList(arrayList);
    }

    @NotNull
    public String toString() {
        if (!this.f80269a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + ((Object) Objects.toString(cipherSuites(), "[all enabled]")) + ", tlsVersions=" + ((Object) Objects.toString(tlsVersions(), "[all enabled]")) + ", supportsTlsExtensions=" + this.f80270b + ')';
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f80273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f80274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String[] f80275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f80276d;

        public a(boolean z10) {
            this.f80273a = z10;
        }

        @NotNull
        public final a allEnabledCipherSuites() {
            if (!getTls$okhttp()) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            setCipherSuites$okhttp(null);
            return this;
        }

        @NotNull
        public final a allEnabledTlsVersions() {
            if (!getTls$okhttp()) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            setTlsVersions$okhttp(null);
            return this;
        }

        @NotNull
        public final ConnectionSpec build() {
            return new ConnectionSpec(this.f80273a, this.f80276d, this.f80274b, this.f80275c);
        }

        @NotNull
        public final a cipherSuites(@NotNull CipherSuite... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (!getTls$okhttp()) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (CipherSuite cipherSuite : cipherSuites) {
                arrayList.add(cipherSuite.javaName());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            String[] strArr = (String[]) array;
            return cipherSuites((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Nullable
        public final String[] getCipherSuites$okhttp() {
            return this.f80274b;
        }

        public final boolean getSupportsTlsExtensions$okhttp() {
            return this.f80276d;
        }

        public final boolean getTls$okhttp() {
            return this.f80273a;
        }

        @Nullable
        public final String[] getTlsVersions$okhttp() {
            return this.f80275c;
        }

        public final void setCipherSuites$okhttp(@Nullable String[] strArr) {
            this.f80274b = strArr;
        }

        public final void setSupportsTlsExtensions$okhttp(boolean z10) {
            this.f80276d = z10;
        }

        public final void setTls$okhttp(boolean z10) {
            this.f80273a = z10;
        }

        public final void setTlsVersions$okhttp(@Nullable String[] strArr) {
            this.f80275c = strArr;
        }

        @NotNull
        public final a supportsTlsExtensions(boolean z10) {
            if (!getTls$okhttp()) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            setSupportsTlsExtensions$okhttp(z10);
            return this;
        }

        @NotNull
        public final a tlsVersions(@NotNull TlsVersion... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (!getTls$okhttp()) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (TlsVersion tlsVersion : tlsVersions) {
                arrayList.add(tlsVersion.javaName());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            String[] strArr = (String[]) array;
            return tlsVersions((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public a(@NotNull ConnectionSpec connectionSpec) {
            Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.f80273a = connectionSpec.isTls();
            this.f80274b = connectionSpec.f80271c;
            this.f80275c = connectionSpec.f80272d;
            this.f80276d = connectionSpec.supportsTlsExtensions();
        }

        @NotNull
        public final a cipherSuites(@NotNull String... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            if (getTls$okhttp()) {
                if (!(cipherSuites.length == 0)) {
                    setCipherSuites$okhttp((String[]) cipherSuites.clone());
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections");
        }

        @NotNull
        public final a tlsVersions(@NotNull String... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            if (getTls$okhttp()) {
                if (!(tlsVersions.length == 0)) {
                    setTlsVersions$okhttp((String[]) tlsVersions.clone());
                    return this;
                }
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections");
        }
    }
}
