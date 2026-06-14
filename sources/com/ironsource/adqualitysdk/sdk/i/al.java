package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class al {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f317 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f320 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f321 = 32095;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f322 = 44971;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f323 = 41480;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f324 = 43892;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final at f325;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f326;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f319 = {54076, 22803, 50955, 19839, 64319, 24862, 61250, 5441, 33657, 2414, 47069, 15763, 43926, 53669, 24509, 50643, 29634, 63874, 26616, 60909, 6687, 32775, 3584, 46112, 8750, 43093, 54851, 23552, 51809, 28771, 65167, 25737, 37553, 6311, 34464, 3202, 47755, 8428, 44788, 54514, 16658, 52996, 29992, 58165, 26979, 38725, 7489, 35699, 12666, 49006, 9617, 21448, 55737, 18347, 52705, 31706, 57800, 28660, 38304, 1006, 34838, 13825, 48184, 10808, 20566, 56900, 17472, 23639, 54904, 18528, 49684, 29780, 61045, 24617, 39466, 3090, 34309, 14518, 45816, 9469, 24270, 53462, 19128, 64681, 30441, 59539, 25222, 38260, 3948, 33131, 15179, 44357, 10046, 22824, 54123, 17674, 65288, 29156, 60386, 7642, 38860, 2507, 33769, 13792, 44934, 8591, 23455, 52844, 16494, 64068, 27727, 58957, 6201, 37474, 1046, 48640, 12361, 43754, 56570, 22208, 51392, 17113, 62719, 28333, 57475, 6787, 36043, 1905, 47459, 13126, 42306, 57126, 20778, 52026, 32026, 63252, 27132, 58363, 5603, 36752, 385, 48032, 11698, 42924, 55704, 21389, 50747, 30756, 62075, 25691, 40532, 4145, 35383, 15406, 46618, 10248, 41649, 54512, 20194, 49372, 31432, 60605, 26343, 39061, 4759, 33930, 16179, 45426, 11088, 23885, 55118, 18734, 49957, 29971, 61215, 'f', 35436, 5235, 40533, 10326, 45608, 15402, 18107, 52411, 21157, 55453, 28306, 62719, 29444, 63768, 26383, 60718, 23358, 49490, 20290, 46416, 'o', 35449, 5234, 40514, 10310};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f318 = -6925364320265205235L;

    public al(at atVar) {
        this.f325 = atVar;
        jg.m7241().m7247(new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.al.5
            @Override // com.ironsource.adqualitysdk.sdk.i.ji, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.al.5.1

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f337 = 1;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int[] f338 = {-2057424871, -715576813, -378925446, -1228425416, 1397597092, -2083434384, 494157362, -1479086748, 59982235, -1117372741, -1129760272, 416236575, 1445466496, 160163569, -225868470, -1715860117, 857538585, 224939636};

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f339;

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() throws Exception {
                        int i10 = f337 + 75;
                        f339 = i10 % 128;
                        if (i10 % 2 != 0) {
                            al.m5028(al.this);
                            throw null;
                        }
                        if (al.m5028(al.this)) {
                            al.m5021(al.this).m5215(m5031(new int[]{880101198, 1395830667, -278664489, -684422041, 475884527, -13728469, -1749779051, -1286395847, 564887944, -1520448160, 1324693571, 1672835235}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 24).intern());
                            al.m5019(al.this, false);
                        }
                        int i11 = f339 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                        f337 = i11 % 128;
                        if (i11 % 2 == 0) {
                            int i12 = 88 / 0;
                        }
                    }

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static String m5031(int[] iArr, int i10) {
                        String str;
                        synchronized (e.f1914) {
                            try {
                                char[] cArr = new char[4];
                                char[] cArr2 = new char[iArr.length << 1];
                                int[] iArr2 = (int[]) f338.clone();
                                e.f1913 = 0;
                                while (true) {
                                    int i11 = e.f1913;
                                    if (i11 < iArr.length) {
                                        int i12 = iArr[i11];
                                        char c10 = (char) (i12 >> 16);
                                        cArr[0] = c10;
                                        char c11 = (char) i12;
                                        cArr[1] = c11;
                                        char c12 = (char) (iArr[i11 + 1] >> 16);
                                        cArr[2] = c12;
                                        char c13 = (char) iArr[i11 + 1];
                                        cArr[3] = c13;
                                        e.f1915 = (c10 << 16) + c11;
                                        e.f1912 = (c12 << 16) + c13;
                                        e.m6722(iArr2);
                                        for (int i13 = 0; i13 < 16; i13++) {
                                            int i14 = e.f1915 ^ iArr2[i13];
                                            e.f1915 = i14;
                                            e.f1912 = e.m6723(i14) ^ e.f1912;
                                            int i15 = e.f1915;
                                            e.f1915 = e.f1912;
                                            e.f1912 = i15;
                                        }
                                        int i16 = e.f1915;
                                        e.f1915 = e.f1912;
                                        e.f1912 = i16;
                                        e.f1912 = i16 ^ iArr2[16];
                                        e.f1915 ^= iArr2[17];
                                        int i17 = e.f1913;
                                        int i18 = e.f1915;
                                        cArr[0] = (char) (i18 >>> 16);
                                        cArr[1] = (char) i18;
                                        int i19 = e.f1912;
                                        cArr[2] = (char) (i19 >>> 16);
                                        cArr[3] = (char) i19;
                                        e.m6722(iArr2);
                                        int i20 = e.f1913;
                                        cArr2[i20 << 1] = cArr[0];
                                        cArr2[(i20 << 1) + 1] = cArr[1];
                                        cArr2[(i20 << 1) + 2] = cArr[2];
                                        cArr2[(i20 << 1) + 3] = cArr[3];
                                        e.f1913 = i20 + 2;
                                    } else {
                                        str = new String(cArr2, 0, i10);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str;
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ boolean m5019(al alVar, boolean z10) {
        int i10 = f317;
        int i11 = i10 + 91;
        f320 = i11 % 128;
        int i12 = i11 % 2;
        alVar.f326 = z10;
        if (i12 == 0) {
            int i13 = 22 / 0;
        }
        int i14 = i10 + 13;
        f320 = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 96 / 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean m5020(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        int i10 = f317;
        f320 = (i10 + 99) % 128;
        if (iSAdQualityCustomMediationRevenue != null) {
            f320 = (i10 + 47) % 128;
            if (iSAdQualityCustomMediationRevenue.getRevenue() < 0.0d) {
                f320 = (f317 + 85) % 128;
                k.m7397(m5025("멸麚\ue5ef\uefb4餓즄鍽嶸ଵ螔ᣄ놤ꊼ楡鍆밯എ앏疭ϒᩫ墾谴옇鮱毚ꢳ\uf44dꏥ꺼\uea6f݆", 32 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), m5022((Process.getThreadPriority(0) + 20) >> 6, (char) (54143 - TextUtils.getOffsetBefore("", 0)), 67 - ExpandableListView.getPackedPositionType(0L)).intern());
                return false;
            }
            if (!(!m5018(iSAdQualityCustomMediationRevenue.getMediationNetwork()))) {
                if (m5027(iSAdQualityCustomMediationRevenue.getAdType())) {
                    return true;
                }
                k.m7397(m5025("멸麚\ue5ef\uefb4餓즄鍽嶸ଵ螔ᣄ놤ꊼ楡鍆밯എ앏疭ϒᩫ墾谴옇鮱毚ꢳ\uf44dꏥ꺼\uea6f݆", 32 - View.resolveSizeAndState(0, 0, 0)).intern(), m5022(67 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 23572), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 108).intern());
                return false;
            }
            k.m7397(m5025("멸麚\ue5ef\uefb4餓즄鍽嶸ଵ螔ᣄ놤ꊼ楡鍆밯എ앏疭ϒᩫ墾谴옇鮱毚ꢳ\uf44dꏥ꺼\uea6f݆", 32 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m5025("煪꼦̤改ꫀ牖闇蜗䮈싴\udbfcՅǖ⫨䐳髞\ueb3e숨柅럂疭ϒᩫ墾谴옇到譿逶昳噯犳堌᱇楔쓅̓Ъ쭬䐭\ud7ae㡁眖᪁̓Ъ\uf419䅜嘇欗忋茸\ue5ef\uefb4堕\uf09d釀劒\uf020猙踭\ue1d0", 61 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ at m5021(al alVar) {
        int i10 = f317;
        f320 = (i10 + 7) % 128;
        at atVar = alVar.f325;
        int i11 = i10 + 45;
        f320 = i11 % 128;
        if (i11 % 2 != 0) {
            return atVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5026(al alVar, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        f317 = (f320 + 17) % 128;
        JSONObject jSONObjectM5023 = m5023(iSAdQualityCustomMediationRevenue);
        int i10 = f317 + 65;
        f320 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 97 / 0;
        }
        return jSONObjectM5023;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m5018(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        int i10 = f320;
        f317 = (i10 + 17) % 128;
        if (iSAdQualityMediationNetwork != null) {
            f317 = (i10 + 103) % 128;
            if (!TextUtils.isEmpty(m5024(iSAdQualityMediationNetwork))) {
                int i11 = f317 + 75;
                f320 = i11 % 128;
                return !(i11 % 2 == 0);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m5023(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        dk dkVar = new dk();
        dkVar.m6593(true);
        dkVar.m6591(Double.valueOf(iSAdQualityCustomMediationRevenue.getRevenue()));
        dkVar.m6592(m5024(iSAdQualityCustomMediationRevenue.getMediationNetwork()));
        dkVar.m6590(iSAdQualityCustomMediationRevenue.getPlacement());
        JSONObject jSONObjectM6589 = dkVar.m6589();
        int i10 = f320 + 69;
        f317 = i10 % 128;
        if (i10 % 2 == 0) {
            return jSONObjectM6589;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m5028(al alVar) {
        int i10 = f317 + 71;
        f320 = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = alVar.f326;
        if (i11 != 0) {
            return z10;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5029(@androidx.annotation.NonNull final com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue r4) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.al.f317
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.al.f320 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L17
            boolean r0 = r3.m5020(r4)
            r1 = 64
            int r1 = r1 / 0
            if (r0 == 0) goto L36
            goto L1d
        L17:
            boolean r0 = r3.m5020(r4)
            if (r0 == 0) goto L36
        L1d:
            com.ironsource.adqualitysdk.sdk.i.al$1 r0 = new com.ironsource.adqualitysdk.sdk.i.al$1
            r0.<init>()
            com.ironsource.adqualitysdk.sdk.i.ap r4 = com.ironsource.adqualitysdk.sdk.i.ap.m5057()
            int r4 = r4.mo5076()
            long r1 = (long) r4
            com.ironsource.adqualitysdk.sdk.i.t.m7587(r0, r1)
            int r4 = com.ironsource.adqualitysdk.sdk.i.al.f320
            int r4 = r4 + 91
            int r4 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.al.f317 = r4
        L36:
            int r4 = com.ironsource.adqualitysdk.sdk.i.al.f317
            int r4 = r4 + 53
            int r0 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.al.f320 = r0
            int r4 = r4 % 2
            if (r4 == 0) goto L43
            return
        L43:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.al.m5029(com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5022(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f319[i10 + i12]) ^ (((long) i12) * f318)) ^ ((long) c10));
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m5027(ISAdQualityAdType iSAdQualityAdType) {
        if (iSAdQualityAdType != ISAdQualityAdType.INTERSTITIAL && iSAdQualityAdType != ISAdQualityAdType.VIDEO) {
            int i10 = f317 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f320 = i10 % 128;
            if (i10 % 2 == 0) {
                ISAdQualityAdType iSAdQualityAdType2 = ISAdQualityAdType.UNKNOWN;
                throw null;
            }
            if (iSAdQualityAdType != ISAdQualityAdType.REWARDED_VIDEO && iSAdQualityAdType != ISAdQualityAdType.REWARDED) {
                return false;
            }
        }
        f317 = (f320 + 5) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5024(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            int i10 = f320 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            f317 = i10 % 128;
            return m5025("ᑙ經ᵎ籯婍\u0cfe", i10 % 2 != 0 ? 4 >>> Color.blue(1) : Color.blue(0) + 5).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            return m5022(TextUtils.indexOf("", "") + 175, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 7 - ((Process.getThreadPriority(0) + 20) >> 6)).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.HELIUM) {
            f320 = (f317 + 23) % 128;
            return m5022(183 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (char) (18131 - (Process.myPid() >> 22)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 6).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY) {
            f320 = (f317 + 89) % 128;
            return m5025("\ue313咽ꋆ额ꏷꞼ\ue5ef\uefb4⣱㎤", KeyEvent.normalizeMetaState(0) + 10).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
            return m5022(188 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 29542), TextUtils.indexOf("", "", 0) + 8).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
            int i11 = f317 + 101;
            f320 = i11 % 128;
            return m5025("\uf672\udeae\u200c譱Şᦳ䧧驛", i11 % 2 == 0 ? 29 >>> ((Process.getThreadPriority(0) / 93) / 33) : 8 - ((Process.getThreadPriority(0) + 20) >> 6)).intern();
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.SELF_MEDIATED) {
            return m5025("闇蜗갎㔴柅럂疭ϒᩫ墾\uf419䅜", 13 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern();
        }
        return iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.OTHER ? m5022(View.combineMeasuredStates(0, 0) + 196, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 5).intern() : "";
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5025(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f324)) ^ ((c11 >>> 5) + f321)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f322) ^ ((c12 + i12) ^ ((c12 << 4) + f323))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
