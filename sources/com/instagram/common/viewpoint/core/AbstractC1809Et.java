package com.instagram.common.viewpoint.core;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class AbstractC1809Et {
    public static String[] A00 = {"94gd2lHaz6driogpt3Nl1tWsjXgriMxS", "VA5F17cuoV6wg6So0a0DluDefxsQAbFW", "BZfou2TK48MMfd1yJcRZTZ4JcnnWlmHT", "ilV1kn3efEuJyycOIV0UyN70TAMLymqY", "v19hT7CAJaCb1rntEZC2LQpyBVrX3IkZ", "rkpPVUKbY", "FKwb9S", "XsKsPoEAnPyrLBiotdeURrQ5Q46xoiIz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3278pY A01(C1804Eo c1804Eo, List<? extends InterfaceC1806Eq>[] listArr) {
        C2K c2k = new C2K();
        int i10 = 0;
        loop0: while (true) {
            boolean z10 = false;
            if (i10 >= c1804Eo.A02()) {
                C3153nW c3153nWA06 = c1804Eo.A06();
                for (int i11 = 0; i11 < c3153nWA06.A01; i11++) {
                    C3286pg c3286pgA05 = c3153nWA06.A05(i11);
                    int[] iArr = new int[c3286pgA05.A01];
                    Arrays.fill(iArr, 0);
                    c2k.A04(new C3279pZ(c3286pgA05, false, iArr, new boolean[c3286pgA05.A01]));
                }
                return new C3278pY(c2k.A05());
            }
            C3153nW c3153nWA07 = c1804Eo.A07(i10);
            List<? extends InterfaceC1806Eq> list = listArr[i10];
            int i12 = 0;
            while (i12 < c3153nWA07.A01) {
                C3286pg c3286pgA052 = c3153nWA07.A05(i12);
                int iA05 = c1804Eo.A05(i10, i12, z10);
                String[] strArr = A00;
                if (strArr[7].charAt(11) != strArr[0].charAt(11)) {
                    break loop0;
                }
                String[] strArr2 = A00;
                strArr2[7] = "wVGS7RX5kLdrLFKtRIe7uQsNtd1z6IxW";
                strArr2[0] = "7aERijPLyLRrdgSw5lQfoyda5cW2h3c0";
                boolean z11 = iA05 != 0;
                int[] iArr2 = new int[c3286pgA052.A01];
                boolean[] zArr = new boolean[c3286pgA052.A01];
                for (int i13 = 0; i13 < c3286pgA052.A01; i13++) {
                    iArr2[i13] = c1804Eo.A04(i10, i12, i13);
                    boolean z12 = false;
                    if (A00[5].length() != 9) {
                        break loop0;
                    }
                    String[] strArr3 = A00;
                    strArr3[2] = "3DHxmUKuGZITV4091m9MLUNqu1ZkNm0q";
                    strArr3[3] = "2BQZhu0LL1SbQMNt9wHOkoks63NLimX3";
                    int i14 = 0;
                    while (true) {
                        if (i14 < list.size()) {
                            InterfaceC1806Eq interfaceC1806Eq = list.get(i14);
                            if (interfaceC1806Eq.A9L().equals(c3286pgA052) && interfaceC1806Eq.AA6(i13) != -1) {
                                z12 = true;
                                break;
                            }
                            i14++;
                        }
                    }
                    zArr[i13] = z12;
                }
                c2k.A04(new C3279pZ(c3286pgA052, z11, iArr2, zArr));
                i12++;
                z10 = false;
            }
            i10++;
        }
        throw new RuntimeException();
    }

    public static C3278pY A00(C1804Eo c1804Eo, InterfaceC1806Eq[] interfaceC1806EqArr) {
        List listA01;
        List[] listArr = new List[interfaceC1806EqArr.length];
        for (int i10 = 0; i10 < interfaceC1806EqArr.length; i10++) {
            InterfaceC1806Eq interfaceC1806Eq = interfaceC1806EqArr[i10];
            if (interfaceC1806Eq != null) {
                listA01 = BP.A04(interfaceC1806Eq);
            } else {
                listA01 = MetaExoPlayerCustomizedCollections.A01();
            }
            listArr[i10] = listA01;
        }
        return A01(c1804Eo, listArr);
    }
}
