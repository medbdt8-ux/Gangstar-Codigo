package com.instagram.common.viewpoint.core;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.extractor.ts.TsExtractor;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.12, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class AnonymousClass12 extends AbstractC14811g implements AnonymousClass78 {
    public static byte[] A0J;
    public static String[] A0K = {"77C8vP87Fd7b4BP9SQRJBzWPVk4TewQg", "oQ2qsKrmaNuyaLFB2ph9zkmGtpzAonXt", "MDqZPLCoXCzEQwxPxYtAKuxbh2tAcx1k", "aWPkhw6gWy0BTxYknUchyjQmABWF", "ais5GYfL5LR1KEYd6HRi1BBd2kmjCeGs", "pdewp8MC9mt7vaqV0Zkeu3U5mw150Zm9", "qv2CVs2gAdpJ8ZKBYAbfHfBiBdoePlCI", "lcPZgHPLbCISPmjsMn5qIGSBsvlpomMq"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public MediaFormat A06;
    public C3323qI A07;
    public InterfaceC16347h A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public final Context A0E;
    public final C16668o A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final InterfaceC16748z A0I;

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = bArrCopyOfRange[i13];
            if (A0K[3].length() != 28) {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[4] = "GcWDzLLiTAl0tD46XyRRBcNodd92JrSP";
            strArr[0] = "GhxldHXMoVDog6OAV5RKTarDpyl0kviC";
            bArrCopyOfRange[i13] = (byte) ((b10 - i12) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0J = new byte[]{-103, -79, -80, -75, -83, -113, -69, -80, -79, -81, -115, -63, -80, -75, -69, -98, -79, -70, -80, -79, -66, -79, -66, -77, -79, -68, -110, -73, -87, -89, -110, -59, -59, -57, -110, -56, -55, -57, -36, -38, -27, -69, -12, -4, -4, -12, -7, -14, -69, -1, -18, 4, -69, -15, -14, -16, -4, -15, -14, -1, -17, -17, -15, -69, -14, 0, -15, -69, -13, -12, -12, -13, -15, 2, -69, 2, 7, -2, -13, -51, -51, -49, -103, -32, -51, -34, -45, -47, -32, -103, -34, -47, -46, -103, -40, -47, -30, -47, -40, 7, 27, 10, 15, 21, -43, 24, 7, 29, 20, 25, 18, 31, 31, 22, 29, -34, 20, 32, 38, 31, 37, -85, -88, -75, -78, -81, -73, -88, -31, -34, -21, -24, -22, -27, -19, -34, -54, -66, -43, -118, -58, -53, -51, -46, -47, -118, -48, -58, -41, -62, -39, -43, -39, -47, -68, -65, -125, -80, 125, -125, 127, 125, -125, -127, -64, -62, -71, -65, -62, -71, -60, -55, -65, -83, -71, -68, -72, -79, 121, -66, -83, -64, -79, -27, -45, -33, -27, -25, -32, -39, -47, -68, -55, -58, -67, -61, -53, -68};
    }

    static {
        A09();
    }

    public AnonymousClass12(Context context, C2919jQ c2919jQ, MediaCodecRendererMetaParameters mediaCodecRendererMetaParameters, BT bt, A6 a62, boolean z10, boolean z11, boolean z12, Handler handler, InterfaceC16678p interfaceC16678p, C8R c8r, InterfaceC15333k... interfaceC15333kArr) {
        this(context, c2919jQ, mediaCodecRendererMetaParameters, bt, a62, z10, z11, z12, handler, interfaceC16678p, new C3204oM(c8r, interfaceC15333kArr));
    }

    public AnonymousClass12(Context context, C2919jQ c2919jQ, MediaCodecRendererMetaParameters mediaCodecRendererMetaParameters, BT bt, A6 a62, boolean z10, boolean z11, boolean z12, Handler handler, InterfaceC16678p interfaceC16678p, InterfaceC16748z interfaceC16748z) {
        super(1, c2919jQ, mediaCodecRendererMetaParameters, bt, a62, z10, false, 0, 0);
        this.A01 = 0;
        this.A02 = 0;
        this.A05 = 0L;
        this.A0E = context.getApplicationContext();
        this.A0I = interfaceC16748z;
        this.A0G = z11;
        this.A0H = z12;
        this.A0F = new C16668o(handler, interfaceC16678p);
        interfaceC16748z.AJV(new C3202oK(this));
        interfaceC16748z.AJQ(c2919jQ.A0D);
    }

    @MetaExoPlayerCustomization("Added in D36293647 for DRC")
    private int A00() {
        int i10 = this.A0z.A09;
        if (this.A0z.A0F) {
            int i11 = this.A0z.A03;
            int i12 = this.A0z.A04;
            int xHEAACEffectType = this.A0z.A05;
            return ContextAwareXHEAACDRCTypeUtil.A00(i11, i12, xHEAACEffectType);
        }
        return i10;
    }

    public static int A01(C3323qI c3323qI) {
        if (A07(99, 9, 101).equals(c3323qI.A0W)) {
            return c3323qI.A0C;
        }
        return 2;
    }

    private int A02(B3 b32, C3323qI c3323qI) {
        if (A07(38, 22, 76).equals(b32.A03) && C5C.A02 < 24) {
            int i10 = C5C.A02;
            String[] strArr = A0K;
            if (strArr[2].charAt(3) != strArr[7].charAt(3)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[2] = "s8yZpZp8nIrL7EQY3mPJ1kqCekDwsY6i";
            strArr2[7] = "yd2Z0BEEocl53iuZqAxtcOKT0DXRknsH";
            if (i10 != 23 || !C5C.A18(this.A0E)) {
                String[] strArr3 = A0K;
                if (strArr3[4].charAt(18) != strArr3[0].charAt(18)) {
                    throw new RuntimeException();
                }
                A0K[3] = "9QHOUbokymVnxuZO6z7rLJCC2XoG";
                return -1;
            }
        }
        int i11 = c3323qI.A0B;
        String[] strArr4 = A0K;
        if (strArr4[2].charAt(3) != strArr4[7].charAt(3)) {
            return i11;
        }
        String[] strArr5 = A0K;
        strArr5[2] = "bWiZaXhFQHkoAXZnJ4ncaGOlncM6vz1V";
        strArr5[7] = "kg6ZwO8ePPrkJPsuoAADu0ZS0U6OWo96";
        return i11;
    }

    private final int A03(B3 b32, C3323qI c3323qI, C3323qI[] c3323qIArr) {
        int maxInputSize = A02(b32, c3323qI);
        return maxInputSize;
    }

    private final MediaFormat A04(C3323qI c3323qI, String str, int i10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A07(150, 4, 43), str);
        mediaFormat.setInteger(A07(108, 13, 112), c3323qI.A06);
        mediaFormat.setInteger(A07(TsExtractor.TS_STREAM_TYPE_AC4, 11, 11), c3323qI.A0G);
        AbstractC15574i.A06(mediaFormat, c3323qI.A0X);
        AbstractC15574i.A04(mediaFormat, A07(Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 14, 28), i10);
        if (C5C.A02 >= 23) {
            String strA07 = A07(164, 8, 15);
            String[] strArr = A0K;
            if (strArr[4].charAt(18) != strArr[0].charAt(18)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[1] = "w8gjBPJzE632nZpBrlzwe1tLIvq8CsOY";
            strArr2[6] = "ag3DPBWcd6fSOrmBwunkDpt77Nl4HY4l";
            mediaFormat.setInteger(strA07, 0);
        }
        if (c3323qI.A0R != null && c3323qI.A0R.equals(A07(154, 10, 14)) && this.A0z.A0G) {
            mediaFormat.setInteger(A07(60, 19, 77), A00());
            mediaFormat.setInteger(A07(79, 20, 43), this.A0z.A0A);
        }
        return mediaFormat;
    }

    public static /* synthetic */ InterfaceC16347h A05(AnonymousClass12 anonymousClass12) {
        return null;
    }

    private void A08() {
        long jA7f = this.A0I.A7f(AAP());
        if (jA7f != Long.MIN_VALUE) {
            if (!this.A0A) {
                long j10 = this.A04;
                String[] strArr = A0K;
                if (strArr[2].charAt(3) != strArr[7].charAt(3)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0K;
                strArr2[4] = "nIJcPeFAtvuDBzBlXMRw0HpU2OMpTIMr";
                strArr2[0] = "dapTBdH8hqStbvnLCARUyCc0T0ChI3T8";
                jA7f = Math.max(j10, jA7f);
            }
            this.A04 = jA7f;
            this.A0A = false;
        }
    }

    private boolean A0A(C3323qI c3323qI) {
        String str = c3323qI.A0W;
        String mimeType = A07(99, 9, 101);
        if (!mimeType.equals(str)) {
            return this.A0I.AKN(c3323qI);
        }
        String[] strArr = A0K;
        if (strArr[2].charAt(3) != strArr[7].charAt(3)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0K;
        strArr2[4] = "mDVewdn3RvQYeqn2qaR7zJPFTyK9zqzw";
        strArr2[0] = "a0e3mP5dmYOn07QMhHRhkP7lbfukdIg9";
        return false;
    }

    public static boolean A0B(String str) {
        if (C5C.A02 < 24 && A07(23, 15, 35).equals(str)) {
            if (A07(183, 7, 49).equals(C5C.A05) && (C5C.A03.startsWith(A07(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 8, 22)) || C5C.A03.startsWith(A07(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 7, 2)) || C5C.A03.startsWith(A07(128, 8, 56)))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.AE
    public final void A1X() {
        super.A1X();
        this.A0I.AH0();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.AE
    public final void A1Y() {
        A08();
        this.A0I.pause();
        super.A1Y();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.AE
    public final void A1Z() {
        try {
            this.A0I.flush();
            try {
                super.A1Z();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.A1Z();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.AE
    public final void A1a(long j10, boolean z10) throws AD {
        super.A1a(j10, z10);
        if (this.A0C) {
            this.A0I.A6T();
        } else {
            this.A0I.flush();
        }
        this.A04 = j10;
        this.A09 = true;
        this.A0A = true;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.AE
    public final void A1b(boolean z10, boolean z11) throws AD {
        super.A1b(z10, z11);
        this.A0F.A08(this.A0h);
        if (A1V().A00) {
            this.A0I.A6M();
        } else {
            this.A0I.A5z();
        }
        this.A0I.AJg(A1W());
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final int A1g(B0 b02, B3 b32, C3323qI c3323qI, C3323qI c3323qI2) {
        if (this.A0z.A0O && A02(b32, c3323qI2) <= this.A00 && b32.A0U(c3323qI, c3323qI2, true) && c3323qI.A08 == 0 && c3323qI.A09 == 0 && c3323qI2.A08 == 0 && c3323qI2.A09 == 0) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A1h(com.instagram.common.viewpoint.core.BT r10, com.instagram.common.viewpoint.core.A6 r11, com.instagram.common.viewpoint.core.C3323qI r12) throws com.instagram.common.viewpoint.core.BX {
        /*
            r9 = this;
            java.lang.String r4 = r12.A0W
            boolean r0 = com.instagram.common.viewpoint.core.C3J.A0C(r4)
            r3 = 0
            if (r0 != 0) goto La
            return r3
        La:
            int r0 = com.instagram.common.viewpoint.core.C5C.A02
            r5 = 21
            if (r0 < r5) goto L29
            r8 = 32
        L12:
            boolean r7 = com.instagram.common.viewpoint.core.AbstractC14811g.A1G(r12)
            r6 = 4
            if (r7 == 0) goto L2b
            boolean r0 = r9.A0A(r12)
            if (r0 == 0) goto L2b
            com.facebook.ads.redexgen.X.B3 r0 = com.instagram.common.viewpoint.core.C1715Ba.A0I()
            if (r0 == 0) goto L2b
            r0 = r8 | 8
            r0 = r0 | r6
            return r0
        L29:
            r8 = 0
            goto L12
        L2b:
            r2 = 99
            r1 = 9
            r0 = 101(0x65, float:1.42E-43)
            java.lang.String r0 = A07(r2, r1, r0)
            boolean r0 = r0.equals(r4)
            r4 = 1
            if (r0 == 0) goto L48
            com.facebook.ads.redexgen.X.8z r2 = r9.A0I
            int r1 = r12.A06
            int r0 = r12.A0C
            boolean r0 = r2.AKP(r1, r0)
            if (r0 == 0) goto L53
        L48:
            com.facebook.ads.redexgen.X.8z r1 = r9.A0I
            int r0 = r12.A06
            r2 = 2
            boolean r0 = r1.AKP(r0, r2)
            if (r0 != 0) goto L54
        L53:
            return r4
        L54:
            java.util.List r1 = r9.A1l(r10, r12, r3)
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L63
            int r0 = com.instagram.common.viewpoint.core.AbstractC16357i.A00(r4)
            return r0
        L63:
            if (r7 != 0) goto L6a
            int r0 = com.instagram.common.viewpoint.core.AbstractC16357i.A00(r2)
            return r0
        L6a:
            java.lang.Object r4 = r1.get(r3)
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.AnonymousClass12.A0K
            r0 = 5
            r1 = r1[r0]
            r0 = 0
            char r1 = r1.charAt(r0)
            r0 = 112(0x70, float:1.57E-43)
            if (r1 == r0) goto L82
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L82:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.AnonymousClass12.A0K
            java.lang.String r1 = "n12bmxDOOVBzqYYOQBRjqp0moJyAYtSu"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "BaglFChNOdaklTSyUQRitIBwXJJTR14H"
            r0 = 0
            r2[r0] = r1
            com.facebook.ads.redexgen.X.B3 r4 = (com.instagram.common.viewpoint.core.B3) r4
            int r0 = com.instagram.common.viewpoint.core.C5C.A02
            if (r0 < r5) goto Lad
            int r0 = r12.A0G
            r1 = -1
            if (r0 == r1) goto La1
            int r0 = r12.A0G
            boolean r0 = r4.A0Q(r0)
            if (r0 == 0) goto Lae
        La1:
            int r0 = r12.A06
            if (r0 == r1) goto Lad
            int r0 = r12.A06
            boolean r0 = r4.A0P(r0)
            if (r0 == 0) goto Lae
        Lad:
            r3 = 1
        Lae:
            if (r3 == 0) goto Lbf
            boolean r0 = r4.A0T(r12)
            if (r0 == 0) goto Lbf
            r0 = 16
        Lb8:
            if (r3 == 0) goto Lbd
        Lba:
            r0 = r0 | r8
            r0 = r0 | r6
            return r0
        Lbd:
            r6 = 3
            goto Lba
        Lbf:
            r0 = 8
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.AnonymousClass12.A1h(com.facebook.ads.redexgen.X.BT, com.facebook.ads.redexgen.X.A6, com.facebook.ads.redexgen.X.qI):int");
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final List<B3> A1l(BT bt, C3323qI c3323qI, boolean z10) throws BX {
        B3 b3A0I;
        String mimeType = c3323qI.A0W;
        if (mimeType == null) {
            return Collections.emptyList();
        }
        if (A0A(c3323qI) && (b3A0I = C1715Ba.A0I()) != null) {
            List<B3> listSingletonList = Collections.singletonList(b3A0I);
            String[] strArr = A0K;
            if (strArr[1].charAt(15) != strArr[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[4] = "VH1rG9jH3WXhHTxnLXRxhYBKNNIMNlpD";
            strArr2[0] = "4dJInhYjvnfEcXSyIbRNEiIfORerumv3";
            return listSingletonList;
        }
        return Collections.unmodifiableList(bt.A7o(c3323qI.A0W, z10, false));
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final void A1o() throws AD {
        try {
            this.A0I.AH2();
        } catch (C16738y e10) {
            throw A1T(e10, e10.A01, e10.A02, 5002);
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final void A1s(C3323qI c3323qI) throws AD {
        super.A1s(c3323qI);
        this.A07 = c3323qI;
        this.A0F.A05(this.A07, null);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final void A1u(C3244p0 c3244p0) {
        if (this.A09 && !c3244p0.A04()) {
            if (Math.abs(c3244p0.A01 - this.A04) > 500000) {
                this.A04 = c3244p0.A01;
            }
            this.A09 = false;
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:22:0x0099 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1v(com.instagram.common.viewpoint.core.B0 r9, android.media.MediaFormat r10) throws com.instagram.common.viewpoint.core.AD {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.AnonymousClass12.A1v(com.facebook.ads.redexgen.X.B0, android.media.MediaFormat):void");
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final void A1w(B3 b32, B0 b02, C3323qI c3323qI, MediaCrypto mediaCrypto) {
        this.A00 = A03(b32, c3323qI, A1e());
        this.A0B = A0B(b32.A03);
        String str = b32.A02;
        String strA07 = A07(99, 9, 101);
        this.A0D = strA07.equals(str) && !strA07.equals(c3323qI.A0W);
        MediaFormat mediaFormatA04 = A04(c3323qI, b32.A01, this.A00);
        b02.A58(mediaFormatA04, null, mediaCrypto, 0, null);
        if (this.A0D) {
            this.A06 = mediaFormatA04;
            this.A06.setString(A07(150, 4, 43), c3323qI.A0W);
        } else {
            this.A06 = null;
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    @MetaExoPlayerCustomization("D45988204: [FBLite][Video] Add Codec Hooks for Logging")
    public final void A1x(String str) {
        this.A0F.A0F(str);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final void A1y(String str, long j10, long j11) {
        this.A0F.A0G(str, j10, j11);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    @MetaExoPlayerCustomization("Added in D6142814")
    public final boolean A22() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g
    public final boolean A23(long j10, long j11, B0 b02, ByteBuffer byteBuffer, int i10, int i11, long j12, boolean z10, boolean z11) throws AD {
        if (this.A0D) {
            int i12 = i11 & 2;
            if (A0K[3].length() != 28) {
                throw new RuntimeException();
            }
            String[] strArr = A0K;
            strArr[2] = "qFTZlqBsfbROWjHKIBaS9ttrRfnfHc6a";
            strArr[7] = "sZoZRvagNjZKK9rko7XS8oWwcuS8hqha";
            if (i12 != 0) {
                b02.AHi(i10, false);
                return true;
            }
        }
        if (z10) {
            b02.AHi(i10, false);
            if (A0K[5].charAt(0) != 'p') {
                String[] strArr2 = A0K;
                strArr2[4] = "i4U0xdeb2kJYTtTzacReJ5RV5axgIdhD";
                strArr2[0] = "rrPeATHc6C5SnSGUS9RZuIpTT0sGFjMh";
                this.A0h.A0B++;
                this.A0I.A9h();
                return true;
            }
            String[] strArr3 = A0K;
            strArr3[1] = "GzmR5b8Z6T6If0UBPoEMKvf6QjFSlvzk";
            strArr3[6] = "qLQdQ1juS6S8x5RB3mUlKTK412OZk0qd";
            this.A0h.A0B++;
            this.A0I.A9h();
            return true;
        }
        if (this.A0H && A01(this.A07) == 2 && i11 == 0 && this.A03 > 0 && byteBuffer.limit() - byteBuffer.position() >= 12) {
            int iPosition = byteBuffer.position();
            int iLimit = byteBuffer.limit();
            byteBuffer.position(10);
            short s10 = byteBuffer.getShort();
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            int i13 = this.A01;
            int iLimit2 = byteBuffer.limit();
            int originalPosition = byteBuffer.position();
            this.A01 = i13 + (iLimit2 - originalPosition);
            int i14 = this.A02;
            String[] strArr4 = A0K;
            String str = strArr4[4];
            String str2 = strArr4[0];
            int iCharAt = str.charAt(18);
            int originalPosition2 = str2.charAt(18);
            if (iCharAt != originalPosition2) {
                throw new RuntimeException();
            }
            String[] strArr5 = A0K;
            strArr5[1] = "MwudhWWmLfAHxFUBWVuNAQ0R1ppnonhu";
            strArr5[6] = "h4oByFchRKdWl7IBcc7CSq20vr2fgRzF";
            this.A02 = i14 + 1;
            long j13 = this.A05;
            int originalPosition3 = Math.abs((int) s10);
            this.A05 = j13 + ((long) originalPosition3);
            int i15 = this.A01;
            int originalPosition4 = this.A03;
            if (i15 >= originalPosition4 * 2) {
                this.A0F.A00((int) (this.A05 / ((long) this.A02)));
                this.A01 = 0;
                this.A02 = 0;
                this.A05 = 0L;
            }
        }
        if (this.A0G) {
            int iLimit3 = byteBuffer.limit();
            int originalPosition5 = byteBuffer.position();
            if (iLimit3 > originalPosition5) {
                int iPosition2 = byteBuffer.position();
                int iLimit4 = byteBuffer.limit();
                int originalPosition6 = iLimit4 - iPosition2;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(originalPosition6);
                byteBufferAllocate.put(byteBuffer);
                byteBufferAllocate.flip();
                byteBuffer.position(iPosition2);
                byteBuffer.limit(iLimit4);
                this.A0F.A0K(byteBufferAllocate.array(), j12 / 1000);
            }
        }
        try {
            if (!this.A0I.A9e(byteBuffer, j12, 1)) {
                return false;
            }
            b02.AHi(i10, false);
            this.A0h.A09++;
            return true;
        } catch (C16708t e10) {
            throw A1T(e10, this.A07, e10.A02, 5001);
        } catch (C16738y e11) {
            throw A1T(e11, this.A0g, e11.A02, 5002);
        }
    }

    public final void A26() {
        this.A0A = true;
    }

    @Override // com.instagram.common.viewpoint.core.AE, com.instagram.common.viewpoint.core.InterfaceC3232oo
    public final AnonymousClass78 A8T() {
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass78
    public final C3302px A8m() {
        return this.A0I.A8m();
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass78
    public final long A8p() {
        if (A9A() == 2) {
            A08();
        }
        long j10 = this.A04;
        String[] strArr = A0K;
        if (strArr[1].charAt(15) != strArr[6].charAt(15)) {
            throw new RuntimeException();
        }
        A0K[5] = "p6YKYNxicnjzLIFANgsfPKErY7h8fvSp";
        return j10;
    }

    @Override // com.instagram.common.viewpoint.core.AE, com.instagram.common.viewpoint.core.InterfaceC16297c
    public final void A9i(int i10, Object obj) throws AD {
        switch (i10) {
            case 2:
                this.A0I.setVolume(((Float) obj).floatValue());
                return;
            case 3:
                this.A0I.AJG((C3329qQ) obj);
                return;
            case 4:
            case 5:
            case 7:
            case 8:
            default:
                super.A9i(i10, obj);
                return;
            case 6:
                this.A0I.AJI((AnonymousClass21) obj);
                return;
            case 9:
                this.A0I.AJo(((Boolean) obj).booleanValue());
                return;
            case 10:
                this.A0I.AJH(((Integer) obj).intValue());
                return;
            case 11:
                this.A08 = null;
                return;
            case 12:
                if (C5C.A02 < 23) {
                    return;
                }
                InterfaceC16748z interfaceC16748z = this.A0I;
                if (A0K[3].length() != 28) {
                    throw new RuntimeException();
                }
                A0K[3] = "XCf3J2AEJJ1Zd2j3qAi6tezJ2mG7";
                C9S.A00(interfaceC16748z, obj);
                return;
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.InterfaceC3232oo
    public final boolean AAP() {
        return super.AAP() && this.A0I.AAP();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC14811g, com.instagram.common.viewpoint.core.InterfaceC3232oo
    public final boolean AAe() {
        if (!this.A0I.A9o()) {
            boolean zAAe = super.AAe();
            if (A0K[5].charAt(0) != 'p') {
                throw new RuntimeException();
            }
            A0K[3] = "YZui0KIXZR8KzjI1EkPC1GaIUT4y";
            if (!zAAe) {
                return false;
            }
        }
        return true;
    }

    @Override // com.instagram.common.viewpoint.core.AnonymousClass78
    public final void AJd(C3302px c3302px) {
        this.A0I.AJd(c3302px);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC3232oo, com.instagram.common.viewpoint.core.InterfaceC16427p
    public final String getName() {
        return A07(0, 23, 11);
    }
}
