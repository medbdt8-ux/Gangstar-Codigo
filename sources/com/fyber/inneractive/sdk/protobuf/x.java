package com.fyber.inneractive.sdk.protobuf;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f18548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18551d = 0;

    public x(w wVar) {
        Charset charset = l1.f18453a;
        if (wVar == null) {
            throw new NullPointerException("input");
        }
        this.f18548a = wVar;
        wVar.f18537d = this;
    }

    public static void c(int i10) throws n1 {
        if ((i10 & 3) != 0) {
            throw new n1("Failed to parse the message.");
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final Object a(Class cls, h0 h0Var) throws m1 {
        b(3);
        return c(p2.f18476c.a(cls), h0Var);
    }

    public final void b(int i10) throws m1 {
        if ((this.f18549b & 7) == i10) {
            return;
        }
        int i11 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int d() throws m1 {
        b(0);
        return this.f18548a.k();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int e() {
        return this.f18549b;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final long f() throws m1 {
        b(0);
        return this.f18548a.v();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final long g() throws m1 {
        b(1);
        return this.f18548a.i();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final double h() throws m1 {
        b(1);
        return this.f18548a.f();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final boolean i() {
        int i10;
        if (this.f18548a.c() || (i10 = this.f18549b) == this.f18550c) {
            return false;
        }
        return this.f18548a.e(i10);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int j() throws m1 {
        b(0);
        return this.f18548a.p();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final float k() throws m1 {
        b(5);
        return this.f18548a.j();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final long l() throws m1 {
        b(0);
        return this.f18548a.q();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int m() throws m1 {
        b(5);
        return this.f18548a.n();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final String n() throws m1 {
        b(2);
        return this.f18548a.r();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final long o() throws m1 {
        b(0);
        return this.f18548a.l();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final String p() throws m1 {
        b(2);
        return this.f18548a.s();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int q() throws m1 {
        b(5);
        return this.f18548a.h();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final boolean r() throws m1 {
        b(0);
        return this.f18548a.d();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int s() {
        int i10 = this.f18551d;
        if (i10 != 0) {
            this.f18549b = i10;
            this.f18551d = 0;
        } else {
            this.f18549b = this.f18548a.t();
        }
        int i11 = this.f18549b;
        if (i11 == 0 || i11 == this.f18550c) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final long t() throws m1 {
        b(1);
        return this.f18548a.o();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void e(List list) throws n1 {
        int iT;
        int iT2;
        if (!(list instanceof a1)) {
            int i10 = this.f18549b & 7;
            if (i10 == 2) {
                int iU = this.f18548a.u();
                c(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    list.add(Integer.valueOf(this.f18548a.h()));
                } while (this.f18548a.b() < iB);
                return;
            }
            if (i10 != 5) {
                int i11 = n1.f18465a;
                throw new m1();
            }
            do {
                list.add(Integer.valueOf(this.f18548a.h()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        a1 a1Var = (a1) list;
        int i12 = this.f18549b & 7;
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            c(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                a1Var.c(this.f18548a.h());
            } while (this.f18548a.b() < iB2);
            return;
        }
        if (i12 != 5) {
            int i13 = n1.f18465a;
            throw new m1();
        }
        do {
            a1Var.c(this.f18548a.h());
            if (this.f18548a.c()) {
                return;
            } else {
                iT2 = this.f18548a.t();
            }
        } while (iT2 == this.f18549b);
        this.f18551d = iT2;
    }

    public static void d(int i10) throws n1 {
        if ((i10 & 7) != 0) {
            throw new n1("Failed to parse the message.");
        }
    }

    public final Object c(t2 t2Var, h0 h0Var) {
        int i10 = this.f18550c;
        this.f18550c = ((this.f18549b >>> 3) << 3) | 4;
        try {
            Object objA = t2Var.a();
            t2Var.a(objA, this, h0Var);
            t2Var.c(objA);
            if (this.f18549b == this.f18550c) {
                return objA;
            }
            throw new n1("Failed to parse the message.");
        } finally {
            this.f18550c = i10;
        }
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void f(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof a1) {
            a1 a1Var = (a1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 2) {
                int iU = this.f18548a.u();
                c(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    a1Var.c(this.f18548a.n());
                } while (this.f18548a.b() < iB);
                return;
            }
            if (i10 == 5) {
                do {
                    a1Var.c(this.f18548a.n());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            c(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                list.add(Integer.valueOf(this.f18548a.n()));
            } while (this.f18548a.b() < iB2);
            return;
        }
        if (i12 == 5) {
            do {
                list.add(Integer.valueOf(this.f18548a.n()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void g(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof u1) {
            u1 u1Var = (u1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    u1Var.a(this.f18548a.q());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    u1Var.a(this.f18548a.q());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Long.valueOf(this.f18548a.q()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Long.valueOf(this.f18548a.q()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void h(List list) throws m1 {
        int iT;
        if ((this.f18549b & 7) == 2) {
            do {
                b(2);
                list.add(this.f18548a.e());
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        int i10 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void i(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof a1) {
            a1 a1Var = (a1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    a1Var.c(this.f18548a.u());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    a1Var.c(this.f18548a.u());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Integer.valueOf(this.f18548a.u()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Integer.valueOf(this.f18548a.u()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void j(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof d0) {
            d0 d0Var = (d0) list;
            int i10 = this.f18549b & 7;
            if (i10 == 1) {
                do {
                    d0Var.a(this.f18548a.f());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iU = this.f18548a.u();
                d(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    d0Var.a(this.f18548a.f());
                } while (this.f18548a.b() < iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 1) {
            do {
                list.add(Double.valueOf(this.f18548a.f()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            d(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                list.add(Double.valueOf(this.f18548a.f()));
            } while (this.f18548a.b() < iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void k(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof u1) {
            u1 u1Var = (u1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    u1Var.a(this.f18548a.l());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    u1Var.a(this.f18548a.l());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Long.valueOf(this.f18548a.l()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Long.valueOf(this.f18548a.l()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void l(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof j) {
            j jVar = (j) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    jVar.a(this.f18548a.d());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    jVar.a(this.f18548a.d());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Boolean.valueOf(this.f18548a.d()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Boolean.valueOf(this.f18548a.d()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void m(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof u1) {
            u1 u1Var = (u1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 1) {
                do {
                    u1Var.a(this.f18548a.o());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iU = this.f18548a.u();
                d(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    u1Var.a(this.f18548a.o());
                } while (this.f18548a.b() < iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 1) {
            do {
                list.add(Long.valueOf(this.f18548a.o()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            d(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                list.add(Long.valueOf(this.f18548a.o()));
            } while (this.f18548a.b() < iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void n(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof u1) {
            u1 u1Var = (u1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 1) {
                do {
                    u1Var.a(this.f18548a.i());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iU = this.f18548a.u();
                d(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    u1Var.a(this.f18548a.i());
                } while (this.f18548a.b() < iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 1) {
            do {
                list.add(Long.valueOf(this.f18548a.i()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            d(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                list.add(Long.valueOf(this.f18548a.i()));
            } while (this.f18548a.b() < iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void o(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof a1) {
            a1 a1Var = (a1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    a1Var.c(this.f18548a.k());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    a1Var.c(this.f18548a.k());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Integer.valueOf(this.f18548a.k()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Integer.valueOf(this.f18548a.k()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void p(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof a1) {
            a1 a1Var = (a1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    a1Var.c(this.f18548a.g());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    a1Var.c(this.f18548a.g());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Integer.valueOf(this.f18548a.g()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Integer.valueOf(this.f18548a.g()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void q(List list) throws m1 {
        a(list, false);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final Object a(t2 t2Var, h0 h0Var) throws m1 {
        b(3);
        return c(t2Var, h0Var);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final Object b(Class cls, h0 h0Var) throws m1 {
        b(2);
        return d(p2.f18476c.a(cls), h0Var);
    }

    public final Object d(t2 t2Var, h0 h0Var) throws n1 {
        int iU = this.f18548a.u();
        w wVar = this.f18548a;
        if (wVar.f18534a < wVar.f18535b) {
            int iD = wVar.d(iU);
            Object objA = t2Var.a();
            this.f18548a.f18534a++;
            t2Var.a(objA, this, h0Var);
            t2Var.c(objA);
            this.f18548a.a(0);
            r5.f18534a--;
            this.f18548a.c(iD);
            return objA;
        }
        throw new n1("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final s a() throws m1 {
        b(2);
        return this.f18548a.e();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void a(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof u1) {
            u1 u1Var = (u1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    u1Var.a(this.f18548a.v());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    u1Var.a(this.f18548a.v());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Long.valueOf(this.f18548a.v()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Long.valueOf(this.f18548a.v()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final Object b(t2 t2Var, h0 h0Var) throws m1 {
        b(2);
        return d(t2Var, h0Var);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int b() throws m1 {
        b(0);
        return this.f18548a.g();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void b(List list) throws m1 {
        a(list, true);
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void b(List list, t2 t2Var, h0 h0Var) throws m1 {
        int iT;
        int i10 = this.f18549b;
        if ((i10 & 7) == 2) {
            do {
                list.add(d(t2Var, h0Var));
                if (this.f18548a.c() || this.f18551d != 0) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == i10);
            this.f18551d = iT;
            return;
        }
        int i11 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final int c() throws m1 {
        b(0);
        return this.f18548a.u();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void c(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof a1) {
            a1 a1Var = (a1) list;
            int i10 = this.f18549b & 7;
            if (i10 == 0) {
                do {
                    a1Var.c(this.f18548a.p());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            if (i10 == 2) {
                int iB = this.f18548a.b() + this.f18548a.u();
                do {
                    a1Var.c(this.f18548a.p());
                } while (this.f18548a.b() < iB);
                a(iB);
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 0) {
            do {
                list.add(Integer.valueOf(this.f18548a.p()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        if (i12 == 2) {
            int iB2 = this.f18548a.b() + this.f18548a.u();
            do {
                list.add(Integer.valueOf(this.f18548a.p()));
            } while (this.f18548a.b() < iB2);
            a(iB2);
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void d(List list) throws n1 {
        int iT;
        int iT2;
        if (list instanceof q0) {
            q0 q0Var = (q0) list;
            int i10 = this.f18549b & 7;
            if (i10 == 2) {
                int iU = this.f18548a.u();
                c(iU);
                int iB = this.f18548a.b() + iU;
                do {
                    q0Var.a(this.f18548a.j());
                } while (this.f18548a.b() < iB);
                return;
            }
            if (i10 == 5) {
                do {
                    q0Var.a(this.f18548a.j());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            int i11 = n1.f18465a;
            throw new m1();
        }
        int i12 = this.f18549b & 7;
        if (i12 == 2) {
            int iU2 = this.f18548a.u();
            c(iU2);
            int iB2 = this.f18548a.b() + iU2;
            do {
                list.add(Float.valueOf(this.f18548a.j()));
            } while (this.f18548a.b() < iB2);
            return;
        }
        if (i12 == 5) {
            do {
                list.add(Float.valueOf(this.f18548a.j()));
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        int i13 = n1.f18465a;
        throw new m1();
    }

    public final void a(List list, boolean z10) throws m1 {
        String strR;
        int iT;
        int iT2;
        if ((this.f18549b & 7) == 2) {
            if ((list instanceof q1) && !z10) {
                q1 q1Var = (q1) list;
                do {
                    b(2);
                    q1Var.a(this.f18548a.e());
                    if (this.f18548a.c()) {
                        return;
                    } else {
                        iT2 = this.f18548a.t();
                    }
                } while (iT2 == this.f18549b);
                this.f18551d = iT2;
                return;
            }
            do {
                if (z10) {
                    b(2);
                    strR = this.f18548a.s();
                } else {
                    b(2);
                    strR = this.f18548a.r();
                }
                list.add(strR);
                if (this.f18548a.c()) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == this.f18549b);
            this.f18551d = iT;
            return;
        }
        int i10 = n1.f18465a;
        throw new m1();
    }

    @Override // com.fyber.inneractive.sdk.protobuf.s2
    public final void a(List list, t2 t2Var, h0 h0Var) throws m1 {
        int iT;
        int i10 = this.f18549b;
        if ((i10 & 7) == 3) {
            do {
                list.add(c(t2Var, h0Var));
                if (this.f18548a.c() || this.f18551d != 0) {
                    return;
                } else {
                    iT = this.f18548a.t();
                }
            } while (iT == i10);
            this.f18551d = iT;
            return;
        }
        int i11 = n1.f18465a;
        throw new m1();
    }

    public final void a(int i10) throws n1 {
        if (this.f18548a.b() != i10) {
            throw new n1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
