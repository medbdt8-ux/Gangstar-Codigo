package com.instagram.common.viewpoint.core;

import java.io.EOFException;
import java.io.IOException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class HB {
    public static String[] A00 = {"", "JBqvX3ouZOOCqox6TCkHsUUnq79xKaTL", "x", "BIUpfUNI3eVa3mY8ect95XlwPu2Ofuw", "eTPSYv4hujFcnfJKGeeHsnhQxUvQ5rkD", "uOymuGwhHDkcqDuJ17", "MFseKYUy643KM5DvrPXxmzbMJL0nMbh3", "ti0zz4"};

    public static int A00(InterfaceC3114ms interfaceC3114ms, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int totalBytesPeeked = i11 - i12;
            int iAGs = interfaceC3114ms.AGs(bArr, i10 + i12, totalBytesPeeked);
            String[] strArr = A00;
            String str = strArr[1];
            String str2 = strArr[4];
            int iCharAt = str.charAt(19);
            int totalBytesPeeked2 = str2.charAt(19);
            if (iCharAt != totalBytesPeeked2) {
                throw new RuntimeException();
            }
            A00[6] = "xnIrdLQGczxEK23FHKuSo6llrjoojLCP";
            if (iAGs == -1) {
                break;
            }
            i12 += iAGs;
        }
        return i12;
    }

    @Pure
    public static void A01(boolean z10, String str) throws C3K {
        if (z10) {
        } else {
            throw C3K.A01(str, null);
        }
    }

    public static boolean A02(InterfaceC3114ms interfaceC3114ms, int i10) throws IOException {
        try {
            interfaceC3114ms.AK3(i10);
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[3] = "SfDhdqvr0QmEID8ZIpBFjoMfbavps9";
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean A03(InterfaceC3114ms interfaceC3114ms, byte[] bArr, int i10, int i11) throws IOException {
        try {
            interfaceC3114ms.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            if (A00[0].length() != 0) {
                throw new RuntimeException();
            }
            A00[6] = "fFP2kzBTuIshDEJva9vOOxjFjEDNGXev";
            return false;
        }
    }

    public static boolean A04(InterfaceC3114ms interfaceC3114ms, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return interfaceC3114ms.AGu(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (!z10) {
                throw e10;
            }
            if (A00[3].length() == 20) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[7] = "24rmiB";
            strArr[5] = "kHyj46IkHv9Sbvkaop";
            return false;
        }
    }
}
