package com.ironsource.adqualitysdk.sdk.i;

import android.R;
import android.app.Activity;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.y;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends y<Activity> implements jh {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f3080 = 1;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f3081;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char[] f3082;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f3083;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String f3084;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private boolean f3085;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private a f3086;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f3087;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jh f3088;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f3089;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f3090;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Class f3091;

    public class a extends y.c {

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private static int f3120 = 0;

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private static char f3121 = 32113;

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private static int f3122 = 1;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private static long f3123 = 0;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private static int f3124 = 0;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f3125 = 47237;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static char f3126 = 50037;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char f3127 = 62251;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f3128 = 4704;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f3129 = false;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private boolean f3130;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private int f3131;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private String f3132;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f3133;

        public a(u uVar, JSONObject jSONObject) {
            m7625(jSONObject.optString(m7631("㪺ᆉ疂寅\ue9fe枒߃睛鼴壹홶❴짘樲", 14 - Drawable.resolveOpacity(0, 0)).intern()));
            m7629(jSONObject.optString(m7630((char) TextUtils.indexOf("", ""), View.combineMeasuredStates(0, 0), "갮茻턩윽⎓昇ﾽ\uf33b\uddaa\u1ae1殩타킄ጷ\ue7a3躒\uf73e鞬嵲政\ue588簿", "ᖢ圡ফ꺈", "\u0000\u0000\u0000\u0000").intern()));
            m7624(jSONObject.optInt(m7631("覟\u2065揬될ꮟ驛Ꚉ혖봝렃", View.MeasureSpec.getMode(0) + 9).intern(), -1));
            m7621(jSONObject.optBoolean(m7630((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 41393), TextUtils.indexOf("", "", 0, 0) - 231157941, "镮씢燜喊䅧螫ﾔ②戃鰥䤮쁮\ud969訮ⴘ갮擔", "䭼㣏뇲梡", "\u0000\u0000\u0000\u0000").intern()));
            m7622(jSONObject.optBoolean(m7631("䁩뎕㘯ⴳ柚\ude6e衛\uedff䁩뎕쌂顧簞濅㸵भ貟\uf34a㧕缷", 19 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern()));
            m7676(jSONObject.optString(m7630((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), ViewConfiguration.getScrollBarFadeDuration() >> 16, "ᴛ몟垙\ud8cb橝醕꿃牞\ue8ff㯄", "풯毹惵僑", "\u0000\u0000\u0000\u0000").intern()));
            m7677(TextUtils.isEmpty(jSONObject.optString(m7630((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (-1512378515) - (Process.myPid() >> 22), "뵧̙הּ윢躒鈐먬흙塠", "涎\udaefꮥꜵ", "\u0000\u0000\u0000\u0000").intern())) ? null : Arrays.asList(jSONObject.optString(m7630((char) Gravity.getAbsoluteGravity(0, 0), (-1512378516) - ImageFormat.getBitsPerPixel(0), "뵧̙הּ윢躒鈐먬흙塠", "涎\udaefꮥꜵ", "\u0000\u0000\u0000\u0000").intern()).split(m7631("쵋ꁓ", 1 - View.resolveSizeAndState(0, 0, 0)).intern())));
            m7680(jSONObject.optBoolean(m7630((char) (33839 - TextUtils.lastIndexOf("", '0', 0, 0)), TextUtils.lastIndexOf("", '0', 0, 0) + 1, "꒚꓀⯺巳耉\ue09c\ueea6윁搋\u05c9꾖錰\ufdc8늒", "וֹ橂ォ쮄", "\u0000\u0000\u0000\u0000").intern()));
            m7678(jSONObject.optBoolean(m7630((char) (AndroidCharacter.getMirror('0') + 54709), (ViewConfiguration.getScrollBarSize() >> 8) + 672220698, "庞쯚攣孩檐鸙轵\ufdd0喺퀇\uf5b7\ue181뛭", "᩵ᅆ\ue528ᯕ", "\u0000\u0000\u0000\u0000").intern(), true));
            m7679(!TextUtils.isEmpty(jSONObject.optString(m7630((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + (-1)), (-1) - ExpandableListView.getPackedPositionChild(0L), "ᴛ몟垙\ud8cb橝醕꿃牞\ue8ff㯄", "풯毹惵僑", "\u0000\u0000\u0000\u0000").intern())) || jSONObject.optBoolean(m7631("계\uffd8爏葈婣\u1af5鼷䯾ᆣ㼅쮹ƴꮟ驛\uee27縆", TextUtils.indexOf("", "") + 16).intern()) || jSONObject.optBoolean(m7631("계\uffd8爏葈婣\u1af5칦㡫\ud988랮짘樲쮹ƴꮟ驛\uee27縆", View.resolveSizeAndState(0, 0, 0) + 18).intern()));
            m7675(jSONObject.optBoolean(m7631("계\uffd8爏葈婣\u1af5鼷䯾ᆣ㼅쮹ƴꮟ驛\uee27縆", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 16).intern()));
            m7671(jSONObject.optBoolean(m7631("계\uffd8\udbe1ꁔ吙츻뀂ꑴ\ue1f4援", 10 - (KeyEvent.getMaxKeyCode() >> 16)).intern()));
            m7673(jSONObject.optBoolean(m7630((char) (View.MeasureSpec.getMode(0) + 15751), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1143981356, "뚇ᕭ鰬䃡\uecf8ꐇ샞䬂夰濹譅ꉮ\u0efc谤ꇱ沞㘼ﭔ栃", "Ȿ⿅蝄䨽", "\u0000\u0000\u0000\u0000").intern()));
            m7670(jSONObject.optBoolean(m7630((char) (ExpandableListView.getPackedPositionChild(0L) + 64785), View.MeasureSpec.makeMeasureSpec(0, 0) + 1520117454, "집\u1adb赟ꪫ\u0f6f顐ʑ\ua8cd\ue96f\uf265\ue5df涻톀䘩石鍃\ue85d", "칿鬦ၚ쿽", "\u0000\u0000\u0000\u0000").intern()));
            m7672(jSONObject.optBoolean(m7630((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 240915368 - TextUtils.indexOf((CharSequence) "", '0'), "䕾儲\ue07b㬊\uab6c헓￬⨺ԥ", "ꧬ尓쌎\uf438", "\u0000\u0000\u0000\u0000").intern()));
            m7674(kb.m7428(jSONObject.optJSONArray(m7631("߃睛ᆣ㼅섗뛫\uf5ab\u2e66⻳鷷셝鉸暤舘", (ViewConfiguration.getTouchSlop() >> 8) + 13).intern())));
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private a m7621(boolean z10) {
            int i10 = f3124;
            int i11 = i10 + 53;
            f3122 = i11 % 128;
            if (i11 % 2 == 0) {
                this.f3130 = z10;
                int i12 = 7 / 0;
            } else {
                this.f3130 = z10;
            }
            int i13 = i10 + 43;
            f3122 = i13 % 128;
            if (i13 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private a m7622(boolean z10) {
            int i10 = (f3124 + 23) % 128;
            f3122 = i10;
            this.f3129 = z10;
            f3124 = (i10 + 55) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static /* synthetic */ boolean m7623(a aVar) {
            int i10 = f3124 + 67;
            f3122 = i10 % 128;
            int i11 = i10 % 2;
            boolean z10 = aVar.f3130;
            if (i11 != 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        static /* synthetic */ String m7626(a aVar) {
            int i10 = f3124 + 25;
            int i11 = i10 % 128;
            f3122 = i11;
            int i12 = i10 % 2;
            String str = aVar.f3132;
            if (i12 == 0) {
                int i13 = 29 / 0;
            }
            f3124 = (i11 + 57) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        static /* synthetic */ int m7627(a aVar) {
            int i10 = f3124;
            f3122 = (i10 + 63) % 128;
            int i11 = aVar.f3131;
            int i12 = i10 + 23;
            f3122 = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 54 / 0;
            }
            return i11;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static /* synthetic */ String m7628(a aVar) {
            int i10 = f3124;
            f3122 = (i10 + 61) % 128;
            String str = aVar.f3133;
            int i11 = i10 + 91;
            f3122 = i11 % 128;
            if (i11 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static /* synthetic */ boolean m7632(a aVar) {
            int i10 = f3124;
            f3122 = (i10 + 69) % 128;
            boolean z10 = aVar.f3129;
            int i11 = i10 + 37;
            f3122 = i11 % 128;
            if (i11 % 2 != 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m7625(String str) {
            int i10 = f3124;
            this.f3132 = str;
            int i11 = i10 + 65;
            f3122 = i11 % 128;
            if (i11 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private a m7629(String str) {
            int i10 = f3124 + 65;
            f3122 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f3133 = str;
                return this;
            }
            this.f3133 = str;
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private a m7624(int i10) {
            int i11 = f3122 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
            int i12 = i11 % 128;
            f3124 = i12;
            if (i11 % 2 == 0) {
                this.f3131 = i10;
                int i13 = i12 + 101;
                f3122 = i13 % 128;
                if (i13 % 2 != 0) {
                    return this;
                }
                throw null;
            }
            this.f3131 = i10;
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m7631(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f3127)) ^ ((c11 >>> 5) + f3128)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f3125) ^ ((c12 + i12) ^ ((c12 << 4) + f3126))));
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

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m7630(char c10, int i10, String str, String str2, String str3) {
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
                    char[] cArr4 = (char[]) cArr2.clone();
                    char[] cArr5 = (char[]) cArr.clone();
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
                            cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f3123) ^ ((long) f3120)) ^ ((long) f3121));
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

    static {
        m7590();
        f3084 = m7599(KeyEvent.getDeadChar(0, 0) + 39, (byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 19), "\u0002\r\u0017\u0012\u0000\u000f\u000f\b\u001a\u0014\u001e\u0012\u0005\u0007\u0014\u000b\u0007\u0018\u001a\u0006\t\u0004\u0003\u0000\u0012\b\u001d\u0014\u0012\b\u001d\u0014\u0006\f\u0015\u0018\u0010\u001a\u0081").intern();
        int i10 = f3080 + 7;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    u(JSONObject jSONObject, iq iqVar) {
        super(iqVar);
        this.f3090 = false;
        this.f3089 = false;
        this.f3087 = false;
        this.f3085 = false;
        m7613(jSONObject);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private boolean m7589(Activity activity) {
        Class<?> cls = activity.getClass();
        if (this.f3091 == null) {
            f3081 = (f3080 + 53) % 128;
            return false;
        }
        if (!a.m7623(this.f3086)) {
            return this.f3091.isAssignableFrom(cls);
        }
        f3080 = (f3081 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return this.f3091.equals(cls);
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static void m7590() {
        f3083 = (char) 6;
        f3082 = new char[]{'A', 'c', 't', 'i', 'v', 'y', 'd', 'H', 'a', 'n', 'l', 'e', 'r', 'E', 'o', ' ', 'g', 'N', 'S', 'j', 's', ':', 'm', '.', 'u', 'q', 'k', 'h', 'w', 'B', 'C', 'D', 'F', 'G', 'I', 'J'};
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private jh m7591() {
        int i10 = f3080;
        jh jhVar = this.f3088;
        f3081 = (i10 + 73) % 128;
        return jhVar;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ String m7592() {
        int i10 = (f3081 + 93) % 128;
        f3080 = i10;
        String str = f3084;
        f3081 = (i10 + 75) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ boolean m7594(u uVar) {
        int i10 = (f3080 + 69) % 128;
        f3081 = i10;
        boolean z10 = uVar.f3087;
        f3080 = (i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Class m7598(u uVar, Class cls) {
        int i10 = (f3080 + 111) % 128;
        f3081 = i10;
        uVar.f3091 = cls;
        int i11 = i10 + 99;
        f3080 = i11 % 128;
        if (i11 % 2 != 0) {
            return cls;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ a m7603(u uVar) {
        int i10 = f3080;
        int i11 = i10 + 101;
        f3081 = i11 % 128;
        int i12 = i11 % 2;
        a aVar = uVar.f3086;
        if (i12 != 0) {
            throw null;
        }
        f3081 = (i10 + 103) % 128;
        return aVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ jh m7605(u uVar) {
        f3081 = (f3080 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        jh jhVarM7591 = uVar.m7591();
        f3080 = (f3081 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return jhVarM7591;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m7608(Activity activity) {
        int i10 = f3081 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f3080 = i10 % 128;
        int i11 = i10 % 2;
        String strM7593 = m7593(activity);
        if (i11 == 0) {
            int i12 = 50 / 0;
        }
        int i13 = f3081 + 61;
        f3080 = i13 % 128;
        if (i13 % 2 != 0) {
            return strM7593;
        }
        throw null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
        m7609(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.2
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).onActivityCreated(activity, bundle);
                    u.m7606();
                    u.m7602(u.this, false);
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        u.m7607(u.this, false);
                        return;
                    }
                    u.m7607(u.this, bundle2.getBoolean(u.m7592()));
                    if (u.m7600(u.this)) {
                        u.m7602(u.this, true);
                    }
                    u.m7597(u.this, true);
                }
            }
        });
        int i10 = f3080 + 69;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 97 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        m7609(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.4
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.4.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            u.m7605(u.this).onActivityDestroyed(activity);
                        }
                    });
                    if (u.m7596(u.this) && u.m7600(u.this) && activity.isFinishing()) {
                        u.this.m7615(activity);
                    }
                }
            }
        });
        f3081 = (f3080 + 21) % 128;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.6
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).onActivityPaused(activity);
                }
            }
        });
        int i10 = f3080 + 83;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        m7609(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.7
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.7.4
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            u.m7605(u.this).onActivityResumed(activity);
                        }
                    });
                    u.m7611(u.this, false);
                    u.m7602(u.this, true);
                    if ((!u.m7600(u.this) || u.m7610(u.this)) && !activity.isFinishing()) {
                        u uVar = u.this;
                        Activity activity2 = activity;
                        uVar.m7618(activity2, u.m7608(activity2));
                    }
                    u.m7597(u.this, false);
                }
            }
        });
        int i10 = f3081 + 39;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        m7609(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.10
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).onActivitySaveInstanceState(activity, bundle);
                    Bundle bundle2 = bundle;
                    if (bundle2 != null) {
                        bundle2.putBoolean(u.m7592(), u.m7600(u.this));
                    }
                    u.m7611(u.this, true);
                }
            }
        });
        int i10 = f3081 + 91;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(final Activity activity) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.8
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).onActivityStarted(activity);
                }
            }
        });
        int i10 = f3081 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 99 / 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(final Activity activity) {
        m7609(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.9
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.9.3
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            u.m7605(u.this).onActivityStopped(activity);
                        }
                    });
                    if (u.m7596(u.this) && !u.m7594(u.this) && activity.isFinishing()) {
                        u.this.m7615(activity);
                    }
                }
            }
        });
        f3080 = (f3081 + 103) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ */
    final /* synthetic */ View mo4875(Activity activity) {
        int i10 = f3081 + 77;
        f3080 = i10 % 128;
        Activity activity2 = activity;
        if (i10 % 2 == 0) {
            m7604(activity2);
            throw null;
        }
        View viewM7604 = m7604(activity2);
        f3080 = (f3081 + 63) % 128;
        return viewM7604;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static String m7593(Activity activity) {
        int i10 = f3080 + 45;
        f3081 = i10 % 128;
        int i11 = i10 % 2;
        int iHashCode = activity.hashCode();
        if (i11 == 0) {
            return Integer.toHexString(iHashCode);
        }
        Integer.toHexString(iHashCode);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m7600(u uVar) {
        int i10 = f3081;
        int i11 = i10 + 81;
        f3080 = i11 % 128;
        int i12 = i11 % 2;
        boolean z10 = uVar.f3090;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f3080 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 42 / 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m7606() {
        int i10 = (f3080 + 35) % 128;
        f3081 = i10;
        int i11 = i10 + 109;
        f3080 = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ */
    final /* bridge */ /* synthetic */ void mo4878(Activity activity, List list) {
        int i10 = f3081 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f3080 = i10 % 128;
        int i11 = i10 % 2;
        m7595(activity, (List<WebView>) list);
        if (i11 == 0) {
            int i12 = 89 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    final /* synthetic */ void mo7616(Activity activity) {
        f3081 = (f3080 + 43) % 128;
        m7615(activity);
        f3081 = (f3080 + 97) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final /* synthetic */ void mo7619(Activity activity, String str) {
        int i10 = f3081 + 17;
        f3080 = i10 % 128;
        int i11 = i10 % 2;
        m7618(activity, str);
        if (i11 == 0) {
            throw null;
        }
        f3080 = (f3081 + 109) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ boolean m7596(u uVar) {
        int i10 = f3080;
        f3081 = (i10 + 13) % 128;
        boolean z10 = uVar.f3089;
        f3081 = (i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m7601(u uVar, Activity activity) {
        f3081 = (f3080 + 19) % 128;
        boolean zM7589 = uVar.m7589(activity);
        int i10 = f3080 + 1;
        f3081 = i10 % 128;
        if (i10 % 2 == 0) {
            return zM7589;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m7607(u uVar, boolean z10) {
        int i10 = (f3081 + 97) % 128;
        f3080 = i10;
        uVar.f3090 = z10;
        int i11 = i10 + 77;
        f3081 = i11 % 128;
        if (i11 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m7610(u uVar) {
        int i10 = f3080 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        int i11 = i10 % 128;
        f3081 = i11;
        int i12 = i10 % 2;
        boolean z10 = uVar.f3085;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i11 + 111;
        f3080 = i13 % 128;
        if (i13 % 2 != 0) {
            return z10;
        }
        throw null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ironsource.adqualitysdk.sdk.i.jh
    /* JADX INFO: renamed from: ｋ */
    public final void mo4968(final Activity activity) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).mo4968(activity);
                }
            }
        });
        int i10 = f3081 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 86 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ boolean m7597(u uVar, boolean z10) {
        int i10 = (f3081 + 33) % 128;
        f3080 = i10;
        uVar.f3085 = z10;
        f3081 = (i10 + 109) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ boolean m7602(u uVar, boolean z10) {
        int i10 = f3081 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        int i11 = i10 % 128;
        f3080 = i11;
        int i12 = i10 % 2;
        uVar.f3089 = z10;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i11 + 83;
        f3081 = i13 % 128;
        if (i13 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static View m7604(Activity activity) {
        f3080 = (f3081 + 97) % 128;
        View viewFindViewById = activity.findViewById(R.id.content);
        f3081 = (f3080 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m7611(u uVar, boolean z10) {
        int i10 = f3080;
        f3081 = (i10 + 13) % 128;
        uVar.f3087 = z10;
        int i11 = i10 + 99;
        f3081 = i11 % 128;
        if (i11 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ｋ */
    final aa mo4881() {
        ab abVar = new ab();
        f3080 = (f3081 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return abVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final void m7613(JSONObject jSONObject) {
        a aVar = new a(this, jSONObject);
        m7657(aVar);
        this.f3086 = aVar;
        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.3

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f3100 = 1;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char[] f3101 = {'|', 242, 239, 239, 240, 238, 219, 221, 217, 228, 253, 245, 246, 246, 245, 242, 217, '\"', '[', 'r', 'p', 'p', 'I', 'F', 'j', 'n', 's', 'l', 'i', 'k', 'k', 'j', 'C', 'J', 'q', 'G', 'B', 'm', 'm', 'i', 'q', 's', 'I', 'G', 'j', 'C', 'B', 'w'};

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f3102;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m7620(String str, boolean z10, int[] iArr) throws UnsupportedEncodingException {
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
                        System.arraycopy(f3101, i10, cArr, 0, i11);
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

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                try {
                    u uVar = u.this;
                    u.m7598(uVar, Class.forName(a.m7626(u.m7603(uVar))));
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.3.2
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            u.this.m7614();
                        }
                    });
                    f3102 = (f3100 + 19) % 128;
                } catch (ClassNotFoundException e10) {
                    String strIntern = m7620("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000", true, new int[]{0, 17, 135, 0}).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m7620("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000", false, new int[]{17, 29, 0, 0}).intern());
                    sb2.append(a.m7626(u.m7603(u.this)));
                    sb2.append(m7620("\u0000\u0000", false, new int[]{46, 2, 74, 2}).intern());
                    sb2.append(e10.getLocalizedMessage());
                    k.m7411(strIntern, sb2.toString());
                }
            }
        });
        int i10 = f3081 + 75;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7614() {
        f3081 = (f3080 + 79) % 128;
        jg.m7241().m7247(this);
        int i10 = f3080 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7617() {
        int i10 = f3081 + 1;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            m7638((r) null);
            m7612((jh) null);
            jg.m7241().m7245(this);
            int i11 = 16 / 0;
            return;
        }
        m7638((r) null);
        m7612((jh) null);
        jg.m7241().m7245(this);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final void m7615(Activity activity) {
        f3080 = (f3081 + 17) % 128;
        super.mo7616(activity);
        this.f3090 = false;
        int i10 = f3080 + 45;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7599(int i10, byte b10, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f3082;
                char c10 = f3083;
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7612(jh jhVar) {
        int i10 = f3080 + 47;
        int i11 = i10 % 128;
        f3081 = i11;
        int i12 = i10 % 2;
        this.f3088 = jhVar;
        if (i12 != 0) {
            int i13 = 88 / 0;
        }
        int i14 = i11 + 13;
        f3080 = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ */
    final r<WebView, Activity> mo4876() {
        int i10 = (f3080 + 81) % 128;
        f3081 = i10;
        int i11 = i10 + 49;
        f3080 = i11 % 128;
        if (i11 % 2 != 0) {
            return this;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jh
    /* JADX INFO: renamed from: ﻐ, reason: avoid collision after fix types in other method */
    public final void mo4967(final Activity activity) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.u.5
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (u.m7601(u.this, activity)) {
                    u.m7605(u.this).mo4967(activity);
                }
            }
        });
        int i10 = f3080 + 5;
        f3081 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: avoid collision after fix types in other method and contains not printable characters */
    private void m7595(Activity activity, List<WebView> list) {
        f3080 = (f3081 + 55) % 128;
        kg.m7472(activity, WebView.class, a.m7627(this.f3086), a.m7628(this.f3086), false, false, null, this.f3086.f3187, list);
        f3080 = (f3081 + 37) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.t.m7584(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.u.a.m7632(r2.f3086) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.u.a.m7632(r2.f3086) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.t.m7582(r3);
        com.ironsource.adqualitysdk.sdk.i.u.f3081 = (com.ironsource.adqualitysdk.sdk.i.u.f3080 + 89) % 128;
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m7609(com.ironsource.adqualitysdk.sdk.i.it r3) {
        /*
            r2 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.u.f3081
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.u.f3080 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L19
            com.ironsource.adqualitysdk.sdk.i.u$a r0 = r2.f3086
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.u.a.m7632(r0)
            r1 = 38
            int r1 = r1 / 0
            if (r0 == 0) goto L2d
            goto L21
        L19:
            com.ironsource.adqualitysdk.sdk.i.u$a r0 = r2.f3086
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.u.a.m7632(r0)
            if (r0 == 0) goto L2d
        L21:
            com.ironsource.adqualitysdk.sdk.i.t.m7582(r3)
            int r3 = com.ironsource.adqualitysdk.sdk.i.u.f3080
            int r3 = r3 + 89
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.u.f3081 = r3
            return
        L2d:
            com.ironsource.adqualitysdk.sdk.i.t.m7584(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.u.m7609(com.ironsource.adqualitysdk.sdk.i.it):void");
    }

    /* JADX INFO: renamed from: ﾒ, reason: avoid collision after fix types in other method and contains not printable characters */
    final void m7618(Activity activity, String str) {
        int i10 = f3081 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f3080 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (!this.f3090) {
            this.f3090 = true;
            super.mo7619(activity, str);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ii.f2493, true);
        } catch (JSONException e10) {
            String strIntern = m7599(17 - View.getDefaultSize(0, 0), (byte) (98 - TextUtils.lastIndexOf("", '0')), "\u0001\u0002\u0003\u0004\u0005\u0004\u0003\u0000\u0006\f\b\t\n\u0007\u000b\u0006Õ").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7599((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 31, (byte) (73 - (ViewConfiguration.getWindowTouchSlop() >> 8)), "\u000e\r\r\u000f\r\u0010\t\u0007\t\u0000\n\u000f\f\t\u000f\f\u0014\b\u0017\u0006\n\u0007\u000e\u0003\u000f\u0010\u0014\u0015\u000f\b\u001b\u0015").intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
        }
        super.m7658(jSONObject, activity, str);
        int i11 = f3081 + 47;
        f3080 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }
}
