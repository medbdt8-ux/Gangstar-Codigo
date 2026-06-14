package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class az {

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f606 = 0;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f607 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static long f608 = 3179397992890802600L;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f609 = 4387217787221356288L;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String f610;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f613;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f614;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f615;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f616;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f617;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private e f612 = e.f639;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private d f611 = d.f626;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.az$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        static final /* synthetic */ int[] f618;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        static final /* synthetic */ int[] f619;

        static {
            int[] iArr = new int[d.valuesCustom().length];
            f618 = iArr;
            try {
                iArr[d.f622.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f618[d.f627.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f618[d.f625.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f618[d.f628.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f618[d.f629.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[e.valuesCustom().length];
            f619 = iArr2;
            try {
                iArr2[e.f636.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f619[e.f635.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f619[e.f638.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f619[e.f633.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f619[e.f637.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public enum d {
        f626,
        f627,
        f625,
        f628,
        f629,
        f622;


        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char[] f620 = null;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f621 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f624 = 1;

        static {
            m5287();
            int i10 = f624 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            f621 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        }

        public static d valueOf(String str) {
            int i10 = f621 + 65;
            f624 = i10 % 128;
            if (i10 % 2 != 0) {
                return (d) Enum.valueOf(d.class, str);
            }
            Enum.valueOf(d.class, str);
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static d[] valuesCustom() {
            f624 = (f621 + 97) % 128;
            d[] dVarArr = (d[]) values().clone();
            int i10 = f621 + 49;
            f624 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 88 / 0;
            }
            return dVarArr;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m5286(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                    System.arraycopy(f620, i10, cArr, 0, i11);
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
        static void m5287() {
            f620 = new char[]{'w', 242, 247, 247, '2', 'd', 'k', 'm', 'o', 's', 'k', 'k', 'x', 'y', 'q', 'i', 'f', 'd', 'p', 'x', 'k', 'n', 'n', 'i', '\'', 'N', 'L', 'N', 'R', 'K', 'M', 'Z', 'U', 'G', 'K', 'Y', 'Q', 'D', 'L', 'S', 'P', 'O', 'P', 'R', 'T', 'P', 'Q', '\'', 'N', 'V', 'R', 'C', 'E', 'J', 'H', 'D', 'F', 'K', 'K', 'N', 'N', 'E', 'F', 'J', 'Q', 'M', 'J', 'N', 265, 293, 267, 282, 263, 267, 280, 265, 293, 277, 282, 293, 266, 267, 274, 271, 263, 268, 280, 277, 282, 265, 267, 276, 276, 277, '%', 'L', 'N', 'S', 'R', 'Q', 'Q'};
        }
    }

    public enum e {
        f639,
        f636,
        f635,
        f638,
        f637,
        f633;


        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char[] f630 = null;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f632 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f634;

        static {
            m5288();
            int i10 = f634 + 17;
            f632 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 37 / 0;
            }
        }

        public static e valueOf(String str) {
            int i10 = f634 + 33;
            f632 = i10 % 128;
            if (i10 % 2 == 0) {
                Enum.valueOf(e.class, str);
                throw null;
            }
            e eVar = (e) Enum.valueOf(e.class, str);
            int i11 = f632 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            f634 = i11 % 128;
            if (i11 % 2 == 0) {
                return eVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static e[] valuesCustom() {
            f634 = (f632 + 53) % 128;
            e[] eVarArr = (e[]) values().clone();
            int i10 = f632 + 69;
            f634 = i10 % 128;
            if (i10 % 2 == 0) {
                return eVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static void m5288() {
            f630 = new char[]{'E', 133, 138, '#', 'J', 'K', 'H', 'E', 'K', 'L', 'E', 'C', 138, 139, 145, 145, 138, 134, 133, 142, 142, 139, 139, 140, 136, ';', 'x', 128, '|', 's', 'y', 'z', 'v', '1', 'i', 'p', 'n', 'n'};
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m5289(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                    System.arraycopy(f630, i10, cArr, 0, i11);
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
    }

    az(String str) {
        this.f614 = str;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m5273() {
        f607 = (f606 + 9) % 128;
        String strName = this.f612.name();
        f607 = (f606 + 51) % 128;
        return strName;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String m5274() {
        if (this.f613 == null) {
            return null;
        }
        int i10 = f606 + 11;
        f607 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 56 / 0;
            if (this.f615 == null) {
                return null;
            }
        } else if (this.f615 == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m5277("턉뮲\uf1cd䠄텚ᓶ꾆䔤浟탗\uebbf腷ꥠ鳝➣쵷\ue529壁掸ॴⅹⓝ뾿땰絬\ue0d6ﯷ\uf124", View.MeasureSpec.getSize(0)).intern());
        sb2.append(this.f613);
        sb2.append(m5280("ꆈ2\ue2e6", Process.getGidForName("") + 41400).intern());
        sb2.append(this.f615);
        String string = sb2.toString();
        f606 = (f607 + 73) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String m5275(d dVar) {
        int i10 = f607 + 91;
        f606 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (dVar != null) {
            int i11 = AnonymousClass3.f618[dVar.ordinal()];
            if (i11 == 1) {
                return m5280("ꇽ緷ᦡ㕕턃\ued2a裠ꓟ䁅ᱣ㠰ퟜ\uf396迵ꭩ䜔招㺜\udaa8\uf679鈙뇉", TextUtils.indexOf("", "", 0) + 56369).intern();
            }
            if (i11 == 2) {
                String str = String.format(m5277("箒웗流垔箷榤꒷嫧쟶궼\ue0b7黢Ϸ\ue1a5ⳤ틽俽▹梷ᚱ诡姷듥꫱ퟣ鶢\uf0fe\ueee6\u13f7톤㲷⋝忁ᖖ磳曅鯧䦶쓻뫽\ue7e6趮·ﻇ⏖솜䲷㋢濷֥裤盽\uabfd릹풷誱\uf7e1ﷷჸ컦㎲ㆹ峲ˣ翷疥", ViewConfiguration.getScrollBarFadeDuration() >> 16).intern(), this.f614, this.f617, this.f610);
                f607 = (f606 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                return str;
            }
            if (i11 == 3) {
                String str2 = String.format(m5280("ꆍ롚銊\ued78쟨\ude66㢎ፙ淅䑓廑륊鏋\uea4b쒆\udf02㧋မ櫓䕈徜뙓郑\ueb4b얐\udc48㛗ᅇ殔䉆峃띇釸\ue866싸\udd7f㟩\u0e69梮䍭巹됡軶\ue96b쏡\uda25㓥ཨ槶䁷嫿땸迨\ue672샬", 6529 - View.getDefaultSize(0, 0)).intern(), this.f614, this.f617);
                int i12 = f607 + 69;
                f606 = i12 % 128;
                if (i12 % 2 == 0) {
                    return str2;
                }
                throw null;
            }
            if (i11 == 4) {
                return m5280("ꇮ솰愳肯\u2029䎑\ue35eʓꈏ엉敻蓵⑭䟹\ue75f۞Ꙕ질楐褶⣼䠦\ueba1ଙꪞ쨜涁负⳻䱯", 24696 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
            }
            if (i11 == 5) {
                return m5280("ꇮ뮠锓\ueeff졩◁㿾ᤃ犏䰹꧑荙鴡\uf69c큢ⷪܘ愲窥名뇲譐\ue4cdﺳ\ud81f㖛", 6761 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
            }
        }
        f606 = (f607 + 57) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String m5279() {
        String strIntern;
        if (this.f614 == null || (strIntern = this.f617) == null) {
            return null;
        }
        f607 = (f606 + 73) % 128;
        if (strIntern.equals(m5277("魭ⓓ켜\ued4e鬣诼酝", KeyEvent.normalizeMetaState(0)).intern()) && this.f612 != e.f637) {
            f606 = (f607 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            strIntern = m5277("Ɖ\ue350谿덿Ǉ䰿퉋빟뷯蠵陋稜秡쐵婛", (-1) - Process.getGidForName("")).intern();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f614);
        sb2.append(m5280("ꆈⅶꃶ⁄ꎼ⌟ꊃ∁ꖳ┴ꑅ⟉꜎⚡", 32909 - View.getDefaultSize(0, 0)).intern());
        sb2.append(strIntern);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final void m5282(e eVar) {
        this.f612 = eVar;
        if (eVar != e.f633) {
            this.f611 = d.f626;
        }
        int i10 = AnonymousClass3.f619[eVar.ordinal()];
        if (i10 == 2) {
            f606 = (f607 + 11) % 128;
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            m5278();
            f606 = (f607 + 93) % 128;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    final void m5283(cn cnVar) {
        f606 = (f607 + 17) % 128;
        cnVar.m6208();
        this.f614 = cnVar.m6205();
        this.f616 = cnVar.m6207();
        this.f617 = cnVar.m6204();
        if (m5280("ꇭ劑䜇箏永悾ᔦ", 62327 - KeyEvent.keyCodeFromString("")).intern().equals(this.f617) || m5280("ꇬ彺峍娸宆壣噏埑", (Process.myTid() >> 22) + 65179).intern().equals(this.f617)) {
            this.f617 = m5277("魭ⓓ켜\ued4e鬣诼酝", ViewConfiguration.getTapTimeout() >> 16).intern();
            f607 = (f606 + 61) % 128;
        }
        this.f613 = cnVar.m6203();
        this.f615 = cnVar.m6200();
        this.f610 = cnVar.m6202();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final void m5284(d dVar) {
        int i10 = f607 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f606 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f611 = dVar;
            m5282(e.f633);
            throw null;
        }
        this.f611 = dVar;
        m5282(e.f633);
        int i11 = f606 + 7;
        f607 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m5276() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m5277("官ᅘ笴꺭宵빵┙ꎀ\ue7b5穵愙枀⎵㙵괙⮀澵\uf275\ue914", ViewConfiguration.getWindowTouchSlop() >> 8).intern());
        sb2.append(this.f614);
        sb2.append(m5277("\uefe6吸\udb55宬\uefc6ﭛ蔺囂厈㽝섶鋘鞉獊൵", MotionEvent.axisFromString("") + 1).intern());
        String string = sb2.toString();
        if (this.f616 != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(this.f616);
            sb3.append(m5277("峡\u0e5e漬冩峁", TextUtils.getTrimmedLength("")).intern());
            string = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(string);
        sb4.append(m5280("ꆅ䞌涗\u139e㦡\udfa8얳\uebba重럔巟䏦槩\u0ff0", 58890 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
        String string2 = sb4.toString();
        f607 = (f606 + 83) % 128;
        return string2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final boolean m5285() {
        f606 = (f607 + 25) % 128;
        e eVar = this.f612;
        if (eVar != e.f636) {
            int i10 = f606 + 111;
            f607 = i10 % 128;
            if (i10 % 2 == 0) {
                e eVar2 = e.f639;
                throw null;
            }
            if (eVar != e.f635 && eVar != e.f639) {
                f606 = (f607 + 99) % 128;
                return false;
            }
        }
        int i11 = f607 + 93;
        f606 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 84 / 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5280(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f608);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5277(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f609, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f609));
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final String m5281() {
        int i10 = f606 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f607 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5275(this.f611);
        }
        m5275(this.f611);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e4, code lost:
    
        if (r1 == com.ironsource.adqualitysdk.sdk.i.az.e.f637) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e9, code lost:
    
        if (r1 == com.ironsource.adqualitysdk.sdk.i.az.e.f637) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ec, code lost:
    
        r1 = m5275(r10.f611);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00f2, code lost:
    
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f4, code lost:
    
        r2 = new java.lang.StringBuilder();
        r2.append(m5280("ꇥ聾\ue2bd쓂✅র毿䩷감", (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 8627).intern());
        r2.append(r1);
        r0.append(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0118, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.k.m7397(m5277("ꎟꬽ拓䳿ꏞљꑓ䆊῾쁑\ue06b薋\udbe6豮ⱆ즴", (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m5278() {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.az.m5278():void");
    }
}
