package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.y;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ac extends y<View> implements View.OnLayoutChangeListener, jl {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f117 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f118 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Class f121;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private WeakHashMap<View, Boolean> f122;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private b f123;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f120 = {'W', 12683, 25514, 38338, 51175, 63773, 11034, 23879, 36725, 49285, 62101, 9426, 22224, 34843, 47666, 60506, 7756, 20583, 33174, 10365, 6568, 19342, 48625, 61378, 53618, 792, 30079, 42843, 59582, 55945, 3296, 32457, 41004, 37379, 50214, 13932, 30805, 43516, 39835, 52710, 16343, 24890, 21250, 34171, 63242, 14506, 27292, 23791, 36559, 61540, ':', 12738, 'E', 12688, 25526, 38345, 51194, 63818, 11045, 23872, 36656, 49309, 62138, 9466, 22265, 34819, 47667, 60491, 7764, 20545, 33164, 45991, 58822, 6125, 18697};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f119 = -5730550990620970526L;

    public class b extends y.c {

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private static int f124 = 1;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f126 = 0;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static char f127 = 6;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private String f131;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f132;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f133;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f130 = {'w', 'e', 'b', 'V', 'i', 'C', 'l', 'a', 's', 'N', 'm', 'P', 'r', 'f', 'x', 'j', 'T', 'o', 'I', 'n', 'c', 't', 'u', 'W', ',', 'J', 'v', 'p', 'O', 'g', 'y', 'z', '{', '|', '}', '~'};

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static long f128 = 0;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f129 = 0;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f125 = 52798;

        public b(ac acVar) {
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private b m4883(String str) {
            int i10 = f124 + 79;
            f126 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f133 = str;
                int i11 = 68 / 0;
            } else {
                this.f133 = str;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private b m4885(String str) {
            int i10 = f126;
            this.f131 = str;
            int i11 = i10 + 99;
            f124 = i11 % 128;
            if (i11 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        static /* synthetic */ String m4886(b bVar) {
            int i10 = f124 + 49;
            f126 = i10 % 128;
            int i11 = i10 % 2;
            String str = bVar.f133;
            if (i11 != 0) {
                int i12 = 12 / 0;
            }
            return str;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static /* synthetic */ String m4889(b bVar) {
            int i10 = f126 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f124 = i10 % 128;
            int i11 = i10 % 2;
            String str = bVar.f132;
            if (i11 == 0) {
                int i12 = 23 / 0;
            }
            return str;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static /* synthetic */ String m4890(b bVar) {
            int i10 = f124;
            f126 = (i10 + 7) % 128;
            String str = bVar.f131;
            f126 = (i10 + 11) % 128;
            return str;
        }

        public b(ac acVar, JSONObject jSONObject) {
            m4887(jSONObject.optString(m4888((byte) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), "\u0001\u0002\u0003\u0004\u0005\u0002\u0001\u0000\u0007\bss\n\b\u0007\u0004\u0006\u0011\u0007\u0013\u0002\u0010", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 21).intern()));
            m4885(jSONObject.optString(m4884((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 21891), "벴\uf4be莐ꭕ", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1863008581, "\ue825쳉춦䉜\u0e5cΐꕼ锻늉\ue6e2礉\udb2c鬽", "\u0000\u0000\u0000\u0000").intern()));
            m4883(jSONObject.optString(m4884((char) (TextUtils.lastIndexOf("", '0') + 38880), "ㅇ纭\udf97钗", ViewConfiguration.getMinimumFlingVelocity() >> 16, "ܵ藽夂ޕǮ\uecae\uee2e\uee73毸\ue461᐀䚻✝\ud81a흸龐", "\u0000\u0000\u0000\u0000").intern()));
            m7676(jSONObject.optString(m4888((byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 40), "\u000e\t\u0011\f\u0013\u0014\r\u0003\u0015\u0016", ExpandableListView.getPackedPositionType(0L) + 10).intern()));
            m7680(false);
            m7679(!TextUtils.isEmpty(jSONObject.optString(m4888((byte) (TextUtils.indexOf("", "", 0, 0) + 40), "\u000e\t\u0011\f\u0013\u0014\r\u0003\u0015\u0016", 10 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) || jSONObject.optBoolean(m4888((byte) (TextUtils.getOffsetBefore("", 0) + 83), "\u0014\n\u0005\u0013\u0002\u0003\u0004\u0005\u0002\u0001\u0000\u000b\u0005\u0002\u0014\u0016", 16 - Gravity.getAbsoluteGravity(0, 0)).intern()) || jSONObject.optBoolean(m4884((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 49484), "㰻\u0089䳅緁", (-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "댇樇\ue83fஐ꾿ᱳ䑄\uebd7\uf0db㣯春撘銱䈟㠎곍稑얥", "\u0000\u0000\u0000\u0000").intern()));
            m7675(jSONObject.optBoolean(m4888((byte) (83 - View.resolveSizeAndState(0, 0, 0)), "\u0014\n\u0005\u0013\u0002\u0003\u0004\u0005\u0002\u0001\u0000\u000b\u0005\u0002\u0014\u0016", ((Process.getThreadPriority(0) + 20) >> 6) + 16).intern()));
            m7671(jSONObject.optBoolean(m4884((char) View.MeasureSpec.getSize(0), "䫰Ẉ愡\uf7c2", TextUtils.indexOf("", "", 0), "䳂娒ጯ鿜칄ꅘ칵ꁳ惇몶", "\u0000\u0000\u0000\u0000").intern()));
            m7677(TextUtils.isEmpty(jSONObject.optString(m4884((char) (TextUtils.lastIndexOf("", '0', 0) + 1), "⏪쌽\uf437\uee9a", 935542050 - ((byte) KeyEvent.getModifierMetaStateMask()), "蔖\uf8e2靎肀⥰⓿ᙯ롢ۅ", "\u0000\u0000\u0000\u0000").intern())) ? null : Arrays.asList(jSONObject.optString(m4884((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), "⏪쌽\uf437\uee9a", (ViewConfiguration.getTouchSlop() >> 8) + 935542051, "蔖\uf8e2靎肀⥰⓿ᙯ롢ۅ", "\u0000\u0000\u0000\u0000").intern()).split(m4888((byte) ((ViewConfiguration.getScrollBarSize() >> 8) + 78), "z", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1).intern())));
            m7678(jSONObject.optBoolean(m4888((byte) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 33), "\u0014\n\u0007\u001f\b\u0019\b\t\u0012\u000e\u0003\u001c\u0095", 13 - View.MeasureSpec.getSize(0)).intern(), true));
            m7673(false);
            m7670(jSONObject.optBoolean(m4888((byte) (41 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), "\u0010\u001c\t\u0012\u0003\u001c\u0007\u0000\u0013\u0014\t\u0014\r\u0019\u0013\u0002\u009c", 17 - (KeyEvent.getMaxKeyCode() >> 16)).intern()));
            m7672(jSONObject.optBoolean(m4888((byte) (Color.argb(0, 0, 0, 0) + 37), "\n\u0010\u001c\u001d\u0017\u0007\u000e\u000b\u0099", Color.rgb(0, 0, 0) + 16777225).intern()));
            m7674(kb.m7428(jSONObject.optJSONArray(m4888((byte) (32 - (ViewConfiguration.getPressedStateDuration() >> 16)), "\u001c\u0002\u0002\u0001\n\u000e\f\u0017\u0019\u0017\f\r\u0085", 13 - ((Process.getThreadPriority(0) + 20) >> 6)).intern())));
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private b m4887(String str) {
            int i10 = (f126 + 47) % 128;
            f124 = i10;
            this.f132 = str;
            int i11 = i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            f126 = i11 % 128;
            if (i11 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m4884(char c10, String str, int i10, String str2, String str3) {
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
                    char[] cArr4 = (char[]) cArr3.clone();
                    char[] cArr5 = (char[]) cArr.clone();
                    cArr4[0] = (char) (c10 ^ cArr4[0]);
                    cArr5[2] = (char) (cArr5[2] + ((char) i10));
                    int length = cArr2.length;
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
                            cArr6[i15] = (char) (((((long) (c12 ^ cArr2[i15])) ^ f128) ^ ((long) f129)) ^ ((long) f125));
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

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m4888(byte b10, String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f130;
                    char c10 = f127;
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

    ac(JSONObject jSONObject) {
        super(null);
        this.f122 = new WeakHashMap<>();
        this.f123 = new b(this);
        m4882(jSONObject);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static View m4870(View view) {
        int i10 = f118;
        int i11 = i10 + 71;
        f117 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        f117 = (i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return view;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m4873(View view) {
        int i10 = f117 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f118 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f122.containsKey(view);
            throw null;
        }
        if (this.f122.containsKey(view)) {
            return;
        }
        this.f122.put(view, Boolean.TRUE);
        mo7619(view, Integer.toHexString(view.hashCode()));
        f118 = (f117 + 55) % 128;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        f118 = (f117 + 71) % 128;
        try {
            View viewM4871 = m4871(view, this.f121);
            if (viewM4871 != null) {
                f117 = (f118 + 49) % 128;
                m4873(viewM4871);
                view.removeOnLayoutChangeListener(this);
            }
            int i18 = f118 + 71;
            f117 = i18 % 128;
            if (i18 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            jz.m7384(m4868(ExpandableListView.getPackedPositionChild(0L) + 20, KeyEvent.getMaxKeyCode() >> 16, (char) KeyEvent.getDeadChar(0, 0)).intern(), m4868(22 - ImageFormat.getBitsPerPixel(0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 51, (char) TextUtils.indexOf("", "", 0)).intern(), th, false);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final /* synthetic */ View mo4875(View view) {
        f118 = (f117 + 11) % 128;
        View viewM4870 = m4870(view);
        f117 = (f118 + 83) % 128;
        return viewM4870;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m4879() {
        f118 = (f117 + 13) % 128;
        m7638((r) null);
        jf.m7237().m7239(this);
        int i10 = f117 + 21;
        f118 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m4882(JSONObject jSONObject) {
        b bVar = new b(this, jSONObject);
        m7657(bVar);
        this.f123 = bVar;
        try {
            this.f121 = Class.forName(b.m4890(bVar));
            int i10 = f117 + 9;
            f118 = i10 % 128;
            int i11 = i10 % 2;
            m4874();
            if (i11 == 0) {
                throw null;
            }
            f118 = (f117 + 21) % 128;
        } catch (ClassNotFoundException e10) {
            String strIntern = m4868(19 - ((Process.getThreadPriority(0) + 20) >> 6), ViewConfiguration.getFadingEdgeLength() >> 16, (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)))).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m4868((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 31, 19 - (KeyEvent.getMaxKeyCode() >> 16), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 10296)).intern());
            sb2.append(b.m4890(bVar));
            sb2.append(m4868(((byte) KeyEvent.getModifierMetaStateMask()) + 3, 50 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (KeyEvent.getMaxKeyCode() >> 16)).intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7391(strIntern, sb2.toString());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final /* synthetic */ void mo4878(View view, List list) {
        int i10 = f118 + 31;
        f117 = i10 % 128;
        int i11 = i10 % 2;
        m4872(view, (List<WebView>) list);
        if (i11 != 0) {
            throw null;
        }
        f117 = (f118 + 85) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    final aa mo4881() {
        ad adVar = new ad();
        int i10 = f118 + 5;
        f117 = i10 % 128;
        if (i10 % 2 == 0) {
            return adVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private View m4871(View view, Class cls) {
        f118 = (f117 + 35) % 128;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (cls.isAssignableFrom(childAt.getClass())) {
                    return childAt;
                }
                View viewM4871 = m4871(childAt, cls);
                if (viewM4871 != null) {
                    int i11 = f117 + 65;
                    f118 = i11 % 128;
                    if (i11 % 2 != 0) {
                        return viewM4871;
                    }
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.y
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final r<WebView, View> mo4876() {
        f117 = (f118 + 103) % 128;
        return this;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jl
    /* JADX INFO: renamed from: ﻐ, reason: avoid collision after fix types in other method and contains not printable characters */
    public final void mo4877(View view) {
        View viewM4869;
        View viewM4871 = m4871(view, this.f121);
        if (viewM4871 != null) {
            m4873(viewM4871);
        } else {
            if (TextUtils.isEmpty(b.m4886(this.f123)) || (viewM4869 = m4869(view, b.m4886(this.f123))) == null) {
                return;
            }
            f117 = (f118 + 57) % 128;
            viewM4869.addOnLayoutChangeListener(this);
            f118 = (f117 + 55) % 128;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jl
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void mo4880(View view) {
        f117 = (f118 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        View viewM4871 = m4871(view, this.f121);
        if (viewM4871 != null) {
            f117 = (f118 + 55) % 128;
            if (this.f122.remove(viewM4871) != null) {
                mo7616(view);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m4874() {
        f117 = (f118 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        jf.m7237().m7240(this);
        int i10 = f117 + 73;
        f118 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 6 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m4868(int i10, int i11, char c10) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i10];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i10) {
                        cArr[i12] = (char) ((((long) f120[i11 + i12]) ^ (((long) i12) * f119)) ^ ((long) c10));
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private View m4869(View view, String str) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        f118 = (f117 + 41) % 128;
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = 0;
        while (i10 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getClass().getName().startsWith(str)) {
                f117 = (f118 + 13) % 128;
                return childAt;
            }
            View viewM4869 = m4869(childAt, str);
            if (viewM4869 != null) {
                return viewM4869;
            }
            i10++;
            f117 = (f118 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m4872(View view, List<WebView> list) {
        f117 = (f118 + 59) % 128;
        kg.m7474(view, WebView.class, b.m4889(this.f123), true, false, null, this.f123.f3187, list);
        f117 = (f118 + 69) % 128;
    }
}
