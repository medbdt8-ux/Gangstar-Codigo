package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.cm;
import com.ironsource.adqualitysdk.sdk.i.hz;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class cp {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hz.d f1372;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private cm f1373;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int f1374;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<String> f1375;

    public static class b extends cy implements ck {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f1376 = 1;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f1379 = 0;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f1382 = 6;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private cm.c f1383;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private cp f1384;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char[] f1381 = {'s', 'e', 't', 'M', 'i', 'n', 'D', 'p', 'h', 'F', 'o', 'r', 'C', 'c', 'k', 'S', 'a', 'u', 'l', 'W', 'R', 'f', 'w', 'I', 'A', 'y', 'E', 'q', 'O', 'm', 'd', 'v', 'x', 'z', '{', '|'};

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static long f1380 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f1378 = 718788942;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static char f1377 = 0;

        public b(List<String> list, int i10) {
            cp cpVar = new cp();
            this.f1384 = cpVar;
            cpVar.f1372 = new hz.d();
            this.f1384.f1375 = list;
            this.f1384.f1374 = i10;
            this.f1383 = new cm.c();
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m6222(String str, int i10, byte b10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f1381;
                    char c10 = f1382;
                    char[] cArr3 = new char[i10];
                    if (i10 % 2 != 0) {
                        i10--;
                        cArr3[i10] = (char) (cArr[i10] - b10);
                    }
                    if (i10 > 1) {
                        g.f2130 = 0;
                        while (true) {
                            int i11 = g.f2130;
                            if (i11 >= i10) {
                                break;
                            }
                            g.f2127 = cArr[i11];
                            g.f2128 = cArr[g.f2130 + 1];
                            if (g.f2127 == g.f2128) {
                                cArr3[g.f2130] = (char) (g.f2127 - b10);
                                cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                            } else {
                                g.f2129 = g.f2127 / c10;
                                g.f2125 = g.f2127 % c10;
                                g.f2131 = g.f2128 / c10;
                                g.f2126 = g.f2128 % c10;
                                if (g.f2125 == g.f2126) {
                                    g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                    g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                    int i12 = (g.f2129 * c10) + g.f2125;
                                    int i13 = (g.f2131 * c10) + g.f2126;
                                    int i14 = g.f2130;
                                    cArr3[i14] = cArr2[i12];
                                    cArr3[i14 + 1] = cArr2[i13];
                                } else if (g.f2129 == g.f2131) {
                                    g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                    g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                    int i15 = (g.f2129 * c10) + g.f2125;
                                    int i16 = (g.f2131 * c10) + g.f2126;
                                    int i17 = g.f2130;
                                    cArr3[i17] = cArr2[i15];
                                    cArr3[i17 + 1] = cArr2[i16];
                                } else {
                                    int i18 = (g.f2129 * c10) + g.f2126;
                                    int i19 = (g.f2131 * c10) + g.f2125;
                                    int i20 = g.f2130;
                                    cArr3[i20] = cArr2[i18];
                                    cArr3[i20 + 1] = cArr2[i19];
                                }
                            }
                            g.f2130 += 2;
                        }
                    }
                    str2 = new String(cArr3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m6223(String str, char c10, String str2, int i10, String str3) {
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
                            cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1380) ^ ((long) f1378)) ^ ((long) f1377));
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

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private cp m6224() {
            f1379 = (f1376 + 47) % 128;
            this.f1384.f1373 = this.f1383.m6187();
            cp cpVar = this.f1384;
            f1379 = (f1376 + 29) % 128;
            return cpVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ck
        /* JADX INFO: renamed from: ｋ */
        public final Object mo5407(String str, List<Object> list, ch chVar) {
            byte b10 = 7;
            switch (str.hashCode()) {
                case -1930334554:
                    if (!str.equals(m6222("\u0001\u0002\u0003\u000e\u0004\r\u0007\u0011\u000b\u0014\u0000\u0004\r\n\u0080", Color.alpha(0) + 15, (byte) (12 - ExpandableListView.getPackedPositionChild(0L))).intern())) {
                        b10 = -1;
                    } else {
                        f1379 = (f1376 + 37) % 128;
                    }
                    break;
                case -1826216039:
                    b10 = !str.equals(m6222("\u0001\u001a\r\u0007\u001b\u001c\f\u0011\u0018\u0006", 10 - View.getDefaultSize(0, 0), (byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 108)).intern()) ? (byte) -1 : (byte) 14;
                    break;
                case -994397843:
                    if (!str.equals(m6223("\u07bc\uf046ꞣ擛Ḳ굇虏饕藸김ᢕ\ue63d\udf25\ue333寙\uefc2벢沂", (char) (53139 - Color.argb(0, 0, 0, 0)), "\u0000\u0000\u0000\u0000", (-1) - TextUtils.lastIndexOf("", '0', 0, 0), "\udd54蠠鎜\uf7cf").intern())) {
                        b10 = -1;
                    } else {
                        f1379 = (f1376 + 67) % 128;
                        b10 = 6;
                    }
                    break;
                case -941967812:
                    b10 = !str.equals(m6223("㳬匾㪖\uf8f9ÿ뗰湸輦\ude0cꌥ䤕姮쮷冷ഢ歭\udeef匚", (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 25368), "\u0000\u0000\u0000\u0000", ExpandableListView.getPackedPositionType(0L), "꿖␃᧩ţ").intern()) ? (byte) -1 : (byte) 3;
                    break;
                case -770599694:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\u0000\b\u0001\t\n\u000b\u0006\u000e\u0006\u0007\u0013s", 19 - TextUtils.indexOf("", ""), (byte) (7 - Process.getGidForName(""))).intern()) ? (byte) -1 : (byte) 0;
                    break;
                case -235079533:
                    b10 = !str.equals(m6223("쪱鲚쎅髩쭌蓣\udb0e☚❳䝓辋ዦ蕃\ue46b룣ኖ폀鳚", (char) (28439 - ImageFormat.getBitsPerPixel(0)), "\u0000\u0000\u0000\u0000", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "춛\u16fdᡟ潯").intern()) ? (byte) -1 : (byte) 12;
                    break;
                case -213689933:
                    if (!str.equals(m6222("\u0001\u0002\u0003\b\u0006\u0016\u0016\u0006\u0017\u0014\u0004\r\u0014\u001a\u0003\u0013\u0005\u0007\u0002\u0000\u0013\u0007{", ExpandableListView.getPackedPositionChild(0L) + 24, (byte) (8 - (ViewConfiguration.getPressedStateDuration() >> 16))).intern())) {
                        b10 = -1;
                    } else {
                        f1376 = (f1379 + 49) % 128;
                        b10 = 5;
                    }
                    break;
                case 46561673:
                    b10 = !str.equals(m6223("됭⮴\ue316胁爔⿋쀹外뚰☆\uf6e1ꇨꠝꋦ䞢滨邠", (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 14379), "\u0000\u0000\u0000\u0000", ExpandableListView.getPackedPositionType(0L) + 1793157603, "\ue391\ue169⩪ᄸ").intern()) ? (byte) -1 : (byte) 11;
                    break;
                case 94094958:
                    b10 = !str.equals(m6223("䐒ỗ\ua6fb۱\u1ad6", (char) (60377 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", (-561048011) - View.MeasureSpec.makeMeasureSpec(0, 0), "㗥輖\ud8de\ue5eb").intern()) ? (byte) -1 : (byte) 17;
                    break;
                case 841006591:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\u0000\b\u0001\t\n\u000b\u0006\u0010\u0006¼¼\u0007\u0013\u0003\u0005\u000b\u0004Ã", 24 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (80 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern()) ? (byte) -1 : (byte) 8;
                    break;
                case 902024524:
                    b10 = !str.equals(m6222("\u0005\u0000\u0001\u0003\u0011\u0004\u0013\u0007\u001b\u0016", (ViewConfiguration.getTouchSlop() >> 8) + 10, (byte) ((ViewConfiguration.getEdgeSlop() >> 16) + 33)).intern()) ? (byte) -1 : (byte) 15;
                    break;
                case 923334616:
                    b10 = !str.equals(m6222("\u000e\f\u0001\u0003\u000b\u001c\u000e\u0006\u0007\u0013\u000f\u0002\u0002\u0003\t\u000b\u009d", Color.rgb(0, 0, 0) + 16777233, (byte) (TextUtils.indexOf((CharSequence) "", '0') + 58)).intern()) ? (byte) -1 : (byte) 16;
                    break;
                case 1080975014:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u000e\u0004\r\u0007\u0011\u000b\u0014\u0000\u0011\u0006\u0016\u0013\u0000\u000e\u0001\n\u0010\u0000\u0001", 22 - TextUtils.getOffsetAfter("", 0), (byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 99)).intern()) ? (byte) -1 : (byte) 9;
                    break;
                case 1083215325:
                    b10 = !str.equals(m6223("\udc7c䨖푌筫益⬓㲑\ue0d9ꋡ罡ᨘ孨귥\ua4ce篙鲮", (char) (36656 - Color.alpha(0)), "\u0000\u0000\u0000\u0000", ViewConfiguration.getPressedStateDuration() >> 16, "䭚圂あ첏").intern()) ? (byte) -1 : (byte) 13;
                    break;
                case 1202614773:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u000e\u0004\r\u0007\u0011\t\u000e\r\u000b\u0005\u0007\u0012\u0018\f\u0004\u0001\u0002é", 21 - TextUtils.indexOf("", ""), (byte) (118 - View.resolveSizeAndState(0, 0, 0))).intern()) ? (byte) -1 : (byte) 2;
                    break;
                case 1689765750:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\u0000\b\u0001\t\n\u000b\u0006\u0019\u0007\u0011\u000f\u0013\u0002\u0013\u0003\u0007\u0005\u0001\u0011\u0002\u0001", 28 - TextUtils.getOffsetBefore("", 0), (byte) (17 - TextUtils.indexOf((CharSequence) "", '0', 0, 0))).intern()) ? (byte) -1 : (byte) 4;
                    break;
                case 1766229249:
                    b10 = !str.equals(m6223("낷锸ꀎ疤\uf78cᰪ骄潃\ue5a3\ude70쐹ず⬞▂㼇渐䲳⎖䨆턍蚔௺⠑Ẁ暎咪", (char) (TextUtils.indexOf("", "", 0, 0) + 31177), "\u0000\u0000\u0000\u0000", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "쇅⧦줚챹").intern()) ? (byte) -1 : (byte) 1;
                    break;
                case 1833576080:
                    b10 = !str.equals(m6222("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\u0000\b\u0001\t\n\u000b\u0006\u001d\u0006\n\u0011\u0018\u0001", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20, (byte) ((Process.myPid() >> 22) + Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)).intern()) ? (byte) -1 : (byte) 10;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    this.f1384.f1372.m7007(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 1:
                    this.f1384.f1372.m6999(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 2:
                    this.f1384.f1372.m7010(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 3:
                    this.f1384.f1372.m7009(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 4:
                    this.f1384.f1372.m7003(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 5:
                    this.f1384.f1372.m7006(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 6:
                    this.f1384.f1372.m7005(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 7:
                    this.f1384.f1372.m7004(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 8:
                    this.f1384.f1372.m6998(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    int i10 = f1379 + 45;
                    f1376 = i10 % 128;
                    if (i10 % 2 != 0) {
                        return this;
                    }
                    throw null;
                case 9:
                    this.f1384.f1372.m7001(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 10:
                    this.f1384.f1372.m6996(((Integer) cy.m6435(list, 0, Integer.class)).intValue());
                    return this;
                case 11:
                    this.f1384.f1372.m7008(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 12:
                    this.f1384.f1372.m6997(((Boolean) cy.m6435(list, 0, Boolean.class)).booleanValue());
                    return this;
                case 13:
                    this.f1383.m6184((Class) cy.m6435(list, 0, Class.class));
                    return this;
                case 14:
                    this.f1383.m6185((Class) cy.m6435(list, 0, Class.class));
                    return this;
                case 15:
                    this.f1383.m6186((Class) cy.m6435(list, 0, Class.class));
                    return this;
                case 16:
                    du duVar = (du) cy.m6435(list, 0, du.class);
                    this.f1383.m6183(duVar);
                    this.f1384.f1372.m7000(duVar);
                    return this;
                case 17:
                    return m6224();
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final hz m6220(hy hyVar) {
        return this.f1372.m7002(hyVar, this.f1375, this.f1374);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final cm m6221() {
        return this.f1373;
    }
}
