package com.instagram.common.viewpoint.core;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2886io implements OE {
    public static byte[] A05;
    public static String[] A06 = {"LqS4Vpkhy9E", "ge1EwIuJY0TovlYE8lSK4ibgoBpAWn9a", "g9aMV", "tM0yo6k6wg7fwB8A5Xyw1gAw", "QSFbFVun0ml7C8TY77Vqi1TYUccnWCEL", "t0vPMbYvCUeZJjWwsMbVoEbKc6G6LcPD", "iAyfyMUWIOpY9gjOpihEXzDIF", "NOfvqhzewpei8jQqPEPmMqHVwiKNDwof"};
    public AdError A00;
    public OD A01 = OD.A02;
    public OD A02 = OD.A02;
    public final AbstractC2883ik A03;
    public final C2763gi A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {125, 41, 50, 125, 12, 2, 123, 77, 87, 2, 65, 67, 76, 2, 65, 74, 67, 76, 69, 71, 2, 107, 76, 86, 71, 69, 80, 67, 86, 75, 77, 76, 2, 103, 80, 80, 77, 80, 2, 79, 77, 70, 71, 2, 64, 91, 2, 81, 71, 86, 86, 75, 76, 69, 2, 99, 70, 113, 71, 86, 86, 75, 76, 69, 81, 12, 81, 71, 86, 107, 76, 86, 71, 69, 80, 67, 86, 75, 77, 76, 103, 80, 80, 77, 80, 111, 77, 70, 71, 10, 11, 37, 33, 34, 22, 7, 10, 6, 13, 0, 6, 45, 6, 23, 20, 12, 17, 8, 65, 117, 104, 106, 39, 90, 127, 98, 99, 106, 45, 100, 99, 121, 104, 127, 99, 108, 97, 45, 121, 127, 108, 99, 126, 100, 121, 100, 98, 99, 35, 125, 108, 117, 106, 105, 103, 98, 46, 47, 121, 98, 101, 125, 34, 35, 120, 100, 109, 120, 44, 101, 127, 44, 109, 96, 126, 105, 109, 104, 117, 44, 64, 67, 77, 72, 69, 66, 75, 32, 44, 64, 67, 77, 72, 73, 72, 44, 99, 126, 44, 95, 68, 67, 91, 69, 66, 75, 123, 103, 110, 123, 47, 102, 124, 47, 110, 99, 125, 106, 110, 107, 118, 47, 92, 71, 64, 88, 70, 65, 72, 121, 101, 108, 121, 45, 100, 126, 45, 99, 98, 121, 45, 65, 66, 76, 73, 72, 73};
        String[] strArr = A06;
        if (strArr[1].charAt(28) == strArr[5].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[1] = "uHXyGv91YS5AZybwuzmh7pK9ZkTxCxly";
        strArr2[5] = "aSclBZwoH94XlBt4xX3FAXD0bzJVnGEs";
        A05 = bArr;
    }

    static {
        A01();
    }

    public C2886io(C2763gi c2763gi, AbstractC2883ik abstractC2883ik) {
        this.A04 = c2763gi;
        this.A03 = abstractC2883ik;
    }

    private void A02(OD od2, OD od3) {
        String strA00 = A00(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 26, 44);
        StringBuilder sb2 = new StringBuilder();
        String errorTitle = A00(108, 5, 38);
        StringBuilder sbAppend = sb2.append(errorTitle).append(od2);
        String errorTitle2 = A00(0, 4, 124);
        String string = sbAppend.append(errorTitle2).append(od3).toString();
        InterfaceC2174Tc interfaceC2174TcA08 = this.A04.A08();
        int i10 = AbstractC2175Td.A0e;
        C2176Te c2176Te = new C2176Te(strA00, string);
        String errorTitle3 = A00(139, 3, 61);
        interfaceC2174TcA08.ABC(errorTitle3, i10, c2176Te);
        String errorTitle4 = strA00 + ' ' + string;
        this.A04.A0F().ALA(errorTitle4);
    }

    private void A03(String str, String str2, boolean z10) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = OA.A00(this.A04);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(139, 3, 61);
        String strA002 = A00(91, 17, 66);
        if (!z10) {
            Log.e(strA002, str3);
            this.A04.A08().ABC(strA00, AbstractC2175Td.A0c, new C2176Te(str3));
            this.A04.A0F().AL9(str3);
            return;
        }
        switch (OC.A00[integrationErrorModeA00.ordinal()]) {
            case 1:
                String errorMessage = str3 + A00(4, 87, 3);
                throw new OF(errorMessage);
            case 2:
                this.A03.A08();
                this.A03.A0B(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A04.A0F().AL9(str3);
                Log.e(strA002, str3);
                this.A04.A08().ABC(strA00, AbstractC2175Td.A0c, new C2176Te(str3));
                break;
        }
        Log.e(strA002, str3);
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final boolean A6U() {
        boolean z10 = (this.A01 == OD.A02 || this.A01 == OD.A04) && this.A02 != OD.A07;
        if (z10) {
            this.A01 = OD.A06;
        } else {
            A03(A00(142, 6, 39), A00(154, 42, 45), false);
        }
        return !z10;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final boolean A6V() {
        if (this.A01 == OD.A04 && this.A00 != null && this.A00.getErrorCode() == 2008) {
            this.A04.A0F().AI5();
            this.A03.A0B(10, AdErrorType.AD_PRESENTATION_ERROR, null);
            return true;
        }
        OD od2 = this.A01;
        OD od3 = OD.A05;
        String[] strArr = A06;
        if (strArr[6].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[4] = "mF60z106z8KVykzxhCmjg96dV72kpnud";
        strArr2[7] = "JHGcNRxcSq72OhujKZnAiyvPQwA3qgql";
        boolean z10 = od2 == od3 && (this.A02 != OD.A07 || C2213Up.A0i(this.A04));
        if (z10) {
            this.A01 = OD.A02;
            this.A02 = OD.A07;
        } else {
            OD od4 = this.A01;
            OD od5 = OD.A05;
            String strA00 = A00(148, 6, 43);
            if (od4 != od5) {
                A03(strA00, A00(Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 18, 44), true);
            } else {
                A03(strA00, A00(196, 23, 46), false);
            }
        }
        return !z10;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final OD A6p() {
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final OD A6q() {
        return this.A02;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final void AAw() {
        this.A01 = OD.A06;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final void AJM(OD od2) {
        this.A01 = od2;
        this.A02 = od2;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final void AJR(AdError adError) {
        this.A01 = OD.A04;
        this.A02 = OD.A04;
        this.A00 = adError;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final void AJW() {
        if (this.A01 != OD.A06) {
            A02(this.A01, OD.A05);
        }
        OD od2 = OD.A05;
        String[] strArr = A06;
        if (strArr[4].charAt(13) == strArr[7].charAt(13)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[6] = "0CQ8O9HdNp0eBnIGd0pIqA2Cb";
        strArr2[2] = "A9QPt";
        this.A01 = od2;
    }

    @Override // com.instagram.common.viewpoint.core.OE
    public final void AJm() {
        if (this.A02 != OD.A07) {
            A02(this.A01, OD.A08);
        }
        this.A02 = OD.A08;
    }
}
