package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ExpandableListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.ironsource.adqualitysdk.sdk.i.hl;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class jj {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2777 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2778 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f2779 = {1985222318, -442787692, 2065621834, -1109198453, -286436422, -1490439161, 1987580812, 664833275, -644618983, 505917845, -733260792, -1424477592, -1859096885, 1887084679, 377222453, 305801532, -1390728675, 1228621789};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static jj f2780;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jl f2781;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<RelativeLayout, Object> f2783 = new WeakHashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ih f2782 = new ih(-1, -1, -1, -1);

    private jj() {
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m7256(jj jjVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        f2777 = (f2778 + 15) % 128;
        jjVar.m7268(viewGroup, onLayoutChangeListener);
        f2777 = (f2778 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ View.OnLayoutChangeListener m7257(jj jjVar, ViewGroup viewGroup) {
        f2777 = (f2778 + 77) % 128;
        View.OnLayoutChangeListener onLayoutChangeListenerM7266 = jjVar.m7266(viewGroup);
        int i10 = f2778 + 1;
        f2777 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 1 / 0;
        }
        return onLayoutChangeListenerM7266;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m7264(jj jjVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        f2777 = (f2778 + 47) % 128;
        jjVar.m7255(viewGroup, onLayoutChangeListener);
        f2778 = (f2777 + 25) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ ViewGroup m7270(ViewGroup viewGroup, ViewGroup viewGroup2) {
        f2778 = (f2777 + 55) % 128;
        ViewGroup viewGroupM7267 = m7267(viewGroup, viewGroup2);
        int i10 = f2778 + 97;
        f2777 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 28 / 0;
        }
        return viewGroupM7267;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m7272() {
        int i10;
        try {
            i10 = (f2778 + 65) % 128;
            f2777 = i10;
        } catch (Throwable th) {
            throw th;
        }
        if (this.f2781 != null) {
            int i11 = i10 + 57;
            f2778 = i11 % 128;
            if (i11 % 2 == 0) {
                this.f2783.keySet().iterator();
                throw null;
            }
            for (RelativeLayout relativeLayout : this.f2783.keySet()) {
                ViewParent parent = relativeLayout.getParent();
                if (parent instanceof ViewGroup) {
                    int i12 = f2777 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                    f2778 = i12 % 128;
                    if (i12 % 2 == 0) {
                        ((ViewGroup) parent).removeView(relativeLayout);
                        int i13 = 68 / 0;
                    } else {
                        ((ViewGroup) parent).removeView(relativeLayout);
                    }
                }
            }
            this.f2783.clear();
            jf.m7237().m7239(this.f2781);
            this.f2781 = null;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7255(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final hl.b bVar = new hl.b() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.2
            @Override // com.ironsource.adqualitysdk.sdk.i.hl.b
            /* JADX INFO: renamed from: ﾒ */
            public final boolean mo6420(hl hlVar, View view, MotionEvent motionEvent) {
                jj.m7261(jj.this, motionEvent);
                return true;
            }
        };
        new Handler(Looper.getMainLooper()).post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.6
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                jj.m7259(viewGroup, bVar);
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt instanceof ViewGroup) {
                        jj.m7264(jj.this, (ViewGroup) childAt, onLayoutChangeListener);
                    } else {
                        jj.m7259(childAt, bVar);
                    }
                }
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
        int i10 = f2778 + 25;
        f2777 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7259(View view, hl.b bVar) {
        int i10 = f2777 + 5;
        f2778 = i10 % 128;
        int i11 = i10 % 2;
        m7254(view, bVar);
        if (i11 == 0) {
            throw null;
        }
        int i12 = f2778 + 89;
        f2777 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 19 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized ih m7271() {
        int i10 = f2778 + 103;
        f2777 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        return this.f2782;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001e A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x0001, B:5:0x000d, B:16:0x001e, B:11:0x0017, B:14:0x001a, B:7:0x0011), top: B:23:0x0001, inners: #0 }] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m7273() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = com.ironsource.adqualitysdk.sdk.i.jj.f2778     // Catch: java.lang.Throwable -> L18
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r1     // Catch: java.lang.Throwable -> L18
            int r0 = r0 % 2
            if (r0 == 0) goto L1a
            com.ironsource.adqualitysdk.sdk.i.jl r0 = r2.f2781     // Catch: java.lang.Throwable -> L18
            r1 = 54
            int r1 = r1 / 0
            if (r0 != 0) goto L36
            goto L1e
        L16:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L18
        L18:
            r0 = move-exception
            goto L38
        L1a:
            com.ironsource.adqualitysdk.sdk.i.jl r0 = r2.f2781     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L36
        L1e:
            com.ironsource.adqualitysdk.sdk.i.jj$4 r0 = new com.ironsource.adqualitysdk.sdk.i.jj$4     // Catch: java.lang.Throwable -> L18
            r0.<init>()     // Catch: java.lang.Throwable -> L18
            r2.f2781 = r0     // Catch: java.lang.Throwable -> L18
            com.ironsource.adqualitysdk.sdk.i.jf r0 = com.ironsource.adqualitysdk.sdk.i.jf.m7237()     // Catch: java.lang.Throwable -> L18
            com.ironsource.adqualitysdk.sdk.i.jl r1 = r2.f2781     // Catch: java.lang.Throwable -> L18
            r0.m7240(r1)     // Catch: java.lang.Throwable -> L18
            int r0 = com.ironsource.adqualitysdk.sdk.i.jj.f2778     // Catch: java.lang.Throwable -> L18
            int r0 = r0 + 43
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r0     // Catch: java.lang.Throwable -> L18
        L36:
            monitor-exit(r2)
            return
        L38:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jj.m7273():void");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7261(jj jjVar, MotionEvent motionEvent) {
        int i10 = f2778 + 71;
        f2777 = i10 % 128;
        int i11 = i10 % 2;
        jjVar.m7253(motionEvent);
        if (i11 != 0) {
            int i12 = 59 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean m7265(ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                int i10 = (f2777 + 79) % 128;
                f2778 = i10;
                int i11 = i10 + 95;
                f2777 = i11 % 128;
                if (i11 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                if (!(viewGroup.getChildAt(i12) instanceof TextView)) {
                    f2777 = (f2778 + 99) % 128;
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            k.m7410(m7263(new int[]{279136236, -1786655310, -747578061, -639050261, -883393649, 942662592, 915614645, -1201602425, 554241791, -2007835707, 1772986274, -588315705, -813139687, 497732600}, KeyEvent.keyCodeFromString("") + 26).intern(), m7263(new int[]{1878653854, 1269428174, 655178091, -1464416152, 1726666033, -2128912404, -204734824, -233222330, -1947400963, -1294498711, 114385925, 1266130422, 1927901015, -1931058667, 1974707040, -1454772332, 1573805445, -1260232877, 729689152, 773484411, 789005237, 2083403197, 1300330025, -305079729, -1247664376, 873578643}, 50 - MotionEvent.axisFromString("")).intern(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m7254(View view, hl.b bVar) {
        int i10 = f2778 + 73;
        f2777 = i10 % 128;
        int i11 = i10 % 2;
        ju.m7326(view, bVar);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m7262(jj jjVar, ih ihVar) {
        int i10 = f2778 + 29;
        f2777 = i10 % 128;
        int i11 = i10 % 2;
        jjVar.m7269(ihVar);
        if (i11 != 0) {
            int i12 = 59 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7253(MotionEvent motionEvent) {
        try {
            final MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.8

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static long f2799 = -5355248558936774018L;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static int f2800 = 0;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static int f2801 = 1;

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static String m7275(String str, int i10) {
                    String str2;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (h.f2260) {
                        try {
                            char[] cArrM6828 = h.m6828(f2799, cArr, i10);
                            h.f2262 = 4;
                            while (true) {
                                int i11 = h.f2262;
                                if (i11 < cArrM6828.length) {
                                    h.f2261 = i11 - 4;
                                    cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2799));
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

                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    int i10 = f2800 + 45;
                    f2801 = i10 % 128;
                    try {
                        if (i10 % 2 == 0) {
                            jx.m7367(Math.round(motionEventObtain.getRawX()), Math.round(motionEventObtain.getRawY()));
                            throw null;
                        }
                        int iRound = Math.round(motionEventObtain.getRawX());
                        int iRound2 = Math.round(motionEventObtain.getRawY());
                        if (jx.m7367(iRound, iRound2)) {
                            jj.m7262(jj.this, new ih(iRound, iRound2, jy.m7376(), jy.m7371()));
                            return;
                        }
                        String strIntern = m7275("聙耞㹅ڌ덽⧀쁍鑗刟겿䱥\ue578폜橚瀞ὃ緘㱂\u008f녢⟗왬꺱\ueb6c퇤桳\uf4bdᵞ篪㉼", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1).intern();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m7275("ﯙﮍ攕닰ᧇ剉魒켄\ue679ᣨ\ue6de俚ꡌ\u3104仡떔ك朇듾ᯙ屐鴬ᫀ䇠ꨡ㌽䃘럸)椥뛓ᶴ平鼭\u1cc8䏲둽㕉䋥ꦇȎ歝ꢿᾈ堀腄Ẵ䖀똔㝑䓧ꯜం", Color.argb(0, 0, 0, 0)).intern());
                        sb2.append(iRound);
                        sb2.append(m7275("틲틞߬궲ﺟ萘", ViewConfiguration.getPressedStateDuration() >> 16).intern());
                        sb2.append(iRound2);
                        sb2.append(m7275("廦庛ꉵ죻칋", ViewCompat.MEASURED_STATE_MASK - Color.rgb(0, 0, 0)).intern());
                        k.m7411(strIntern, sb2.toString());
                        f2801 = (f2800 + 111) % 128;
                    } catch (Throwable th) {
                        jz.m7384(m7275("聙耞㹅ڌ덽⧀쁍鑗刟겿䱥\ue578폜橚瀞ὃ緘㱂\u008f녢⟗왬꺱\ueb6c퇤桳\uf4bdᵞ篪㉼", ViewConfiguration.getJumpTapTimeout() >> 16).intern(), m7275("絠紥ᘱ䇴\ue818퓪\ue86b밽ᕺ\uebe7ᜍ븑⺰䈼뷸䐳胧ᐮ䟽\uea07", (-1) - ImageFormat.getBitsPerPixel(0)).intern(), th, false);
                    }
                }
            });
            f2777 = (f2778 + 53) % 128;
        } catch (Throwable th) {
            jz.m7384(m7263(new int[]{279136236, -1786655310, -747578061, -639050261, -883393649, 942662592, 915614645, -1201602425, 554241791, -2007835707, 1772986274, -588315705, -813139687, 497732600}, 26 - Color.argb(0, 0, 0, 0)).intern(), m7263(new int[]{1878653854, 1269428174, 95373108, 1202662409, -1971602020, -1024661542, 1619897900, -1262705460, -642473407, 1320342007, 1925062587, 1134017023, 911225473, -1988039194, 872914039, 298352540}, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 32).intern(), th, false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized jj m7258() {
        try {
            f2777 = (f2778 + 11) % 128;
            if (f2780 == null) {
                f2780 = new jj();
                f2777 = (f2778 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2780;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m7260(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext()) { // from class: com.ironsource.adqualitysdk.sdk.i.jj.3
            @Override // android.view.ViewGroup
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                jj.m7261(jj.this, motionEvent);
                return super.onInterceptTouchEvent(motionEvent);
            }
        };
        relativeLayout.setAlpha(0.0f);
        synchronized (this) {
            this.f2783.put(relativeLayout, new Object());
        }
        relativeLayout.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7263(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2779.clone();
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private synchronized void m7269(ih ihVar) {
        int i10 = (f2777 + 23) % 128;
        f2778 = i10;
        this.f2782 = ihVar;
        f2777 = (i10 + 59) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r0 == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        if (r0 == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.jj.f2777 = (r4 + 89) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        return r0;
     */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.view.ViewGroup m7267(android.view.ViewGroup r4, android.view.ViewGroup r5) {
        /*
            if (r5 != 0) goto L3
            return r4
        L3:
            r0 = r5
        L4:
            if (r5 == 0) goto L4f
            int r1 = com.ironsource.adqualitysdk.sdk.i.jj.f2778
            int r1 = r1 + 123
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L4a
            android.view.ViewParent r1 = r5.getParent()
            if (r1 != r4) goto L35
            int r4 = com.ironsource.adqualitysdk.sdk.i.jj.f2778
            int r1 = r4 + 115
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L2b
            r1 = 27
            int r1 = r1 / 0
            if (r0 != r5) goto L2e
            goto L2d
        L2b:
            if (r0 != r5) goto L2e
        L2d:
            return r5
        L2e:
            int r4 = r4 + 89
            int r4 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r4
            return r0
        L35:
            boolean r0 = r1 instanceof android.view.ViewGroup
            r2 = 1
            if (r0 == r2) goto L3b
            goto L4f
        L3b:
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = com.ironsource.adqualitysdk.sdk.i.jj.f2778
            int r1 = r1 + 39
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.jj.f2777 = r1
            r3 = r0
            r0 = r5
            r5 = r3
            goto L4
        L4a:
            r5.getParent()
            r4 = 0
            throw r4
        L4f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jj.m7267(android.view.ViewGroup, android.view.ViewGroup):android.view.ViewGroup");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private View.OnLayoutChangeListener m7266(final ViewGroup viewGroup) {
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.jj.5

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int[] f2790 = {59418761, -243127730, 752021990, 622060758, 140298658, 1254461962, 1709569606, -546124203, -23027370, -1970629915, 1252317968, 1050590226, -1068184731, -460155373, 1549826586, -1557129883, -988853835, -1924751813};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f2791 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f2792;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m7274(int[] iArr, int i10) {
                String str;
                synchronized (e.f1914) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[iArr.length << 1];
                        int[] iArr2 = (int[]) f2790.clone();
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

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                int i18 = f2791 + 93;
                f2792 = i18 % 128;
                if (i18 % 2 != 0) {
                    s.m7541().m7568();
                    throw null;
                }
                if (s.m7541().m7568()) {
                    return;
                }
                try {
                    jj.m7256(jj.this, viewGroup, this);
                    int i19 = f2791 + 25;
                    f2792 = i19 % 128;
                    if (i19 % 2 != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    jz.m7384(m7274(new int[]{1172931764, 1386217485, 1001326696, 1946176981, 904999866, 1980222154, -863620873, -981324515, 1420268770, -1004398368, -717117878, 1433501754, -2095740579, 1259323855}, ExpandableListView.getPackedPositionGroup(0L) + 26).intern(), m7274(new int[]{347140036, -1425232746, -1914841961, 1036860597, -1245638120, 1532419219, -1295772837, 1804089617, 1256192560, 1076627128, -1763659619, 323370585}, 23 - View.combineMeasuredStates(0, 0)).intern(), th, false);
                }
            }
        };
        f2778 = (f2777 + 39) % 128;
        return onLayoutChangeListener;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m7268(ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i10 = f2778 + 21;
        f2777 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 29 / 0;
            if (viewGroup == null) {
                return;
            }
        } else if (viewGroup == null) {
            return;
        }
        if (m7265(viewGroup)) {
            return;
        }
        Activity activityM7476 = kg.m7476(viewGroup);
        if (jm.m7278().m7282(activityM7476)) {
            if (viewGroup.findViewById(160766228) == null) {
                f2777 = (f2778 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                m7260(viewGroup, onLayoutChangeListener);
                return;
            }
        } else if (jm.m7278().m7281(activityM7476)) {
            m7255(viewGroup, onLayoutChangeListener);
        }
        int i12 = f2777 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2778 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }
}
