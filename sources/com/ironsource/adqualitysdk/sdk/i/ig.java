package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.D5;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ig {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f2457 = 1;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f2458;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f2459;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static final Object f2460;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f2461;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static ig f2462;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char[] f2463;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private final Handler f2464;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final Context f2469;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f2467 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f2465 = new HashMap<>();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final HashMap<String, ArrayList<b>> f2466 = new HashMap<>();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final ArrayList<c> f2468 = new ArrayList<>();

    static class b {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2471 = 1;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f2472;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int[] f2473 = {-665550313, 756246638, -1392885649, -490412011, 1620834216, -957116997, 1587521293, 70478207, 1186415388, -369416319, 1550405021, 1424481114, -2121443491, -679312212, 1329715758, 1038240044, -1432154676, -693162339};

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        boolean f2474;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        final IntentFilter f2475;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final BroadcastReceiver f2476;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m7077(int[] iArr, int i10) {
            String str;
            synchronized (e.f1914) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f2473.clone();
                    e.f1913 = 0;
                    while (true) {
                        int i11 = e.f1913;
                        if (i11 < iArr.length) {
                            int i12 = iArr[i11];
                            char c10 = (char) (i12 >> 16);
                            cArr[0] = c10;
                            char c11 = (char) i12;
                            cArr[1] = c11;
                            char c12 = (char) (iArr[i11 + 1] >> 16);
                            cArr[2] = c12;
                            char c13 = (char) iArr[i11 + 1];
                            cArr[3] = c13;
                            e.f1915 = (c10 << 16) + c11;
                            e.f1912 = (c12 << 16) + c13;
                            e.m6722(iArr2);
                            for (int i13 = 0; i13 < 16; i13++) {
                                int i14 = e.f1915 ^ iArr2[i13];
                                e.f1915 = i14;
                                e.f1912 = e.m6723(i14) ^ e.f1912;
                                int i15 = e.f1915;
                                e.f1915 = e.f1912;
                                e.f1912 = i15;
                            }
                            int i16 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i16;
                            e.f1912 = i16 ^ iArr2[16];
                            e.f1915 ^= iArr2[17];
                            int i17 = e.f1913;
                            int i18 = e.f1915;
                            cArr[0] = (char) (i18 >>> 16);
                            cArr[1] = (char) i18;
                            int i19 = e.f1912;
                            cArr[2] = (char) (i19 >>> 16);
                            cArr[3] = (char) i19;
                            e.m6722(iArr2);
                            int i20 = e.f1913;
                            cArr2[i20 << 1] = cArr[0];
                            cArr2[(i20 << 1) + 1] = cArr[1];
                            cArr2[(i20 << 1) + 2] = cArr[2];
                            cArr2[(i20 << 1) + 3] = cArr[3];
                            e.f1913 = i20 + 2;
                        } else {
                            str = new String(cArr2, 0, i10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append(m7077(new int[]{-720579676, 327255596, -1864544292, 1091195337, -215908405, -1336031760}, TextUtils.indexOf((CharSequence) "", '0', 0) + 10).intern());
            sb2.append(this.f2476);
            sb2.append(m7077(new int[]{1483566272, 1474593441, -291043387, -932988909}, TextUtils.getOffsetBefore("", 0) + 8).intern());
            sb2.append(this.f2475);
            sb2.append(m7077(new int[]{-775746848, 994256571}, 1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
            String string = sb2.toString();
            f2471 = (f2472 + 71) % 128;
            return string;
        }
    }

    static class c {

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        final ArrayList<b> f2477;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final Intent f2478;

        c(Intent intent, ArrayList<b> arrayList) {
            this.f2478 = intent;
            this.f2477 = arrayList;
        }
    }

    static {
        m7068();
        f2460 = new Object();
        f2457 = (f2458 + 109) % 128;
    }

    private ig(Context context) {
        this.f2469 = context;
        this.f2464 = new Handler(context.getMainLooper()) { // from class: com.ironsource.adqualitysdk.sdk.i.ig.3
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    ig.m7073(ig.this);
                }
            }
        };
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7067() {
        synchronized (this.f2465) {
            try {
                Iterator it = new HashMap(this.f2465).keySet().iterator();
                while (it.hasNext()) {
                    m7069((BroadcastReceiver) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static void m7068() {
        f2461 = -1898672932123261427L;
        f2459 = (char) 6;
        f2463 = new char[]{'A', 'c', 't', 'i', 'o', 'n', ' ', 'l', 's', ':', 'M', 'a', 'h', 'g', 'f', 'e', 'r', 'F', '\'', 'd', 'y', 'm', '!', D5.T, '0', 'x', 'p', 'u', 'k', 'w', 'B', 'C', 'D', 'E', 'G', 'H'};
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m7071() {
        int size;
        c[] cVarArr;
        while (true) {
            synchronized (this.f2465) {
                try {
                    size = this.f2468.size();
                    if (size <= 0) {
                        return;
                    }
                    cVarArr = new c[size];
                    this.f2468.toArray(cVarArr);
                    this.f2468.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                c cVar = cVarArr[i10];
                for (int i11 = 0; i11 < cVar.f2477.size(); i11++) {
                    cVar.f2477.get(i11).f2476.onReceive(this.f2469, cVar.f2478);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7073(ig igVar) {
        f2458 = (f2457 + 3) % 128;
        igVar.m7071();
        int i10 = f2457 + 59;
        f2458 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized void m7074() {
        try {
            int i10 = f2457 + 81;
            int i11 = i10 % 128;
            f2458 = i11;
            int i12 = i10 % 2;
            this.f2467 = true;
            int i13 = i11 + 81;
            f2457 = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7066(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2461);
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m7069(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f2465) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f2465.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int i10 = 0; i10 < arrayListRemove.size(); i10++) {
                    IntentFilter intentFilter = arrayListRemove.get(i10);
                    for (int i11 = 0; i11 < intentFilter.countActions(); i11++) {
                        String action = intentFilter.getAction(i11);
                        ArrayList<b> arrayList = this.f2466.get(action);
                        if (arrayList != null) {
                            int i12 = 0;
                            while (i12 < arrayList.size()) {
                                if (arrayList.get(i12).f2476 == broadcastReceiver) {
                                    arrayList.remove(i12);
                                    i12--;
                                }
                                i12++;
                            }
                            if (arrayList.size() <= 0) {
                                this.f2466.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ig m7072(Context context) {
        ig igVar;
        synchronized (f2460) {
            try {
                if (f2462 == null) {
                    f2462 = new ig(context.getApplicationContext());
                }
                igVar = f2462;
            } catch (Throwable th) {
                throw th;
            }
        }
        return igVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m7075(Intent intent) {
        int i10;
        ArrayList<b> arrayList;
        String str;
        ArrayList arrayList2;
        String strIntern;
        String strIntern2 = m7066("왁⻟᜔籛撕䷾눑魉莄\ue8cc턌왳⺢០簖敿䶳닡鬠聯\ue8bb", 59581 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern();
        if (!this.f2467) {
            return false;
        }
        synchronized (this.f2465) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f2469.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m7066("왟쌹쳜즑팥\udcee\ud982\ue354\uece2\ue9f4\uf353ﰏ鈴荵豃", 1360 - TextUtils.lastIndexOf("", '0', 0)).intern());
                    sb2.append(strResolveTypeIfNeeded);
                    sb2.append(m7066("옭햫\ue1c4ﴚ褼ꕉ낖䳾", 5077 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern());
                    sb2.append(scheme);
                    sb2.append(m7066("옭䫻\udf59揦\uf400碞路ṇꊫ㜘믗", Drawable.resolveOpacity(0, 0) + 35993).intern());
                    sb2.append(intent);
                    Log.v(strIntern2, sb2.toString());
                }
                ArrayList<b> arrayList3 = this.f2466.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z10) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(m7070("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0002\t\u0003\b&", 13 - View.MeasureSpec.getSize(0), (byte) (5 - TextUtils.indexOf((CharSequence) "", '0'))).intern());
                        sb3.append(arrayList3);
                        Log.v(strIntern2, sb3.toString());
                    }
                    ArrayList arrayList4 = null;
                    int i11 = 0;
                    while (i11 < arrayList3.size()) {
                        b bVar = arrayList3.get(i11);
                        if (z10) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(m7070("\u000b\u0006\u0003\u0002\u000f\u0000\u0001\u0011\u0007\u0006\u0011\u0007\u0004\u0000\u000e\b\b\f\u0001\t\u0003\u000e\f\n", 25 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (byte) (120 - (ViewConfiguration.getScrollBarFadeDuration() >> 16))).intern());
                            sb4.append(bVar.f2475);
                            Log.v(strIntern2, sb4.toString());
                        }
                        if (bVar.f2474) {
                            if (z10) {
                                Log.v(strIntern2, m7070("}}\u000f\u0005\b\u0001\u0010\u0011\u0014\u0006\b\u0000\n\u0011\u000e\u0010\u0000\b\u0006\b\u0011\u0010\u0007\u0017\u0012\b\u0007\u0017\u0015\rÁ", 31 - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) (93 - View.resolveSize(0, 0))).intern());
                            }
                            i10 = i11;
                            arrayList = arrayList3;
                            str = action;
                            arrayList2 = arrayList4;
                        } else {
                            String str2 = action;
                            i10 = i11;
                            arrayList = arrayList3;
                            str = action;
                            arrayList2 = arrayList4;
                            int iMatch = bVar.f2475.match(str2, strResolveTypeIfNeeded, scheme, data, categories, strIntern2);
                            if (iMatch >= 0) {
                                if (z10) {
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append(m7070("))\u000f\u0005\b\u0001\u0010\u0011\t\u0012\b\u0005\u0000\r\r\u0015\u0012\n\t\u0012\b\u0005\u0000\r\u0012\u001d\u0081", 27 - ExpandableListView.getPackedPositionType(0L), (byte) (9 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)))).intern());
                                    sb5.append(Integer.toHexString(iMatch));
                                    Log.v(strIntern2, sb5.toString());
                                }
                                arrayList4 = arrayList2 == null ? new ArrayList() : arrayList2;
                                arrayList4.add(bVar);
                                bVar.f2474 = true;
                                i11 = i10 + 1;
                                arrayList3 = arrayList;
                                action = str;
                            } else if (z10) {
                                if (iMatch == -4) {
                                    strIntern = m7070("\u0005\u0007\u0003\u000e\u0010\u0001\u000e\u0016", KeyEvent.getDeadChar(0, 0) + 8, (byte) (TextUtils.getCapsMode("", 0, 0) + 28)).intern();
                                } else if (iMatch == -3) {
                                    strIntern = m7066("왬\udd2f\uf0fb鞧ꭦ並", Color.blue(0) + 6977).intern();
                                } else if (iMatch == -2) {
                                    strIntern = m7070("\u0017\u0007\u0005\b", 4 - ((Process.getThreadPriority(0) + 20) >> 6), (byte) (119 - Color.alpha(0))).intern();
                                } else if (iMatch != -1) {
                                    strIntern = m7070("\u001d\u0003\u001d\u0004\u0005\u001c\u0000\u000b\u0011\u0010\u0006\t\u0005\u0000", 14 - ExpandableListView.getPackedPositionType(0L), (byte) (20 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern();
                                } else {
                                    strIntern = m7070("\b\u001a\u001b\u000e", 3 - ((byte) KeyEvent.getModifierMetaStateMask()), (byte) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 99)).intern();
                                }
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(m7070("\u009d\u009d\u000f\u0005\b\u0001\u0010\u0011\u0007\u0012\u0001\u0015\u000b\u0000\u0005\u0003\t\u0012\b\u0005\u0000\r\n\u0007", TextUtils.indexOf("", "", 0) + 24, (byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)).intern());
                                sb6.append(strIntern);
                                Log.v(strIntern2, sb6.toString());
                            }
                        }
                        arrayList4 = arrayList2;
                        i11 = i10 + 1;
                        arrayList3 = arrayList;
                        action = str;
                    }
                    ArrayList arrayList5 = arrayList4;
                    if (arrayList5 != null) {
                        for (int i12 = 0; i12 < arrayList5.size(); i12++) {
                            ((b) arrayList5.get(i12)).f2474 = false;
                        }
                        this.f2468.add(new c(intent, arrayList5));
                        if (!this.f2464.hasMessages(1)) {
                            this.f2464.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m7076() {
        try {
            int i10 = f2457 + 7;
            f2458 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f2467 = true;
            } else {
                this.f2467 = false;
            }
            m7067();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7070(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f2463;
                char c10 = f2459;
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
