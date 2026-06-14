package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class jb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2684 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2685 = 122;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2686 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f2687;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private JSONObject f2688;

    jb(JSONObject jSONObject) {
        this(jSONObject, UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final JSONObject m7182() {
        int i10 = f2686;
        JSONObject jSONObject = this.f2688;
        f2684 = (i10 + 17) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONObject m7183() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m7181("\f\ufff9ￜ\f\u000b\u0007\b\ufff9", 8 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, TextUtils.lastIndexOf("", '0', 0, 0) + 8, (KeyEvent.getMaxKeyCode() >> 16) + Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE).intern(), this.f2688);
        jSONObject.put(m7181("\b\b￼\ufff7", 4 - Color.argb(0, 0, 0, 0), false, 4 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 230).intern(), this.f2687);
        int i10 = f2686 + 47;
        f2684 = i10 % 128;
        if (i10 % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m7184() {
        int i10 = f2684 + 53;
        f2686 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2687;
        }
        throw null;
    }

    jb(JSONObject jSONObject, String str) {
        this.f2688 = jSONObject;
        this.f2687 = str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7181(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f2685);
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
