package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class jy {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2910 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2911 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2912 = 20426;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f2913 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2914 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7374(it itVar) {
        f2914 = (f2910 + 99) % 128;
        try {
            Executors.newSingleThreadExecutor().execute(itVar);
            f2914 = (f2910 + 3) % 128;
        } catch (Throwable th) {
            jz.m7384(m7377("큽㡁钦ၿ\ufdccⓀ\uf78e⇙Ⓦ玥ጠ嵳\ude7dʲ", (char) (29125 - TextUtils.lastIndexOf("", '0', 0, 0)), "\u0000\u0000\u0000\u0000", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "\ue1ef鰝울佱").intern(), m7377("ാ搀攛뀽퓑ⵔ\ue612쟯⡥듀\u1c89ತ梵却챝픨샩\udf38湲쇛鎜ཇ痄도ਝ僯", (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 37406), "\u0000\u0000\u0000\u0000", View.MeasureSpec.getSize(0), "즡쨌Ἐ窒").intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static long m7376() {
        long timeInMillis;
        int i10 = f2914 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2910 = i10 % 128;
        if (i10 % 2 != 0) {
            timeInMillis = Calendar.getInstance().getTimeInMillis();
            int i11 = 21 / 0;
        } else {
            timeInMillis = Calendar.getInstance().getTimeInMillis();
        }
        int i12 = f2910 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2914 = i12 % 128;
        if (i12 % 2 != 0) {
            return timeInMillis;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7377(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2913) ^ ((long) f2911)) ^ ((long) f2912));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static long m7371() {
        f2910 = (f2914 + 35) % 128;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f2914 = (f2910 + 25) % 128;
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m7372(String str, String str2, String str3, String str4) {
        CipherInputStream cipherInputStream;
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 16, bArrDecode.length);
                try {
                    byte[] bArrM7375 = m7375(str3);
                    byte[] bArrM73752 = m7375(str4);
                    Cipher cipher = Cipher.getInstance(m7377("뀘טּ幀д\ueec7쎗终韑숥\u05ed㠵羔䟿偉ᔱ\ue06a㼄ゆ峿⯫", (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0000\u0000\u0000\u0000", View.resolveSize(0, 0), "먰渉▸\uf775").intern());
                    cipher.init(2, SecretKeyFactory.getInstance(m7377("༻\uf5e4鯗䓆刞庉\ue575羥砻〛\uf660䁔\u12d7\ue742绡鿵⡅\ue0c0허짆䯉ᎊ遦㘊뫅Ԍ惬캇᱾깂粼酌墀ം", (char) ((Process.getThreadPriority(0) + 20) >> 6), "\u0000\u0000\u0000\u0000", '0' - AndroidCharacter.getMirror('0'), "\uea01ᔛ卧麑").intern(), m7377("Ṵ櫞", (char) (51265 - TextUtils.lastIndexOf("", '0', 0, 0)), "\u0000\u0000\u0000\u0000", KeyEvent.normalizeMetaState(0), "㘕䊨䉸ᇈ").intern()).generateSecret(new PBEKeySpec(str2.toCharArray(), bArrM73752, 1, 256)), new IvParameterSpec(bArrM7375, 0, cipher.getBlockSize()));
                    CipherInputStream cipherInputStream2 = new CipherInputStream(new ByteArrayInputStream(bArrCopyOfRange), cipher);
                    try {
                        m7377("\ue178믝쎓﨑ﾻ", (char) (28887 - TextUtils.indexOf("", "", 0, 0)), "\u0000\u0000\u0000\u0000", 772771135 - TextUtils.getOffsetAfter("", 0), "㾬ྍ휮\uec70").intern();
                        byte[] bArr = new byte[8192];
                        for (int i10 = cipherInputStream2.read(bArr); i10 >= 0; i10 = cipherInputStream2.read(bArr)) {
                            sb2.append(new String(bArr, 0, i10, m7377("\ue178믝쎓﨑ﾻ", (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 28887), "\u0000\u0000\u0000\u0000", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 772771134, "㾬ྍ휮\uec70").intern()));
                        }
                        cipherInputStream2.close();
                    } catch (Throwable th) {
                        th = th;
                        cipherInputStream = cipherInputStream2;
                        try {
                            jz.m7384(m7377("큽㡁钦ၿ\ufdccⓀ\uf78e⇙Ⓦ玥ጠ嵳\ude7dʲ", (char) (29126 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", (-1) - MotionEvent.axisFromString(""), "\ue1ef鰝울佱").intern(), m7377("㝵閜픅\uf2b7䥌齑鉦몾춺溚쪏衉巾\u321fꥂ\uf48d尋ⳏ䁏哹涫㭴⌽", (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u0000\u0000\u0000\u0000", 1380130132 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "卻䌝橒\ua8dd").intern(), th, false);
                            if (cipherInputStream != null) {
                                cipherInputStream.close();
                            } else {
                                f2910 = (f2914 + 75) % 128;
                                return sb2.toString();
                            }
                        } catch (Throwable th2) {
                            if (cipherInputStream != null) {
                                try {
                                    cipherInputStream.close();
                                    f2910 = (f2914 + 63) % 128;
                                } catch (Throwable unused) {
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cipherInputStream = null;
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th4) {
            jz.m7384(m7377("큽㡁钦ၿ\ufdccⓀ\uf78e⇙Ⓦ玥ጠ嵳\ude7dʲ", (char) (29126 - (Process.myTid() >> 22)), "\u0000\u0000\u0000\u0000", Gravity.getAbsoluteGravity(0, 0), "\ue1ef鰝울佱").intern(), m7377("鋙勱\ue8f4≓俙嫄蓑轻凒\ue7ffଆ俀鱹註輎\ue544萦刣᧽쪛킥碋\u0083꧘娖㬾䎂", (char) (21588 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", 695513486 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "躽璱吩孔").intern(), th4, false);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static byte[] m7375(String str) {
        int length;
        int i10;
        int i11 = f2910 + 91;
        f2914 = i11 % 128;
        if (i11 % 2 == 0) {
            length = str.length();
            i10 = length / 5;
        } else {
            length = str.length();
            i10 = length / 2;
        }
        byte[] bArr = new byte[i10];
        for (int i12 = 0; i12 < length; i12 += 2) {
            f2914 = (f2910 + 67) % 128;
            bArr[i12 / 2] = (byte) ((Character.digit(str.charAt(i12), 16) << 4) + Character.digit(str.charAt(i12 + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static List m7373(List list, List list2) {
        HashSet hashSet = new HashSet(list);
        if (list2 != null) {
            f2910 = (f2914 + 35) % 128;
            hashSet.addAll(list2);
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int i10 = f2910 + 37;
        f2914 = i10 % 128;
        if (i10 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }
}
