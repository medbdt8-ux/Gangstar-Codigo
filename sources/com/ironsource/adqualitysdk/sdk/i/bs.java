package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.Moloco;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bs extends bg {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1013 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1017;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f1018 = {5107, 22858, 34495, 62407, 14621, 26222, 54241, 6381, 18014, 45840, 63689, 55806, 37735, 19625, 14829, 62268, 44155, 6552, 53952, 35842, 31060, 12973, 61403, 22789, 4781, 53220, 47413, 'M', 19156, 38170, 57438, 10895, 30152, 'M', 19156, 38170, 57438, 10895, 30152, 49187, 2937, 817, 18863, 38485, 58153, 10739, 30368, 50014, 2052, 22235, 41879, 59483, 13591, 33745, 51325, 26933, 9090, 64589, 35145, 17367, 7326, 43352, 25124, 15597, 51626, 33334, 24364, 59894, 41538, 32578, 2515, 49811, 40799, 10268, 58078, 49081, 18537, 1313, 57321, 26864, 9559, 65481, 34945, 17740, 7708, 43214, 37759, 55799, 1571, 29540, 47526, 59133, 21289, 38977, 50820, 13252, 30774, 42324, 'M', 19166, 38162, 57432, 10893, 30163, 49163, 2930, 21942, 41178, 60192, 13935, 32939, 'M', 19145, 38167, 57432, 10888, 30182, 49153, 2921, 21937, 41189, 60199, 13949, 32957, 'c', 19156, 38171, 57375, 10881, 30152, 49166, 2930, 21947, 41212, 60256, 13946, 32928, 51988, 5652, 24717, 43989, 62981, 16713, 35730, 55023, 8569, 27745, 46761, 483, 19495, 38555, 57807, 11295, 30534, 49566, 3211, 22273, 41589, 60594, 14307, 33315, 52590, 6054, 25171, 44377, 63383, 17116, 36108, 55370, 8891, 28159, 47143, 885, 19897, 39080, 58152, 11666, 30915, 49943, 3679, 22662, 41922, 60978, 14647, 33721, 52989, 6443, 25708, 44708, 63829, 17531, 36483, 55757, 9230, 28486, 47516, 1275, 20263, 39527, 58559, 12269, 31307, 50307, 21479, 6523, 50851, 46065, 31025, 9840, 37783, 22733, 1581, 62276, 47246, 26068, 54022, 39074, 17914, 13112, 'g', 19166, 38146, 57468, 10883, 30155, 49165, 2942, 21943, 41152, 60202, 13922, 32909, 51985, 5705, 24705, 43985, 62981, 16709, 35716, 'g', 19166, 38146, 57459, 10893, 30153, 49164, 2936, 21930, 41170, 60202, 13914, 32940, 51984, 5709, 24761, 43993, 63000, 16722, 35716, 55026, 8498, 27744, 's', 19166, 38146, 57459, 10893, 30153, 49164, 2936, 21930, 41170, 60202, 13914, 32940, 51984, 5709, 24761, 43993, 63000, 16722, 35716, 55026, 8498, 27744};

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f1014 = 581432207710898875L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1016 = 6;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1015 = {'A', 'd', 'F', 'o', 'r', 'm', 'a', 't', 'T', 'y', 'p', 'e', 'B', 'n', 'S', 'h', 'w', 'L', 'i', 's', 'I', 'l', 'R', 'c', '.', 'k', 'x', 'v', 'V', 'C', 'D', 'E', 'G', 'H', 'J', 'K'};

    public bs(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ Object m5721() {
        int i10 = f1017 + 11;
        f1013 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5722();
        }
        int i11 = 87 / 0;
        return m5722();
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Object m5722() {
        f1017 = (f1013 + 5) % 128;
        Moloco moloco = Moloco.INSTANCE;
        int i10 = f1017 + 99;
        f1013 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 73 / 0;
        }
        return moloco;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5723(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1018[i10 + i12]) ^ (((long) i12) * f1014)) ^ ((long) c10));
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5725(Banner banner, BannerAdShowListener bannerAdShowListener) {
        f1013 = (f1017 + 69) % 128;
        m5726(banner, bannerAdShowListener);
        int i10 = f1013 + 7;
        f1017 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ BannerAdShowListener m5727(Banner banner) {
        int i10 = f1013 + 51;
        f1017 = i10 % 128;
        int i11 = i10 % 2;
        BannerAdShowListener bannerAdShowListenerM5724 = m5724(banner);
        if (i11 != 0) {
            int i12 = 66 / 0;
        }
        f1017 = (f1013 + 43) % 128;
        return bannerAdShowListenerM5724;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5723(219 - View.MeasureSpec.getSize(0), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), 20 - View.resolveSizeAndState(0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bs.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bs.m5721();
            }
        });
        map.put(m5723(Color.green(0) + 239, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 23 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bs.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bs.m5727((Banner) list.get(0));
            }
        });
        map.put(m5723(262 - Color.green(0), (char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bs.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bs.m5725((Banner) list.get(0), (BannerAdShowListener) list.get(1));
                return null;
            }
        });
        f1013 = (f1017 + 25) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5728(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1015;
                char c10 = f1016;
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

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        hx hxVarM6910;
        String strM5723;
        int i10 = f1017 + 31;
        f1013 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                hxVarM6910 = hs.m6907().m6910();
                KeyEvent.getModifierMetaStateMask();
                strM5723 = m5723(0, (char) (TextUtils.indexOf("", "", 1, 1) * 2144), 71 / (ExpandableListView.getPackedPositionForGroup(1) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 0L ? 0 : -1)));
            } else {
                hxVarM6910 = hs.m6907().m6910();
                strM5723 = m5723(((byte) KeyEvent.getModifierMetaStateMask()) + 1, (char) (TextUtils.indexOf("", "", 0, 0) + 5037), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 11);
            }
            return hxVarM6910.m6977(BuildConfig.class, strM5723.intern());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0348  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bs.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5726(Banner banner, BannerAdShowListener bannerAdShowListener) {
        int i10 = f1017 + 21;
        f1013 = i10 % 128;
        int i11 = i10 % 2;
        banner.setAdShowListener(bannerAdShowListener);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static BannerAdShowListener m5724(Banner banner) {
        int i10 = f1013 + 39;
        f1017 = i10 % 128;
        int i11 = i10 % 2;
        BannerAdShowListener adShowListener = banner.getAdShowListener();
        if (i11 != 0) {
            int i12 = 69 / 0;
        }
        return adShowListener;
    }
}
