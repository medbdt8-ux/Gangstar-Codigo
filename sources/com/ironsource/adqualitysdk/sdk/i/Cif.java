package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.if, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
public final class Cif {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2449 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2450;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2451;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2452;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final byte[] f2453;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Cipher f2454;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Cipher f2455;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private SecretKey f2456;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.if$a */
    public class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    static {
        m7063();
        f2453 = new byte[]{16, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
        int i10 = f2450 + 29;
        f2449 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    public Cif(byte[] bArr, String str, String str2, String str3) {
        byte[] bArrDigest;
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(m7060("眬睼⊷졜숱ᜦ猬첀\uddc1嵅梘Ꙍ∬\uf7ec㷽\ud98d袄⋻숭獑\uddfe崬梐Ꙋ≝\uf7d2㶍\ud9ec袶⊞숡猑\udd13", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1).intern());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(str2);
            sb2.append(str3);
            bArrDigest = secretKeyFactory.generateSecret(new PBEKeySpec(sb2.toString().toCharArray(), bArr, 1024, 256)).getEncoded();
        } catch (GeneralSecurityException unused) {
            ij.m7085(m7061("\u001c\f\n\u001d\u0018\u001b\ufff4￮￮\uffff￪\uffc9￪￮￼\ufff8\u000b\u000f\u001e", 19 - View.combineMeasuredStates(0, 0), false, (ViewConfiguration.getFadingEdgeLength() >> 16) + 6, MotionEvent.axisFromString("") + 180).intern(), m7061("\n\uffc1\u000f\u0002\uffc1\u001a\r\u0003\u0002\u0003\u0010\u0013\ufff1ￏ\t\u0004\u0002\u0010\u0013\u0011\u0011\u0002\uffc1\u0015\u000f\u0006\u0013\u0006\u0007\u0007\n\u0005\uffc1\b\u000f\n\u001a\u0013\ufff5\uffc1ￏ\u0006\u0004\n\u0017\u0006\u0005\uffc1\u0006\r\u0003\n\u0015\u0002\u0011\u000e\u0010\u0004\u000f", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 58, true, 14 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 187).intern());
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(m7061("\ufff3\u000b\u0002", 3 - (Process.myPid() >> 22), false, 1 - TextUtils.getOffsetAfter("", 0), 158 - Drawable.resolveOpacity(0, 0)).intern());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(str2);
                sb3.append(str3);
                for (char c10 : sb3.toString().toCharArray()) {
                    messageDigest.update((byte) c10);
                }
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(m7061("￣\u000e\b\uffff\u0007\b\t\f\u0003\u0010\b\uffffﾺ\ufffe\u0003\u0006\ufffb\u0010\b", 18 - MotionEvent.axisFromString(""), true, 1 - (Process.myPid() >> 22), 193 - TextUtils.lastIndexOf("", '0')).intern(), e10);
            }
        }
        this.f2456 = new SecretKeySpec(bArrDigest, m7061("\ufff9\u000b�", 3 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, -Process.getGidForName(""), (ViewConfiguration.getFadingEdgeLength() >> 16) + 164).intern());
        m7062();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7060(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2452, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2452));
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7062() {
        try {
            Cipher cipher = Cipher.getInstance(m7060("ල\u0dfc鄿篓形詣ꨢᗶꝚ\ueedc\uf5d6罆墥䑩ꂺæ\uf264鄖弼ꩵꝉ\uee83\uf5ef缚", ExpandableListView.getPackedPositionType(0L) + 1).intern());
            this.f2454 = cipher;
            SecretKey secretKey = this.f2456;
            byte[] bArr = f2453;
            cipher.init(1, secretKey, new IvParameterSpec(bArr));
            Cipher cipher2 = Cipher.getInstance(m7060("ල\u0dfc鄿篓形詣ꨢᗶꝚ\ueedc\uf5d6罆墥䑩ꂺæ\uf264鄖弼ꩵꝉ\uee83\uf5ef缚", 1 - Color.blue(0)).intern());
            this.f2455 = cipher2;
            cipher2.init(2, this.f2456, new IvParameterSpec(bArr));
            int i10 = f2449 + 3;
            f2450 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (GeneralSecurityException e10) {
            throw new RuntimeException(m7060("\u05ffֶﾽᕺᯗ컳䈼ﶦ꼷聞녡霙僒⫥\ue41f\ue88c視ﾀᮣ䈬꼊耭녥霍價", TextUtils.getOffsetAfter("", 0) + 1).intern(), e10);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m7063() {
        f2452 = 461996899183684265L;
        f2451 = 92;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (android.text.TextUtils.isEmpty(r13) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.Cif.f2449 = (com.ironsource.adqualitysdk.sdk.i.Cif.f2450 + 15) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002f, code lost:
    
        r3 = new java.lang.String(r12.f2455.doFinal(com.ironsource.adqualitysdk.sdk.i.id.m7054(r13)), m7061("\ufff4￩\u0002\u0010\u0011", android.view.KeyEvent.keyCodeFromString("") + 5, true, 5 - android.view.View.resolveSizeAndState(0, 0, 0), (android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 160).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r3.indexOf(m7061("ￏ\u0002\r\u000e\u0010\u0010\u0014ￏ\u000e\u0010\u0004\u001dￒￎ\u0013\u0010\u0015\u0002\u0004\u0014\u0016\u0007\u0003\ufff0\ufff4￦￢ￏ\r\n\u0015\u0016ￏ\b\u000f\n\r\r\n\u0003", android.text.TextUtils.getOffsetAfter("", 0) + 40, true, (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 10, (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 186).intern()) != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b7, code lost:
    
        return r3.substring(m7061("ￏ\u0002\r\u000e\u0010\u0010\u0014ￏ\u000e\u0010\u0004\u001dￒￎ\u0013\u0010\u0015\u0002\u0004\u0014\u0016\u0007\u0003\ufff0\ufff4￦￢ￏ\r\n\u0015\u0016ￏ\b\u000f\n\r\r\n\u0003", (android.os.Process.myTid() >> 22) + 40, true, 11 - (android.view.ViewConfiguration.getFadingEdgeLength() >> 16), (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 186).intern().length(), r3.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ba, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bf, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
    
        r4 = new java.lang.StringBuilder();
        r4.append(m7060("앛씓煙鮕布謰骉┖澚ສ\uf4e6俧遼ꐐꆊ〳㫘煵幠骕濫ຄ\uf4bb俳這ꐩꇚぐ㫧焴幾骤潓໑\uf4de伎选ꑼꄩと㫦燑帜", (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern());
        r4.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e6, code lost:
    
        throw new com.ironsource.adqualitysdk.sdk.i.Cif.a(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010c, code lost:
    
        throw new java.lang.RuntimeException(m7061("￣\u000e\b\uffff\u0007\b\t\f\u0003\u0010\b\uffffﾺ\ufffe\u0003\u0006\ufffb\u0010\b", android.view.View.resolveSizeAndState(0, 0, 0) + 19, true, '1' - android.text.AndroidCharacter.getMirror('0'), 194 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010d, code lost:
    
        m7062();
        r4 = new java.lang.StringBuilder();
        r4.append(r0.getMessage());
        r4.append(m7061("\u0000", android.graphics.Color.alpha(0) + 1, true, 1 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0), 150 - (android.os.Process.myPid() >> 22)).intern());
        r4.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0148, code lost:
    
        throw new com.ironsource.adqualitysdk.sdk.i.Cif.a(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0149, code lost:
    
        m7062();
        r4 = new java.lang.StringBuilder();
        r4.append(r0.getMessage());
        r4.append(m7061("\u0000", (android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 1, true, 1 - android.view.View.resolveSize(0, 0), (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 150).intern());
        r4.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0186, code lost:
    
        throw new com.ironsource.adqualitysdk.sdk.i.Cif.a(r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0187, code lost:
    
        m7062();
        r5 = new java.lang.StringBuilder();
        r5.append(r3.getMessage());
        r5.append(m7061("\u0000", 1 - (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, 1 - android.graphics.Color.blue(0), 150 - android.graphics.Color.blue(0)).intern());
        r5.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01c3, code lost:
    
        throw new com.ironsource.adqualitysdk.sdk.i.Cif.a(r5.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (android.text.TextUtils.isEmpty(r13) != false) goto L16;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String m7065(java.lang.String r13) throws com.ironsource.adqualitysdk.sdk.i.Cif.a {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.Cif.m7065(java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized String m7064(String str) {
        if (TextUtils.isEmpty(str)) {
            f2450 = (f2449 + 55) % 128;
            return str;
        }
        try {
            Cipher cipher = this.f2454;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7061("ￏ\u0002\r\u000e\u0010\u0010\u0014ￏ\u000e\u0010\u0004\u001dￒￎ\u0013\u0010\u0015\u0002\u0004\u0014\u0016\u0007\u0003\ufff0\ufff4￦￢ￏ\r\n\u0015\u0016ￏ\b\u000f\n\r\r\n\u0003", TextUtils.getOffsetBefore("", 0) + 40, true, ExpandableListView.getPackedPositionGroup(0L) + 11, 186 - TextUtils.indexOf((CharSequence) "", '0')).intern());
            sb2.append(str);
            String strM7055 = id.m7055(cipher.doFinal(sb2.toString().getBytes(m7061("\ufff4￩\u0002\u0010\u0011", TextUtils.indexOf((CharSequence) "", '0') + 6, true, View.resolveSizeAndState(0, 0, 0) + 5, 160 - View.combineMeasuredStates(0, 0)).intern())));
            int i10 = f2449 + 73;
            f2450 = i10 % 128;
            if (i10 % 2 == 0) {
                return strM7055;
            }
            int i11 = 99 / 0;
            return strM7055;
        } catch (UnsupportedEncodingException e10) {
            m7062();
            throw new RuntimeException(m7061("￣\u000e\b\uffff\u0007\b\t\f\u0003\u0010\b\uffffﾺ\ufffe\u0003\u0006\ufffb\u0010\b", 18 - ((byte) KeyEvent.getModifierMetaStateMask()), true, -MotionEvent.axisFromString(""), (ViewConfiguration.getFadingEdgeLength() >> 16) + 194).intern(), e10);
        } catch (GeneralSecurityException e11) {
            m7062();
            throw new RuntimeException(m7061("￣\u000e\b\uffff\u0007\b\t\f\u0003\u0010\b\uffffﾺ\ufffe\u0003\u0006\ufffb\u0010\b", View.combineMeasuredStates(0, 0) + 19, true, (ViewConfiguration.getTouchSlop() >> 8) + 1, 194 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), e11);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7061(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2451);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
