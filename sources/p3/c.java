package p3;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f81525c = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[][] f81526d = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[][] f81527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[][] f81528f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f81529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f81530b;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(e eVar, e eVar2) {
            return eVar.f() - eVar2.f();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        f81527e = iArr;
        iArr[0][32] = 1;
        for (int i10 = 65; i10 <= 90; i10++) {
            f81527e[0][i10] = i10 - 63;
        }
        f81527e[1][32] = 1;
        for (int i11 = 97; i11 <= 122; i11++) {
            f81527e[1][i11] = i11 - 95;
        }
        f81527e[2][32] = 1;
        for (int i12 = 48; i12 <= 57; i12++) {
            f81527e[2][i12] = i12 - 46;
        }
        int[] iArr2 = f81527e[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i13 = 0; i13 < 28; i13++) {
            f81527e[3][iArr3[i13]] = i13;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE};
        for (int i14 = 0; i14 < 31; i14++) {
            int i15 = iArr4[i14];
            if (i15 > 0) {
                f81527e[4][i15] = i14;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f81528f = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f81528f;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public c(byte[] bArr) {
        this.f81529a = bArr;
        this.f81530b = null;
    }

    private static Collection a(Iterable iterable) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    linkedList.addFirst(eVar);
                    break;
                }
                e eVar2 = (e) it2.next();
                if (eVar2.h(eVar)) {
                    break;
                }
                if (eVar.h(eVar2)) {
                    it2.remove();
                }
            }
        }
        return linkedList;
    }

    private void b(e eVar, int i10, Collection collection) {
        char c10 = (char) (this.f81529a[i10] & 255);
        boolean z10 = f81527e[eVar.g()][c10] > 0;
        e eVarD = null;
        for (int i11 = 0; i11 <= 4; i11++) {
            int i12 = f81527e[i11][c10];
            if (i12 > 0) {
                if (eVarD == null) {
                    eVarD = eVar.d(i10);
                }
                if (!z10 || i11 == eVar.g() || i11 == 2) {
                    collection.add(eVarD.i(i11, i12));
                }
                if (!z10 && f81528f[eVar.g()][i11] >= 0) {
                    collection.add(eVarD.j(i11, i12));
                }
            }
        }
        if (eVar.e() > 0 || f81527e[eVar.g()][c10] == 0) {
            collection.add(eVar.a(i10));
        }
    }

    private static void c(e eVar, int i10, int i11, Collection collection) {
        e eVarD = eVar.d(i10);
        collection.add(eVarD.i(4, i11));
        if (eVar.g() != 4) {
            collection.add(eVarD.j(4, i11));
        }
        if (i11 == 3 || i11 == 4) {
            collection.add(eVarD.i(2, 16 - i11).i(2, 1));
        }
        if (eVar.e() > 0) {
            collection.add(eVar.a(i10).a(i10 + 1));
        }
    }

    private Collection d(Iterable iterable, int i10) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b((e) it.next(), i10, linkedList);
        }
        return a(linkedList);
    }

    private static Collection e(Iterable iterable, int i10, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c((e) it.next(), i10, i11, linkedList);
        }
        return a(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r3.a encode() {
        /*
            r8 = this;
            p3.e r0 = p3.e.f81534f
            java.nio.charset.Charset r1 = r8.f81530b
            if (r1 == 0) goto L2e
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECI(r1)
            if (r1 == 0) goto L15
            int r1 = r1.getValue()
            p3.e r0 = r0.b(r1)
            goto L2e
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "No ECI code for character set "
            r1.append(r2)
            java.nio.charset.Charset r2 = r8.f81530b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L2e:
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        L34:
            byte[] r3 = r8.f81529a
            int r4 = r3.length
            if (r2 >= r4) goto L78
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L41
            r5 = r3[r4]
            goto L42
        L41:
            r5 = r1
        L42:
            r3 = r3[r2]
            r6 = 13
            if (r3 == r6) goto L64
            r6 = 44
            r7 = 32
            if (r3 == r6) goto L60
            r6 = 46
            if (r3 == r6) goto L5c
            r6 = 58
            if (r3 == r6) goto L58
        L56:
            r3 = r1
            goto L69
        L58:
            if (r5 != r7) goto L56
            r3 = 5
            goto L69
        L5c:
            if (r5 != r7) goto L56
            r3 = 3
            goto L69
        L60:
            if (r5 != r7) goto L56
            r3 = 4
            goto L69
        L64:
            r3 = 10
            if (r5 != r3) goto L56
            r3 = 2
        L69:
            if (r3 <= 0) goto L71
            java.util.Collection r0 = e(r0, r2, r3)
            r2 = r4
            goto L75
        L71:
            java.util.Collection r0 = r8.d(r0, r2)
        L75:
            int r2 = r2 + 1
            goto L34
        L78:
            p3.c$a r1 = new p3.c$a
            r1.<init>()
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            p3.e r0 = (p3.e) r0
            byte[] r1 = r8.f81529a
            r3.a r0 = r0.k(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.c.encode():r3.a");
    }

    public c(byte[] bArr, Charset charset) {
        this.f81529a = bArr;
        this.f81530b = charset;
    }
}
