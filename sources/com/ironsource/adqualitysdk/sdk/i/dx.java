package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class dx extends eb {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1882 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f1883 = {'[', ']'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1884 = -7949616019043757023L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1885 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb[] f1886;

    public dx(List<eb> list, dm dmVar) {
        super(dmVar);
        eb[] ebVarArr = new eb[list.size()];
        this.f1886 = ebVarArr;
        list.toArray(ebVarArr);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6704(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1883[i10 + i12]) ^ (((long) i12) * f1884)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r5 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.dx.f1885 = (r2 + 87) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.dx.class == r5.getClass()) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        return java.util.Arrays.equals(r4.f1886, ((com.ironsource.adqualitysdk.sdk.i.dx) r5).f1886);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r0 = (r0 + 77) % 128;
        com.ironsource.adqualitysdk.sdk.i.dx.f1882 = r0;
        r0 = r0 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        com.ironsource.adqualitysdk.sdk.i.dx.f1885 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if ((r0 % 2) == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dx.f1885
            int r1 = r0 + 97
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f1882 = r2
            int r1 = r1 % 2
            r3 = 0
            if (r1 == 0) goto L13
            r1 = 32
            int r1 = r1 / r3
            if (r4 != r5) goto L29
            goto L15
        L13:
            if (r4 != r5) goto L29
        L15:
            int r0 = r0 + 77
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f1882 = r0
            int r0 = r0 + 113
            int r5 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f1885 = r5
            int r0 = r0 % 2
            if (r0 == 0) goto L27
            r5 = 1
            return r5
        L27:
            r5 = 0
            throw r5
        L29:
            if (r5 == 0) goto L45
            int r2 = r2 + 87
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.dx.f1885 = r2
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dx> r1 = com.ironsource.adqualitysdk.sdk.i.dx.class
            if (r1 == r0) goto L3a
            goto L45
        L3a:
            com.ironsource.adqualitysdk.sdk.i.dx r5 = (com.ironsource.adqualitysdk.sdk.i.dx) r5
            com.ironsource.adqualitysdk.sdk.i.eb[] r0 = r4.f1886
            com.ironsource.adqualitysdk.sdk.i.eb[] r5 = r5.f1886
            boolean r5 = java.util.Arrays.equals(r0, r5)
            return r5
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dx.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i10 = f1882 + 57;
        f1885 = i10 % 128;
        if (i10 % 2 != 0) {
            return Arrays.hashCode(this.f1886);
        }
        Arrays.hashCode(this.f1886);
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6704(TextUtils.indexOf("", ""), (char) View.MeasureSpec.getSize(0), -ImageFormat.getBitsPerPixel(0)).intern());
        sb2.append(eb.m6730(this.f1886));
        sb2.append(m6704(1 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) TextUtils.getTrimmedLength(""), View.getDefaultSize(0, 0) + 1).intern());
        String string = sb2.toString();
        f1882 = (f1885 + 21) % 128;
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        ArrayList arrayList = new ArrayList();
        eb[] ebVarArr = this.f1886;
        int length = ebVarArr.length;
        f1882 = (f1885 + 85) % 128;
        int i10 = 0;
        while (i10 < length) {
            int i11 = f1885 + 57;
            f1882 = i11 % 128;
            if (i11 % 2 != 0) {
                arrayList.add(ebVarArr[i10].m6731(dsVar, cqVar).m6629());
                i10 += 97;
            } else {
                arrayList.add(ebVarArr[i10].m6731(dsVar, cqVar).m6629());
                i10++;
            }
        }
        return new dq(arrayList);
    }
}
