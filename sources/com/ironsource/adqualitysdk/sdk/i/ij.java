package com.ironsource.adqualitysdk.sdk.i;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public final class ij {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2546 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2547 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2548 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2549 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2550 = -822320482;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7085(String str, String str2) {
        f2546 = (f2549 + 97) % 128;
        k.m7391(str, str2);
        f2549 = (f2546 + 35) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7086(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(m7087("듨\ud913\ud96c炙슕셩舲㪮籨㮈⋏", (char) Color.green(0), "\u0000\u0000\u0000\u0000", ImageFormat.getBitsPerPixel(0) - 839200162, "崄㮝\uf2cd瞷").intern(), 0);
        String string = sharedPreferences.getString(m7087("玸▣\u1fd5弒㍌듧츽ዕ\udbed⦚\ud8b1\ueeac쀍㐞旐맬ᜱ౽", (char) (2871 - Process.getGidForName("")), "\u0000\u0000\u0000\u0000", ViewConfiguration.getMinimumFlingVelocity() >> 16, "쉠⾻㡤Ћ").intern(), null);
        if (TextUtils.isEmpty(string)) {
            f2549 = (f2546 + 103) % 128;
            string = UUID.randomUUID().toString();
            sharedPreferences.edit().putString(m7087("玸▣\u1fd5弒㍌듧츽ዕ\udbed⦚\ud8b1\ueeac쀍㐞旐맬ᜱ౽", (char) (2872 - KeyEvent.keyCodeFromString("")), "\u0000\u0000\u0000\u0000", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "쉠⾻㡤Ћ").intern(), string).commit();
        }
        int i10 = f2549 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f2546 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 27 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m7089(String str, String str2) {
        f2546 = (f2549 + 101) % 128;
        k.m7411(str, str2);
        int i10 = f2546 + 97;
        f2549 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m7088(Context context) {
        int i10 = f2546 + 71;
        f2549 = i10 % 128;
        if (i10 % 2 == 0) {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            TextUtils.indexOf((CharSequence) "", 'a', 0);
            String string = Settings.Secure.getString(contentResolver, m7087("顶卵ࣉ嫳\u000bᛔ\udc55獚䗞낗", (char) 0, "\u0000\u0000\u0000\u0000", Drawable.resolveOpacity(0, 0), "模厺\uecd2쑤").intern());
            if (string != null) {
                return string;
            }
        } else {
            String string2 = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m7087("顶卵ࣉ嫳\u000bᛔ\udc55獚䗞낗", (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), "\u0000\u0000\u0000\u0000", Drawable.resolveOpacity(0, 0), "模厺\uecd2쑤").intern());
            if (string2 != null) {
                return string2;
            }
        }
        f2546 = (f2549 + 87) % 128;
        m7089(m7087("夸긴湧䫈猿쮶䑿\uf202Ⳓ\uf20a㫅Ὑ≾秉鿫䷝᷁厃ආ辀斚厈勯⢈萈垼풱贱몉優寓\ue237Ꮲ", (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), "\u0000\u0000\u0000\u0000", (-1971463032) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "蜟緜梊䙓").intern(), m7087("稝䐨럂⬅傤㘴⒭쿞ꉈ\ueec1칚놯\udbaaᷥ躾鵧㗤\ud880꿧ﯢᗷ鵊彎㽰茨뛶脇ಎ䇢説\uf57d䢺꯹Ⅶ\uaaf8芷\ue336唭℣꡷䫧䍌೬ʙ芕\udda5", (char) KeyEvent.keyCodeFromString(""), "\u0000\u0000\u0000\u0000", ViewConfiguration.getWindowTouchSlop() >> 8, "ｿ♇櫠ᭂ").intern());
        String strM7086 = m7086(context);
        f2546 = (f2549 + 23) % 128;
        return strM7086;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7087(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2547) ^ ((long) f2550)) ^ ((long) f2548));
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
}
