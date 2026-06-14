package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f45629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f45630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f45631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f45632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f45633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    o f45634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    o f45635g;

    o() {
        this.f45629a = new byte[8192];
        this.f45633e = true;
        this.f45632d = false;
    }

    public final o a(o oVar) {
        oVar.f45635g = this;
        oVar.f45634f = this.f45634f;
        this.f45634f.f45635g = oVar;
        this.f45634f = oVar;
        return oVar;
    }

    @Nullable
    public final o b() {
        o oVar = this.f45634f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.f45635g;
        oVar3.f45634f = oVar;
        this.f45634f.f45635g = oVar3;
        this.f45634f = null;
        this.f45635g = null;
        return oVar2;
    }

    final o c() {
        this.f45632d = true;
        return new o(this.f45629a, this.f45630b, this.f45631c, true, false);
    }

    o(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.f45629a = bArr;
        this.f45630b = i10;
        this.f45631c = i11;
        this.f45632d = z10;
        this.f45633e = z11;
    }

    public final o a(int i10) {
        o oVarA;
        if (i10 > 0 && i10 <= this.f45631c - this.f45630b) {
            if (i10 >= 1024) {
                oVarA = c();
            } else {
                oVarA = p.a();
                System.arraycopy(this.f45629a, this.f45630b, oVarA.f45629a, 0, i10);
            }
            oVarA.f45631c = oVarA.f45630b + i10;
            this.f45630b += i10;
            this.f45635g.a(oVarA);
            return oVarA;
        }
        throw new IllegalArgumentException();
    }

    public final void a() {
        o oVar = this.f45635g;
        if (oVar != this) {
            if (oVar.f45633e) {
                int i10 = this.f45631c - this.f45630b;
                if (i10 > (8192 - oVar.f45631c) + (oVar.f45632d ? 0 : oVar.f45630b)) {
                    return;
                }
                a(oVar, i10);
                b();
                p.a(this);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    public final void a(o oVar, int i10) {
        if (oVar.f45633e) {
            int i11 = oVar.f45631c;
            int i12 = i11 + i10;
            if (i12 > 8192) {
                if (!oVar.f45632d) {
                    int i13 = oVar.f45630b;
                    if (i12 - i13 <= 8192) {
                        byte[] bArr = oVar.f45629a;
                        System.arraycopy(bArr, i13, bArr, 0, i11 - i13);
                        oVar.f45631c -= oVar.f45630b;
                        oVar.f45630b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f45629a, this.f45630b, oVar.f45629a, oVar.f45631c, i10);
            oVar.f45631c += i10;
            this.f45630b += i10;
            return;
        }
        throw new IllegalArgumentException();
    }
}
