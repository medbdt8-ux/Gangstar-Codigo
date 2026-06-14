package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class z extends w<View, Activity> {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f3190 = 0;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f3191 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int f3192 = -243224240;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static int f3193 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static long f3194;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Class f3195;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private jl f3200;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private iu f3201;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private View.OnLayoutChangeListener f3202;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final Map<WebView, aa> f3203 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final Map<View, z> f3199 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private final Map<View, View.OnLayoutChangeListener> f3198 = new WeakHashMap();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private c f3196 = new c();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private final List<View> f3197 = new ArrayList();

    public class c {

        /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
        private static char f3216 = 6;

        /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
        private static int f3217 = 0;

        /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
        private static int f3218 = 1;

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private boolean f3221;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private boolean f3225;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private boolean f3226;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private boolean f3227;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private boolean f3228;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private boolean f3229;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private String f3230;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f3231;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private String f3232;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean f3233;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f3234;

        /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
        private static char[] f3219 = {'a', 'd', 'V', 'i', 'e', 'w', 'C', 'l', 's', 'N', 'm', 'j', 'T', 'o', 'I', 'n', 'c', 't', 'u', 'W', 'b', 'h', 'r', 'P', 'f', 'x', 'S', 'A', 'E', 'v', 'J', 'p', 'O', 'M', 'g', 'k'};

        /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
        private static int f3215 = 94;

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private List<Integer> f3220 = new ArrayList();

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private List<String> f3222 = new ArrayList();

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private List<String> f3224 = new ArrayList();

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private List<String> f3223 = new ArrayList();

        public c() {
        }

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        static /* synthetic */ boolean m7702(c cVar) {
            int i10 = f3217 + 91;
            f3218 = i10 % 128;
            int i11 = i10 % 2;
            boolean z10 = cVar.f3226;
            if (i11 != 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        static /* synthetic */ boolean m7703(c cVar) {
            int i10 = f3218 + 79;
            f3217 = i10 % 128;
            int i11 = i10 % 2;
            boolean z10 = cVar.f3228;
            if (i11 == 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        static /* synthetic */ List m7704(c cVar) {
            int i10 = (f3217 + 31) % 128;
            f3218 = i10;
            List<String> list = cVar.f3223;
            f3217 = (i10 + 7) % 128;
            return list;
        }

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        static /* synthetic */ boolean m7705(c cVar) {
            int i10 = f3218;
            f3217 = (i10 + 49) % 128;
            boolean z10 = cVar.f3233;
            f3217 = (i10 + 61) % 128;
            return z10;
        }

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        static /* synthetic */ String m7706(c cVar) {
            int i10 = f3217;
            f3218 = (i10 + 57) % 128;
            String str = cVar.f3231;
            int i11 = i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f3218 = i11 % 128;
            if (i11 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        static /* synthetic */ boolean m7707(c cVar) {
            int i10 = (f3217 + 25) % 128;
            f3218 = i10;
            boolean z10 = cVar.f3229;
            int i11 = i10 + 51;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        static /* synthetic */ String m7709(c cVar) {
            int i10 = (f3218 + 11) % 128;
            f3217 = i10;
            String str = cVar.f3234;
            int i11 = i10 + 93;
            f3218 = i11 % 128;
            if (i11 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        static /* synthetic */ boolean m7711(c cVar) {
            int i10 = f3218;
            f3217 = (i10 + 29) % 128;
            boolean z10 = cVar.f3225;
            int i11 = i10 + 75;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        static /* synthetic */ boolean m7712(c cVar) {
            int i10 = f3217 + 47;
            f3218 = i10 % 128;
            int i11 = i10 % 2;
            boolean z10 = cVar.f3221;
            if (i11 == 0) {
                int i12 = 68 / 0;
            }
            return z10;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        static /* synthetic */ String m7713(c cVar) {
            int i10 = (f3218 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            f3217 = i10;
            String str = cVar.f3230;
            f3218 = (i10 + 65) % 128;
            return str;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static /* synthetic */ List m7716(c cVar) {
            int i10 = (f3217 + 13) % 128;
            f3218 = i10;
            List<String> list = cVar.f3224;
            int i11 = i10 + 63;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        static /* synthetic */ boolean m7721(c cVar) {
            int i10 = f3217;
            int i11 = i10 + 23;
            f3218 = i11 % 128;
            int i12 = i11 % 2;
            boolean z10 = cVar.f3227;
            if (i12 == 0) {
                throw null;
            }
            int i13 = i10 + 97;
            f3218 = i13 % 128;
            if (i13 % 2 != 0) {
                return z10;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        static /* synthetic */ List m7725(c cVar) {
            int i10 = (f3217 + 97) % 128;
            f3218 = i10;
            List<Integer> list = cVar.f3220;
            int i11 = i10 + 25;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static /* synthetic */ List m7729(c cVar) {
            int i10 = f3217;
            int i11 = i10 + 5;
            f3218 = i11 % 128;
            int i12 = i11 % 2;
            List<String> list = cVar.f3222;
            if (i12 == 0) {
                throw null;
            }
            f3218 = (i10 + 43) % 128;
            return list;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static /* synthetic */ String m7733(c cVar) {
            int i10 = (f3217 + 81) % 128;
            f3218 = i10;
            String str = cVar.f3232;
            int i11 = i10 + 57;
            f3217 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 26 / 0;
            }
            return str;
        }

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private c m7708(boolean z10) {
            int i10 = f3217;
            this.f3221 = z10;
            int i11 = i10 + 63;
            f3218 = i11 % 128;
            if (i11 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private c m7710(boolean z10) {
            int i10 = f3218;
            this.f3228 = z10;
            f3217 = (i10 + 15) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private c m7715(boolean z10) {
            int i10 = (f3217 + 77) % 128;
            f3218 = i10;
            this.f3225 = z10;
            f3217 = (i10 + 5) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private c m7717(String str) {
            int i10 = (f3217 + 49) % 128;
            f3218 = i10;
            this.f3232 = str;
            int i11 = i10 + 103;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private c m7722(String str) {
            int i10 = (f3217 + 103) % 128;
            f3218 = i10;
            this.f3234 = str;
            int i11 = i10 + 99;
            f3217 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 13 / 0;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private c m7726(String str) {
            int i10 = f3218 + 93;
            f3217 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f3230 = str;
                return this;
            }
            this.f3230 = str;
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private c m7730(String str) {
            int i10 = f3217 + 25;
            f3218 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f3231 = str;
                return this;
            }
            this.f3231 = str;
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.ironsource.adqualitysdk.sdk.i.z.c m7714(java.util.List<java.lang.Integer> r4) {
            /*
                r3 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.z.c.f3217
                int r1 = r0 + 43
                int r2 = r1 % 128
                com.ironsource.adqualitysdk.sdk.i.z.c.f3218 = r2
                int r1 = r1 % 2
                if (r1 != 0) goto L13
                r1 = 54
                int r1 = r1 / 0
                if (r4 == 0) goto L17
                goto L15
            L13:
                if (r4 == 0) goto L17
            L15:
                r3.f3220 = r4
            L17:
                int r0 = r0 + 95
                int r0 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.z.c.f3218 = r0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.c.m7714(java.util.List):com.ironsource.adqualitysdk.sdk.i.z$c");
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private c m7719(boolean z10) {
            int i10 = f3218;
            this.f3233 = z10;
            int i11 = i10 + 39;
            f3217 = i11 % 128;
            if (i11 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private c m7723(boolean z10) {
            int i10 = (f3217 + 73) % 128;
            f3218 = i10;
            this.f3226 = z10;
            f3217 = (i10 + 59) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private c m7728(boolean z10) {
            int i10 = (f3218 + 25) % 128;
            f3217 = i10;
            this.f3229 = z10;
            f3218 = (i10 + 57) % 128;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private c m7732(boolean z10) {
            int i10 = (f3218 + 15) % 128;
            f3217 = i10;
            this.f3227 = z10;
            f3218 = (i10 + 43) % 128;
            return this;
        }

        public c(JSONObject jSONObject) {
            m7717(jSONObject.optString(m7720((byte) (14 - (ViewConfiguration.getWindowTouchSlop() >> 8)), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0002\u0006\t\n\u0004\u0006s", 15 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern()));
            m7726(jSONObject.optString(m7724(TextUtils.indexOf((CharSequence) "", '0', 0) + 14, Color.blue(0) + 11, "\ufffe\b\u0000\ufffe￭\u0014\u0002\u0006\ufff3\u0001\ufffe\u0002\u0004", 193 - Color.red(0), true).intern()));
            m7722(jSONObject.optString(m7720((byte) (ExpandableListView.getPackedPositionChild(0L) + 17), "\u0006\t\r\u000e\u000f\u0010\n\u0005\u0011\f", (ViewConfiguration.getPressedStateDuration() >> 16) + 10).intern()));
            m7719(jSONObject.optBoolean(m7720((byte) (73 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "\u0014\u0006\u0001\u0016\u0002\u0016\u0003\u0004\u0005\u0000\u0007\b\u0004\u0005\u0010\f", Gravity.getAbsoluteGravity(0, 0) + 16).intern()));
            jSONObject.optBoolean(m7720((byte) (80 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "\u0014\u0006\u0001\u0016\u0002\u0016\t\u0012\u0013\u0010\u0010\n\u0007\b\u0004\u0005\u0010\f", 18 - View.resolveSizeAndState(0, 0, 0)).intern());
            m7730(jSONObject.optString(m7720((byte) (View.MeasureSpec.getMode(0) + 12), "\u0013\u0017\u000b\u0013\u001c\n\u001b\u0000\u0084", 8 - ImageFormat.getBitsPerPixel(0)).intern()));
            m7715(jSONObject.optBoolean(m7724(TextUtils.indexOf("", "", 0) + 10, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2, "￪\u000f\u0005\u0000\uffdd\u0001\u0012\u0005\u0010�", 193 - TextUtils.indexOf((CharSequence) "", '0', 0), true).intern()));
            m7728(jSONObject.optBoolean(m7720((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE), "\u0019\f\u001c\u0016\u0002\u001c\u0003\u0010\u0003\u0019××\u001d\u0018\u0003\u0010\u000e\u000b", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 18).intern()));
            m7732(jSONObject.optBoolean(m7720((byte) (26 - (KeyEvent.getMaxKeyCode() >> 16)), "\u001c\n\f\u0016\u0014\n\u0005\u001b\u007f", 9 - TextUtils.getOffsetAfter("", 0)).intern()));
            m7723(jSONObject.optBoolean(m7724(Color.blue(0) + 13, 1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "\u000b\n\u0006\uffff\b\ufff9\t\ufff7\f\ufff7￠\ufffb\t", 200 - Color.argb(0, 0, 0, 0), true).intern(), true));
            m7710(jSONObject.optBoolean(m7720((byte) (TextUtils.indexOf((CharSequence) "", '0') + 3), "\u0014\u0006\n\"\u001d\r\u0012\u0004 \u0006", TextUtils.indexOf("", "", 0, 0) + 10).intern()));
            m7708(jSONObject.optBoolean(m7720((byte) (TextUtils.indexOf("", "", 0, 0) + 102), "\"\u0013\u000e\u0011\u0002\n\u000e\b\u0004\u0005\u0002\u000b!\u000e\u001e\u0003\t\u0015\u000f\u0012\u001c\n\u0001\u0002", 24 - View.combineMeasuredStates(0, 0)).intern(), true));
            m7714(kb.m7428(jSONObject.optJSONArray(m7720((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 111), "\u001b\u0005\u0005\u0000\r\u0002ã", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 6).intern())));
            m7731(kb.m7428(jSONObject.optJSONArray(m7724((ViewConfiguration.getJumpTapTimeout() >> 16) + 18, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 3, "\f\ufffb\ufff9�\n\u0007\u0006\uffff￡\u0007￬\u000b�\u0001\f\u0001\u000e\u0001", (Process.myPid() >> 22) + 198, true).intern())));
            m7718(kb.m7428(jSONObject.optJSONArray(m7724(13 - (ViewConfiguration.getScrollBarSize() >> 8), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 8, "\ufffe￠\u0006￫\n\u000e￼\u0000\r￼\t\u0006\u0005", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 199, true).intern())));
            m7727(kb.m7428(jSONObject.optJSONArray(m7724(13 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 4 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "￥\uffff\uffff\n�\u0006\ufffb\r\r\uffff\r￮\t", MotionEvent.axisFromString("") + 197, false).intern())));
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private c m7718(List<String> list) {
            int i10 = f3218;
            f3217 = (i10 + 7) % 128;
            if (list != null) {
                this.f3224 = list;
                f3217 = (i10 + 13) % 128;
            }
            return this;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m7724(int i10, int i11, String str, int i12, boolean z10) {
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
                        cArr2[i14] = (char) (cArr2[i14] - f3215);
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

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private c m7727(List<String> list) {
            int i10 = f3217;
            int i11 = i10 + 41;
            f3218 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            if (list != null) {
                int i12 = i10 + 77;
                f3218 = i12 % 128;
                if (i12 % 2 == 0) {
                    this.f3223 = list;
                    throw null;
                }
                this.f3223 = list;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private c m7731(List<String> list) {
            int i10 = (f3218 + 83) % 128;
            f3217 = i10;
            if (list != null) {
                this.f3222 = list;
                f3218 = (i10 + 91) % 128;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m7720(byte b10, String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f3219;
                    char c10 = f3216;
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
    }

    z(JSONObject jSONObject, iu iuVar) {
        m7698(jSONObject, iuVar);
        m7694();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Map m7682(z zVar) {
        int i10 = f3191;
        f3193 = (i10 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        Map<View, View.OnLayoutChangeListener> map = zVar.f3198;
        int i11 = i10 + 33;
        f3193 = i11 % 128;
        if (i11 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Class m7684(z zVar) {
        int i10 = (f3191 + 99) % 128;
        f3193 = i10;
        Class cls = zVar.f3195;
        f3191 = (i10 + 89) % 128;
        return cls;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ View.OnLayoutChangeListener m7686(z zVar) {
        int i10 = f3193 + 105;
        f3191 = i10 % 128;
        int i11 = i10 % 2;
        View.OnLayoutChangeListener onLayoutChangeListener = zVar.f3202;
        if (i11 != 0) {
            int i12 = 88 / 0;
        }
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ c m7690(z zVar) {
        int i10 = f3191;
        f3193 = (i10 + 101) % 128;
        c cVar = zVar.f3196;
        f3193 = (i10 + 109) % 128;
        return cVar;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.w
    /* JADX INFO: renamed from: ﾒ */
    protected final /* synthetic */ String mo4856(Activity activity) {
        int i10 = f3191 + 21;
        f3193 = i10 % 128;
        if (i10 % 2 != 0) {
            return m7687();
        }
        m7687();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7683(List<View> list) {
        int i10 = f3191 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f3193 = i10 % 128;
        for (int i11 = i10 % 2 == 0 ? 1 : 0; i11 < list.size(); i11++) {
            f3193 = (f3191 + 53) % 128;
            m7695(list.get(i11), this.f3196);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7685(z zVar, List list) {
        int i10 = f3193 + 19;
        f3191 = i10 % 128;
        int i11 = i10 % 2;
        zVar.m7683((List<View>) list);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m7689(Activity activity, View view, Class cls, boolean z10, List list, List list2, List list3) {
        int i10 = f3191 + 9;
        f3193 = i10 % 128;
        int i11 = i10 % 2;
        m7692(activity, view, cls, z10, list, list2, list3);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ List m7693(z zVar) {
        int i10 = (f3193 + 61) % 128;
        f3191 = i10;
        List<View> list = zVar.f3197;
        int i11 = i10 + 91;
        f3193 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 43 / 0;
        }
        return list;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final void m7699() {
        m7638((r) null);
        jf.m7237().m7239(this.f3200);
        HashSet hashSet = new HashSet(this.f3198.keySet());
        this.f3198.clear();
        Iterator it = hashSet.iterator();
        int i10 = f3193 + 91;
        while (true) {
            f3191 = i10 % 128;
            if (!it.hasNext()) {
                return;
            }
            f3193 = (f3191 + 81) % 128;
            ((View) it.next()).removeOnLayoutChangeListener(this.f3202);
            i10 = f3193 + 7;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7687() {
        int i10 = (f3193 + 45) % 128;
        f3191 = i10;
        int i11 = i10 + 57;
        f3193 = i11 % 128;
        if (i11 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m7694() {
        this.f3202 = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.z.4

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f3210 = 0;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f3211 = 1;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f3212 = 178;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m7701(int i10, int i11, String str, int i12, boolean z10) {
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
                            cArr2[i14] = (char) (cArr2[i14] - f3212);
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

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                f3211 = (f3210 + 17) % 128;
                try {
                    z.this.m7700(view);
                    f3211 = (f3210 + 83) % 128;
                } catch (Throwable th) {
                    jz.m7384(m7701(View.getDefaultSize(0, 0) + 14, 4 - ImageFormat.getBitsPerPixel(0), "\u000b\u0001\t\u0002\u000f\ufff3\u0006\u0002\u0014\uffde\u0001\u0010￥\ufffe", 276 - TextUtils.lastIndexOf("", '0'), false).intern(), m7701(23 - ExpandableListView.getPackedPositionGroup(0L), TextUtils.indexOf("", "") + 4, "\u000e\u0011\u0011￤\u0004\u0006\r\u0000\u0007￢\u0013\u0014\u000e\u0018\u0000￫\r\u000e\uffbf\r\b\uffbf\u0011", View.resolveSize(0, 0) + 275, true).intern(), th, false);
                }
            }
        };
        this.f3200 = new jl() { // from class: com.ironsource.adqualitysdk.sdk.i.z.1
            @Override // com.ironsource.adqualitysdk.sdk.i.jl
            /* JADX INFO: renamed from: ﻐ */
            public final void mo4877(View view) {
                view.addOnLayoutChangeListener(z.m7686(z.this));
                z.m7682(z.this).put(view, z.m7686(z.this));
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.jl
            /* JADX INFO: renamed from: ﻛ */
            public final void mo4880(View view) {
                view.removeOnLayoutChangeListener(z.m7686(z.this));
                z.m7682(z.this).remove(view);
            }
        };
        jf.m7237().m7240(this.f3200);
        f3193 = (f3191 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final void m7698(JSONObject jSONObject, iu iuVar) {
        this.f3196 = new c(jSONObject);
        this.f3201 = iuVar;
        int i10 = f3191 + 19;
        f3193 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private r<WebView, Activity> m7681() {
        bb.e eVar = new bb.e() { // from class: com.ironsource.adqualitysdk.sdk.i.z.5
            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* bridge */ /* synthetic */ void mo6289(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.mo6289(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo6293(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.mo6293(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ｋ */
            public final /* bridge */ /* synthetic */ void mo6297(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.mo6297(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ void mo4855(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.mo4855(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo4857(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.mo4857(jSONObject, (WebView) obj, (Activity) obj2);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻐ */
            public final /* bridge */ /* synthetic */ void mo6290(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.mo6290(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﻛ */
            public final /* bridge */ /* synthetic */ void mo6294(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.mo6294(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.r
            /* JADX INFO: renamed from: ﾇ */
            public final /* bridge */ /* synthetic */ void mo6299(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.mo6299(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }
        };
        int i10 = f3191 + 51;
        f3193 = i10 % 128;
        if (i10 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7688(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f3193 = (f3191 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        List listAsList = Arrays.asList(str.split(m7691((char) (10905 - (Process.myPid() >> 22)), ((byte) KeyEvent.getModifierMetaStateMask()) + 1319901793, "ʱ鴾ㅱ", "惣갚饎\ue72a", "\u0000\u0000\u0000\u0000").intern()));
        if (listAsList.size() <= 3) {
            int i10 = f3191 + 21;
            f3193 = i10 % 128;
            if (i10 % 2 != 0) {
                return str;
            }
            throw null;
        }
        String strJoin = TextUtils.join(m7691((char) (TextUtils.getOffsetAfter("", 0) + 406), 1894955230 - TextUtils.indexOf("", "", 0, 0), "䣻", "\ude3f\uf2b8陰錁", "\u0000\u0000\u0000\u0000").intern(), listAsList.subList(0, 3));
        f3193 = (f3191 + 79) % 128;
        return strJoin;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m7695(View view, c cVar) {
        if (m7696(view)) {
            if (c.m7711(cVar)) {
                if (this.f3199.get(view) == null) {
                    this.f3199.put(view, this);
                    mo4857(new JSONObject(), view, null);
                    return;
                } else {
                    if (c.m7707(cVar)) {
                        mo4857(new JSONObject(), view, null);
                        return;
                    }
                    return;
                }
            }
            ArrayList<WebView> arrayList = new ArrayList();
            kg.m7475(view, WebView.class, false, c.m7721(cVar), c.m7725(cVar), c.m7716(cVar), arrayList);
            if (view instanceof WebView) {
                arrayList.add((WebView) view);
                f3193 = (f3191 + 65) % 128;
            }
            for (WebView webView : arrayList) {
                if (this.f3199.get(webView) == null) {
                    f3193 = (f3191 + 77) % 128;
                    if (webView.getClass().getName().startsWith(c.m7713(cVar))) {
                        ab abVar = new ab();
                        this.f3203.put(webView, abVar);
                        abVar.m4851(c.m7709(cVar), TextUtils.isEmpty(c.m7706(cVar)) ? null : Arrays.asList(c.m7706(cVar).split(m7691((char) (1622 - TextUtils.indexOf("", "", 0)), (-259277570) - (ViewConfiguration.getScrollDefaultDelay() >> 16), "˵", "︸讼困똆", "\u0000\u0000\u0000\u0000").intern())), c.m7702(cVar), c.m7705(cVar), c.m7703(cVar));
                        abVar.m7638(m7681());
                        abVar.m4849(webView);
                        abVar.m4854(Integer.toHexString(webView.hashCode()));
                        this.f3199.put(webView, this);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7700(final View view) {
        int i10 = f3191 + 35;
        int i11 = i10 % 128;
        f3193 = i11;
        try {
            if (i10 % 2 == 0) {
                throw null;
            }
            if (this.f3195 == null) {
                int i12 = i11 + 83;
                f3191 = i12 % 128;
                if (i12 % 2 != 0) {
                    this.f3195 = Class.forName(c.m7733(this.f3196));
                    throw null;
                }
                this.f3195 = Class.forName(c.m7733(this.f3196));
            }
            final Activity activityMo7246 = jg.m7241().mo7246();
            if (activityMo7246 == null) {
                return;
            }
            if (!c.m7729(this.f3196).isEmpty()) {
                f3191 = (f3193 + 9) % 128;
                Activity activityM7476 = kg.m7476(view);
                if (activityM7476 != null) {
                    int i13 = f3191 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
                    f3193 = i13 % 128;
                    if (i13 % 2 != 0) {
                        if (c.m7729(this.f3196).contains(activityM7476.getClass().getName())) {
                            return;
                        }
                    } else {
                        c.m7729(this.f3196).contains(activityM7476.getClass().getName());
                        throw null;
                    }
                }
            }
            t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.z.2
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    z.m7693(z.this).clear();
                    z.m7689(activityMo7246, view, z.m7684(z.this), c.m7721(z.m7690(z.this)), c.m7725(z.m7690(z.this)), c.m7716(z.m7690(z.this)), z.m7693(z.this));
                    if (kg.m7478(view, z.m7684(z.this), null, c.m7725(z.m7690(z.this)), c.m7716(z.m7690(z.this)))) {
                        z.m7693(z.this).add(view);
                    }
                    final ArrayList arrayList = new ArrayList(z.m7693(z.this));
                    if (c.m7712(z.m7690(z.this))) {
                        t.m7584(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.z.2.2
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                z.m7685(z.this, arrayList);
                            }
                        });
                    } else {
                        z.m7685(z.this, arrayList);
                    }
                }
            });
            int i14 = f3193 + 83;
            f3191 = i14 % 128;
            if (i14 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            String strIntern = m7691((char) (ExpandableListView.getPackedPositionGroup(0L) + 26430), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "躣钫\ue03a솟樠䉻\uf634\uf74bᵡ齐텪惘駻ˤ", "כֿ纉㸀㩧", "\u0000\u0000\u0000\u0000").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7691((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), ViewConfiguration.getKeyRepeatTimeout() >> 16, "䂎\ue887唇䋅ᛪ樻亍놯⎇倿ﺍᐴ䡟溧㟠峂㬖宾\udbd6뷚", "켨坦\ufae4耑", "\u0000\u0000\u0000\u0000").intern());
            sb2.append(c.m7733(this.f3196));
            sb2.append(m7691((char) (31313 - TextUtils.indexOf("", "")), 1908505726 - TextUtils.indexOf("", ""), "과帇玥", "绐셼共뉺", "\u0000\u0000\u0000\u0000").intern());
            sb2.append(th.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
            m7699();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.kg.m7473(r8, r10, r11, r12, r13, r14);
        r8 = com.ironsource.adqualitysdk.sdk.i.z.f3193 + 23;
        com.ironsource.adqualitysdk.sdk.i.z.f3191 = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if ((r8 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        r8 = 46 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r9 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r9 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.z.f3193 = (r0 + 79) % 128;
        com.ironsource.adqualitysdk.sdk.i.kg.m7475(r9, r10, false, r11, r12, r13, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <E extends android.view.View> void m7692(android.app.Activity r8, android.view.View r9, java.lang.Class<E> r10, boolean r11, java.util.List<java.lang.Integer> r12, java.util.List<java.lang.String> r13, java.util.List<E> r14) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.z.f3191
            int r1 = r0 + 55
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3193 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L13
            r1 = 69
            int r1 = r1 / 0
            if (r9 == 0) goto L26
            goto L15
        L13:
            if (r9 == 0) goto L26
        L15:
            int r0 = r0 + 79
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3193 = r0
            r3 = 0
            r1 = r9
            r2 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            com.ironsource.adqualitysdk.sdk.i.kg.m7475(r1, r2, r3, r4, r5, r6, r7)
            return
        L26:
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            com.ironsource.adqualitysdk.sdk.i.kg.m7473(r0, r1, r2, r3, r4, r5)
            int r8 = com.ironsource.adqualitysdk.sdk.i.z.f3193
            int r8 = r8 + 23
            int r9 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3191 = r9
            int r8 = r8 % 2
            if (r8 == 0) goto L3f
            r8 = 46
            int r8 = r8 / 0
        L3f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m7692(android.app.Activity, android.view.View, java.lang.Class, boolean, java.util.List, java.util.List, java.util.List):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7691(char c10, int i10, String str, String str2, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f3194) ^ ((long) f3192)) ^ ((long) f3190));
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r4.f3201.mo6332(r5) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r4.f3201.mo6332(r5) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        r5 = com.ironsource.adqualitysdk.sdk.i.z.f3193 + 51;
        com.ironsource.adqualitysdk.sdk.i.z.f3191 = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if ((r5 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        return true;
     */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m7696(android.view.View r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.z.f3191
            int r1 = r0 + 19
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3193 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L53
            com.ironsource.adqualitysdk.sdk.i.iu r1 = r4.f3201
            r2 = 1
            if (r1 != 0) goto L18
            int r0 = r0 + 61
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3193 = r0
            return r2
        L18:
            com.ironsource.adqualitysdk.sdk.i.z$c r0 = r4.f3196
            java.util.List r0 = com.ironsource.adqualitysdk.sdk.i.z.c.m7704(r0)
            boolean r0 = m7697(r5, r0)
            r1 = 0
            if (r0 == 0) goto L52
            int r0 = com.ironsource.adqualitysdk.sdk.i.z.f3191
            int r0 = r0 + 69
            int r3 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3193 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L3c
            com.ironsource.adqualitysdk.sdk.i.iu r0 = r4.f3201
            boolean r5 = r0.mo6332(r5)
            r0 = 5
            int r0 = r0 / r1
            if (r5 == 0) goto L52
            goto L44
        L3c:
            com.ironsource.adqualitysdk.sdk.i.iu r0 = r4.f3201
            boolean r5 = r0.mo6332(r5)
            if (r5 == 0) goto L52
        L44:
            int r5 = com.ironsource.adqualitysdk.sdk.i.z.f3193
            int r5 = r5 + 51
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.z.f3191 = r0
            int r5 = r5 % 2
            if (r5 == 0) goto L51
            return r1
        L51:
            return r2
        L52:
            return r1
        L53:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m7696(android.view.View):boolean");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean m7697(View view, List<String> list) {
        if (list != null && !list.isEmpty()) {
            String name = view.getClass().getPackage().getName();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                f3191 = (f3193 + 37) % 128;
                String strM7688 = m7688(it.next());
                if (!TextUtils.isEmpty(strM7688)) {
                    f3193 = (f3191 + 109) % 128;
                    if (name.startsWith(strM7688)) {
                        return true;
                    }
                }
            }
            return false;
        }
        int i10 = f3193 + 83;
        f3191 = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        throw null;
    }
}
