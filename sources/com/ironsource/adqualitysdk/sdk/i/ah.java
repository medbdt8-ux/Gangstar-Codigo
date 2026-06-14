package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.AnyThread;
import io.bidmachine.protobuf.ErrorReason;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ah extends jq {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static long f266 = -8893769676407263046L;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f267 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f269;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Handler f271;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private int f272;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f273;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int f274;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private int f275;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char[] f270 = {58619, 55954, 38946, 'd', 15899, 31917, 39224, 42838, 51582, 63243, 46519, 's', 15873, 31923, 'e', 15899, 31914};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f268 = -6591678006900670865L;

    public interface a {
        void onEventGenerated(JSONObject jSONObject);
    }

    ah(Context context, ar arVar, int i10, String str, long j10) {
        super(context, arVar, j10);
        this.f274 = i10;
        this.f275 = 0;
        this.f272 = 1;
        this.f273 = str;
        HandlerThread handlerThread = new HandlerThread(m4991("\ue8a0\ue8e1쫚税ᬰ︁稥⨱\uec43뤌帐㤶洃ﰕ鴗篘ꁶ㏜큎뛀\ue36e盥ᝃ\uf1ec♜뗷喫", View.getDefaultSize(0, 0)).intern());
        handlerThread.start();
        this.f271 = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ int m4986(ah ahVar) {
        int i10 = (f267 + 9) % 128;
        f269 = i10;
        int i11 = ahVar.f272;
        ahVar.f272 = i11 + 1;
        f267 = (i10 + 97) % 128;
        return i11;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ int m4987(ah ahVar) {
        int i10 = f269 + 21;
        f267 = i10 % 128;
        int i11 = i10 % 2;
        int i12 = ahVar.f272;
        if (i11 != 0) {
            return i12;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ int m4989(ah ahVar) {
        int i10 = f269 + 9;
        f267 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = ahVar.f275;
            ahVar.f275 = i11;
            return i11;
        }
        int i12 = ahVar.f275;
        ahVar.f275 = i12 + 1;
        return i12;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m4993(final JSONArray jSONArray, final boolean z10, final a aVar) {
        this.f271.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ah.1

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f276 = 1;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f277 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static char f278 = 5;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static char[] f279 = {'e', 'v', 'n', 't', 's', 'A', 'a', 'l', 'y', 'i', 'c', 'E', 'G', 'r', 'o', ' ', 'g', 'M', 'f', 'h', 'j', 'k', 'm', 'p', 'q'};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m4995(String str, int i10, byte b10) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (g.f2124) {
                    try {
                        char[] cArr2 = f279;
                        char c10 = f278;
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

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() throws Exception {
                f277 = (f276 + 45) % 128;
                final JSONObject jSONObjectMo4992 = ah.this.mo4992(null, z10, false, false);
                try {
                    jSONObjectMo4992.put(m4995("\u0001\u0002\u0001\u0003\u0004\u0000", 7 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (byte) (63 - TextUtils.getCapsMode("", 0, 0))).intern(), jSONArray);
                } catch (JSONException e10) {
                    k.m7410(m4995("\u0007\u0000\u0007\b\r\b\u0005\u000e\u0001\u000e\u0002\u0001\u0003\u0004\n\u0002\u0003\u0001\u000b\b\u0004\r¦", 23 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (byte) (51 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).intern(), m4995("\f\u000e\u000e\n\n\u0012\u000b\u000e\u0001\u0005\u0004\b\u0001\u0011\u0014\u0005\u0002\u0001\u0003\u0004\u000f\u0002\u0001\b", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, (byte) (ImageFormat.getBitsPerPixel(0) + 85)).intern(), e10);
                }
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ah.1.1
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        aVar.onEventGenerated(jSONObjectMo4992);
                    }
                });
                f277 = (f276 + 31) % 128;
            }
        });
        int i10 = f267 + 23;
        f269 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 1 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m4994(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final boolean z10, final a aVar) {
        this.f271.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ah.4

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f286 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f287 = 0;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static char f288 = 4;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static char[] f289 = {'t', 'p', '_', 's', 'e', 'a', 'r', 'n', 'm', 'c', 'b', 'k', 'o', 'i', 'u', 'v'};

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() throws Exception {
                if (!(!str.equals(m4996("\u0001\u0002\u0003\u0000\u0007\u0000\u0000\u0003\u0000\u0001\u0006\u0007\u0090", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 13, (byte) (28 - TextUtils.getCapsMode("", 0, 0))).intern()))) {
                    int i10 = f287 + 111;
                    f286 = i10 % 128;
                    if (i10 % 2 == 0) {
                        ah.m4989(ah.this);
                        int i11 = 97 / 0;
                    } else {
                        ah.m4989(ah.this);
                    }
                }
                int iM4987 = ah.m4987(ah.this);
                ah.m4986(ah.this);
                JSONObject jSONObjectM7436 = kb.m7436(jSONObject);
                jSONObjectM7436.put(m4996("\u0004\u0006\f\b", (ViewConfiguration.getScrollBarSize() >> 8) + 4, (byte) (79 - (ViewConfiguration.getScrollBarSize() >> 8))).intern(), str);
                jSONObjectM7436.put(m4996("\u0005\u0004", View.getDefaultSize(0, 0) + 2, (byte) ((Process.myPid() >> 22) + 108)).intern(), iM4987);
                String strIntern = m4996("\u0002\u0004\t\r\u0006\b\t\r«", 8 - ImageFormat.getBitsPerPixel(0), (byte) (65 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)))).intern();
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3 != null) {
                    strIntern = jSONObject3.optString(ii.f2541);
                    String str2 = ii.f2498;
                    jSONObjectM7436.put(str2, jSONObject2.optString(str2, null));
                }
                if (TextUtils.isEmpty(strIntern)) {
                    int i12 = f287 + 37;
                    f286 = i12 % 128;
                    strIntern = i12 % 2 == 0 ? m4996("\u0004\u000f\u0004\u0005", 3 % (ViewConfiguration.getScrollBarFadeDuration() - 58), (byte) (ExpandableListView.getPackedPositionType(1L) + 25)).intern() : m4996("\u0004\u000f\u0004\u0005", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 4, (byte) (ExpandableListView.getPackedPositionType(0L) + 40)).intern();
                }
                jSONObjectM7436.put(ii.f2545, strIntern);
                if (!jSONObjectM7436.has(ii.f2544)) {
                    jSONObjectM7436.put(ii.f2544, strIntern);
                }
                final JSONObject jSONObjectMo4992 = ah.this.mo4992(jSONObjectM7436, z10, true, str.equals(m4996("\u0001\u0002\u0001\u000e\u0005\u000f¹", ImageFormat.getBitsPerPixel(0) + 8, (byte) (Color.alpha(0) + 69)).intern()));
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ah.4.2
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        aVar.onEventGenerated(jSONObjectMo4992);
                    }
                });
                int i13 = f286 + 23;
                f287 = i13 % 128;
                if (i13 % 2 != 0) {
                    int i14 = 29 / 0;
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m4996(String str2, int i10, byte b10) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (g.f2124) {
                    try {
                        char[] cArr2 = f289;
                        char c10 = f288;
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
                        str3 = new String(cArr3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }
        });
        f267 = (f269 + 11) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private int m4985() {
        int i10 = this.f275;
        if (i10 == 0) {
            int i11 = f269 + 81;
            f267 = i11 % 128;
            return i11 % 2 == 0 ? 0 : 1;
        }
        int i12 = f269 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f267 = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 23 / 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private synchronized void m4988(JSONObject jSONObject) {
        JSONObject jSONObjectM7430;
        String strIntern;
        int i10 = f267 + 85;
        f269 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                ih ihVarM7271 = jj.m7258().m7271();
                jSONObjectM7430 = kb.m7430(ihVarM7271.m7081(), ihVarM7271.m7078(), ihVarM7271.m7079(), ihVarM7271.m7080());
                strIntern = m4991("꺧껋\uecb9屢凪舗ロ氛遍齴ᓄ䔸⬟", ViewConfiguration.getTouchSlop() >>> 23).intern();
            } else {
                ih ihVarM72712 = jj.m7258().m7271();
                jSONObjectM7430 = kb.m7430(ihVarM72712.m7081(), ihVarM72712.m7078(), ihVarM72712.m7079(), ihVarM72712.m7080());
                strIntern = m4991("꺧껋\uecb9屢凪舗ロ氛遍齴ᓄ䔸⬟", ViewConfiguration.getTouchSlop() >> 8).intern();
            }
            jSONObject.put(strIntern, jSONObjectM7430);
            int i11 = f267 + 3;
            f269 = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        } catch (JSONException e10) {
            k.m7410(m4991("\ue8a0\ue8e1쫚税ᬰ︁稥⨱\uec43뤌帐㤶洃ﰕ鴗篘ꁶ㏜큎뛀\ue36e盥ᝃ\uf1ec♜뗷喫", Color.alpha(0)).intern(), m4991("\u0092÷㕯薧慃懭E숈玬䛭⑸ꛞ蔦Ό\ue76f\ue435䠊챱ꨈ⤹\u0b46襚洤渁칲䨍⿍鍵釂眠\uf2d7큗咤〉", TextUtils.getOffsetBefore("", 0)).intern(), e10);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m4991(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f266, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f266));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.jq
    @AnyThread
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final JSONObject mo4992(JSONObject jSONObject, boolean z10, boolean z11, boolean z12) throws JSONException {
        long jM7376;
        long jM7371;
        synchronized (this) {
            jM7376 = jy.m7376();
            jM7371 = jy.m7371();
        }
        JSONObject jSONObjectMo4992 = super.mo4992(jSONObject, z10, z11, z12);
        try {
            long jOptLong = jSONObjectMo4992.optLong(ii.f2538);
            jSONObjectMo4992.remove(ii.f2538);
            if (jOptLong != 0) {
                long j10 = jM7371 - (jM7376 - jOptLong);
                jSONObjectMo4992.put(m4991("琋瑸稂쫌\ue59a蒝䙣", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1).intern(), jM7376);
                jSONObjectMo4992.put(m4990(ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) (MotionEvent.axisFromString("") + 58505), (ViewConfiguration.getTouchSlop() >> 8) + 3).intern(), jM7371);
                jM7376 = jOptLong;
                jM7371 = j10;
            }
            jSONObjectMo4992.put(m4990(3 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 4).intern(), jM7376);
            jSONObjectMo4992.put(m4990((-16777210) - Color.rgb(0, 0, 0), (char) (View.combineMeasuredStates(0, 0) + 39245), (ViewConfiguration.getFadingEdgeLength() >> 16) + 2).intern(), jM7371);
            jSONObjectMo4992.put(m4991("忨徛ⵧ鶨ហ쓔皽횞", TextUtils.getTrimmedLength("")).intern(), this.f273);
            jSONObjectMo4992.put(m4990(8 - TextUtils.getOffsetAfter("", 0), (char) (TextUtils.getTrimmedLength("") + 51469), 3 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), this.f274);
            jSONObjectMo4992.put(m4990(11 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (ViewConfiguration.getEdgeSlop() >> 16), 4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern(), m4985());
            if (ap.m5057().mo5060()) {
                jSONObjectMo4992.put(m4991("㮚㯹軲㸻〸귖儠뾜", Color.argb(0, 0, 0, 0)).intern(), true);
            }
            aq aqVarMo5071 = ap.m5057().mo5071();
            if (aqVarMo5071 != null) {
                String strM5129 = aqVarMo5071.m5129();
                if (!TextUtils.isEmpty(strM5129)) {
                    jSONObjectMo4992.put(m4990(14 - TextUtils.getOffsetBefore("", 0), (char) Gravity.getAbsoluteGravity(0, 0), TextUtils.indexOf((CharSequence) "", '0', 0) + 4).intern(), strM5129);
                }
            }
            if (z11) {
                m4988(jSONObjectMo4992);
            }
        } catch (JSONException e10) {
            k.m7410(m4991("\ue8a0\ue8e1쫚税ᬰ︁稥⨱\uec43뤌帐㤶洃ﰕ鴗篘ꁶ㏜큎뛀\ue36e盥ᝃ\uf1ec♜뗷喫", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), m4991("\u0a5dਘ£끫᥈屵硎죇临猡山魐迨㙈齾\ud9a3䊋禮퉂ᒷƋ벜ᔴ厎쒘羄埆껣", ViewConfiguration.getFadingEdgeLength() >> 16).intern(), e10);
        }
        return jSONObjectMo4992;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m4990(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f270[i10 + i12]) ^ (((long) i12) * f268)) ^ ((long) c10));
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
