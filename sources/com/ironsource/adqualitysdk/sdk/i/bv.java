package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.text.AndroidCharacter;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jp.maio.sdk.android.AdFullscreenActivity;
import jp.maio.sdk.android.HtmlBasedAdActivity;
import jp.maio.sdk.android.MaioAds;
import jp.maio.sdk.android.MaioAdsInstance;
import jp.maio.sdk.android.MaioAdsListener;
import jp.maio.sdk.android.MaioAdsListenerInterface;

/* JADX INFO: loaded from: classes7.dex */
public final class bv extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1085 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f1086 = 2737150361340098310L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1087;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1088;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1089;

    public bv(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5830(MaioAdsListenerInterface maioAdsListenerInterface) {
        int i10 = f1085 + 45;
        f1088 = i10 % 128;
        int i11 = i10 % 2;
        m5831(maioAdsListenerInterface);
        if (i11 != 0) {
            int i12 = 17 / 0;
        }
        int i13 = f1085 + 55;
        f1088 = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m5831(MaioAdsListenerInterface maioAdsListenerInterface) {
        int i10 = f1088 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1085 = i10 % 128;
        int i11 = i10 % 2;
        MaioAds.setMaioAdsListener(maioAdsListenerInterface);
        if (i11 == 0) {
            int i12 = 9 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1085 + 3;
        f1088 = i10 % 128;
        if (i10 % 2 == 0) {
            return MaioAds.getSdkVersion();
        }
        MaioAds.getSdkVersion();
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5829("嵘ڍ呙컞媒뽱愄姊᷑㞴哑廮ꚪ斷⺹䮗蓧繓", (char) (8492 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), "㜆梂俀◼", ViewConfiguration.getJumpTapTimeout() >> 16, "倕ʽ⬙猡").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bv.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bv.m5830((MaioAdsListenerInterface) list.get(0));
                return null;
            }
        });
        int i10 = f1088 + 13;
        f1085 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 84 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5829(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1086) ^ ((long) f1089)) ^ ((long) f1087));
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

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    final Class mo5351(String str) {
        int i10 = f1085 + 37;
        f1088 = i10 % 128;
        byte b10 = 2;
        if (i10 % 2 != 0) {
            str.hashCode();
            throw null;
        }
        switch (str.hashCode()) {
            case -1799290762:
                if (!str.equals(m5829("叅ᮂ\ued98㶰\u008b氤䨇", (char) View.combineMeasuredStates(0, 0), "㜆梂俀◼", (ViewConfiguration.getKeyRepeatDelay() >> 16) - 1996938545, "켦濫첈늖").intern())) {
                    b10 = -1;
                } else {
                    f1085 = (f1088 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                    b10 = 0;
                }
                break;
            case -1455130644:
                if (!str.equals(m5829("뗵\ue8f3⃐眳䏷꧕짯딠塼㑵ᷴ놗႟䶹䓠涼㒭襕飰䡫厱㡦琫\ue571漪鹃岆♒оﬞ뜮籣줃ﷻ吚⋘삲焮蔳縑", (char) (ImageFormat.getBitsPerPixel(0) + 29531), "㜆梂俀◼", View.MeasureSpec.getMode(0), "狕Ȑ娉譳").intern())) {
                    b10 = -1;
                } else {
                    f1085 = (f1088 + 19) % 128;
                }
                break;
            case -1303622385:
                if (!str.equals(m5829("ែ\ued8e\ue61c珇爍✻ይ㗿乾\ueade㕛Ẁ鏶曠\ue249ᬨ\ue56cꇈ◜鱗왶羀歊小", (char) (AndroidCharacter.getMirror('0') - '0'), "㜆梂俀◼", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "旍ṱ㌙篃").intern())) {
                    b10 = -1;
                } else {
                    int i11 = f1088 + 97;
                    f1085 = i11 % 128;
                    b10 = i11 % 2 != 0 ? (byte) 7 : (byte) 122;
                }
                break;
            case -1069735125:
                b10 = !str.equals(m5829("㴟㶚蟖㵨䴾渢ꄽỲ\uf464\u196e괈ꍨ鷼뗎셣", (char) (KeyEvent.normalizeMetaState(0) + 5172), "㜆梂俀◼", (-485324351) - (ViewConfiguration.getEdgeSlop() >> 16), "솗\u1289㓣䄔").intern()) ? (byte) -1 : (byte) 5;
                break;
            case -278703286:
                if (!str.equals(m5829("ꔋ\ue635좎㪛לּ禲腇䊅ﻁᰲ\ue8c9泊毦隿\ueb2f", (char) (KeyEvent.normalizeMetaState(0) + 13708), "㜆梂俀◼", View.MeasureSpec.makeMeasureSpec(0, 0) + 883629837, "ච\uab1f谴퀵").intern())) {
                    b10 = -1;
                } else {
                    f1085 = (f1088 + 43) % 128;
                    b10 = 6;
                }
                break;
            case 357386522:
                b10 = !str.equals(m5829("ꥭ쐯灀᳔ￋ㭲㍏\uecd9ࢦꖯ븄髮㋟맰ɧṐ；\uf6b7搒", (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16046), "㜆梂俀◼", (ViewConfiguration.getWindowTouchSlop() >> 8) - 1199606495, "ⅾ罵꺸ㄾ").intern()) ? (byte) -1 : (byte) 3;
                break;
            case 1819361677:
                if (!str.equals(m5829("䯬囁赘讻\ude17生题聪㏧인ೇ숎媺䵣㌅渪픲\uee8a䵰甴", (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), "㜆梂俀◼", ViewConfiguration.getScrollBarFadeDuration() >> 16, "㪑뀦镥\ue293").intern())) {
                    b10 = -1;
                } else {
                    f1088 = (f1085 + 37) % 128;
                    b10 = 1;
                }
                break;
            case 1914325723:
                if (!str.equals(m5829("雌ⷈ蜫\ud966캂\uf096닁닏筹鏎주륱尐\u0c54粇ུ\ue582㾿绥\uea61僵蛑跶ꊒꈖ꤮湫䫑ᣁ㡩㙡䄷砽勁ឺ龝➞礔㾮", (char) (6731 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), "㜆梂俀◼", 1851612817 - Color.argb(0, 0, 0, 0), "醯嵞䭮儚").intern())) {
                    b10 = -1;
                } else {
                    f1088 = (f1085 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                    b10 = 4;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return MaioAds.class;
            case 1:
            case 2:
                return AdFullscreenActivity.class;
            case 3:
            case 4:
                return HtmlBasedAdActivity.class;
            case 5:
                return MaioAdsInstance.class;
            case 6:
                return MaioAdsListener.class;
            case 7:
                return MaioAdsListenerInterface.class;
            default:
                return null;
        }
    }
}
