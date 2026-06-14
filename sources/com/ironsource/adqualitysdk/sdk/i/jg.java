package com.ironsource.adqualitysdk.sdk.i;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class jg {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static jg f2763;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    boolean f2765 = false;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Set<jh> f2764 = new HashSet();

    static class d extends jg {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f2766 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f2767 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static long f2768 = 2433377642551986023L;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private Context f2769;

        /* synthetic */ d(byte b10) {
            this();
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﻐ */
        public final synchronized void mo7242(Application application, Activity activity) {
            if (application != null) {
                f2767 = (f2766 + 93) % 128;
                this.f2769 = application.getApplicationContext();
                return;
            }
            if (activity != null) {
                int i10 = f2767 + 89;
                f2766 = i10 % 128;
                if (i10 % 2 != 0) {
                    this.f2769 = activity.getApplicationContext();
                    throw null;
                }
                this.f2769 = activity.getApplicationContext();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0034 A[SYNTHETIC] */
        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﻛ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean mo7243() {
            /*
                r7 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.jg.d.f2766
                int r0 = r0 + 117
                int r0 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.jg.d.f2767 = r0
                android.content.Context r0 = r7.f2769
                r1 = 0
                int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r1)
                r2 = 1
                int r1 = r1 + r2
                java.lang.String r3 = "숂ﲯ屁쉣뮫\ue8ac틻㻰\udfe8駅\uf05fᬄ"
                java.lang.String r1 = m7248(r3, r1)
                java.lang.String r1 = r1.intern()
                java.lang.Object r0 = r0.getSystemService(r1)
                android.app.ActivityManager r0 = (android.app.ActivityManager) r0
                java.util.List r0 = r0.getRunningAppProcesses()
                r1 = 0
                if (r0 != 0) goto L2a
                return r1
            L2a:
                android.content.Context r3 = r7.f2769
                java.lang.String r3 = r3.getPackageName()
                java.util.Iterator r0 = r0.iterator()
            L34:
                boolean r4 = r0.hasNext()
                if (r4 == 0) goto L68
                int r4 = com.ironsource.adqualitysdk.sdk.i.jg.d.f2766
                int r4 = r4 + 93
                int r5 = r4 % 128
                com.ironsource.adqualitysdk.sdk.i.jg.d.f2767 = r5
                int r4 = r4 % 2
                if (r4 != 0) goto L53
                java.lang.Object r4 = r0.next()
                android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
                int r5 = r4.importance
                r6 = 81
                if (r5 != r6) goto L34
                goto L5f
            L53:
                java.lang.Object r4 = r0.next()
                android.app.ActivityManager$RunningAppProcessInfo r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4
                int r5 = r4.importance
                r6 = 100
                if (r5 != r6) goto L34
            L5f:
                java.lang.String r4 = r4.processName
                boolean r4 = r4.equals(r3)
                if (r4 == 0) goto L34
                return r2
            L68:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jg.d.mo7243():boolean");
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﾇ */
        public final Activity mo7246() {
            int i10 = f2766 + 83;
            int i11 = i10 % 128;
            f2767 = i11;
            if (i10 % 2 == 0) {
                int i12 = 21 / 0;
            }
            int i13 = i11 + 9;
            f2766 = i13 % 128;
            if (i13 % 2 == 0) {
                return null;
            }
            throw null;
        }

        private d() {
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m7248(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (h.f2260) {
                try {
                    char[] cArrM6828 = h.m6828(f2768, cArr, i10);
                    h.f2262 = 4;
                    while (true) {
                        int i11 = h.f2262;
                        if (i11 < cArrM6828.length) {
                            h.f2261 = i11 - 4;
                            cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2768));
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
    }

    @TargetApi(14)
    static class e extends jg implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2770 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static int f2771 = 0;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int f2772 = 142;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private WeakReference<Activity> f2773;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private WeakReference<Application> f2774;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Map<Activity, Boolean> f2775;

        private e() {
            this.f2775 = new WeakHashMap();
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private void m7251(Activity activity) {
            Iterator<jh> it;
            int i10 = f2770 + 95;
            f2771 = i10 % 128;
            if (i10 % 2 != 0) {
                it = m7244().iterator();
                int i11 = 29 / 0;
            } else {
                it = m7244().iterator();
            }
            while (it.hasNext()) {
                int i12 = f2771 + 97;
                f2770 = i12 % 128;
                if (i12 % 2 == 0) {
                    it.next().mo4967(activity);
                    throw null;
                }
                it.next().mo4967(activity);
            }
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private void m7252(Activity activity) {
            f2771 = (f2770 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            Iterator<jh> it = m7244().iterator();
            while (it.hasNext()) {
                int i10 = f2771 + 85;
                f2770 = i10 % 128;
                if (i10 % 2 == 0) {
                    it.next().mo4968(activity);
                    int i11 = 23 / 0;
                } else {
                    it.next().mo4968(activity);
                }
            }
            int i12 = f2770 + 33;
            f2771 = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            try {
                synchronized (jg.class) {
                    try {
                        if (this.f2773 == null) {
                            m7249(activity);
                            jg.class.notifyAll();
                        }
                    } finally {
                    }
                }
                Iterator<jh> it = m7244().iterator();
                while (it.hasNext()) {
                    it.next().onActivityCreated(activity, bundle);
                }
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", View.MeasureSpec.makeMeasureSpec(0, 0) + 30, false, TextUtils.getTrimmedLength("") + 16, 244 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), m7250("ﾾ\u0010\r\u0010\u0010￣\u0002\u0003\u0012\uffff\u0003\u0010￡\u0017\u0012\u0007\u0014\u0007\u0012\u0001\uffdf\f\rﾾ\f\u0007", (ViewConfiguration.getTouchSlop() >> 8) + 26, true, TextUtils.getTrimmedLength("") + 6, 241 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            int i10 = f2771 + 53;
            f2770 = i10 % 128;
            try {
                if (i10 % 2 == 0) {
                    m7244().iterator();
                    throw null;
                }
                Iterator<jh> it = m7244().iterator();
                while (it.hasNext()) {
                    f2771 = (f2770 + 73) % 128;
                    it.next().onActivityDestroyed(activity);
                }
                f2770 = (f2771 + 111) % 128;
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", 30 - Color.blue(0), false, 16 - TextUtils.getOffsetAfter("", 0), ((Process.getThreadPriority(0) + 20) >> 6) + 244).intern(), m7250("\u0000\u0001\u0015\u000b\u000e\u0010\u000f\u0001￠\u0015\u0010\u0005\u0012\u0005\u0010\uffff\uffdd\n\u000bﾼ\n\u0005ﾼ\u000e\u000b\u000e\u000e￡", (-16777188) - Color.rgb(0, 0, 0), true, 28 - Drawable.resolveOpacity(0, 0), 241 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Iterator<jh> it;
            int i10 = f2771 + 85;
            f2770 = i10 % 128;
            try {
                if (i10 % 2 == 0) {
                    it = m7244().iterator();
                    int i11 = 82 / 0;
                } else {
                    it = m7244().iterator();
                }
                while (it.hasNext()) {
                    f2770 = (f2771 + 75) % 128;
                    it.next().onActivityPaused(activity);
                    f2770 = (f2771 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
                }
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", View.resolveSize(0, 0) + 30, false, (ViewConfiguration.getTapTimeout() >> 16) + 16, 244 - Color.green(0)).intern(), m7250("\u0001\u0002\u0010\u0012\ufffe￭\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffde\u000b\fﾽ\u000b\u0006ﾽ\u000f\f\u000f\u000f￢", 25 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), true, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25, TextUtils.getCapsMode("", 0, 0) + 241).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            int i10 = f2770 + 75;
            f2771 = i10 % 128;
            try {
                if (i10 % 2 != 0) {
                    m7249(activity);
                    m7244().iterator();
                    throw null;
                }
                m7249(activity);
                Iterator<jh> it = m7244().iterator();
                while (!(!it.hasNext())) {
                    it.next().onActivityResumed(activity);
                    f2771 = (f2770 + 83) % 128;
                }
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", ExpandableListView.getPackedPositionGroup(0L) + 30, false, ((byte) KeyEvent.getModifierMetaStateMask()) + 17, 244 - Color.blue(0)).intern(), m7250("\f\u000f\u000f￢\u0001\u0002\n\u0012\u0010\u0002\uffef\u0016\u0011\u0006\u0013\u0006\u0011\u0000\uffde\u000b\fﾽ\u000b\u0006ﾽ\u000f", Color.alpha(0) + 26, true, 4 - (Process.myTid() >> 22), 241 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            try {
                Iterator<jh> it = m7244().iterator();
                while (it.hasNext()) {
                    f2770 = (f2771 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
                    it.next().onActivitySaveInstanceState(activity, bundle);
                    f2771 = (f2770 + 71) % 128;
                }
                int i10 = f2770 + 101;
                f2771 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", Process.getGidForName("") + 31, false, TextUtils.getOffsetAfter("", 0) + 16, 244 - (ViewConfiguration.getScrollBarSize() >> 8)).intern(), m7250("\u0010�\u0010\uffef\u0001\uffff\n�\u0010\u000f\n￥\u0001\u0012�\uffef\u0015\u0010\u0005\u0012\u0005\u0010\uffff\uffdd\n\u000bﾼ\n\u0005ﾼ\u000e\u000b\u000e\u000e￡\u0001", 35 - TextUtils.lastIndexOf("", '0', 0), true, Process.getGidForName("") + 36, 241 - TextUtils.lastIndexOf("", '0')).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            try {
                if (this.f2773 == null) {
                    m7249(activity);
                }
                synchronized (this) {
                    this.f2775.put(activity, Boolean.TRUE);
                }
                Iterator<jh> it = m7244().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStarted(activity);
                }
                if (activity.getLocalClassName().equals(m7250("\r\uffc9\ufff0\t\u0004\u000f\u0014￫\u0007￼\u0014\u0000\r￫\r\n\u0013\u0014ￜ\ufffe\u000f\u0004\u0011\u0004\u000f\u0014\ufffe\n\b\uffc9\u0010\t\u0004\u000f\u0014ￎ\uffff\uffc9\u000b\u0007￼\u0014\u0000", (ViewConfiguration.getLongPressTimeout() >> 16) + 43, false, KeyEvent.normalizeMetaState(0) + 26, MotionEvent.axisFromString("") + 244).intern())) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.f2775.size() == 1 && !this.f2765) {
                            m7252(activity);
                        }
                    } finally {
                    }
                }
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", 30 - View.resolveSizeAndState(0, 0, 0), false, 16 - View.combineMeasuredStates(0, 0), MotionEvent.axisFromString("") + 245).intern(), m7250("￢\u000f\u000f\f\u000fﾽ\u0006\u000bﾽ\f\u000b\uffde\u0000\u0011\u0006\u0013\u0006\u0011\u0016\ufff0\u0011\ufffe\u000f\u0011\u0002\u0001", (ViewConfiguration.getEdgeSlop() >> 16) + 26, false, 26 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 241).intern(), e10, false);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int size;
            try {
                Iterator<jh> it = m7244().iterator();
                while (it.hasNext()) {
                    it.next().onActivityStopped(activity);
                }
                this.f2765 = activity.isChangingConfigurations();
                synchronized (this) {
                    try {
                        if (!this.f2775.containsKey(activity) || activity.getLocalClassName().equals(m7250("\r\uffc9\ufff0\t\u0004\u000f\u0014￫\u0007￼\u0014\u0000\r￫\r\n\u0013\u0014ￜ\ufffe\u000f\u0004\u0011\u0004\u000f\u0014\ufffe\n\b\uffc9\u0010\t\u0004\u000f\u0014ￎ\uffff\uffc9\u000b\u0007￼\u0014\u0000", TextUtils.indexOf("", "", 0, 0) + 43, false, 27 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 244 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern())) {
                            size = -1;
                        } else {
                            this.f2775.remove(activity);
                            size = this.f2775.size();
                        }
                    } finally {
                    }
                }
                if (size < 0 || size != 0 || this.f2765) {
                    return;
                }
                m7251(activity);
            } catch (Exception e10) {
                jz.m7384(m7250("\uffff￦\u0003\r\u000e\uffff\b\uffff\f￭\uffff\f\u0010\u0003�\uffff￡\u0006\t￼\ufffb\u0006￦\u0003\u0000\uffff�\u0013�\u0006", 30 - (ViewConfiguration.getScrollBarSize() >> 8), false, (ViewConfiguration.getTapTimeout() >> 16) + 16, Color.green(0) + 244).intern(), m7250("\nﾼ\u000b\n\uffdd\uffff\u0010\u0005\u0012\u0005\u0010\u0015\uffef\u0010\u000b\f\f\u0001\u0000￡\u000e\u000e\u000b\u000eﾼ\u0005", 26 - (ViewConfiguration.getLongPressTimeout() >> 16), false, 19 - Color.blue(0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 242).intern(), e10, false);
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﻐ */
        public final synchronized void mo7242(Application application, Activity activity) {
            try {
                if (this.f2774 == null) {
                    this.f2774 = new WeakReference<>(application);
                    if (activity != null) {
                        m7249(activity);
                        synchronized (this) {
                            this.f2775.put(activity, Boolean.TRUE);
                        }
                    }
                    application.registerActivityLifecycleCallbacks(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﻛ */
        public final synchronized boolean mo7243() {
            int i10 = f2771 + 13;
            f2770 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f2775.size();
                throw null;
            }
            if (this.f2775.size() > 0) {
                return true;
            }
            f2771 = (f2770 + 111) % 128;
            return false;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jg
        /* JADX INFO: renamed from: ﾇ */
        public final Activity mo7246() {
            int i10 = f2771 + 97;
            int i11 = i10 % 128;
            f2770 = i11;
            if (i10 % 2 == 0) {
                throw null;
            }
            WeakReference<Activity> weakReference = this.f2773;
            if (weakReference == null) {
                return null;
            }
            f2771 = (i11 + 51) % 128;
            return weakReference.get();
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static String m7250(String str, int i10, boolean z10, int i11, int i12) {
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
                        cArr2[i14] = (char) (cArr2[i14] - f2772);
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

        /* synthetic */ e(byte b10) {
            this();
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private void m7249(final Activity activity) {
            this.f2773 = new WeakReference<>(activity);
            t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jg.e.2
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() throws Exception {
                    jx.m7361(activity);
                }
            });
            f2770 = (f2771 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static synchronized jg m7241() {
        try {
            if (f2763 == null) {
                f2763 = new e((byte) 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2763;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public abstract void mo7242(Application application, Activity activity);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo7243();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m7245(jh jhVar) {
        this.f2764.remove(jhVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract Activity mo7246();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m7247(jh jhVar) {
        this.f2764.add(jhVar);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    protected final synchronized List<jh> m7244() {
        return new ArrayList(this.f2764);
    }
}
