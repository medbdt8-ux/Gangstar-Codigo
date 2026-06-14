package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public class id {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2443 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static final byte[] f2444;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2445;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final byte[] f2446;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static /* synthetic */ boolean f2447;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2448;

    static {
        m7058();
        int i10 = (f2443 + 45) % 128;
        f2445 = i10;
        f2447 = true;
        f2446 = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f2444 = new byte[]{-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
        int i11 = i10 + 93;
        f2443 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    private id() {
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static byte[] m7051(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3) {
        int i13;
        int i14 = f2445;
        int i15 = i14 + 111;
        f2443 = i15 % 128;
        if (i15 % 2 == 0) {
            throw null;
        }
        int i16 = i11 > 0 ? (bArr[i10] << 24) >>> 8 : 0;
        if (i11 > 1) {
            f2443 = (i14 + 53) % 128;
            i13 = (bArr[i10 + 1] << 24) >>> 16;
        } else {
            i13 = 0;
        }
        int i17 = i13 | i16 | (i11 > 2 ? (bArr[i10 + 2] << 24) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArr3[i17 >>> 18];
            bArr2[i12 + 1] = bArr3[(i17 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 == 2) {
            bArr2[i12] = bArr3[i17 >>> 18];
            bArr2[i12 + 1] = bArr3[(i17 >>> 12) & 63];
            bArr2[i12 + 2] = bArr3[(i17 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 != 3) {
            return bArr2;
        }
        bArr2[i12] = bArr3[i17 >>> 18];
        bArr2[i12 + 1] = bArr3[(i17 >>> 12) & 63];
        bArr2[i12 + 2] = bArr3[(i17 >>> 6) & 63];
        bArr2[i12 + 3] = bArr3[i17 & 63];
        return bArr2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7053(byte[] bArr, int i10, byte[] bArr2) {
        byte[] bArrM7056 = m7056(bArr, 0, i10, bArr2);
        String str = new String(bArrM7056, 0, bArrM7056.length);
        f2445 = (f2443 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m7055(byte[] bArr) {
        int i10 = f2443 + 37;
        f2445 = i10 % 128;
        if (i10 % 2 == 0) {
            return m7053(bArr, bArr.length, f2446);
        }
        m7053(bArr, bArr.length, f2446);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static void m7058() {
        f2448 = -4336032334087385244L;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] m7056(byte[] bArr, int i10, int i11, byte[] bArr2) {
        int i12 = ((i11 + 2) / 3) << 2;
        int i13 = i12 + (i12 / Integer.MAX_VALUE);
        byte[] bArr3 = new byte[i13];
        int i14 = i11 - 2;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int i18 = 1;
            if (i15 >= i14) {
                break;
            }
            int i19 = ((bArr[i15] << 24) >>> 8) | ((bArr[i15 + 1] << 24) >>> 16) | ((bArr[i15 + 2] << 24) >>> 24);
            bArr3[i16] = bArr2[i19 >>> 18];
            int i20 = i16 + 1;
            bArr3[i20] = bArr2[(i19 >>> 12) & 63];
            bArr3[i16 + 2] = bArr2[(i19 >>> 6) & 63];
            bArr3[i16 + 3] = bArr2[i19 & 63];
            i17 += 4;
            if (i17 == Integer.MAX_VALUE) {
                int i21 = f2445 + 45;
                f2443 = i21 % 128;
                if (i21 % 2 == 0) {
                    bArr3[i16 << 5] = 24;
                    i16 += 87;
                } else {
                    bArr3[i16 + 4] = 10;
                    i18 = 0;
                    i16 = i20;
                }
                i17 = i18;
            }
            i15 += 3;
            i16 += 4;
        }
        if (i15 < i11) {
            m7051(bArr, i15, i11 - i15, bArr3, i16, bArr2);
            if (i17 + 4 == Integer.MAX_VALUE) {
                f2445 = (f2443 + 59) % 128;
                bArr3[i16 + 4] = 10;
                i16++;
            }
            i16 += 4;
        }
        if (!f2447) {
            int i22 = f2443 + 57;
            f2445 = i22 % 128;
            if (i22 % 2 != 0) {
                throw null;
            }
            if (i16 != i13) {
                throw new AssertionError();
            }
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] m7059(byte[] bArr, int i10) throws ie {
        int i11 = f2445 + 41;
        f2443 = i11 % 128;
        byte[] bArrM7050 = i11 % 2 == 0 ? m7050(bArr, 0, i10, f2444) : m7050(bArr, 0, i10, f2444);
        f2445 = (f2443 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        return bArrM7050;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7057(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2448);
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
    private static int m7052(byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
        byte b10 = bArr[2];
        if (b10 == 61) {
            int i11 = f2445 + 3;
            f2443 = i11 % 128;
            if (i11 % 2 == 0) {
                bArr2[i10] = (byte) ((((bArr3[bArr[0]] >> 96) + 92) & ((bArr3[bArr[1]] << 61) % Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)) / 35);
                return 0;
            }
            bArr2[i10] = (byte) ((((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6)) >>> 16);
            return 1;
        }
        byte b11 = bArr[3];
        if (b11 == 61) {
            int i12 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b10] << 24) >>> 18);
            bArr2[i10] = (byte) (i12 >>> 16);
            bArr2[i10 + 1] = (byte) (i12 >>> 8);
            return 2;
        }
        int i13 = ((bArr3[bArr[1]] << 24) >>> 12) | ((bArr3[bArr[0]] << 24) >>> 6) | ((bArr3[b10] << 24) >>> 18) | ((bArr3[b11] << 24) >>> 24);
        bArr2[i10] = (byte) (i13 >> 16);
        bArr2[i10 + 1] = (byte) (i13 >> 8);
        bArr2[i10 + 2] = (byte) i13;
        f2445 = (f2443 + 21) % 128;
        return 3;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static byte[] m7050(byte[] bArr, int i10, int i11, byte[] bArr2) throws ie {
        int i12 = f2443;
        f2445 = (i12 + 29) % 128;
        byte[] bArr3 = new byte[((i11 * 3) / 4) + 2];
        byte[] bArr4 = new byte[4];
        f2445 = (i12 + 85) % 128;
        int i13 = 0;
        int i14 = 0;
        int iM7052 = 0;
        while (true) {
            if (i13 >= i11) {
                break;
            }
            byte b10 = (byte) (bArr[i13] & 127);
            byte b11 = bArr2[b10];
            if (b11 >= -5) {
                f2445 = (f2443 + 73) % 128;
                if (b11 >= -1) {
                    if (b10 == 61) {
                        int i15 = i11 - i13;
                        byte b12 = (byte) (bArr[i11 - 1] & 127);
                        if (i14 == 0 || i14 == 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m7057("།\uef71쿤깴軤浪䷢Ⱉೌ\ueb56쯎ꩉ諉椵䦹⡱ࢶ\ue736잶꘠蛘敔䗋\u244eӌ\ue306썮ꎽ色拲䅺⇤$\ue0d0\udf54뿓鹛细嵒㷹", 57468 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
                            sb2.append(i13);
                            throw new ie(sb2.toString());
                        }
                        if ((i14 == 3 && i15 > 2) || (i14 == 4 && i15 > 1)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m7057("༔嚴뱢ȓ槉콿ᔥ粓슎⠤迺햚㬈芾\ue8f7东鑔\ufbc3䅷ꜫໃ咄먾Ǻ柜쵞ᓷ窨쁖☈趶퍸㥤胐\ue688䰳鎠咽彄ꚳ\u0ca9剓렍ᾰ敬쬜ዎ砻\ude22◤讚텒㣵黡\ue453䨗釼\uf762崘\ua4c9੫倬럎᷋", View.resolveSizeAndState(0, 0, 0) + 22961).intern());
                            sb3.append(i13);
                            throw new ie(sb3.toString());
                        }
                        if (b12 != 61 && b12 != 10) {
                            throw new ie(m7057("༁ᆱ㉱区痬隦띢\ud859響ᮖ㱆崘翅耻ꄶ쏰\ue4a7ԯ☫䣫榎詒\uab1a췀\uee88༇ᇮ㊯危琢離램\ud86a落ᮒ㲗嵑縗胃", 7868 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
                        }
                    } else {
                        int i16 = i14 + 1;
                        bArr4[i14] = b10;
                        if (i16 == 4) {
                            iM7052 += m7052(bArr4, bArr3, iM7052, bArr2);
                            i14 = 0;
                        } else {
                            i14 = i16;
                        }
                    }
                }
                i13++;
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(m7057("༦뾂渎ố촺綦ⰽ\udcb0譪㯯\uea02髀䥞紐ꡳ壹ܴ런晲ᔀ얚琖⒝팱莩㈹\ue2f2鄸䇔\uf00f", 45191 - View.getDefaultSize(0, 0)).intern());
                sb4.append(i13);
                sb4.append(m7057("ཞ薅", 35520 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
                sb4.append((int) bArr[i13]);
                sb4.append(m7057("ཌ㙛綷ꌖ\uea61ᇎ圧鹵얕", 14682 - TextUtils.lastIndexOf("", '0')).intern());
                throw new ie(sb4.toString());
            }
        }
        if (i14 != 0) {
            if (i14 != 1) {
                bArr4[i14] = 61;
                iM7052 += m7052(bArr4, bArr3, iM7052, bArr2);
            } else {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(m7057("༗矞ﺬ敺\uec44匞\udbb6䋕즎の뜳㸙ꛩⶽ钉ᬙ舷ए燓\uf8bf罹\ue648洲헴峞쏟䩫녑㡐ꃬ➸꺏ᕷ鰲̖讝", 30931 - Color.alpha(0)).intern());
                sb5.append(i11 - 1);
                throw new ie(sb5.toString());
            }
        }
        byte[] bArr5 = new byte[iM7052];
        System.arraycopy(bArr3, 0, bArr5, 0, iM7052);
        f2443 = (f2445 + 105) % 128;
        return bArr5;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static byte[] m7054(String str) throws ie {
        f2445 = (f2443 + 55) % 128;
        byte[] bytes = str.getBytes();
        byte[] bArrM7059 = m7059(bytes, bytes.length);
        f2443 = (f2445 + 5) % 128;
        return bArrM7059;
    }
}
