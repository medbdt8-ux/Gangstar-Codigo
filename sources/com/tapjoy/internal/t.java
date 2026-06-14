package com.tapjoy.internal;

import java.io.Closeable;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t implements Closeable {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        r1.a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedHashMap a() {
        /*
            r5 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1 = r5
            com.tapjoy.internal.v r1 = (com.tapjoy.internal.v) r1
            r2 = 3
            r1.a(r2)
        Lc:
            r1.e()
            int r2 = r1.f53447i
            r3 = 4
            if (r2 == r3) goto L48
            r4 = 2
            if (r2 == r4) goto L48
            r1.e()
            int r2 = r1.f53447i
            r3 = 5
            if (r2 != r3) goto L34
            java.lang.String r2 = r1.f53448j
            r1.e()
            r3 = 0
            r1.f53447i = r3
            r3 = 0
            r1.f53449k = r3
            r1.f53448j = r3
            java.lang.Object r3 = r5.b()
            r0.put(r2, r3)
            goto Lc
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            int r1 = r1.e()
            java.lang.String r1 = com.tapjoy.internal.x.a(r1)
            java.lang.String r2 = "Expected a name but was "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L48:
            r1.a(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.t.a():java.util.LinkedHashMap");
    }

    public final Object b() {
        v vVar = (v) this;
        int iE = vVar.e();
        int iA = y.a(iE);
        if (iA == 0) {
            LinkedList linkedList = new LinkedList();
            vVar.a(1);
            while (true) {
                vVar.e();
                int i10 = vVar.f53447i;
                if (i10 == 4 || i10 == 2) {
                    break;
                }
                linkedList.add(b());
            }
            vVar.a(2);
            return linkedList;
        }
        if (iA == 2) {
            return a();
        }
        if (iA == 5) {
            vVar.e();
            int i11 = vVar.f53447i;
            if (i11 != 6 && i11 != 7) {
                throw new IllegalStateException("Expected a string but was ".concat(x.a(vVar.e())));
            }
            String str = vVar.f53449k;
            vVar.e();
            vVar.f53447i = 0;
            vVar.f53449k = null;
            vVar.f53448j = null;
            return str;
        }
        if (iA == 6) {
            vVar.e();
            int i12 = vVar.f53447i;
            if (i12 != 6 && i12 != 7) {
                throw new IllegalStateException("Expected a string but was ".concat(x.a(vVar.e())));
            }
            String str2 = vVar.f53449k;
            vVar.e();
            vVar.f53447i = 0;
            vVar.f53449k = null;
            vVar.f53448j = null;
            return new i0(str2);
        }
        if (iA == 7) {
            vVar.e();
            if (vVar.f53447i != 8) {
                throw new IllegalStateException("Expected a boolean but was ".concat(x.a(vVar.f53447i)));
            }
            boolean z10 = vVar.f53449k == "true";
            vVar.e();
            vVar.f53447i = 0;
            vVar.f53449k = null;
            vVar.f53448j = null;
            return Boolean.valueOf(z10);
        }
        if (iA != 8) {
            throw new IllegalStateException("Expected a value but was ".concat(x.a(iE)));
        }
        vVar.e();
        if (vVar.f53447i != 9) {
            throw new IllegalStateException("Expected null but was ".concat(x.a(vVar.f53447i)));
        }
        vVar.e();
        vVar.f53447i = 0;
        vVar.f53449k = null;
        vVar.f53448j = null;
        return null;
    }
}
