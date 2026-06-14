package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.Nullable;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.i.ap;
import com.ironsource.adqualitysdk.sdk.i.jc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class s extends IronSourceAdQuality {

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private static int f2979 = 0;

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    private static int f2980 = 1;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    private static char[] f2981;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    private static long f2982;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static s f2983;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private al f2984;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private ak f2986;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private jc f2987;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private iv f2988;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private at f2989;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private ix f2991;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private ISAdQualityAdListener f2992;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private af f2993;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private Context f2994;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ISAdQualityConfig f3000;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final ar f3001 = new ar();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f3002 = false;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f2999 = false;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private boolean f2996 = false;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private boolean f2995 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private boolean f2998 = false;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private ISAdQualityLogLevel f2997 = ISAdQualityLogLevel.INFO;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f2985 = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private final an f2990 = new an();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s$1, reason: invalid class name */
    final class AnonymousClass1 implements av {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        final /* synthetic */ String f3004;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        final /* synthetic */ boolean f3005;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        final /* synthetic */ Context f3006;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        final /* synthetic */ boolean f3007;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final /* synthetic */ boolean f3008;

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s$1$3, reason: invalid class name */
        final class AnonymousClass3 extends it {

            /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s$1$3$4, reason: invalid class name */
            final class AnonymousClass4 extends it {

                /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                private static short[] f3010 = null;

                /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                private static int f3011 = 0;

                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                private static int f3012 = 1;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static byte[] f3013 = {-111, -99, -92, -110, 79, -91, -91, -99, -93, 108, 103, -90, 57, -90};

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static int f3014 = -1664322402;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static int f3015 = 125;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static int f3016 = -1748866317;

                AnonymousClass4() {
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    s.m7515(s.this).m7190(m7569(TextUtils.indexOf("", "") + 1748866317, 1664322504 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) ((KeyEvent.getMaxKeyCode() >> 16) - 70), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 126, (short) (21 - ((byte) KeyEvent.getModifierMetaStateMask()))).intern(), new jc.c() { // from class: com.ironsource.adqualitysdk.sdk.i.s.1.3.4.1

                        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                        private static int f3018 = 1;

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f3019 = 0;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static char f3020 = 40502;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static char f3021 = 4605;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static char f3022 = 30198;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static char f3023 = 64094;

                        @Override // com.ironsource.adqualitysdk.sdk.i.jc.c
                        /* JADX INFO: renamed from: ﾒ */
                        public final void mo7200(String str) {
                            f3018 = (f3019 + 91) % 128;
                            final boolean zIsEmpty = TextUtils.isEmpty(str);
                            if (zIsEmpty) {
                                f3019 = (f3018 + 109) % 128;
                                s.m7515(s.this).m7192(m7570("眏璝ꛑ蛓\u17ed팄瞺\uf259逢莶筄ᩃ瘤\udd68", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 14).intern(), m7570("헶ﬔ藜㺗䠋俼", 5 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), null);
                            }
                            t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.s.1.3.4.1.4

                                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                                private static int f3025 = 1;

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                private static int f3027;

                                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                                private static char[] f3028 = {'t', 65386, 65131, 64807, 64518, 64491, 64232, 'n', 65391, 65112, 64802};

                                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                                private static long f3026 = -8417682351647621350L;

                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    String strIntern;
                                    f3025 = (f3027 + 111) % 128;
                                    af afVarM7519 = s.m7519(s.this);
                                    String strIntern2 = m7571((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), ViewConfiguration.getScrollDefaultDelay() >> 16, (ViewConfiguration.getEdgeSlop() >> 16) + 7).intern();
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (anonymousClass1.f3007) {
                                        strIntern = anonymousClass1.f3004;
                                        if (strIntern == null) {
                                            strIntern = m7571((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 6 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 4).intern();
                                        }
                                    } else {
                                        strIntern = null;
                                    }
                                    at atVarM7524 = s.m7524(s.this);
                                    new gr(s.m7522(s.this));
                                    s.m7522(s.this);
                                    afVarM7519.m4963(strIntern2, js.m7315(strIntern, atVarM7524, zIsEmpty, s.m7528(s.this)));
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    if (anonymousClass12.f3008) {
                                        f3025 = (f3027 + 47) % 128;
                                        s.m7519(s.this).m4962();
                                        f3025 = (f3027 + 47) % 128;
                                    }
                                }

                                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                                private static String m7571(char c10, int i10, int i11) {
                                    String str2;
                                    synchronized (d.f1646) {
                                        try {
                                            char[] cArr = new char[i11];
                                            d.f1647 = 0;
                                            while (true) {
                                                int i12 = d.f1647;
                                                if (i12 < i11) {
                                                    cArr[i12] = (char) ((((long) f3028[i10 + i12]) ^ (((long) i12) * f3026)) ^ ((long) c10));
                                                    d.f1647 = i12 + 1;
                                                } else {
                                                    str2 = new String(cArr);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return str2;
                                }
                            });
                        }

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static String m7570(String str, int i10) {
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
                                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f3021)) ^ ((c11 >>> 5) + f3022)));
                                                cArr3[1] = c12;
                                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f3020) ^ ((c12 + i12) ^ ((c12 << 4) + f3023))));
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
                    });
                    f3012 = (f3011 + 71) % 128;
                }

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m7569(int i10, int i11, byte b10, int i12, short s10) {
                    String string;
                    synchronized (o.f2973) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            int i13 = f3015;
                            int i14 = i12 + i13;
                            int i15 = i14 == -1 ? 1 : 0;
                            if (i15 != 0) {
                                byte[] bArr = f3013;
                                i14 = bArr != null ? (byte) (bArr[f3016 + i10] + i13) : (short) (f3010[f3016 + i10] + i13);
                            }
                            if (i14 > 0) {
                                o.f2975 = ((i10 + i14) - 2) + f3016 + i15;
                                o.f2977 = b10;
                                char c10 = (char) (i11 + f3014);
                                o.f2976 = c10;
                                sb2.append(c10);
                                o.f2978 = o.f2976;
                                o.f2974 = 1;
                                while (o.f2974 < i14) {
                                    byte[] bArr2 = f3013;
                                    if (bArr2 != null) {
                                        int i16 = o.f2975;
                                        o.f2975 = i16 - 1;
                                        o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                    } else {
                                        short[] sArr = f3010;
                                        int i17 = o.f2975;
                                        o.f2975 = i17 - 1;
                                        o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                                    }
                                    sb2.append(o.f2976);
                                    o.f2978 = o.f2976;
                                    o.f2974++;
                                }
                            }
                            string = sb2.toString();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return string;
                }
            }

            AnonymousClass3() {
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                if (anonymousClass1.f3005) {
                    s.m7524(s.this).m5216(AnonymousClass1.this.f3006, new AnonymousClass4());
                }
            }
        }

        AnonymousClass1(boolean z10, Context context, boolean z11, String str, boolean z12) {
            this.f3005 = z10;
            this.f3006 = context;
            this.f3007 = z11;
            this.f3004 = str;
            this.f3008 = z12;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.av
        /* JADX INFO: renamed from: ｋ */
        public final void mo4907() {
            t.m7586(new AnonymousClass3());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s$5, reason: invalid class name */
    final class AnonymousClass5 extends it {

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char[] f3037 = {' ', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'f', 'K', 'G', 16, 'L', 'o', 'h', 'E', 'H', 'p', 'h', '@', 'D', 'n', 'n', 'p', 'K', 'C', 'j', 'k', 'q', 'q', 'j', 'f', 'e', 'n', 'n', 'k', '[', 19, 'Q', 'v', 't', 't', 'J', 'P', 'r', 'r', 'y', 'f', 'd', 'o', 'j', 'W', '^', 'y', 'y', 's', 'H', 'Q', 'v', 'p', 'r', 'L', 'G', 'i', 'H', 'H', 'l', 't', 'q', 'h', 'o', 'q', 'j', 'j', 'H', '\'', '\'', 'B', 'R', 'O', 'V', 'Q', 'Q', 'P', ':', '\'', '\'', '&', '8', '_', 'M', 'M', 't', 'w', 'P', 'I', 'q', 'M', 'L', 'p', 'u', 's', 'H', 'Q', 'v', 't', 't', 'J', 'P', 'r', 'r', 'y', 'f', 'd', 'o', 'j', 'W', '^', 'y', 'y', 's', 'I', '\'', '\'', '&', '8', 'c', 's', 'o', 'w', 'y', 'C', 141, 143, 145, 150, 146, 140, 'o', 't', 151, 'v', ']', 128, 156, 153, 142, 129, 128, 144, 149, 219, 234, 272, 267, 256, 259, 248, 268, 232, 251, 216, 234, 224, 183, 209, 259, 265, 268, 183, 265, 262, 253, 183, 254, 261, 256, 267, 265, 248, 267, 266, 183, 226, '4', 'z', 130, 139, 147, 142, 146, 150, 158, 't', 'a', 's', 'o', 'p', 131, 154, 152, 152, 'q', 'l', 147, 147, 150, 150, 141, 142, 146, 153, 153, 147, 146, 'k', '\\', 'v'};

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private /* synthetic */ Activity f3038;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private /* synthetic */ String f3039;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ ISAdQualityConfig f3040;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private /* synthetic */ Application f3041;

        AnonymousClass5(ISAdQualityConfig iSAdQualityConfig, String str, Application application, Activity activity) {
            this.f3040 = iSAdQualityConfig;
            this.f3039 = str;
            this.f3041 = application;
            this.f3038 = activity;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m7573(String str, boolean z10, int[] iArr) throws UnsupportedEncodingException {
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
                    System.arraycopy(f3037, i10, cArr, 0, i11);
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
                String userId = this.f3040.getUserId();
                s.m7535(s.this, this.f3040.getLogLevel());
                String strIntern = m7573("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 0}).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m7573("\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", true, new int[]{12, 26, 0, 0}).intern());
                sb2.append(this.f3039);
                k.m7394(strIntern, sb2.toString());
                ig.m7072(this.f3041.getApplicationContext()).m7074();
                s.m7543(s.this, this.f3040.isTestMode());
                if (this.f3040.isTestMode()) {
                    k.m7397(m7573("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 0}).intern(), m7573("\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", false, new int[]{38, 94, 6, 40}).intern());
                }
                try {
                    Class.forName(m7573("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000", false, new int[]{Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 20, 38, 0}).intern());
                } catch (Throwable unused) {
                }
                Activity activity = this.f3038;
                if (activity != null) {
                    jx.m7361(activity);
                } else {
                    jx.m7356(this.f3041);
                }
                s.m7528(s.this).m5139(this.f3039);
                s.m7528(s.this).m5143(this.f3040.getInitializationSource());
                s.m7528(s.this).m5144(this.f3040.getCoppa());
                s.m7528(s.this).m5142(this.f3040.getDeviceIdType());
                s.m7528(s.this).m5147(this.f3040.getMetaData());
                Context applicationContext = this.f3041.getApplicationContext();
                s.m7545(s.this, applicationContext);
                s.m7540(s.this, new ix(applicationContext));
                s sVar = s.this;
                s.m7552(s.this);
                s.m7553(sVar, new jc(applicationContext, an.m5037(), "B0r1sW@sH3re"));
                ap.m5057().mo5085(applicationContext, s.m7539(s.this), s.m7552(s.this), new ap.d() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.1

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static int f3043 = 1;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f3044 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static long f3045 = -2824710526732249463L;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static String m7574(String str, int i10) {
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
                                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f3045);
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

                    @Override // com.ironsource.adqualitysdk.sdk.i.ap.d
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo5095() {
                        s sVar2;
                        ISAdQualityInitError iSAdQualityInitError;
                        int offsetBefore;
                        int i10 = f3044 + 87;
                        f3043 = i10 % 128;
                        if (i10 % 2 == 0) {
                            sVar2 = s.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            offsetBefore = 22765 >> TextUtils.getOffsetBefore("", 0);
                        } else {
                            sVar2 = s.this;
                            iSAdQualityInitError = ISAdQualityInitError.NO_NETWORK_CONNECTION;
                            offsetBefore = 24907 - TextUtils.getOffsetBefore("", 0);
                        }
                        s.m7559(sVar2, iSAdQualityInitError, m7574("囇㞭鐿甆폀낊ᄼ￫岣㵁驇磓\ud962꘨ӽ\ue589䉚⌆膦湷켻", offsetBefore).intern());
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.ap.d
                    /* JADX INFO: renamed from: ﾒ */
                    public final void mo5096() {
                        f3043 = (f3044 + 33) % 128;
                        s.m7559(s.this, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, m7574("囀㯫貪ᅾ\ue21c眉\ud9ceꪲ㽨聄ᔚ\ue7b2䢖\uddb0깬㍶藺ᚧﮕ䱌턴ꏫ㒟馂橾Ａ䀗튂ꞡ\u086d鵚渃\uf0c6䖭홿", Process.getGidForName("") + 27954).intern());
                        int i10 = f3044 + 51;
                        f3043 = i10 % 128;
                        if (i10 % 2 == 0) {
                            throw null;
                        }
                    }
                }, s.m7551(s.this));
                s.m7529(s.this, new iv(applicationContext, s.m7539(s.this), s.m7552(s.this).m5041()));
                final String strM7344 = jv.m7344(applicationContext);
                ap.m5057().mo5079(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.2

                    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                    private static boolean f3048 = true;

                    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                    private static int f3049 = 1;

                    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                    private static int f3050 = 0;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char[] f3051 = {200, 196, 194, 193, 182};

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static boolean f3052 = true;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static int f3053 = 85;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static String m7575(int[] iArr, String str, int i10, String str2) throws UnsupportedEncodingException {
                        Object bytes = str2;
                        if (str2 != null) {
                            bytes = str2.getBytes("ISO-8859-1");
                        }
                        byte[] bArr = (byte[]) bytes;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (m.f2969) {
                            try {
                                char[] cArr2 = f3051;
                                int i11 = f3053;
                                if (f3048) {
                                    int length = bArr.length;
                                    m.f2968 = length;
                                    char[] cArr3 = new char[length];
                                    m.f2970 = 0;
                                    while (m.f2970 < m.f2968) {
                                        int i12 = m.f2970;
                                        int i13 = m.f2968 - 1;
                                        int i14 = m.f2970;
                                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                                        m.f2970 = i14 + 1;
                                    }
                                    return new String(cArr3);
                                }
                                if (f3052) {
                                    int length2 = cArr.length;
                                    m.f2968 = length2;
                                    char[] cArr4 = new char[length2];
                                    m.f2970 = 0;
                                    while (m.f2970 < m.f2968) {
                                        int i15 = m.f2970;
                                        int i16 = m.f2968 - 1;
                                        int i17 = m.f2970;
                                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                                        m.f2970 = i17 + 1;
                                    }
                                    return new String(cArr4);
                                }
                                int length3 = iArr.length;
                                m.f2968 = length3;
                                char[] cArr5 = new char[length3];
                                m.f2970 = 0;
                                while (m.f2970 < m.f2968) {
                                    int i18 = m.f2970;
                                    int i19 = m.f2968 - 1;
                                    int i20 = m.f2970;
                                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                                    m.f2970 = i20 + 1;
                                }
                                return new String(cArr5);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.av
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4907() {
                        if (!ap.m5057().mo5083(m7575(null, null, 127 - KeyEvent.getDeadChar(0, 0), "\u0085\u0084\u0083\u0082\u0082\u0081").intern(), strM7344)) {
                            int i10 = f3050 + 39;
                            f3049 = i10 % 128;
                            if (i10 % 2 == 0) {
                                s.m7557(s.this);
                                throw null;
                            }
                            s.m7557(s.this);
                        }
                        int i11 = f3049 + 35;
                        f3050 = i11 % 128;
                        if (i11 % 2 != 0) {
                            throw null;
                        }
                    }
                });
                ap.m5057().mo5087(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.av
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4907() {
                        ap.m5057().mo5090(s.m7521(s.this));
                    }
                });
                s.m7558(s.this, applicationContext);
                s.m7537(s.this, new af(applicationContext, s.m7528(s.this), s.m7552(s.this), this.f3038 != null, strM7344, new q() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.3
                    @Override // com.ironsource.adqualitysdk.sdk.i.q
                    public void onEvent(final String str) {
                        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.3.4

                            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                            private static boolean f3057 = true;

                            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                            private static int f3058 = 0;

                            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                            private static int f3059 = 1;

                            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                            private static int f3060 = 261;

                            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                            private static boolean f3061 = true;

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static char[] f3062 = {362, 379, 371, 377, 376, 361, 375, 307, 372, 326, 373, 330, 319};

                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                at atVarM7524;
                                int i10;
                                int i11 = f3059 + 17;
                                f3058 = i11 % 128;
                                if (i11 % 2 != 0) {
                                    atVarM7524 = s.m7524(s.this);
                                    i10 = 116 >>> (Process.getElapsedCpuTime() > 1L ? 1 : (Process.getElapsedCpuTime() == 1L ? 0 : -1));
                                } else {
                                    atVarM7524 = s.m7524(s.this);
                                    i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 126;
                                }
                                atVarM7524.m5218(m7576(null, null, i10, "\u008d\u0084\u0083\u0081\u0082\u008c\u008b\u008b\u008a\u0083\u0089\u0088\u0087\u0081\u0086\u0083\u0081\u0085\u0084\u0083\u0081\u0082\u0081").intern(), Collections.singletonList(str));
                            }

                            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                            private static String m7576(int[] iArr, String str2, int i10, String str3) throws UnsupportedEncodingException {
                                Object bytes = str3;
                                if (str3 != null) {
                                    bytes = str3.getBytes("ISO-8859-1");
                                }
                                byte[] bArr = (byte[]) bytes;
                                Object charArray = str2;
                                if (str2 != null) {
                                    charArray = str2.toCharArray();
                                }
                                char[] cArr = (char[]) charArray;
                                synchronized (m.f2969) {
                                    try {
                                        char[] cArr2 = f3062;
                                        int i11 = f3060;
                                        if (f3057) {
                                            int length = bArr.length;
                                            m.f2968 = length;
                                            char[] cArr3 = new char[length];
                                            m.f2970 = 0;
                                            while (m.f2970 < m.f2968) {
                                                int i12 = m.f2970;
                                                int i13 = m.f2968 - 1;
                                                int i14 = m.f2970;
                                                cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                                                m.f2970 = i14 + 1;
                                            }
                                            return new String(cArr3);
                                        }
                                        if (f3061) {
                                            int length2 = cArr.length;
                                            m.f2968 = length2;
                                            char[] cArr4 = new char[length2];
                                            m.f2970 = 0;
                                            while (m.f2970 < m.f2968) {
                                                int i15 = m.f2970;
                                                int i16 = m.f2968 - 1;
                                                int i17 = m.f2970;
                                                cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                                                m.f2970 = i17 + 1;
                                            }
                                            return new String(cArr4);
                                        }
                                        int length3 = iArr.length;
                                        m.f2968 = length3;
                                        char[] cArr5 = new char[length3];
                                        m.f2970 = 0;
                                        while (m.f2970 < m.f2968) {
                                            int i18 = m.f2970;
                                            int i19 = m.f2968 - 1;
                                            int i20 = m.f2970;
                                            cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                                            m.f2970 = i20 + 1;
                                        }
                                        return new String(cArr5);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        });
                    }
                }));
                if (!this.f3040.isUserIdSet()) {
                    s.m7528(s.this).m5134();
                    userId = s.m7519(s.this).m4954();
                }
                if (s.this.m7566()) {
                    s.m7519(s.this).m4958(new ag() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.5
                        @Override // com.ironsource.adqualitysdk.sdk.i.ag
                        public void onEventReceived(JSONObject jSONObject) {
                            im.m7100(s.m7522(s.this), ii.f2508, jSONObject, new Object[0]);
                        }
                    });
                }
                s.m7519(s.this).m4956(new jc.e() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.7
                    @Override // com.ironsource.adqualitysdk.sdk.i.jc.e
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo7201() {
                        s.m7557(s.this);
                    }
                });
                s.m7538(s.this, new at(s.m7521(s.this), s.m7519(s.this), strM7344, new bb(), new ISAdQualityInitListener() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.10
                    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
                    public final void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str) {
                        s.m7559(s.this, iSAdQualityInitError, str);
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
                    public final void adQualitySdkInitSuccess() {
                        s.m7527(s.this);
                    }
                }));
                s.m7524(s.this).m5214(new ISAdQualityAdListener() { // from class: com.ironsource.adqualitysdk.sdk.i.s.5.6
                    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener
                    public final void adClosed(String str, ISAdQualityAdType iSAdQualityAdType) {
                        if (s.m7517(s.this) != null) {
                            s.m7517(s.this).adClosed(str, iSAdQualityAdType);
                        }
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener
                    public final void adDisplayed(String str, ISAdQualityAdType iSAdQualityAdType) {
                        if (s.m7517(s.this) != null) {
                            s.m7517(s.this).adDisplayed(str, iSAdQualityAdType);
                        }
                    }
                });
                s.m7555(s.this, new al(s.m7524(s.this)));
                s.m7546(s.this, new ak(s.m7519(s.this)));
                String strIntern2 = m7573("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 0}).intern();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(m7573(null, true, new int[]{152, 33, 151, 13}).intern());
                sb3.append(s.m7552(s.this).m5043());
                k.m7402(strIntern2, sb3.toString());
                s sVar2 = s.this;
                Context context = this.f3038;
                if (context == null) {
                    context = applicationContext;
                }
                s.m7549(sVar2, context, userId);
                s.m7534(s.this, applicationContext);
                s.m7514(s.this);
                s.m7513(s.this);
            } catch (Throwable th) {
                String strIntern3 = m7573("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", false, new int[]{185, 34, 40, 13}).intern();
                jz.m7389(m7573("\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{0, 12, 0, 0}).intern(), strIntern3, th, true, false, true);
                s.m7559(s.this, ISAdQualityInitError.EXCEPTION_ON_INIT, strIntern3);
            }
        }
    }

    static {
        m7523();
        f2983 = null;
        int i10 = f2979 + 77;
        f2980 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private s() {
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    static /* synthetic */ Set m7509(s sVar) {
        int i10 = (f2980 + 17) % 128;
        f2979 = i10;
        Set<ISAdQualityInitListener> set = sVar.f2985;
        f2980 = (i10 + 11) % 128;
        return set;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    static /* synthetic */ ak m7510(s sVar) {
        int i10 = f2980 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2979 = i10 % 128;
        int i11 = i10 % 2;
        ak akVar = sVar.f2986;
        if (i11 == 0) {
            return akVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    static /* synthetic */ boolean m7511(s sVar) {
        int i10 = f2979 + 1;
        f2980 = i10 % 128;
        int i11 = i10 % 2;
        boolean zM7516 = sVar.m7516();
        if (i11 == 0) {
            int i12 = 64 / 0;
        }
        return zM7516;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    static /* synthetic */ void m7513(s sVar) {
        f2979 = (f2980 + 45) % 128;
        sVar.m7561(false);
        f2980 = (f2979 + 23) % 128;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    static /* synthetic */ void m7514(s sVar) {
        f2979 = (f2980 + 53) % 128;
        sVar.m7550(true);
        f2979 = (f2980 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    static /* synthetic */ jc m7515(s sVar) {
        int i10 = (f2980 + 55) % 128;
        f2979 = i10;
        jc jcVar = sVar.f2987;
        f2980 = (i10 + 21) % 128;
        return jcVar;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    static /* synthetic */ ISAdQualityAdListener m7517(s sVar) {
        int i10 = f2979;
        f2980 = (i10 + 91) % 128;
        ISAdQualityAdListener iSAdQualityAdListener = sVar.f2992;
        f2980 = (i10 + 91) % 128;
        return iSAdQualityAdListener;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    static /* synthetic */ af m7519(s sVar) {
        int i10 = f2979 + 53;
        int i11 = i10 % 128;
        f2980 = i11;
        int i12 = i10 % 2;
        af afVar = sVar.f2993;
        if (i12 == 0) {
            int i13 = 47 / 0;
        }
        f2979 = (i11 + 57) % 128;
        return afVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ iv m7521(s sVar) {
        int i10 = f2979;
        f2980 = (i10 + 27) % 128;
        iv ivVar = sVar.f2988;
        int i11 = i10 + 59;
        f2980 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 33 / 0;
        }
        return ivVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static void m7523() {
        char[] cArr = new char[1597];
        ByteBuffer.wrap("sòÊÝ\u0001\u0090X@\u0097>íÇ$äc¤ºzñ\u0012OÐ\u0086¯Ý\u0083\u0014ASs©Éà\u0085?WvuÍ=\u000bþB\u008e\u0099\\Ð\u0002/&e¶¼ºûC2\u0019\u0088ÎÇè\u001e¨Uo¬NêÐ!öx¨·2\u000e\bDÝ\u0083\u0080Ú²\u0011)h>¦ÂýÊ4RsfÊk\u0000ê_\u0098\u0096Dí\u001a$bbÔ¹»ðWO\u001f\u0085ÏÜå\u001b£Rc©Bçñ>\u008bu¾Ì}\u000b\rAÌ\u0098\u0093×±.ae<£È\u0000A¹Qr;+êäµ\u009eeWW\u0010\u0007ÉÑ\u0082\u008e<Võ\f\u0000I¹fr++ûä\u0085\u009e|W_\u0010\u001fÉÁ\u0082©<kõ\u0014®8gú ÈÚr\u0093>Lì\u0005Î¾\u0086xE15êç£¹\\\u009d\u0016\rÏ\u0003\u0088ûA¾ûd´Wm\u000f&Ùßõ\u0099iR^\u000b\u0018ÄÅ}»7w\u0000I¹fr++ûä\u0085\u009e|W_\u0010\u001fÉÁ\u0082©<kõg®/gõ \u00adÚ;\u00939Lë\u0005Ó¾\u009bxM18êâ£ª\\\u0082\u0016HÏB\u0088úA©ûu´^m\u0004&Äßõ\u0099iR^\u000b\u001aÄ\u0089}¼7vðh©\u0018bÊ\u001b\u0082Õ\u007f\u008e$Gò\u0000Þ¹\u0094s\u0005,5åá\u009e¨W\u0080\u0011\u000eÊ\f\u0083ö<®ög\u0000C¹Tr\u0004+¸ä \u009e)WW\u0010\u001dÉÁ\u0082©<{õ&®\u0010gØ \u009cÚ~\u0093pL¨\u0005\u009a¾¦xw1\u0018êê£\u0092\\\u008d\u0016LÏ\u000e\u0088þA¸ûx´\u0016m8&äß\u009e\u0099*RH\u000b\u0015ÄÚ}þ7`ð ©\bbÆ\u001b\u0083Õs\u008e&Gè\u0000\u0095Ü\u0098e\u008f®ß÷c8{Bò\u008b\u008cÌÆ\u0015\u001a^rà )ýrË»\u0003üG\u0006¥O«\u0090\u0017Ù2bu¤\u009bíÓ6 \u007fy\u0080OÊ\u009f\u0013ÍT5\u009d7'\u0089h©±ûú[\u0003yE¸\u008e\u0090×Ç\u0018R¡kë½,ÿuÊ¾IÇS\tµRª\u009b8Ü\re[¯\u008aðø9tBj\u008bQÍ\u0090\u0016Ê_cà\u007f*½sÂ|\u0093Å\u0084\u000eÔWh\u0098pâù+\u0087lÍµ\u0011þy@«\u0089öÒÀ\u001b\b\\L¦®ï 0xyJÂ^\u0004\u0084Mù\u0096\u0015ßv QjÝ³Ñô&=r\u0087öÈ\u0092\u0011\u009bZ\u0012£`åú.\u0081wÑ¸\u0015\u0001bKã\u008c÷Õß\u001eBgR©¡òñ;\"|\u0012Å\u000eO\bö'=jdº«ÄÑ=\u0018\u001e_^\u0086\u0080Íès*ºUáy(»o\u0087\u0095-Üp\u0003·JÛñÏ7\t~j¥ªìã\u0013ÝY\u0015\u0080\u0003Ç¥\u000eå´5û\u0003\"Ni\u008e\u0090ãÖ%\u001dP\u0000I¹fr++ûä\u0085\u009e|W_\u0010\u001fÉÁ\u0082©<kõ\u0014®8gú ÆÚl\u00931Lö\u0005\u009a¾\u0081xA1/êë£±\\Ø\u0016DÏ\f\u0088þA¸ûh´Wm\u0007&Éß¯\u0099oR[\u000bTÄ\u0084}þ7}ð'©]bÜ\u001b\u0082Õy\u008e5G¦\u0000Ï¹\u009fs\u0005,)åç\u009e±W\u008d\u0011JÊ\f\u0083ï<£ö,@Cùl2!kñ¤\u008fÞv\u0017UP\u0015\u0089ËÂ£|aµmî%'ÿ`§\u009a1Ó-\fîEÃþÅ8]q;ªñã½\u001c\u0096VH\u008f\u001fÈóÇ«~Øµ\u0093ì{#2Y¢\u0090ô×\u009c\u000erE#ûø2 i\u009e Nç\u0014\u001d°T«\u008bbÂPy\u0010¿Éö½-wd%\u0000s¹Pr\u0018+éä±\u009e{Ò\u008ak¨ ø\u0000s\u0000t¹Er5+ëä§Fwÿ^4\u0001mö¢¼Øl\u0000 ¹Br\u0003+ëä¼\u009e)WL\u0010\u0016ÉÉ\u0082®<}õ)®Fg\u0091\u0000E¹Gr\u0018+ðä¦\u009e)WM\u0010\u001bÉÝ\u0082©<fõ.®\u0012gÖ ÆÚ\u007f\u0093?Lò\u0005Ô\u008bS2Qù\u000e æo°\u0015?Ü[\u009b\u0000BÊ\t¿·m~?%\rì\u0087«\u0085Q~\u0018#Çá\u008eå5\u009dó\u0012\u0000C¹Tr\u0004+¸ä \u009e)W]\u0010\u001bÉÉ\u0082³<uõ\"®\\gÄ \u0095Ú~\u0093\"L¥\u0005Ó¾\u008bx\u00041tê®£\u008a\\«\u0016lÏ\u0006\u0088ÆA¹û`´Zm\u0002&Ôß¬\u0099*Rl\u000b0Äâ}þ7dð)©\u000eb\u0092\u001b\u0094Õt\u008e$Gò\u0000ß¹\u009fsR,4å¡\u0000Y¹Zr\u001f+¿ä¹\u009e|WM\u0010\u0007É\u0088\u0082´<|õ.®\bgØ \u0087Úw\u00939Lÿ\u0005ß¾Ïxm1\nêÏ£§\\©\u0016XÏ\u0003\u0088ûA¥ûu´OmK&óß\u0091\u0099AR\u001f\u000b\u0016ÄÌ}¸7|ð:©\u0018b\u0092\u001b\u0084Õ}\u008e=Gê\u0000Ò¹\u009esB,zå¨\u009e§W\u0091\u0011OÊ\r\u0083ÿ<¨öW¯Dh\t!ÓÚ\u009f\u0094oMg|?Å!\u000elWÎ\u0098Ðâ\u000b+*lpµùþÅ@\u0007\u0089\u0016Òn\u001b¡\\ù¦MïU0Ôy©Âû\u0004uMF\u0096\u008aßÞ åj|³|ô\u0094=\u009d\u0087\u0015È*\u0011jZ¥£ÝU¶ì\u0094'Ë~#±uËÛ\u0002íEõ\u009c(×Ki\u0093 \u0094ûÆ2\u0006u5\u008f\u0081ÆÐ\u0019VP'ëi-»dÆ¿Sö\u0010\t[C²\u009aôÝ\u0005\u0014L®\u0097áå8õs2\u008aMÌ\u009c\u0007ì^ô\u0091/(_b\u0085¥\u009büú7.N4\u0080\u009fÛÃ\u0012\u0006U;ì#&·y\u0089°\nËV\u0002fD´\u009fôÖKiP£\u009eúª=²t<\u008fPÁ\u0094\u0018ßS¦ê,-_g\u0082¾Èñ\u00ad\b\tC_\u0085ÎÜÕ\u0017\u001b®oáK;\u0086réµ\u0007Ìg\u0007|Y½\u0090û+\u0003bI¤\u0089ÿë6ÍI\u0015\u0080oÚÑ\u0000a¹[r\u0013+ëä¼\u009e`WP\u0010\u0014É\u0085\u0082¤<}õ2®QgÆ \u0087Úu\u0093$\u0000E¹gr8+Ðä\u0086\u009e(W\u001e\u0010*ÉÇ\u0082¨<5õ5®\u0019g\u0091 \u0093Úh\u00939Lë\u0005Ý¾ÏxP11êë£ã\\\u009c\u0016HÏ\u0004\u0088öA¹ûm´BmK&Õß¦\u0099oRM\u000bTÄà}\u009a73ýIDr\u008f]Ö\u0094\u0019Öc\u000fª*íq4ï\u007f×Á\u0014\bKS~\u009aöÝò'\tnE±\u0087øýCü\u0085,Ì\u001e\u0017\u0099^Å¡ìë92%u\u0091¼\u008b\u0006\u0013I?\u0090eÛ¶\"Çd\b¯xöf9½\u0080ÜÊ\u0006\r\u000fTS\u009f\u0091æ (\u001dsYº\u0093ýüDò\u008e#Ñ^\u0018\u0080c\u0083ªëì:7a~\u008dÁ\u008a\u000b\u0011R?\u0095+Ü\u008f'âi-°CûCB¸\u0085ÙÏ\u001f\u0016GYm \u00adë¯-)tq¿«\u0006õ\u0000Y¹Zr\u001f+íäô\u009e@Wm\u00102ÉÌ\u0082\u008c<gõ&®\u0010gØ \u0092Úb\u0093pLÖ\u0005þ¾¤x\u00041,êý£¦\\\u008a\u0016\rÏ+\u0088ÓAìûh´EmQ&\u0080(\u008d\u0091½Z÷\u0003,ÌQ¶\u008b\u007f»8ëá\u001bªS\u0014\u0092ÝÄ\u0086ò\"º\u009b\u0088PÍ\tbÆt¼¿u\u009e2Óë2 j\u0083é:Úñ\u0096¨ag,\u001döÔÂ\u0093\u008dJ^\u0001n¿äv¬-ÏäH£\u0019Y¨\u0010¬Ïv\u0086F=\u001eûÀ²°iz =ß\u0016RKëb =yÊ¶\u0080ÌP\u0005+B8\u009bõÐ\u0086nX§\u001aü05¤rê\u0088BÁ\u0006\u001eÜWîì®*hc\b¸Õñ\u0088\u0000C¹Tr\u0004+¸ä \u009e)WM\u0010\u0016ÉÜ\u0082ý<{õ)®\bgÔ \u0094Úu\u00931Lé\u0005\u009a¾\u009bxA1*êú£ã\\\u0095\u0016BÏ\u0006\u0088òAìû,´\u0016m\"&óß\u0094\u0099nRn\u000b\u0001ÄÈ}²7zð<©\u0004b\u0092\u001b´ÕX\u008e\u001aG¦\u0000Ì¹\u0091sV,zåü\u009e¬W\u008c\u0011ZÊ\u0007\u0083÷<ºöl¯\u0019\u0000M¹@r\u0019+ëäô\u009ezW[\u0010\u0007É\u0088\u0082´<|õ3®\u0019gÃ \u0088Úz\u0093<L¥\u0005Î¾\u008axW1-ê®£®\\\u0097\u0016IÏ\u0007\u0088·A®ûd´Pm\u0004&Òß°\u0099*RV\u000b\u001aÄÀ}ª7zð)©\u0011bÛ\u001b\u009dÕu\u008e?Gá\u0000\u009a±=\b\u0007ÃR\u009a±Uç/<æ\u0006¡\u0001x\u009d3ï\u008d:D~\u001fNÖ\u0099\u0091\u0094k&\"oý\u00ad´\u008f\u000fÜÉ\u0016\u0080+[\u0090\u0012Þíð§%~{9\u0099ðÉJ\u0002\u0005)Ü\u007f\u0097½nÇ(\u0011ã&ºl\u0000F¹Tr\u0003+óä±\u009emW\u001e\u0010\u0007ÉÇ\u0082ý<`õ\"®\u001bgØ \u0095Úo\u00935L÷\u0005\u009a¾\u008dxE1-êú£¦\\\u008a\u0016TÏB\u0088åA©ûb´Sm\u0002&Öß°\u0099x\u0000C¹Tr\u0004+¸ä \u009e)WM\u0010\u0016ÉÜ\u0082ý<sõ#®\\gÝ \u008fÚh\u0093$Là\u0005Ô¾\u008axV1yê££ã\\±\u0016~Ï#\u0088óA\u009dût´Wm\u0007&Éß¡\u0099sR\u001f\u000b'Äí}\u009573ð?©\u001cbÁ\u001bÇÕo\u008e9Gó\u0000Ï¹\u0094sJ,-åá\u009eêÓ´j£¡óøO7WMÞ\u0084ºÃá\u001a1QNïÅ&Ó}þ´5óe\t\u0083@Ê\u009fRÖ m}«·âÇ9\u0018p@\u008ffÅµ\u001cû[@\u0092I(\u0093g·¾ùõ9\fWJ\u0098\u0081èØ®\u0017~®`ä·#þzî±\u0014Èe\u0006\u008a]Ê\u0094\u0018Ó8j~ òÿþ6<Mx\u0084.Â®\u0019õP\u001cï\u001a%\u0086|¨»îò\"\tEG\u0093\u009eÀÕìls\u0000C¹Tr\u0004+¸ä \u009e)WM\u0010\u0016ÉÆ\u0082¹<2õ$®\tgÂ \u0092Út\u0093=L¥\u0005×¾\u008ax@10êï£·\\\u0091\u0016BÏ\f\u0088·A¾ûd´@m\u000e&Îß \u0099oR\u001f\u000bYÄ\u0089}\u00977@ð\t©\u0019bã\u001b\u0092Õ}\u008e=Gï\u0000Ï¹\u0089s\u0005,\tåË\u009e\u008fWÙ\u0011GÊ\u0010\u0083¸<£öm¯ChL!ÈÚ¸\u0094bM4\u0006\u001c¿Ëx³2}ë3¤\u001b]×\u0016Æì¢Uµ\u009eåÇY\bArÈ»¬ü÷%=n\u001cÐ\u0080\u0019ÃBú\u008b=Ìb6\u0094\u007fÅ DévR.\u0094\u008cÝë\u0006.OF°Hú¹#âd\u001a\u00adD\u0017\u0094X®\u0081ªÊ\u00123pu ¾þçâ()\u0091LÛÒ\u001cÚEô\u008e&÷r9\u0099bß«\u0010ì4U?IÍðÚ;\u008ab6\u00ad.×§\u001eÃY\u0098\u0080RËsuÿ¼¦ç\u009c.Yi\u0001\u0093òÚþ\u0005&L\u0014÷(1ùx\u0096£dê\u001c\u0015\u0003_Â\u0086\u0080Áp\b6²öý\u0098$¶oj\u0096\u0010Ð¤\u001bÆB\u009b\u008dT4p~î¹®à\u0086+HR\r\u009cýÇ¨\u000efI\u001b\u0000C¹Tr\u0004+¸ä \u009e)WM\u0010\u0016ÉÜ\u0082ý<qõ(®\u0012g× \u008fÚ|\u0093pL¨\u0005\u009a¾¦xw1\u0018êê£\u0092\\\u008d\u0016LÏ\u000e\u0088þA¸ûx´\u0016m8&äß\u009e\u0099*RV\u000b\u0007Ä\u0089}¿7\u007fð:©\u0018bÓ\u001b\u0083Õe\u008eqGï\u0000Õ¹\u0099sQ,3åî\u009e¨W\u0090\u0011TÊ\u0006\u0083ü<ã¾\u007f\u0007DÌ\u0012\u0095æZ° zéw®\u0015wÌ<®\u0082[K8\u0010\u0004ÙÎ\u009e\u0084dR-%òü»Â\u0000\u009fÆ[\u008f(".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1597);
        f2981 = cArr;
        f2982 = 2487151464687450421L;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ at m7524(s sVar) {
        int i10 = f2979 + 37;
        int i11 = i10 % 128;
        f2980 = i11;
        int i12 = i10 % 2;
        at atVar = sVar.f2989;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i11 + 3;
        f2979 = i13 % 128;
        if (i13 % 2 == 0) {
            return atVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ void m7527(s sVar) {
        f2979 = (f2980 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        sVar.m7512();
        f2980 = (f2979 + 63) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ ar m7528(s sVar) {
        f2980 = (f2979 + 81) % 128;
        ar arVarM7526 = sVar.m7526();
        f2979 = (f2980 + 103) % 128;
        return arVarM7526;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ af m7537(s sVar, af afVar) {
        int i10 = f2980;
        f2979 = (i10 + 21) % 128;
        sVar.f2993 = afVar;
        f2979 = (i10 + 31) % 128;
        return afVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Context m7545(s sVar, Context context) {
        int i10 = f2979;
        f2980 = (i10 + 51) % 128;
        sVar.f2994 = context;
        int i11 = i10 + 9;
        f2980 = i11 % 128;
        if (i11 % 2 != 0) {
            return context;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ an m7552(s sVar) {
        int i10 = f2980;
        int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2979 = i11 % 128;
        int i12 = i11 % 2;
        an anVar = sVar.f2990;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i10 + 63;
        f2979 = i13 % 128;
        if (i13 % 2 == 0) {
            return anVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ al m7555(s sVar, al alVar) {
        int i10 = f2979 + 7;
        int i11 = i10 % 128;
        f2980 = i11;
        int i12 = i10 % 2;
        sVar.f2984 = alVar;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i11 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f2979 = i13 % 128;
        if (i13 % 2 == 0) {
            return alVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public void changeUserId(String str) {
        int i10 = f2979 + 5;
        f2980 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                m7563(str);
                throw null;
            }
            if (!m7563(str)) {
                int i11 = f2979 + 15;
                f2980 = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
                return;
            }
            boolean z10 = str.equals(m7526().m5145()) ^ true;
            boolean zMo7243 = jg.m7241().mo7243();
            if (!(!z10)) {
                f2980 = (f2979 + 109) % 128;
                if (zMo7243) {
                    this.f2993.m4955();
                    f2979 = (f2980 + 101) % 128;
                }
            }
            m7532(this.f2994, str, z10, true, zMo7243);
        } catch (Exception e10) {
            String strIntern = m7530((char) (ViewConfiguration.getPressedStateDuration() >> 16), Process.getGidForName("") + 75, 12 - Color.red(0)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7530((char) (35606 - Color.alpha(0)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 543, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 21).intern());
            sb2.append(str);
            jz.m7389(strIntern, sb2.toString(), e10, true, false, true);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public void initialize(Context context, String str) {
        f2980 = (f2979 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        initialize(context, str, null);
        f2979 = (f2980 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public void sendCustomMediationRevenue(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        f2980 = (f2979 + 21) % 128;
        if (m7568()) {
            f2979 = (f2980 + 97) % 128;
            k.m7397(m7530((char) TextUtils.getCapsMode("", 0, 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 74, Color.blue(0) + 12).intern(), m7530((char) (54263 - TextUtils.getCapsMode("", 0, 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1280, TextUtils.lastIndexOf("", '0', 0, 0) + 68).intern());
        } else if (m7516()) {
            this.f2984.m5029(iSAdQualityCustomMediationRevenue);
        } else {
            f2979 = (f2980 + 33) % 128;
            k.m7397(m7530((char) View.MeasureSpec.getMode(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 74, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12).intern(), m7530((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), Process.getGidForName("") + 1348, 73 - TextUtils.indexOf("", "")).intern());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        int i10 = f2980 + 81;
        f2979 = i10 % 128;
        if (i10 % 2 != 0) {
            m7568();
            throw null;
        }
        if (m7568()) {
            f2979 = (f2980 + 59) % 128;
            k.m7397(m7530((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 75 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 11 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern(), m7530((char) View.MeasureSpec.makeMeasureSpec(0, 0), 1227 - (ViewConfiguration.getPressedStateDuration() >> 16), 54 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
        } else {
            this.f2992 = iSAdQualityAdListener;
            f2980 = (f2979 + 89) % 128;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        if (m7518() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006a, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.f2979 = (com.ironsource.adqualitysdk.sdk.i.s.f2980 + 45) % 128;
        com.ironsource.adqualitysdk.sdk.i.k.m7397(m7530((char) (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16), (android.os.SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1)) + 73, (android.view.ViewConfiguration.getTouchSlop() >> 8) + 12).intern(), m7530((char) android.view.KeyEvent.keyCodeFromString(""), (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 1516, 58 - android.text.TextUtils.indexOf("", "", 0, 0)).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00b3, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00b4, code lost:
    
        r7.f3000 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (m7568() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if ((!m7568()) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.f2979 = (com.ironsource.adqualitysdk.sdk.i.s.f2980 + 43) % 128;
        com.ironsource.adqualitysdk.sdk.i.k.m7397(m7530((char) (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16), 74 - (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16), android.text.TextUtils.getCapsMode("", 0, 0) + 12).intern(), m7530((char) (18830 - android.text.TextUtils.indexOf("", "")), android.text.TextUtils.indexOf("", "", 0) + 1469, android.view.Gravity.getAbsoluteGravity(0, 0) + 48).intern());
     */
    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setConfig(com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r8) {
        /*
            r7 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.s.f2979
            int r0 = r0 + 47
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            r2 = 0
            if (r0 != 0) goto L18
            boolean r0 = r7.m7568()
            r3 = 7
            int r3 = r3 / r2
            if (r0 == 0) goto L64
            goto L20
        L18:
            boolean r0 = r7.m7568()
            r3 = 1
            r0 = r0 ^ r3
            if (r0 == r3) goto L64
        L20:
            int r8 = com.ironsource.adqualitysdk.sdk.i.s.f2980
            int r8 = r8 + 43
            int r8 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2979 = r8
            int r8 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r8 = r8 >> 16
            char r8 = (char) r8
            int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r0 = r0 >> 16
            int r0 = 74 - r0
            int r3 = android.text.TextUtils.getCapsMode(r1, r2, r2)
            int r3 = r3 + 12
            java.lang.String r8 = m7530(r8, r0, r3)
            java.lang.String r8 = r8.intern()
            int r0 = android.text.TextUtils.indexOf(r1, r1)
            int r0 = 18830 - r0
            char r0 = (char) r0
            int r1 = android.text.TextUtils.indexOf(r1, r1, r2)
            int r1 = r1 + 1469
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r2 = r2 + 48
            java.lang.String r0 = m7530(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.k.m7397(r8, r0)
            return
        L64:
            boolean r0 = r7.m7518()
            if (r0 == 0) goto Lb4
            int r8 = com.ironsource.adqualitysdk.sdk.i.s.f2980
            int r8 = r8 + 45
            int r8 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2979 = r8
            int r8 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r8 = r8 >> 16
            char r8 = (char) r8
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r0 = r0 + 73
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> 8
            int r3 = r3 + 12
            java.lang.String r8 = m7530(r8, r0, r3)
            java.lang.String r8 = r8.intern()
            int r0 = android.view.KeyEvent.keyCodeFromString(r1)
            char r0 = (char) r0
            long r3 = android.os.SystemClock.elapsedRealtime()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + 1516
            int r1 = android.text.TextUtils.indexOf(r1, r1, r2, r2)
            int r1 = 58 - r1
            java.lang.String r0 = m7530(r0, r3, r1)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.k.m7397(r8, r0)
            return
        Lb4:
            r7.f3000 = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.setConfig(com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public void setSegment(final ISAdQualitySegment iSAdQualitySegment) {
        f2980 = (f2979 + 57) % 128;
        if (!m7568()) {
            t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.s.4

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static int f3032 = 1;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static int f3033 = 0;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private static int f3034 = 53;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static String m7572(int i10, String str, boolean z10, int i11, int i12) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (b.f640) {
                        try {
                            char[] cArr2 = new char[i11];
                            b.f641 = 0;
                            while (true) {
                                int i13 = b.f641;
                                if (i13 >= i11) {
                                    break;
                                }
                                b.f643 = cArr[i13];
                                cArr2[b.f641] = (char) (b.f643 + i10);
                                int i14 = b.f641;
                                cArr2[i14] = (char) (cArr2[i14] - f3034);
                                b.f641 = i14 + 1;
                            }
                            if (i12 > 0) {
                                b.f642 = i12;
                                char[] cArr3 = new char[i11];
                                System.arraycopy(cArr2, 0, cArr3, 0, i11);
                                int i15 = b.f642;
                                System.arraycopy(cArr3, 0, cArr2, i11 - i15, i15);
                                int i16 = b.f642;
                                System.arraycopy(cArr3, i16, cArr2, 0, i11 - i16);
                            }
                            if (z10) {
                                char[] cArr4 = new char[i11];
                                b.f641 = 0;
                                while (true) {
                                    int i17 = b.f641;
                                    if (i17 >= i11) {
                                        break;
                                    }
                                    cArr4[i17] = cArr2[(i11 - i17) - 1];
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

                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    f3033 = (f3032 + 85) % 128;
                    if (!s.m7511(s.this)) {
                        f3032 = (f3033 + 43) % 128;
                        k.m7397(m7572((Process.myTid() >> 22) + 147, "\u0003\u000e\u000b\u0016\u001b\ufff5￦￭￣\u0006\ufff3\u0017", false, 12 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 7 - TextUtils.lastIndexOf("", '0', 0)).intern(), m7572(142 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\uffc8\u0011\u0016\u0011\u001c\u0011\t\u0014\u0011\"\r\fￖ￫\t\u0016ￏ\u001c\uffc8\u001b\r\u001c\uffc8\u001b\r\u000f\u0015\r\u0016\u001c\uffc8ￕ\uffc8\ufff1\ufffb￩\f\ufff9\u001d\t\u0014\u0011\u001c!\uffc8\ufffb￬\ufff3\uffc8\u0011\u001b\uffc8\u0016\u0017\u001c", false, 55 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
                    } else if (s.m7510(s.this) != null) {
                        s.m7510(s.this).m5017(iSAdQualitySegment);
                    }
                }
            });
            f2980 = (f2979 + 101) % 128;
            return;
        }
        k.m7397(m7530((char) Drawable.resolveOpacity(0, 0), 75 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), TextUtils.indexOf("", "", 0, 0) + 12).intern(), m7530((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 60642), (KeyEvent.getMaxKeyCode() >> 16) + 1420, (ViewConfiguration.getJumpTapTimeout() >> 16) + 49).intern());
        int i10 = f2979 + 27;
        f2980 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 25 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    @Deprecated
    public void setUserConsent(boolean z10) {
        int i10 = f2980 + 81;
        f2979 = i10 % 128;
        if (i10 % 2 == 0) {
            m7526().m5137(z10);
        } else {
            m7526().m5137(z10);
            int i11 = 12 / 0;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    public synchronized void shutdown() {
        int i10 = f2980 + 51;
        f2979 = i10 % 128;
        int i11 = i10 % 2;
        m7536(false);
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private void m7512() {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.s.2
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                for (ISAdQualityInitListener iSAdQualityInitListener : s.m7509(s.this)) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitSuccess();
                    }
                }
                s.m7509(s.this).clear();
            }
        });
        int i10 = f2979 + 25;
        f2980 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private synchronized boolean m7516() {
        boolean z10;
        int i10 = f2979;
        z10 = this.f3002;
        int i11 = i10 + 89;
        f2980 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private synchronized boolean m7518() {
        boolean z10;
        int i10 = (f2979 + 83) % 128;
        f2980 = i10;
        z10 = this.f2999;
        f2979 = (i10 + 59) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private JSONObject m7520() {
        f2980 = (f2979 + 89) % 128;
        Map<String, String> mapM5132 = m7526().m5132();
        if (mapM5132 == null || !mapM5132.containsKey(m7530((char) (KeyEvent.getDeadChar(0, 0) + 10476), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 974, 13 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(mapM5132.get(m7530((char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 10476), 975 - ExpandableListView.getPackedPositionType(0L), KeyEvent.normalizeMetaState(0) + 13).intern()));
            int i10 = f2980 + 17;
            f2979 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 49 / 0;
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ Context m7522(s sVar) {
        int i10 = f2979 + 29;
        f2980 = i10 % 128;
        int i11 = i10 % 2;
        Context context = sVar.f2994;
        if (i11 != 0) {
            return context;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private synchronized boolean m7525() {
        boolean z10;
        int i10 = (f2979 + 55) % 128;
        f2980 = i10;
        z10 = this.f2995;
        int i11 = i10 + 71;
        f2979 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private synchronized ar m7526() {
        ar arVar;
        int i10 = f2979;
        arVar = this.f3001;
        int i11 = i10 + 29;
        f2980 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        return arVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ iv m7529(s sVar, iv ivVar) {
        int i10 = f2980 + 103;
        int i11 = i10 % 128;
        f2979 = i11;
        int i12 = i10 % 2;
        sVar.f2988 = ivVar;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i11 + 25;
        f2980 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 27 / 0;
        }
        return ivVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ at m7538(s sVar, at atVar) {
        int i10 = f2980 + 19;
        f2979 = i10 % 128;
        int i11 = i10 % 2;
        sVar.f2989 = atVar;
        if (i11 == 0) {
            return atVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ ak m7546(s sVar, ak akVar) {
        int i10 = f2980 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        int i11 = i10 % 128;
        f2979 = i11;
        int i12 = i10 % 2;
        sVar.f2986 = akVar;
        if (i12 != 0) {
            int i13 = 30 / 0;
        }
        int i14 = i11 + 81;
        f2980 = i14 % 128;
        if (i14 % 2 != 0) {
            return akVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ jc m7553(s sVar, jc jcVar) {
        int i10 = f2980;
        int i11 = i10 + 37;
        f2979 = i11 % 128;
        int i12 = i11 % 2;
        sVar.f2987 = jcVar;
        if (i12 != 0) {
            int i13 = 40 / 0;
        }
        int i14 = i10 + 27;
        f2979 = i14 % 128;
        if (i14 % 2 == 0) {
            return jcVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7557(s sVar) {
        int i10 = f2980 + 75;
        f2979 = i10 % 128;
        sVar.m7536(i10 % 2 == 0);
        f2979 = (f2980 + 47) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if ((r5.getApplicationContext() instanceof android.app.Application) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if ((r5.getApplicationContext() instanceof android.app.Application) != true) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r1 = com.ironsource.adqualitysdk.sdk.i.s.f2979 + 43;
        com.ironsource.adqualitysdk.sdk.i.s.f2980 = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if ((r1 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        m7556((android.app.Application) r5.getApplicationContext(), r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        m7556((android.app.Application) r5.getApplicationContext(), r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        throw null;
     */
    @Override // com.ironsource.adqualitysdk.sdk.IronSourceAdQuality
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initialize(android.content.Context r5, java.lang.String r6, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r7) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.app.Application
            if (r0 == 0) goto La
            android.app.Application r5 = (android.app.Application) r5
            r4.m7556(r5, r6, r7)
            return
        La:
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L50
            int r2 = com.ironsource.adqualitysdk.sdk.i.s.f2979
            int r2 = r2 + 101
            int r3 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L26
            android.content.Context r2 = r5.getApplicationContext()
            boolean r2 = r2 instanceof android.app.Application
            r3 = 38
            int r3 = r3 / r1
            if (r2 == 0) goto L50
            goto L30
        L26:
            android.content.Context r2 = r5.getApplicationContext()
            boolean r2 = r2 instanceof android.app.Application
            r3 = 1
            if (r2 == r3) goto L30
            goto L50
        L30:
            int r1 = com.ironsource.adqualitysdk.sdk.i.s.f2979
            int r1 = r1 + 43
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L46
            android.content.Context r5 = r5.getApplicationContext()
            android.app.Application r5 = (android.app.Application) r5
            r4.m7556(r5, r6, r7)
            return
        L46:
            android.content.Context r5 = r5.getApplicationContext()
            android.app.Application r5 = (android.app.Application) r5
            r4.m7556(r5, r6, r7)
            throw r0
        L50:
            boolean r2 = r5 instanceof android.app.Activity
            if (r2 == 0) goto L5a
            android.app.Activity r5 = (android.app.Activity) r5
            r4.m7547(r5, r6, r7)
            return
        L5a:
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r1, r1)
            int r5 = 29627 - r5
            char r5 = (char) r5
            int r6 = android.view.ViewConfiguration.getTouchSlop()
            int r6 = r6 >> 8
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 74
            java.lang.String r5 = m7530(r5, r6, r2)
            java.lang.String r5 = r5.intern()
            float r6 = android.media.AudioTrack.getMinVolume()
            r2 = 0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            char r6 = (char) r6
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = 74 - r2
            java.lang.String r3 = ""
            int r1 = android.text.TextUtils.getOffsetBefore(r3, r1)
            int r1 = 12 - r1
            java.lang.String r6 = m7530(r6, r2, r1)
            java.lang.String r6 = r6.intern()
            com.ironsource.adqualitysdk.sdk.i.k.m7397(r6, r5)
            java.util.Set r6 = r7.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r7 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.EXCEPTION_ON_INIT
            r4.m7560(r6, r7, r5)
            int r5 = com.ironsource.adqualitysdk.sdk.i.s.f2979
            int r5 = r5 + 27
            int r6 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r6
            int r5 = r5 % 2
            if (r5 == 0) goto Lb0
            return
        Lb0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.initialize(android.content.Context, java.lang.String, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final synchronized at m7564() {
        int i10 = f2980;
        int i11 = i10 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f2979 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        at atVar = this.f2989;
        int i12 = i10 + 21;
        f2979 = i12 % 128;
        if (i12 % 2 == 0) {
            return atVar;
        }
        int i13 = 22 / 0;
        return atVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m7534(s sVar, Context context) {
        int i10 = f2979 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f2980 = i10 % 128;
        int i11 = i10 % 2;
        sVar.m7548(context);
        if (i11 == 0) {
            int i12 = 11 / 0;
        }
        int i13 = f2979 + 93;
        f2980 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 25 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ ix m7539(s sVar) {
        int i10 = f2979 + 39;
        int i11 = i10 % 128;
        f2980 = i11;
        int i12 = i10 % 2;
        ix ixVar = sVar.f2991;
        if (i12 == 0) {
            throw null;
        }
        f2979 = (i11 + 17) % 128;
        return ixVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m7549(s sVar, Context context, String str) {
        int i10 = f2979 + 45;
        f2980 = i10 % 128;
        if (i10 % 2 == 0) {
            sVar.m7532(context, str, false, true, true);
        } else {
            sVar.m7532(context, str, true, false, true);
        }
        f2980 = (f2979 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7558(s sVar, Context context) {
        int i10 = f2980 + 9;
        f2979 = i10 % 128;
        int i11 = i10 % 2;
        sVar.m7531(context);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized ISAdQualityLogLevel m7567() {
        int i10 = (f2980 + 79) % 128;
        f2979 = i10;
        ISAdQualityLogLevel iSAdQualityLogLevel = this.f2997;
        int i11 = i10 + 53;
        f2980 = i11 % 128;
        if (i11 % 2 != 0) {
            return iSAdQualityLogLevel;
        }
        int i12 = 81 / 0;
        return iSAdQualityLogLevel;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m7535(s sVar, ISAdQualityLogLevel iSAdQualityLogLevel) {
        f2980 = (f2979 + 97) % 128;
        sVar.m7554(iSAdQualityLogLevel);
        int i10 = f2979 + 15;
        f2980 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ ix m7540(s sVar, ix ixVar) {
        int i10 = (f2979 + 23) % 128;
        f2980 = i10;
        sVar.f2991 = ixVar;
        f2979 = (i10 + 97) % 128;
        return ixVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ boolean m7551(s sVar) {
        f2979 = (f2980 + 111) % 128;
        boolean zM7525 = sVar.m7525();
        int i10 = f2980 + 17;
        f2979 = i10 % 128;
        if (i10 % 2 == 0) {
            return zM7525;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m7554(ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i10 = f2980;
        this.f2997 = iSAdQualityLogLevel;
        f2979 = (i10 + 81) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7559(s sVar, ISAdQualityInitError iSAdQualityInitError, String str) {
        f2980 = (f2979 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        sVar.m7533(iSAdQualityInitError, str);
        f2980 = (f2979 + 29) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private synchronized void m7536(boolean z10) {
        String strM7530;
        f2979 = (f2980 + 85) % 128;
        try {
            if (m7568()) {
                k.m7397(m7530((char) Color.blue(0), 73 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getTapTimeout() >> 16) + 12).intern(), m7530((char) ((ViewConfiguration.getTapTimeout() >> 16) + 20289), 342 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) + 36).intern());
                f2980 = (f2979 + 65) % 128;
                return;
            }
            if (!m7516()) {
                k.m7397(m7530((char) KeyEvent.keyCodeFromString(""), 73 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m7530((char) TextUtils.indexOf("", "", 0), 377 - ImageFormat.getBitsPerPixel(0), 60 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern());
                int i10 = f2979 + 5;
                f2980 = i10 % 128;
                if (i10 % 2 != 0) {
                    return;
                } else {
                    throw null;
                }
            }
            String strIntern = m7530((char) (16394 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), Color.argb(0, 0, 0, 0) + 437, 28 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern();
            if (z10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strIntern);
                sb2.append(m7530((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 51083), 465 - ExpandableListView.getPackedPositionGroup(0L), Process.getGidForName("") + 25).intern());
                strIntern = sb2.toString();
            }
            JSONObject jSONObject = new JSONObject();
            if (!z10) {
                strM7530 = m7530((char) (54009 - ExpandableListView.getPackedPositionType(0L)), 495 - TextUtils.indexOf("", ""), ExpandableListView.getPackedPositionType(0L) + 3);
            } else {
                f2979 = (f2980 + 7) % 128;
                strM7530 = m7530((char) TextUtils.indexOf("", "", 0, 0), 490 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), KeyEvent.normalizeMetaState(0) + 6);
            }
            try {
                jSONObject.put(m7530((char) ExpandableListView.getPackedPositionGroup(0L), 498 - KeyEvent.getDeadChar(0, 0), TextUtils.indexOf("", "", 0) + 1).intern(), strM7530.intern());
            } catch (JSONException unused) {
            }
            this.f2993.m4963(m7530((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 500 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 5 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), jSONObject);
            String strMo5084 = ap.m5057().mo5084(m7530((char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 17924), 504 - (ViewConfiguration.getTouchSlop() >> 8), 6 - (Process.myTid() >> 22)).intern());
            if (!TextUtils.isEmpty(strMo5084)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(strIntern);
                sb3.append(m7530((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 509 - TextUtils.indexOf((CharSequence) "", '0', 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 14).intern());
                sb3.append(strMo5084);
                strIntern = sb3.toString();
            }
            k.m7402(m7530((char) (ViewConfiguration.getTouchSlop() >> 8), 74 - Color.argb(0, 0, 0, 0), 12 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), strIntern);
            m7533(ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strIntern);
            this.f2996 = true;
            ap.m5057().mo5065();
            ig.m7072(this.f2994).m7076();
            this.f2989.m5220();
            this.f2991.m7128();
            this.f2993.m4961();
            hs.m6908();
        } catch (Exception e10) {
            jz.m7389(m7530((char) View.getDefaultSize(0, 0), 75 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 12 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m7530((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), View.MeasureSpec.getSize(0) + IronSourceError.ERROR_PLACEMENT_CAPPED, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 19).intern(), e10, true, false, true);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7543(s sVar, boolean z10) {
        int i10 = f2980 + 75;
        f2979 = i10 % 128;
        int i11 = i10 % 2;
        sVar.m7544(z10);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m7547(Activity activity, String str, ISAdQualityConfig iSAdQualityConfig) {
        f2980 = (f2979 + 19) % 128;
        m7542(activity.getApplication(), activity, str, iSAdQualityConfig);
        f2979 = (f2980 + 91) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m7556(Application application, String str, ISAdQualityConfig iSAdQualityConfig) {
        f2979 = (f2980 + 27) % 128;
        m7542(application, null, str, iSAdQualityConfig);
        f2980 = (f2979 + 65) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static s m7541() {
        synchronized (s.class) {
            try {
                if (f2983 == null) {
                    f2983 = new s();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2983;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m7566() {
        boolean z10;
        int i10 = f2980 + 15;
        int i11 = i10 % 128;
        f2979 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        z10 = this.f2998;
        f2980 = (i11 + 53) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m7568() {
        boolean z10;
        int i10 = f2980;
        z10 = this.f2996;
        int i11 = i10 + 69;
        f2979 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m7550(boolean z10) {
        try {
            int i10 = f2979 + 25;
            f2980 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f3002 = false;
            } else {
                this.f3002 = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m7563(String str) {
        if (!(!m7568())) {
            f2979 = (f2980 + 101) % 128;
            k.m7397(m7530((char) ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getLongPressTimeout() >> 16) + 74, 12 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m7530((char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 563 - ExpandableListView.getPackedPositionChild(0L), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 51).intern());
            return false;
        }
        if (!m7516()) {
            f2979 = (f2980 + 19) % 128;
            k.m7397(m7530((char) KeyEvent.keyCodeFromString(""), ((Process.getThreadPriority(0) + 20) >> 6) + 74, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 11).intern(), m7530((char) TextUtils.indexOf("", ""), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 616, 65 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        f2979 = (f2980 + 39) % 128;
        k.m7397(m7530((char) Color.argb(0, 0, 0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 74, 12 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), m7530((char) (31856 - ImageFormat.getBitsPerPixel(0)), KeyEvent.keyCodeFromString("") + 681, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 33).intern());
        return false;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m7548(Context context) {
        try {
            context.registerReceiver(new BroadcastReceiver() { // from class: com.ironsource.adqualitysdk.sdk.i.s.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    jx.m7362(intent);
                }
            }, new IntentFilter(m7530((char) ((-16731812) - Color.rgb(0, 0, 0)), 1155 - KeyEvent.keyCodeFromString(""), 36 - Process.getGidForName("")).intern()), null, t.m7583());
            f2980 = (f2979 + 45) % 128;
        } catch (Throwable th) {
            k.m7396(m7530((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 74 - (ViewConfiguration.getLongPressTimeout() >> 16), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 11).intern(), m7530((char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1192, 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7542(Application application, Activity activity, String str, @Nullable ISAdQualityConfig iSAdQualityConfig) {
        String strIntern = m7530((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), TextUtils.indexOf("", "", 0, 0) + 74, AndroidCharacter.getMirror('0') - '$').intern();
        if (iSAdQualityConfig == null) {
            iSAdQualityConfig = new ISAdQualityConfig.Builder().build();
        }
        if (!m7562(iSAdQualityConfig)) {
            f2979 = (f2980 + 61) % 128;
            iSAdQualityConfig = ISAdQualityConfig.merge(this.f3000, iSAdQualityConfig);
        }
        ISAdQualityConfig iSAdQualityConfig2 = iSAdQualityConfig;
        if (m7518()) {
            String strIntern2 = m7530((char) (ViewConfiguration.getScrollBarSize() >> 8), View.MeasureSpec.getSize(0) + 86, TextUtils.indexOf("", "", 0, 0) + 40).intern();
            k.m7402(strIntern, strIntern2);
            m7560(iSAdQualityConfig2.getAdQualityInitListeners(), ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED, strIntern2);
            return;
        }
        if (m7516()) {
            f2979 = (f2980 + 93) % 128;
            String strIntern3 = m7530((char) View.resolveSize(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 126, MotionEvent.axisFromString("") + 60).intern();
            k.m7402(strIntern, strIntern3);
            m7560(iSAdQualityConfig2.getAdQualityInitListeners(), ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED, strIntern3);
            return;
        }
        if (!m7568()) {
            if (TextUtils.isEmpty(iSAdQualityConfig2.getUserId()) && iSAdQualityConfig2.isUserIdSet()) {
                String strIntern4 = m7530((char) (56587 - AndroidCharacter.getMirror('0')), 233 - Color.argb(0, 0, 0, 0), View.resolveSizeAndState(0, 0, 0) + 60).intern();
                k.m7397(strIntern, strIntern4);
                m7560(iSAdQualityConfig2.getAdQualityInitListeners(), ISAdQualityInitError.ILLEGAL_USER_ID, strIntern4);
                f2980 = (f2979 + 25) % 128;
                return;
            }
            if (TextUtils.isEmpty(str)) {
                f2980 = (f2979 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                String strIntern5 = m7530((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 31952), 293 - TextUtils.indexOf("", "", 0, 0), View.resolveSizeAndState(0, 0, 0) + 49).intern();
                k.m7397(strIntern, strIntern5);
                m7560(iSAdQualityConfig2.getAdQualityInitListeners(), ISAdQualityInitError.ILLEGAL_APP_KEY, strIntern5);
                f2980 = (f2979 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                return;
            }
            this.f2985.addAll(iSAdQualityConfig2.getAdQualityInitListeners());
            m7561(true);
            jg.m7241().mo7242(application, activity);
            ja.m7172().m7178();
            jj.m7258().m7273();
            t.m7586(new AnonymousClass5(iSAdQualityConfig2, str, application, activity));
            return;
        }
        String strIntern6 = m7530((char) Color.green(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 184, (Process.myPid() >> 22) + 48).intern();
        k.m7397(strIntern, strIntern6);
        m7560(iSAdQualityConfig2.getAdQualityInitListeners(), ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, strIntern6);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private synchronized void m7561(boolean z10) {
        int i10 = f2980 + 103;
        f2979 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f2999 = z10;
            throw null;
        }
        this.f2999 = z10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m7560(final Set<ISAdQualityInitListener> set, final ISAdQualityInitError iSAdQualityInitError, final String str) {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.s.6
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                for (ISAdQualityInitListener iSAdQualityInitListener : set) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitFailed(iSAdQualityInitError, str);
                    }
                }
                set.clear();
            }
        });
        int i10 = f2980 + 67;
        f2979 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if ((r0 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r6 = r6 + 77;
        com.ironsource.adqualitysdk.sdk.i.s.f2980 = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if ((r6 % 2) != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r6 = 44 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = r6.getMetaData().get(m7530((char) (android.text.TextUtils.getTrimmedLength("") + 10476), android.view.View.resolveSizeAndState(0, 0, 0) + 975, 13 - ((android.os.Process.getThreadPriority(0) + 20) >> 6)).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0091, code lost:
    
        return new org.json.JSONObject(r6).optBoolean(m7530((char) (48661 - ((byte) android.view.KeyEvent.getModifierMetaStateMask())), 1575 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16), 23 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.f2980 = (com.ironsource.adqualitysdk.sdk.i.s.f2979 + 29) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5.f3000 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r5.f3000 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r0 = r0 + 109;
        r6 = r0 % 128;
        com.ironsource.adqualitysdk.sdk.i.s.f2979 = r6;
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m7562(com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.s.f2980
            int r1 = r0 + 7
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2979 = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 == 0) goto L15
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r1 = r5.f3000
            r3 = 16
            int r3 = r3 / r2
            if (r1 != 0) goto L34
            goto L19
        L15:
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r1 = r5.f3000
            if (r1 != 0) goto L34
        L19:
            int r0 = r0 + 109
            int r6 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2979 = r6
            int r0 = r0 % 2
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = 1
        L26:
            int r6 = r6 + 77
            int r1 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r1
            int r6 = r6 % 2
            if (r6 != 0) goto L33
            r6 = 44
            int r6 = r6 / r2
        L33:
            return r0
        L34:
            java.util.Map r6 = r6.getMetaData()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = ""
            int r0 = android.text.TextUtils.getTrimmedLength(r0)     // Catch: java.lang.Throwable -> L9a
            int r0 = r0 + 10476
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L9a
            int r1 = android.view.View.resolveSizeAndState(r2, r2, r2)     // Catch: java.lang.Throwable -> L9a
            int r1 = r1 + 975
            int r3 = android.os.Process.getThreadPriority(r2)     // Catch: java.lang.Throwable -> L9a
            int r3 = r3 + 20
            int r3 = r3 >> 6
            int r3 = 13 - r3
            java.lang.String r0 = m7530(r0, r1, r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = r0.intern()     // Catch: java.lang.Throwable -> L9a
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L9a
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L9a
            if (r0 != 0) goto L92
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9a
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L9a
            int r6 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch: java.lang.Throwable -> L9a
            byte r6 = (byte) r6     // Catch: java.lang.Throwable -> L9a
            r1 = 48661(0xbe15, float:6.8189E-41)
            int r1 = r1 - r6
            char r6 = (char) r1     // Catch: java.lang.Throwable -> L9a
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch: java.lang.Throwable -> L9a
            int r1 = r1 >> 16
            int r1 = 1575 - r1
            float r3 = android.media.AudioTrack.getMaxVolume()     // Catch: java.lang.Throwable -> L9a
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = 23 - r3
            java.lang.String r6 = m7530(r6, r1, r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r6 = r6.intern()     // Catch: java.lang.Throwable -> L9a
            boolean r6 = r0.optBoolean(r6)     // Catch: java.lang.Throwable -> L9a
            return r6
        L92:
            int r6 = com.ironsource.adqualitysdk.sdk.i.s.f2979
            int r6 = r6 + 29
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.s.f2980 = r6
        L9a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.m7562(com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):boolean");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7532(Context context, String str, boolean z10, boolean z11, boolean z12) {
        String strM5145 = m7526().m5145();
        m7526().m5136(str);
        if (str == null) {
            k.m7397(m7530((char) TextUtils.indexOf("", "", 0), 74 - Color.green(0), MotionEvent.axisFromString("") + 13).intern(), m7530((char) (22003 - View.combineMeasuredStates(0, 0)), 715 - (Process.myPid() >> 22), TextUtils.indexOf("", "", 0) + 93).intern());
        } else if (!str.equals(m7530((char) TextUtils.indexOf("", "", 0), TextUtils.indexOf("", "", 0, 0) + 808, 16 - ImageFormat.getBitsPerPixel(0)).intern())) {
            String strIntern = m7530((char) ExpandableListView.getPackedPositionGroup(0L), TextUtils.getOffsetBefore("", 0) + 74, (ViewConfiguration.getJumpTapTimeout() >> 16) + 12).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7530((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 942 - ((Process.getThreadPriority(0) + 20) >> 6), KeyEvent.normalizeMetaState(0) + 33).intern());
            sb2.append(str);
            k.m7394(strIntern, sb2.toString());
        } else {
            String strIntern2 = m7530((char) (ViewConfiguration.getTouchSlop() >> 8), 74 - Gravity.getAbsoluteGravity(0, 0), 13 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m7530((char) TextUtils.getOffsetBefore("", 0), ((Process.getThreadPriority(0) + 20) >> 6) + 825, TextUtils.indexOf((CharSequence) "", '0') + 41).intern());
            sb3.append(str);
            sb3.append(m7530((char) (View.resolveSizeAndState(0, 0, 0) + 64871), 865 - KeyEvent.normalizeMetaState(0), 78 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            k.m7397(strIntern2, sb3.toString());
        }
        ap.m5057().mo5081(new AnonymousClass1(z10, context, z11, strM5145, z12));
        JSONObject jSONObjectM7520 = m7520();
        if (jSONObjectM7520 != null) {
            int i10 = f2980 + 35;
            f2979 = i10 % 128;
            if (i10 % 2 == 0) {
                ap.m5057().mo5080(jSONObjectM7520);
                return;
            } else {
                ap.m5057().mo5080(jSONObjectM7520);
                int i11 = 96 / 0;
                return;
            }
        }
        ap.m5057().mo5089(context, m7526(), true);
        int i12 = f2979 + 33;
        f2980 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7531(Context context) {
        f2980 = (f2979 + 53) % 128;
        String strM7194 = this.f2987.m7194(m7530((char) (8915 - (ViewConfiguration.getPressedStateDuration() >> 16)), (KeyEvent.getMaxKeyCode() >> 16) + 988, 10 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
        if (TextUtils.isEmpty(strM7194)) {
            return;
        }
        new jc(context, m7530((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 33694), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 997, (ViewConfiguration.getTouchSlop() >> 8) + 25).intern(), m7530((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 21049), 1023 - TextUtils.getCapsMode("", 0, 0), 24 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern()).m7198(m7530((char) (TextUtils.indexOf("", "") + 8915), (Process.myTid() >> 22) + 988, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 11).intern(), strM7194);
        this.f2987.m7193(m7530((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 8915), 988 - (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 10).intern());
        f2979 = (f2980 + 49) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized void m7544(boolean z10) {
        int i10 = f2980;
        this.f2995 = z10;
        int i11 = i10 + 3;
        f2979 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        if (m7568() != true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
    
        if (m7516() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.k.m7397(m7530((char) android.view.View.MeasureSpec.makeMeasureSpec(0, 0), 74 - (android.graphics.PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (android.graphics.PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 13 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))).intern(), m7530((char) android.graphics.Color.alpha(0), android.text.TextUtils.indexOf("", "", 0, 0) + 1107, ((android.os.Process.getThreadPriority(0) + 20) >> 6) + 48).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        r7.f2998 = true;
        r0 = com.ironsource.adqualitysdk.sdk.i.s.f2980 + 11;
        com.ironsource.adqualitysdk.sdk.i.s.f2979 = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if ((r0 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0 = 50 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.s.f2979 = (com.ironsource.adqualitysdk.sdk.i.s.f2980 + 75) % 128;
        com.ironsource.adqualitysdk.sdk.i.k.m7397(m7530((char) ((-1) - android.graphics.ImageFormat.getBitsPerPixel(0)), 74 - android.text.TextUtils.indexOf("", ""), 12 - android.view.Gravity.getAbsoluteGravity(0, 0)).intern(), m7530((char) (1 - (android.os.SystemClock.currentThreadTimeMillis() > (-1) ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == (-1) ? 0 : -1))), android.view.Gravity.getAbsoluteGravity(0, 0) + 1047, 60 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16)).intern());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (m7568() != false) goto L31;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m7565() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.m7565():void");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7533(ISAdQualityInitError iSAdQualityInitError, String str) {
        int i10 = f2980 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2979 = i10 % 128;
        if (i10 % 2 != 0) {
            m7560(this.f2985, iSAdQualityInitError, str);
            throw null;
        }
        m7560(this.f2985, iSAdQualityInitError, str);
        f2979 = (f2980 + 21) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7530(char c10, int i10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2981[i10 + i12]) ^ (((long) i12) * f2982)) ^ ((long) c10));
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
}
