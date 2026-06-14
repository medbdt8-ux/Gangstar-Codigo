package com.tapjoy.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final u f53438n = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringReader f53440b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f53446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f53447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f53449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f53450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f53451m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f53439a = new j0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char[] f53441c = new char[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53442d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53443e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53444f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f53445g = 1;

    public v(StringReader stringReader) {
        ArrayList arrayList = new ArrayList();
        this.f53446h = arrayList;
        arrayList.add(w.f53459f);
        this.f53440b = stringReader;
    }

    public final void a(int i10) {
        e();
        if (this.f53447i == i10) {
            e();
            this.f53447i = 0;
            this.f53449k = null;
            this.f53448j = null;
            return;
        }
        throw new IllegalStateException("Expected " + x.a(i10) + " but was " + x.a(e()));
    }

    public final int b(boolean z10) throws b0, EOFException {
        if (!z10) {
            int iC = c();
            if (iC != 44 && iC != 59) {
                if (iC != 125) {
                    a("Unterminated object");
                    throw null;
                }
                this.f53447i = 4;
                return 4;
            }
        } else {
            if (c() == 125) {
                this.f53447i = 4;
                return 4;
            }
            this.f53442d--;
        }
        int iC2 = c();
        if (iC2 != 34) {
            if (iC2 != 39) {
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
            a("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
        this.f53448j = a((char) iC2);
        w wVar = w.f53457d;
        this.f53446h.set(r0.size() - 1, wVar);
        this.f53447i = 5;
        return 5;
    }

    public final int c() throws b0, EOFException {
        while (true) {
            if (this.f53442d >= this.f53443e && !b(1)) {
                throw new EOFException("End of input");
            }
            char[] cArr = this.f53441c;
            int i10 = this.f53442d;
            int i11 = i10 + 1;
            this.f53442d = i11;
            char c10 = cArr[i10];
            if (c10 != '\t' && c10 != '\n' && c10 != '\r' && c10 != ' ') {
                if (c10 == '#') {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (c10 != '/' || (i11 == this.f53443e && !b(1))) {
                    return c10;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f53449k = null;
        this.f53447i = 0;
        this.f53446h.clear();
        this.f53446h.add(w.f53461h);
        this.f53440b.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006b, code lost:
    
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d() throws com.tapjoy.internal.b0, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.v.d():int");
    }

    public final int e() {
        int i10 = this.f53447i;
        if (i10 != 0) {
            return i10;
        }
        ArrayList arrayList = this.f53446h;
        switch ((w) arrayList.get(arrayList.size() - 1)) {
            case f53454a:
                return a(true);
            case f53455b:
                return a(false);
            case f53456c:
                return b(true);
            case f53457d:
                int iC = c();
                if (iC == 58) {
                    w wVar = w.f53458e;
                    ArrayList arrayList2 = this.f53446h;
                    arrayList2.set(arrayList2.size() - 1, wVar);
                    return d();
                }
                if (iC != 61) {
                    a("Expected ':'");
                    throw null;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            case f53458e:
                return b(false);
            case f53459f:
                w wVar2 = w.f53460g;
                ArrayList arrayList3 = this.f53446h;
                arrayList3.set(arrayList3.size() - 1, wVar2);
                int iD = d();
                int i11 = this.f53447i;
                if (i11 == 1 || i11 == 3) {
                    return iD;
                }
                throw new IOException("Expected JSON document to start with '[' or '{' but was ".concat(x.a(this.f53447i)));
            case f53460g:
                try {
                    d();
                    a("Expected EOF");
                    throw null;
                } catch (EOFException unused) {
                    this.f53447i = 10;
                    return 10;
                }
            case f53461h:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(v.class.getSimpleName());
        sb2.append(" near ");
        StringBuilder sb3 = new StringBuilder();
        int iMin = Math.min(this.f53442d, 20);
        sb3.append(this.f53441c, this.f53442d - iMin, iMin);
        sb3.append(this.f53441c, this.f53442d, Math.min(this.f53443e - this.f53442d, 20));
        sb2.append((Object) sb3);
        return sb2.toString();
    }

    public final int a(boolean z10) throws b0, EOFException {
        if (z10) {
            w wVar = w.f53455b;
            this.f53446h.set(r7.size() - 1, wVar);
        } else {
            int iC = c();
            if (iC != 44) {
                if (iC == 59) {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (iC == 93) {
                    this.f53447i = 2;
                    return 2;
                }
                a("Unterminated array");
                throw null;
            }
        }
        int iC2 = c();
        if (iC2 != 44 && iC2 != 59) {
            if (iC2 != 93) {
                this.f53442d--;
                return d();
            }
            if (z10) {
                this.f53447i = 2;
                return 2;
            }
        }
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final boolean b(int i10) throws IOException {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        while (true) {
            i11 = this.f53442d;
            if (i14 >= i11) {
                break;
            }
            if (this.f53441c[i14] == '\n') {
                this.f53444f++;
                this.f53445g = 1;
            } else {
                this.f53445g++;
            }
            i14++;
        }
        int i15 = this.f53443e;
        if (i15 != i11) {
            int i16 = i15 - i11;
            this.f53443e = i16;
            char[] cArr = this.f53441c;
            System.arraycopy(cArr, i11, cArr, 0, i16);
        } else {
            this.f53443e = 0;
        }
        this.f53442d = 0;
        do {
            StringReader stringReader = this.f53440b;
            char[] cArr2 = this.f53441c;
            int i17 = this.f53443e;
            int i18 = stringReader.read(cArr2, i17, cArr2.length - i17);
            if (i18 == -1) {
                return false;
            }
            i12 = this.f53443e + i18;
            this.f53443e = i12;
            if (this.f53444f == 1 && (i13 = this.f53445g) == 1 && i12 > 0 && this.f53441c[0] == 65279) {
                this.f53442d++;
                this.f53445g = i13 - 1;
            }
        } while (i12 < i10);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b2, code lost:
    
        if (r1 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b4, code lost:
    
        r1 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
    
        r1.append(r7.f53441c, r2, r7.f53442d - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(char r8) throws com.tapjoy.internal.b0 {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.v.a(char):java.lang.String");
    }

    public final void a(String str) throws b0 {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" at line ");
        int i10 = this.f53444f;
        for (int i11 = 0; i11 < this.f53442d; i11++) {
            if (this.f53441c[i11] == '\n') {
                i10++;
            }
        }
        sb2.append(i10);
        sb2.append(" column ");
        int i12 = this.f53445g;
        for (int i13 = 0; i13 < this.f53442d; i13++) {
            i12 = this.f53441c[i13] == '\n' ? 1 : i12 + 1;
        }
        sb2.append(i12);
        throw new b0(sb2.toString());
    }
}
