package com.ironsource.adqualitysdk.sdk.i;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ix {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2609 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f2610 = {'\'', 'Y', 'l', 'u', 's', 'p', 'n', '\\', 'W', 'g', 'g', 'd', 'f', 'k', '2', 'd', 'd', 'f', 'o', 'r', 'p', 'q', 'H', 'J', 'q', 'n', 'G', 'B', 'k', 'k', 'n', 'K', 'I', 'k', 'h', 'h', 'i', 'g', 'T', 'V', 'l', 'p', 'n', 'o', 'q', 'l', 'k', 'I', 'I', 'p', 'G', '6', 'O', 'S', ':', 'I', 'k', 'f', 'n', 'n', 'g', 'B', 'J', 's', 'l', 'm', 's', 'k', 'k', 'I', 'F', 'n', 'q', 's', 't', 'l', 'A', 'J', 's', 'q', 'o', 'H', 'G', 'q', 'J', 'B', 'h', 'g', 'a', 'g', 'a', '7', 'r', 's', 'i', 'l', 't', 'n', 'm', 'I', 'I', 'j', 'l', 'K', 'I', 'k', 'f', 'd', 'g', 'g', 'W', '\\', 'n', 'p', 's', 'u', 'l', 'Y', '7', 'G', 'i', 'f', 'o', 'K', 'J', 's', 'l', 'm', 's', 'k', '[', '[', 'h', 'm', 'r', 'r', 'k', 'D', 'G', 'q', 'J', 'B', 'd', 'g', 'm', 's', 'J', 'B', 'i', 'n', 'j', 'i', 'n', 'a'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2611;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final iz f2612;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f2613 = false;

    interface b {
        /* JADX INFO: renamed from: ﻐ */
        is mo7135();
    }

    public ix(Context context) {
        this.f2612 = new iz(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7124(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (i.f2431) {
            try {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                char[] cArr = new char[i11];
                System.arraycopy(f2610, i10, cArr, 0, i11);
                if (bArr != null) {
                    char[] cArr2 = new char[i11];
                    i.f2430 = 0;
                    char c10 = 0;
                    while (true) {
                        int i14 = i.f2430;
                        if (i14 >= i11) {
                            break;
                        }
                        if (bArr[i14] == 1) {
                            cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                        } else {
                            cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                        }
                        c10 = cArr2[i14];
                        i.f2430 = i14 + 1;
                    }
                    cArr = cArr2;
                }
                if (i13 > 0) {
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i11);
                    int i15 = i11 - i13;
                    System.arraycopy(cArr3, 0, cArr, i15, i13);
                    System.arraycopy(cArr3, i13, cArr, 0, i15);
                }
                if (z10) {
                    char[] cArr4 = new char[i11];
                    i.f2430 = 0;
                    while (true) {
                        int i16 = i.f2430;
                        if (i16 >= i11) {
                            break;
                        }
                        cArr4[i16] = cArr[(i11 - i16) - 1];
                        i.f2430 = i16 + 1;
                    }
                    cArr = cArr4;
                }
                if (i12 > 0) {
                    i.f2430 = 0;
                    while (true) {
                        int i17 = i.f2430;
                        if (i17 >= i11) {
                            break;
                        }
                        cArr[i17] = (char) (cArr[i17] - iArr[2]);
                        i.f2430 = i17 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m7126(ix ixVar, iw iwVar, b bVar) throws UnsupportedEncodingException {
        f2609 = (f2611 + 111) % 128;
        ixVar.m7125(iwVar, bVar);
        int i10 = f2611 + 65;
        f2609 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ iz m7127(ix ixVar) {
        int i10 = f2611;
        int i11 = i10 + 63;
        f2609 = i11 % 128;
        int i12 = i11 % 2;
        iz izVar = ixVar.f2612;
        if (i12 == 0) {
            throw null;
        }
        f2609 = (i10 + 51) % 128;
        return izVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7128() {
        f2611 = (f2609 + 89) % 128;
        this.f2612.m7159();
        this.f2613 = true;
        int i10 = f2609 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2611 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final iz m7129() {
        int i10 = f2611 + 49;
        f2609 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2612;
        }
        throw null;
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7130(final String str, final JSONObject jSONObject, iw iwVar) {
        int i10 = f2611 + 61;
        f2609 = i10 % 128;
        if (i10 % 2 == 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (!TextUtils.isEmpty(str)) {
            m7125(iwVar, new b() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.4
                @Override // com.ironsource.adqualitysdk.sdk.i.ix.b
                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                public final is mo7135() {
                    return iy.m7136(jSONObject, str);
                }
            });
        } else {
            k.m7390(m7124(new int[]{0, 14, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", false).intern(), m7124(new int[]{14, 77, 0, 0}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001", true).intern());
            f2611 = (f2609 + 81) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7125(final iw iwVar, final b bVar) throws UnsupportedEncodingException {
        String strIntern;
        String strM7124;
        int i10 = (f2609 + 3) % 128;
        f2611 = i10;
        if (this.f2613) {
            int i11 = i10 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f2609 = i11 % 128;
            if (i11 % 2 == 0) {
                strIntern = m7124(new int[]{0, 14, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", true).intern();
                strM7124 = m7124(new int[]{91, 63, 0, 0}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000", true);
            } else {
                strIntern = m7124(new int[]{0, 14, 0, 0}, "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001", false).intern();
                strM7124 = m7124(new int[]{91, 63, 0, 0}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000", true);
            }
            k.m7411(strIntern, strM7124.intern());
            return;
        }
        jy.m7374(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.3

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f2614 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static long f2615 = 6295524305214842012L;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f2616;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private void m7131(final iw iwVar2, b bVar2) {
                if (!ix.m7127(ix.this).m7164()) {
                    int i12 = f2616 + 51;
                    f2614 = i12 % 128;
                    if (i12 % 2 == 0) {
                        m7133(iwVar2, bVar2);
                        throw null;
                    }
                    m7133(iwVar2, bVar2);
                    int i13 = f2616 + 23;
                    f2614 = i13 % 128;
                    if (i13 % 2 == 0) {
                        throw null;
                    }
                    return;
                }
                try {
                    final is isVarMo7135 = bVar2.mo7135();
                    if (isVarMo7135 == null) {
                        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.3.2

                            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                            private static boolean f2620 = true;

                            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                            private static int f2621 = 1;

                            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                            private static int f2622 = 0;

                            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                            private static int f2623 = 182;

                            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                            private static char[] f2624 = {253, 293, 298, 214, 279, 297, 283, 296, 300, 299, 281, 282, 287, 284, 292, 286, 232, 230, 294, 240};

                            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                            private static boolean f2625 = true;

                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() throws Exception {
                                int iM7106;
                                int i14 = (f2622 + 77) % 128;
                                f2621 = i14;
                                is isVar = isVarMo7135;
                                if (isVar != null) {
                                    iM7106 = isVar.m7102().m7106();
                                } else {
                                    f2622 = (i14 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                                    iM7106 = -1;
                                }
                                iw iwVar3 = iwVar2;
                                is isVar2 = isVarMo7135;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(m7134(null, (-16777089) - Color.rgb(0, 0, 0), null, "\u0084\u0094\u0087\u0086\u008f\u0082\u0093\u0086\u0087\u0088\u0084\u0082\u008f\u0084\u0088\u0082\u0084\u0092\u0092\u0091\u0084\u008f\u0085\u0090\u0083\u0084\u0083\u008f\u0087\u0088\u0087\u008e\u008e\u008d\u008c\u0084\u0087\u008c\u0082\u008b\u0084\u0086\u008a\u0083\u0085\u0083\u0086\u0084\u0088\u0082\u0084\u0088\u0082\u0088\u0088\u0087\u0084\u0088\u0087\u0089\u0088\u0087\u0086\u0084\u0085\u0084\u0083\u0082\u0081").intern());
                                sb2.append(iM7106);
                                iwVar3.mo4965(isVar2, sb2.toString());
                            }

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static String m7134(String str, int i14, int[] iArr, String str2) throws UnsupportedEncodingException {
                                Object bytes = str2;
                                if (str2 != null) {
                                    bytes = str2.getBytes("ISO-8859-1");
                                }
                                byte[] bArr = (byte[]) bytes;
                                Object charArray = str;
                                if (str != null) {
                                    charArray = str.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (m.f2969) {
                                    try {
                                        char[] cArr2 = f2624;
                                        int i15 = f2623;
                                        if (f2620) {
                                            int length = bArr.length;
                                            m.f2968 = length;
                                            char[] cArr3 = new char[length];
                                            m.f2970 = 0;
                                            while (m.f2970 < m.f2968) {
                                                int i16 = m.f2970;
                                                int i17 = m.f2968 - 1;
                                                int i18 = m.f2970;
                                                cArr3[i16] = (char) (cArr2[bArr[i17 - i18] + i14] - i15);
                                                m.f2970 = i18 + 1;
                                            }
                                            return new String(cArr3);
                                        }
                                        if (f2625) {
                                            int length2 = cArr.length;
                                            m.f2968 = length2;
                                            char[] cArr4 = new char[length2];
                                            m.f2970 = 0;
                                            while (m.f2970 < m.f2968) {
                                                int i19 = m.f2970;
                                                int i20 = m.f2968 - 1;
                                                int i21 = m.f2970;
                                                cArr4[i19] = (char) (cArr2[cArr[i20 - i21] - i14] - i15);
                                                m.f2970 = i21 + 1;
                                            }
                                            return new String(cArr4);
                                        }
                                        int length3 = iArr.length;
                                        m.f2968 = length3;
                                        char[] cArr5 = new char[length3];
                                        m.f2970 = 0;
                                        while (m.f2970 < m.f2968) {
                                            int i22 = m.f2970;
                                            int i23 = m.f2968 - 1;
                                            int i24 = m.f2970;
                                            cArr5[i22] = (char) (cArr2[iArr[i23 - i24] - i14] - i15);
                                            m.f2970 = i24 + 1;
                                        }
                                        return new String(cArr5);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        });
                        return;
                    }
                    String strM7145 = iy.m7145(isVarMo7135);
                    String strIntern2 = m7132("趗\ue271跙욈ꙇ\uef0b霒缾ᾈ唏㓈霛ꤖꭣ腲ׁ㪢㧯", Process.myPid() >> 22).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m7132("핓儍픔痾͡䨭\uf24a龾䝂\ue621釶\uf27b\uf1d0᠒\u2450悍扰諁䫗휋鳠㼡\ud8ba䖰ऐ冤潥련뮁쉞ﶘ⸞퐰瓄\u0017鳘䚶\ue963隵\uf369\uf0ca\u1bf5╭憮浗趐䯁퐟龹㹁", View.MeasureSpec.getMode(0)).intern());
                    sb2.append(strM7145);
                    k.m7391(strIntern2, sb2.toString());
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.3.5
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() throws Exception {
                            iwVar2.mo4964(isVarMo7135);
                        }
                    });
                } catch (Exception e10) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m7132("蹀綳踕奁⟰溩쀄궲ᱜ쫚딡쀴\uaacf㓯Â動㥾\ua63b渁\ue543쟵\u139cﰥ矿初絟䮳詥\ue091\ueefa\ud914ᰃ輤堿", ExpandableListView.getPackedPositionType(0L)).intern());
                    sb3.append(e10.getLocalizedMessage());
                    iwVar2.mo4965(null, sb3.toString());
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private void m7133(final iw iwVar2, final b bVar2) {
                ix.m7127(ix.this).m7161(new ir() { // from class: com.ironsource.adqualitysdk.sdk.i.ix.3.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.ir
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4975() throws UnsupportedEncodingException {
                        ix.m7127(ix.this).m7163(this);
                        ix.m7126(ix.this, iwVar2, bVar2);
                    }
                });
                int i12 = f2614 + 109;
                f2616 = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                f2616 = (f2614 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
                m7131(iwVar, bVar);
                f2616 = (f2614 + 95) % 128;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m7132(String str, int i12) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (h.f2260) {
                    try {
                        char[] cArrM6828 = h.m6828(f2615, cArr, i12);
                        h.f2262 = 4;
                        while (true) {
                            int i13 = h.f2262;
                            if (i13 < cArrM6828.length) {
                                h.f2261 = i13 - 4;
                                cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2615));
                                h.f2262++;
                            } else {
                                str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        });
        f2611 = (f2609 + 21) % 128;
    }
}
