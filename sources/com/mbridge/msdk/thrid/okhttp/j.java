package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g[] f45423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g[] f45424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f45425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f45426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j f45427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j f45428j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f45429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f45430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String[] f45431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String[] f45432d;

    static {
        g gVar = g.f45024n1;
        g gVar2 = g.f45027o1;
        g gVar3 = g.f45030p1;
        g gVar4 = g.f45033q1;
        g gVar5 = g.f45036r1;
        g gVar6 = g.Z0;
        g gVar7 = g.f44994d1;
        g gVar8 = g.f44985a1;
        g gVar9 = g.f44997e1;
        g gVar10 = g.f45015k1;
        g gVar11 = g.f45012j1;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11};
        f45423e = gVarArr;
        g[] gVarArr2 = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, g.K0, g.L0, g.f45008i0, g.f45011j0, g.G, g.K, g.f45013k};
        f45424f = gVarArr2;
        a aVarA = new a(true).a(gVarArr);
        d0 d0Var = d0.TLS_1_3;
        d0 d0Var2 = d0.TLS_1_2;
        f45425g = aVarA.a(d0Var, d0Var2).a(true).a();
        a aVarA2 = new a(true).a(gVarArr2);
        d0 d0Var3 = d0.TLS_1_1;
        d0 d0Var4 = d0.TLS_1_0;
        f45426h = aVarA2.a(d0Var, d0Var2, d0Var3, d0Var4).a(true).a();
        f45427i = new a(true).a(gVarArr2).a(d0Var4).a(true).a();
        f45428j = new a(false).a();
    }

    j(a aVar) {
        this.f45429a = aVar.f45433a;
        this.f45431c = aVar.f45434b;
        this.f45432d = aVar.f45435c;
        this.f45430b = aVar.f45436d;
    }

    public List<g> a() {
        String[] strArr = this.f45431c;
        if (strArr != null) {
            return g.a(strArr);
        }
        return null;
    }

    public boolean b() {
        return this.f45429a;
    }

    public boolean c() {
        return this.f45430b;
    }

    public List<d0> d() {
        String[] strArr = this.f45432d;
        if (strArr != null) {
            return d0.a(strArr);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        j jVar = (j) obj;
        boolean z10 = this.f45429a;
        if (z10 != jVar.f45429a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f45431c, jVar.f45431c) && Arrays.equals(this.f45432d, jVar.f45432d) && this.f45430b == jVar.f45430b);
    }

    public int hashCode() {
        if (this.f45429a) {
            return ((((Arrays.hashCode(this.f45431c) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.f45432d)) * 31) + (!this.f45430b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f45429a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f45431c != null ? a().toString() : "[all enabled]") + ", tlsVersions=" + (this.f45432d != null ? d().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f45430b + ")";
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f45433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String[] f45434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String[] f45435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f45436d;

        a(boolean z10) {
            this.f45433a = z10;
        }

        public a a(g... gVarArr) {
            if (!this.f45433a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[gVarArr.length];
            for (int i10 = 0; i10 < gVarArr.length; i10++) {
                strArr[i10] = gVarArr[i10].f45053a;
            }
            return a(strArr);
        }

        public a b(String... strArr) {
            if (!this.f45433a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f45435c = (String[]) strArr.clone();
            return this;
        }

        public a(j jVar) {
            this.f45433a = jVar.f45429a;
            this.f45434b = jVar.f45431c;
            this.f45435c = jVar.f45432d;
            this.f45436d = jVar.f45430b;
        }

        public a a(String... strArr) {
            if (this.f45433a) {
                if (strArr.length != 0) {
                    this.f45434b = (String[]) strArr.clone();
                    return this;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a a(d0... d0VarArr) {
            if (this.f45433a) {
                String[] strArr = new String[d0VarArr.length];
                for (int i10 = 0; i10 < d0VarArr.length; i10++) {
                    strArr[i10] = d0VarArr[i10].f44975a;
                }
                return b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean z10) {
            if (this.f45433a) {
                this.f45436d = z10;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public j a() {
            return new j(this);
        }
    }

    private j b(SSLSocket sSLSocket, boolean z10) {
        String[] strArrA = this.f45431c != null ? com.mbridge.msdk.thrid.okhttp.internal.c.a(g.f44986b, sSLSocket.getEnabledCipherSuites(), this.f45431c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrA2 = this.f45432d != null ? com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.f45081q, sSLSocket.getEnabledProtocols(), this.f45432d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iA = com.mbridge.msdk.thrid.okhttp.internal.c.a(g.f44986b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z10 && iA != -1) {
            strArrA = com.mbridge.msdk.thrid.okhttp.internal.c.a(strArrA, supportedCipherSuites[iA]);
        }
        return new a(this).a(strArrA).b(strArrA2).a();
    }

    void a(SSLSocket sSLSocket, boolean z10) {
        j jVarB = b(sSLSocket, z10);
        String[] strArr = jVarB.f45432d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = jVarB.f45431c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f45429a) {
            return false;
        }
        String[] strArr = this.f45432d;
        if (strArr != null && !com.mbridge.msdk.thrid.okhttp.internal.c.b(com.mbridge.msdk.thrid.okhttp.internal.c.f45081q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f45431c;
        return strArr2 == null || com.mbridge.msdk.thrid.okhttp.internal.c.b(g.f44986b, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
