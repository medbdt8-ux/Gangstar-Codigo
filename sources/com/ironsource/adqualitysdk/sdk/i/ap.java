package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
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
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.i.kb;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ap extends AnonymousClass3 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static ap f359;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ap$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private JSONObject f360;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private ax f361;

        /* JADX INFO: renamed from: っ, reason: contains not printable characters */
        public final ax m5091() {
            return this.f361;
        }

        /* JADX INFO: renamed from: ト, reason: contains not printable characters */
        public final synchronized JSONObject m5092() {
            return this.f360;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        public final void m5093(ax axVar) {
            this.f361 = axVar;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public synchronized void mo5094(JSONObject jSONObject) {
            this.f360 = jSONObject;
        }
    }

    public interface d {
        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        void mo5095();

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        void mo5096();
    }

    static class e extends ap {

        /* JADX INFO: renamed from: っ, reason: contains not printable characters */
        private static char f362 = 6;

        /* JADX INFO: renamed from: へ, reason: contains not printable characters */
        private static char[] f363 = {'e', 'm', 'd', 'c', 'g', 'l', 't', 'n', 'i', 'p', 's', 'r', 'a', 'b', 'k', '.', 'v', 'o', 'f', 'E', ' ', 'C', 'T', 'D', 'q', 'U', 'h', 'j', 'u', 'w', 'x', 'y', 'z', '{', '|', '}'};

        /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
        private static int f364 = 0;

        /* JADX INFO: renamed from: ト, reason: contains not printable characters */
        private static int f365 = 1;

        /* JADX INFO: renamed from: リ, reason: contains not printable characters */
        private static char f366 = 53254;

        /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
        private static char f367 = 18074;

        /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
        private static char f368 = 57274;

        /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
        private static char f369 = 60756;

        /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
        private boolean f370;

        /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
        private int f371;

        /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
        private an f372;

        /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
        private boolean f373;

        /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
        private boolean f374;

        /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
        private List f375;

        /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
        private d f376;

        /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
        private aq f377;

        /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
        private av f378;

        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private List<av> f379;

        /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
        private List<av> f380;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private ix f381;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private au f382;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private Handler f383;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private ao f384;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private as f385;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private final int f386;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private final int f387;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private jc f388;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private final int f389;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private final int f390;

        public e() {
            super((byte) 0);
            m5105("䷈춈ප쑠", 3 - Color.blue(0)).intern();
            m5106("\u0001\u0002\u008a", (ViewConfiguration.getEdgeSlop() >> 16) + 3, (byte) (38 - TextUtils.indexOf("", "", 0, 0))).intern();
            m5106("\u0004\u0005\u0000\u000b", 4 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) ((-16777168) - Color.rgb(0, 0, 0))).intern();
            m5105("睗ꦗ苪䬆", 4 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
            m5106("\b\t\u0003\u0006", MotionEvent.axisFromString("") + 5, (byte) (82 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))).intern();
            m5105("ʎ䔚滪甋", 4 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
            m5105("睗ꦗ쭵垹", 3 - TextUtils.lastIndexOf("", '0', 0)).intern();
            m5106("\u000b\u0004É", 3 - View.getDefaultSize(0, 0), (byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 100)).intern();
            m5105("师ᅋ엜⛏", 3 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
            TimeUnit timeUnit = TimeUnit.HOURS;
            timeUnit.toMillis(24L);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            this.f386 = (int) timeUnit2.toMillis(5L);
            this.f390 = (int) timeUnit.toMillis(12L);
            this.f389 = (int) timeUnit2.toMillis(3L);
            this.f387 = (int) timeUnit2.toMillis(10L);
            this.f371 = 0;
            this.f375 = null;
            this.f370 = false;
        }

        /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
        private JSONObject m5097() {
            f365 = (f364 + 31) % 128;
            String strM7194 = this.f388.m7194(m5105("쒤胺툶\u0b59㳷괯տ瓖䠭\uffc0䇕\u0600帿એ", KeyEvent.keyCodeFromString("") + 13).intern());
            if (strM7194 != null) {
                try {
                    return new JSONObject(strM7194);
                } catch (JSONException unused) {
                }
            }
            JSONObject jSONObject = new JSONObject();
            f365 = (f364 + 99) % 128;
            return jSONObject;
        }

        /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
        private int m5098() {
            f364 = (f365 + 63) % 128;
            int iOptInt = m5092().optInt(m5106("\u0002\u0004\u000b\u0011", (-16777212) - Color.rgb(0, 0, 0), (byte) (KeyEvent.normalizeMetaState(0) + 50)).intern(), 3);
            f365 = (f364 + 11) % 128;
            return iOptInt;
        }

        /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
        private synchronized void m5099() {
            try {
                int i10 = f365 + 19;
                f364 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
                Handler handler = this.f383;
                if (handler != null) {
                    handler.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            e.this.m5121(true);
                            if (e.m5100(e.this) != null) {
                                e.m5100(e.this).mo4907();
                            }
                            Iterator it = new ArrayList(e.m5108(e.this)).iterator();
                            while (it.hasNext()) {
                                ((av) it.next()).mo4907();
                            }
                            e.m5108(e.this).clear();
                            Iterator it2 = new ArrayList(e.m5107(e.this)).iterator();
                            while (it2.hasNext()) {
                                ((av) it2.next()).mo4907();
                            }
                        }
                    });
                }
                f365 = (f364 + 17) % 128;
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        static /* synthetic */ av m5100(e eVar) {
            int i10 = f365 + 53;
            int i11 = i10 % 128;
            f364 = i11;
            int i12 = i10 % 2;
            av avVar = eVar.f378;
            if (i12 != 0) {
                int i13 = 10 / 0;
            }
            int i14 = i11 + 43;
            f365 = i14 % 128;
            if (i14 % 2 != 0) {
                return avVar;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        static /* synthetic */ Handler m5101(e eVar) {
            int i10 = f364 + 37;
            f365 = i10 % 128;
            int i11 = i10 % 2;
            Handler handler = eVar.f383;
            if (i11 == 0) {
                int i12 = 33 / 0;
            }
            return handler;
        }

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        static /* synthetic */ int m5102(e eVar) {
            int i10 = (f364 + 1) % 128;
            f365 = i10;
            int i11 = eVar.f371;
            eVar.f371 = i11 + 1;
            f364 = (i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return i11;
        }

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        static /* synthetic */ int m5103(e eVar) {
            int i10 = f365 + 91;
            f364 = i10 % 128;
            if (i10 % 2 == 0) {
                return eVar.m5098();
            }
            eVar.m5098();
            throw null;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        static /* synthetic */ List m5107(e eVar) {
            int i10 = f364;
            int i11 = i10 + 59;
            f365 = i11 % 128;
            int i12 = i11 % 2;
            List<av> list = eVar.f379;
            if (i12 == 0) {
                int i13 = 66 / 0;
            }
            int i14 = i10 + 21;
            f365 = i14 % 128;
            if (i14 % 2 == 0) {
                int i15 = 8 / 0;
            }
            return list;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        static /* synthetic */ List m5108(e eVar) {
            int i10 = (f364 + 29) % 128;
            f365 = i10;
            List<av> list = eVar.f380;
            f364 = (i10 + 95) % 128;
            return list;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        static /* synthetic */ jc m5110(e eVar) {
            int i10 = f365;
            int i11 = i10 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            f364 = i11 % 128;
            int i12 = i11 % 2;
            jc jcVar = eVar.f388;
            if (i12 != 0) {
                throw null;
            }
            f364 = (i10 + 55) % 128;
            return jcVar;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static /* synthetic */ d m5113(e eVar) {
            int i10 = f364 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            int i11 = i10 % 128;
            f365 = i11;
            int i12 = i10 % 2;
            d dVar = eVar.f376;
            if (i12 == 0) {
                int i13 = 16 / 0;
            }
            f364 = (i11 + 111) % 128;
            return dVar;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static /* synthetic */ av m5115(e eVar, av avVar) {
            int i10 = f364 + 23;
            f365 = i10 % 128;
            int i11 = i10 % 2;
            eVar.f378 = avVar;
            if (i11 == 0) {
                int i12 = 42 / 0;
            }
            return avVar;
        }

        /* JADX INFO: renamed from: く, reason: contains not printable characters */
        public final int m5117() {
            f364 = (f365 + 65) % 128;
            int iOptInt = m5092().optInt(m5106("\u0000\u000fÙ", 3 - Color.alpha(0), (byte) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 101)).intern(), this.f390);
            int i10 = f364 + 63;
            f365 = i10 % 128;
            if (i10 % 2 != 0) {
                return iOptInt;
            }
            throw null;
        }

        /* JADX INFO: renamed from: へ, reason: contains not printable characters */
        public final synchronized ix m5118() {
            ix ixVar;
            try {
                int i10 = f364 + 81;
                int i11 = i10 % 128;
                f365 = i11;
                if (i10 % 2 == 0) {
                    ixVar = this.f381;
                    int i12 = 90 / 0;
                } else {
                    ixVar = this.f381;
                }
                f364 = (i11 + 85) % 128;
            } catch (Throwable th) {
                throw th;
            }
            return ixVar;
        }

        /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
        public final int m5119() {
            JSONObject jSONObjectM5092;
            int i10;
            int i11 = f365 + 73;
            f364 = i11 % 128;
            if (i11 % 2 != 0) {
                jSONObjectM5092 = m5092();
                i10 = 5 - (TypedValue.complexToFloat(0) > 2.0f ? 1 : (TypedValue.complexToFloat(0) == 2.0f ? 0 : -1));
            } else {
                jSONObjectM5092 = m5092();
                i10 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 3;
            }
            int iOptInt = jSONObjectM5092.optInt(m5105("\ue73d꺶椰\ufd91", i10).intern(), this.f386);
            f364 = (f365 + 85) % 128;
            return iOptInt;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: リ */
        public final List mo5058() {
            int i10 = f365 + 91;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            if (this.f375 == null) {
                this.f375 = kb.m7435(m5092().optJSONArray(m5105("ʎ䔚滪甋", (ViewConfiguration.getTapTimeout() >> 16) + 4).intern()), new kb.a<ISAdQualityAdType>() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.9
                    @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    public final /* synthetic */ ISAdQualityAdType mo5126(JSONArray jSONArray, int i11) {
                        return ISAdQualityAdType.fromInt(jSONArray.optInt(i11));
                    }
                });
            }
            List list = this.f375;
            f365 = (f364 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return list;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ヮ */
        public final boolean mo5059() {
            f365 = (f364 + 31) % 128;
            boolean zOptBoolean = m5092().optBoolean(m5105("师ᅋ엜⛏", Color.red(0) + 4).intern());
            int i10 = f365 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f364 = i10 % 128;
            if (i10 % 2 == 0) {
                return zOptBoolean;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ヶ */
        public final boolean mo5060() {
            JSONObject jSONObjectM5092;
            int iNormalizeMetaState;
            int i10 = f365 + 25;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                jSONObjectM5092 = m5092();
                iNormalizeMetaState = 2 - KeyEvent.normalizeMetaState(1);
            } else {
                jSONObjectM5092 = m5092();
                iNormalizeMetaState = 4 - KeyEvent.normalizeMetaState(0);
            }
            return jSONObjectM5092.optBoolean(m5105("睗ꦗ쭵垹", iNormalizeMetaState).intern());
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[PHI: r0
          0x0059: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v11 java.lang.String) binds: [B:8:0x0057, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: 丫 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long mo5061() {
            /*
                r6 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.ap.e.f364
                int r0 = r0 + 87
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.ap.e.f365 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "\u000b\u0017\n\u0001\u0010\r\u0000\u001a\u0011\u0003\u0010\u0006\t\u0012\r\u000b\u0006\u0001\u0000\t\u0017\u0011\u001b\u0007\u0000\u000e\f\u0006\u0014\n\u0002\u0001\u000b\u0007\r\u0000á"
                r2 = 0
                if (r0 != 0) goto L36
                com.ironsource.adqualitysdk.sdk.i.jc r0 = r6.f388
                r4 = 1
                int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r4)
                int r4 = r4 + 1
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()
                int r5 = r5 << 12
                int r5 = r5 + 11
                byte r5 = (byte) r5
                java.lang.String r1 = m5106(r1, r4, r5)
                java.lang.String r1 = r1.intern()
                java.lang.String r0 = r0.m7194(r1)
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 != 0) goto L5d
                goto L59
            L36:
                com.ironsource.adqualitysdk.sdk.i.jc r0 = r6.f388
                int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r2)
                int r4 = 37 - r4
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()
                int r5 = r5 >> 16
                int r5 = r5 + 113
                byte r5 = (byte) r5
                java.lang.String r1 = m5106(r1, r4, r5)
                java.lang.String r1 = r1.intern()
                java.lang.String r0 = r0.m7194(r1)
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 != 0) goto L5d
            L59:
                long r2 = java.lang.Long.parseLong(r0)
            L5d:
                int r0 = com.ironsource.adqualitysdk.sdk.i.ap.e.f364
                int r0 = r0 + 121
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.ap.e.f365 = r1
                int r0 = r0 % 2
                if (r0 == 0) goto L6a
                return r2
            L6a:
                r0 = 0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ap.e.mo5061():long");
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: 乁 */
        public final int mo5062() {
            int iOptInt;
            synchronized (this) {
                iOptInt = m5092().optInt(m5106("\u000b\u0004É", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2, (byte) (101 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), 100);
            }
            return iOptInt;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: 爫 */
        public final int mo5063() {
            JSONObject jSONObjectM5092;
            String strM5106;
            int i10 = f365 + 41;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                jSONObjectM5092 = m5092();
                strM5106 = m5106("\u0004\u0005\u0000\u000b", 2 >>> View.combineMeasuredStates(1, 1), (byte) (91 - View.MeasureSpec.getMode(1)));
            } else {
                jSONObjectM5092 = m5092();
                strM5106 = m5106("\u0004\u0005\u0000\u000b", View.combineMeasuredStates(0, 0) + 4, (byte) (View.MeasureSpec.getMode(0) + 48));
            }
            return jSONObjectM5092.optInt(strM5106.intern(), this.f389);
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﬤ */
        public final int mo5064() {
            f364 = (f365 + 5) % 128;
            int iOptInt = m5092().optInt(m5105("睗ꦗ苪䬆", 4 - View.MeasureSpec.getMode(0)).intern(), this.f387);
            f364 = (f365 + 15) % 128;
            return iOptInt;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: טּ */
        public final synchronized void mo5065() {
            this.f383.removeCallbacksAndMessages(null);
            this.f383 = null;
            t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.3
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    e.m5108(e.this).clear();
                    e.m5107(e.this).clear();
                    e.m5115(e.this, null);
                }
            });
            f364 = (f365 + 95) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: סּ */
        public final String mo5066() {
            f365 = (f364 + 81) % 128;
            if (m5092() == null) {
                return null;
            }
            String strOptString = m5092().optString(m5105("殺鳤殺鳤", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 4).intern());
            if (!TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
            int i10 = f364 + 43;
            f365 = i10 % 128;
            if (i10 % 2 != 0) {
                return m5091().m5253();
            }
            m5091().m5253();
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ףּ */
        public final JSONObject mo5067() {
            f364 = (f365 + 65) % 128;
            if (m5091() == null) {
                return null;
            }
            f365 = (f364 + 85) % 128;
            return m5091().m5256();
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﭖ */
        public final au mo5068() {
            int i10 = f365;
            au auVar = this.f382;
            int i11 = i10 + 93;
            f364 = i11 % 128;
            if (i11 % 2 == 0) {
                return auVar;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﭴ */
        public final String mo5069() {
            f364 = (f365 + 91) % 128;
            String strOptString = m5092().optString(m5105("䷈춈ප쑠", 3 - TextUtils.getCapsMode("", 0, 0)).intern());
            int i10 = f365 + 15;
            f364 = i10 % 128;
            if (i10 % 2 == 0) {
                return strOptString;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﭸ */
        public final as mo5070() {
            int i10 = f364 + 61;
            f365 = i10 % 128;
            if (i10 % 2 != 0) {
                return this.f385;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﮉ */
        public final aq mo5071() {
            int i10 = f365;
            aq aqVar = this.f377;
            int i11 = i10 + 23;
            f364 = i11 % 128;
            if (i11 % 2 == 0) {
                return aqVar;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﮌ */
        public final ao mo5072() {
            int i10 = f364;
            int i11 = i10 + 27;
            f365 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            ao aoVar = this.f384;
            int i12 = i10 + 9;
            f365 = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 89 / 0;
            }
            return aoVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﱟ */
        public final double mo5074() {
            f364 = (f365 + 19) % 128;
            double dOptDouble = m5092().optDouble(m5106("\f\u0006Ê", 3 - TextUtils.getOffsetBefore("", 0), (byte) (ExpandableListView.getPackedPositionGroup(0L) + 90)).intern(), 5.0d);
            int i10 = f365 + 73;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 27 / 0;
            }
            return dOptDouble;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static /* synthetic */ void m5114(JSONObject jSONObject, long j10) {
            f364 = (f365 + 85) % 128;
            m5112(jSONObject, j10);
            f364 = (f365 + 5) % 128;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static /* synthetic */ void m5116(e eVar) {
            f365 = (f364 + 85) % 128;
            eVar.m5099();
            f365 = (f364 + 59) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﮐ */
        public final synchronized boolean mo5073() {
            int i10 = f365 + 51;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            return this.f374;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﱡ */
        public final boolean mo5075() {
            int i10 = f364;
            boolean z10 = this.f373;
            f365 = (i10 + 57) % 128;
            return z10;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﺙ */
        public final int mo5076() {
            ax axVarM5091;
            int i10 = f364 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                axVarM5091 = m5091();
                if (axVarM5091 == null) {
                    return 18819;
                }
            } else {
                axVarM5091 = m5091();
                if (axVarM5091 == null) {
                    return 3000;
                }
            }
            int iM5255 = axVarM5091.m5255();
            f365 = (f364 + 5) % 128;
            return iM5255;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻏ */
        public final double mo5077() {
            f364 = (f365 + 71) % 128;
            double dOptDouble = m5092().optDouble(m5106("\b\t\u0003\u0006", View.combineMeasuredStates(0, 0) + 4, (byte) (80 - TextUtils.lastIndexOf("", '0', 0))).intern(), 1.0d);
            f365 = (f364 + 59) % 128;
            return dOptDouble;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻐ */
        public final void mo5080(JSONObject jSONObject) {
            f364 = (f365 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            mo5094(jSONObject);
            m5099();
            f364 = (f365 + 35) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻛ */
        public final void mo5081(final av avVar) {
            int i10 = f364 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            Handler handler = this.f383;
            if (handler != null) {
                handler.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.2
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        e.m5107(e.this).add(avVar);
                        if (e.this.mo5073()) {
                            avVar.mo4907();
                        }
                    }
                });
            }
            int i11 = f365 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f364 = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ｋ */
        public final void mo5085(Context context, ix ixVar, an anVar, d dVar, boolean z10) {
            this.f388 = new jc(context, m5106("\u0007\u0006\u000f\u0000\u0001\f\u000f\u0000\u000f\u0010\u000f\u0011\u000e\u0003\u000e\u0010\u0006\u0005\u0005\r\f\u0006\u0005\u000f\u0006\u0013\n\u0002", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 28, (byte) (MotionEvent.axisFromString("") + 57)).intern(), m5105("턈蹳跙쥍ꨚ槧정\ue840稦>ꙧ翆ᚪఫ࠾ꖦ˔뀎䳀븺", 19 - MotionEvent.axisFromString("")).intern());
            this.f381 = ixVar;
            this.f374 = false;
            this.f373 = z10;
            this.f372 = anVar;
            this.f383 = new Handler(Looper.getMainLooper());
            ax axVar = new ax();
            this.f382 = new au(axVar);
            this.f384 = new ao(axVar);
            this.f385 = new as(axVar);
            this.f377 = new aq();
            mo5094(m5097());
            m5093(axVar);
            this.f376 = dVar;
            this.f380 = new ArrayList();
            this.f379 = new ArrayList();
            int i10 = f365 + 89;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 18 / 0;
            }
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﾇ */
        public final void mo5087(final av avVar) {
            f364 = (f365 + 21) % 128;
            Handler handler = this.f383;
            if (handler != null) {
                handler.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.8
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        if (e.this.mo5073()) {
                            avVar.mo4907();
                        } else {
                            e.m5108(e.this).add(avVar);
                        }
                    }
                });
                f364 = (f365 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0022 A[Catch: all -> 0x001a, TryCatch #1 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x000d, B:16:0x0022, B:17:0x0025, B:24:0x004f, B:11:0x0019, B:14:0x001c, B:7:0x0013, B:20:0x004a), top: B:31:0x0001, inners: #0, #2 }] */
        @Override // com.ironsource.adqualitysdk.sdk.i.ap.AnonymousClass3
        /* JADX INFO: renamed from: ﾒ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void mo5094(org.json.JSONObject r3) {
            /*
                r2 = this;
                monitor-enter(r2)
                int r0 = com.ironsource.adqualitysdk.sdk.i.ap.e.f365     // Catch: java.lang.Throwable -> L1a
                int r0 = r0 + 1
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.ap.e.f364 = r1     // Catch: java.lang.Throwable -> L1a
                int r0 = r0 % 2
                if (r0 == 0) goto L1c
                boolean r0 = m5109(r3)     // Catch: java.lang.Throwable -> L1a
                r1 = 32
                int r1 = r1 / 0
                if (r0 != 0) goto L22
                goto L25
            L18:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L1a
            L1a:
                r3 = move-exception
                goto L52
            L1c:
                boolean r0 = m5109(r3)     // Catch: java.lang.Throwable -> L1a
                if (r0 == 0) goto L25
            L22:
                m5111(r3)     // Catch: java.lang.Throwable -> L1a
            L25:
                super.mo5094(r3)     // Catch: java.lang.Throwable -> L1a
                com.ironsource.adqualitysdk.sdk.i.au r0 = r2.f382     // Catch: java.lang.Throwable -> L1a
                r0.mo5094(r3)     // Catch: java.lang.Throwable -> L1a
                com.ironsource.adqualitysdk.sdk.i.ao r0 = r2.f384     // Catch: java.lang.Throwable -> L1a
                r0.mo5094(r3)     // Catch: java.lang.Throwable -> L1a
                com.ironsource.adqualitysdk.sdk.i.as r0 = r2.f385     // Catch: java.lang.Throwable -> L1a
                r0.mo5094(r3)     // Catch: java.lang.Throwable -> L1a
                com.ironsource.adqualitysdk.sdk.i.aq r0 = r2.f377     // Catch: java.lang.Throwable -> L1a
                r0.mo5094(r3)     // Catch: java.lang.Throwable -> L1a
                int r3 = com.ironsource.adqualitysdk.sdk.i.ap.e.f365     // Catch: java.lang.Throwable -> L1a
                int r3 = r3 + 73
                int r0 = r3 % 128
                com.ironsource.adqualitysdk.sdk.i.ap.e.f364 = r0     // Catch: java.lang.Throwable -> L1a
                int r3 = r3 % 2
                if (r3 == 0) goto L50
                r3 = 27
                int r3 = r3 / 0
                monitor-exit(r2)
                return
            L4e:
                r3 = move-exception
                throw r3     // Catch: java.lang.Throwable -> L1a
            L50:
                monitor-exit(r2)
                return
            L52:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ap.e.mo5094(org.json.JSONObject):void");
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻐ */
        public final void mo5079(final av avVar) {
            Handler handler = this.f383;
            if (handler != null) {
                handler.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.10
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        e.m5115(e.this, avVar);
                        if (e.this.mo5073()) {
                            avVar.mo4907();
                        }
                    }
                });
                f364 = (f365 + 83) % 128;
            }
            f365 = (f364 + 69) % 128;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻛ */
        public final boolean mo5082() {
            JSONObject jSONObjectM5092;
            int i10;
            int i11 = f364 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
            f365 = i11 % 128;
            if (i11 % 2 == 0) {
                jSONObjectM5092 = m5092();
                i10 = (Process.getElapsedCpuTime() > 1L ? 1 : (Process.getElapsedCpuTime() == 1L ? 0 : -1)) * 5;
            } else {
                jSONObjectM5092 = m5092();
                i10 = 4 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            }
            boolean zOptBoolean = jSONObjectM5092.optBoolean(m5105("介ﯛ帿એ", i10).intern(), true);
            f365 = (f364 + 109) % 128;
            return zOptBoolean;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﾇ */
        public final boolean mo5088() {
            JSONObject jSONObjectM5092;
            int doubleTapTimeout;
            int i10 = f364 + 47;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                jSONObjectM5092 = m5092();
                doubleTapTimeout = 3 << (ViewConfiguration.getDoubleTapTimeout() + 6);
            } else {
                jSONObjectM5092 = m5092();
                doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 3;
            }
            boolean zOptBoolean = jSONObjectM5092.optBoolean(m5105("ம딪\u2d2b㏰", doubleTapTimeout).intern(), false);
            f364 = (f365 + 3) % 128;
            return zOptBoolean;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻐ */
        public final Map<String, aw> mo5078() {
            Map<String, aw> map = new HashMap<>();
            try {
                String strOptString = m5092().optString(m5105("箟\ud922\u2d2b㏰", 3 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                if (!TextUtils.isEmpty(strOptString)) {
                    map = kb.m7441(new JSONObject(strOptString), new kb.e<aw>() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.7
                        @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        public final /* synthetic */ aw mo5125(JSONObject jSONObject, String str) {
                            return new aw(jSONObject.optJSONObject(str));
                        }
                    });
                    f365 = (f364 + 69) % 128;
                }
            } catch (JSONException e10) {
                jz.m7384(m5105("报石ᔭ\ua97e陣䍛苣媤䳀븺긎놆", 12 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m5106("\u0017\u0007\u0011\u0017\b\u0017\t\b\u0016\u0002\u0006\f\u0017\u000fßß\u0001\u0004\u000b\f\u0006\u000b\u0017\u0010\u0014\u000b\u0006\u0010\u0011\u0001Ö", ExpandableListView.getPackedPositionChild(0L) + 32, (byte) (161 - AndroidCharacter.getMirror('0'))).intern(), e10, false);
            }
            return map;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﻛ */
        public final boolean mo5083(String str, String str2) {
            f364 = (f365 + 43) % 128;
            aw awVarM5104 = m5104(str);
            if (awVarM5104 == null) {
                return true;
            }
            int i10 = f365 + 65;
            f364 = i10 % 128;
            if (i10 % 2 == 0) {
                return !awVarM5104.m5246(str2);
            }
            awVarM5104.m5246(str2);
            throw null;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static boolean m5109(JSONObject jSONObject) {
            int threadPriority;
            int trimmedLength;
            int i10 = f364 + 21;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                threadPriority = 27 - ((Process.getThreadPriority(1) >>> 55) % 109);
                trimmedLength = 105 - TextUtils.getTrimmedLength("");
            } else {
                threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 6;
                trimmedLength = TextUtils.getTrimmedLength("") + 64;
            }
            return jSONObject.has(m5106("\u0007\u0006\u000e\u0006\u0007\u000b", threadPriority, (byte) trimmedLength).intern());
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private aw m5104(String str) {
            int i10 = f365 + 41;
            int i11 = i10 % 128;
            f364 = i11;
            if (i10 % 2 != 0) {
                throw null;
            }
            if (str == null) {
                return null;
            }
            f365 = (i11 + 23) % 128;
            aw awVar = mo5078().get(str);
            f365 = (f364 + 57) % 128;
            return awVar;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final synchronized void m5121(boolean z10) {
            int i10 = f364 + 59;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                this.f374 = z10;
                throw null;
            }
            this.f374 = z10;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﾒ */
        public final void mo5090(iv ivVar) {
            int i10 = f365 + 71;
            f364 = i10 % 128;
            if (i10 % 2 != 0) {
                m5091().m5262(ivVar);
                throw null;
            }
            m5091().m5262(ivVar);
            int i11 = f364 + 47;
            f365 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m5105(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f369)) ^ ((c11 >>> 5) + f367)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f366) ^ ((c12 + i12) ^ ((c12 << 4) + f368))));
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

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ｋ */
        public final boolean mo5086() {
            f365 = (f364 + 59) % 128;
            boolean zOptBoolean = m5092().optBoolean(m5106("\u0006\u0017\u0000\u000f", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3, (byte) (((Process.getThreadPriority(0) + 20) >> 6) + 42)).intern(), true);
            int i10 = f364 + 35;
            f365 = i10 % 128;
            if (i10 % 2 != 0) {
                return zOptBoolean;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ﾒ */
        public final void mo5089(final Context context, final ar arVar, boolean z10) {
            int i10 = f365 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f364 = i10 % 128;
            if (i10 % 2 == 0) {
                if (z10) {
                    t.m7578(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.4
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            if (!e.this.m5118().m7129().m7164()) {
                                e.m5113(e.this).mo5095();
                            } else {
                                if (e.this.mo5073()) {
                                    return;
                                }
                                e.m5113(e.this).mo5096();
                            }
                        }
                    }, ap.m5057().mo5063());
                }
                m5121(false);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject = new jq(context, arVar, mo5061()).mo4992(new JSONObject(), m5118().m7129().m7164(), true, false);
                    f364 = (f365 + 33) % 128;
                } catch (JSONException e10) {
                    k.m7410(m5105("报石ᔭ\ua97e陣䍛苣媤䳀븺긎놆", TextUtils.indexOf((CharSequence) "", '0', 0) + 13).intern(), m5106("\u0017\u0007\u0011\u0017\b\u0017\u0005\t\u0006\u0012\u0007\t\n\u0001\u0013\u000e\u0010\u0006\u0002\u0012\u0004\f\u0001\u0006\u0087", 25 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) (View.resolveSize(0, 0) + 19)).intern(), e10);
                }
                m5118().m7130(this.f372.m5042(m5105("\ue11b簐耄ㄟ", 4 - TextUtils.getOffsetBefore("", 0)).intern()), jSONObject, new iw() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.5

                    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                    private static int f398 = 1;

                    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                    private static int f399 = 0;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static long f400 = 5146838188460748243L;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static long f401 = 477905160042711390L;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static String m5124(String str, int i11) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (h.f2260) {
                            try {
                                char[] cArrM6828 = h.m6828(f401, cArr, i11);
                                h.f2262 = 4;
                                while (true) {
                                    int i12 = h.f2262;
                                    if (i12 < cArrM6828.length) {
                                        h.f2261 = i12 - 4;
                                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f401));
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

                    @Override // com.ironsource.adqualitysdk.sdk.i.iw
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo4964(is isVar) {
                        int iM7106;
                        String strM7105;
                        f399 = (f398 + 87) % 128;
                        try {
                            iM7106 = isVar.m7102().m7106();
                            strM7105 = isVar.m7102().m7105();
                        } catch (Exception e11) {
                            jz.m7385(m5124("\udae5\udab7悺蚄晼榁￩鑕䜲稉갢㯴遻㶩즐ᵤ", Process.myTid() >> 22).intern(), m5124("㚚㛟ꯧ䰼㥣ꋋ᎐廲谽┖暶擥簘\uf6f6̷䉲䚕\udb5a4꧱ꌗ㶚\uf61a钉跢昞邉\uf20a혬䢌괙\ud9dcジ괞䞙ܚ", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1).intern(), (Throwable) e11, false, true);
                        }
                        if (iM7106 >= 200 && iM7106 <= 299) {
                            JSONObject jSONObjectM7101 = isVar.m7101();
                            if (jSONObjectM7101.optBoolean(m5124("摢搑⤁洞※翎荦", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1).intern())) {
                                f398 = (f399 + 55) % 128;
                                s.m7541().m7565();
                            }
                            k.m7412(m5124("\udae5\udab7悺蚄晼榁￩鑕䜲稉갢㯴遻㶩즐ᵤ", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m5124("핋픘鍵ᚶ覊驞\uf056ѩ듻闳㰮퐇鿎칼妩\uf280ꔃ\ue3ea蜨ᤒ䃎ԉ것⑬湷廈쨞䋮㗵瀖\uf78c楾팹", View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), jSONObjectM7101);
                            JSONObject jSONObjectM7436 = kb.m7436(jSONObjectM7101);
                            e.this.m5120(jSONObjectM7436.optLong(m5122("\u2dbf\ue66d먝丷", ExpandableListView.getPackedPositionGroup(0L) + 52189).intern(), 0L));
                            jSONObjectM7436.remove(m5122("ⶠꝖ㡂", 35569 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
                            e.m5110(e.this).m7199(m5124("\ueaaa\uead8\ue734椽\ue79a\uee09쾴篮삶ﯮ䎽멒ꀹ먦☡鲌骧", Gravity.getAbsoluteGravity(0, 0)).intern(), jSONObjectM7436.toString(), null);
                            jSONObjectM7101.put(m5122("\u2da7\uf4f7", ExpandableListView.getPackedPositionChild(0L) + 55640).intern(), jy.m7376());
                            jSONObjectM7101.put(m5124("麑黤ꢌꆦ谽퉝", Color.rgb(0, 0, 0) + 16777216).intern(), jy.m7371());
                            e.m5114(jSONObjectM7101, isVar.m7104());
                            e.this.mo5094(jSONObjectM7101);
                            e.m5116(e.this);
                            m5123(e.this.m5117());
                            return;
                        }
                        mo4965(isVar, strM7105);
                        f399 = (f398 + 17) % 128;
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.iw
                    /* JADX INFO: renamed from: ﻛ */
                    public final void mo4965(is isVar, String str) {
                        int iM7106;
                        if (isVar != null) {
                            int i11 = f398 + 41;
                            f399 = i11 % 128;
                            if (i11 % 2 != 0) {
                                isVar.m7102().m7106();
                                throw null;
                            }
                            iM7106 = isVar.m7102().m7106();
                            f399 = (f398 + 31) % 128;
                        } else {
                            iM7106 = -1;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m5124("䣣䢦솨\uf0e9ࣴ좄淩\ue227\ue672ᒁ\uda74啶ɧ鲾뿢珥㣬녢慠顬\udd6d埜䫒ꔜ\uf39b\u0c54ⱁ쎜ꡞ⊊ᇘ\ue80e仙읔צּ㚑挙ﶺ", (-1) - TextUtils.indexOf((CharSequence) "", '0')).intern());
                        sb2.append(iM7106);
                        k.m7397(m5124("\udae5\udab7悺蚄晼榁￩鑕䜲稉갢㯴遻㶩즐ᵤ", ViewConfiguration.getTouchSlop() >> 8).intern(), sb2.toString());
                        if (iM7106 == 403 || e.m5102(e.this) >= e.m5103(e.this)) {
                            return;
                        }
                        int i12 = f398 + 47;
                        f399 = i12 % 128;
                        if (i12 % 2 == 0) {
                            m5123(e.this.m5119());
                        } else {
                            m5123(e.this.m5119());
                            int i13 = 83 / 0;
                        }
                    }

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private void m5123(int i11) {
                        synchronized (e.this) {
                            try {
                                if (e.m5101(e.this) != null) {
                                    t.m7587(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ap.e.5.2
                                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                                        /* JADX INFO: renamed from: ｋ */
                                        public final void mo4866() {
                                            AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                            e.this.mo5089(context, arVar, false);
                                        }
                                    }, i11);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static String m5122(String str, int i11) {
                        String str2;
                        Object charArray = str;
                        if (str != null) {
                            charArray = str.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (f.f2026) {
                            try {
                                f.f2028 = i11;
                                char[] cArr2 = new char[cArr.length];
                                f.f2027 = 0;
                                while (true) {
                                    int i12 = f.f2027;
                                    if (i12 < cArr.length) {
                                        cArr2[i12] = (char) (((long) (cArr[i12] ^ (f.f2028 * i12))) ^ f400);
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
                });
                return;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.ap
        /* JADX INFO: renamed from: ｋ */
        public final String mo5084(String str) {
            f365 = (f364 + 97) % 128;
            aw awVarM5104 = m5104(str);
            if (awVarM5104 != null) {
                int i10 = f364 + 111;
                f365 = i10 % 128;
                if (i10 % 2 != 0) {
                    String strM5245 = awVarM5104.m5245();
                    f365 = (f364 + 85) % 128;
                    return strM5245;
                }
                awVarM5104.m5245();
                throw null;
            }
            f365 = (f364 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
            return null;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static void m5112(JSONObject jSONObject, long j10) {
            f365 = (f364 + 95) % 128;
            if (jSONObject.has(m5106("\u000b\u0007\u008e", (ViewConfiguration.getEdgeSlop() >> 16) + 3, (byte) (27 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24))).intern())) {
                f364 = (f365 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                try {
                    jSONObject.put(m5106("\u000b\u0007\u008e", TextUtils.getOffsetBefore("", 0) + 3, (byte) (27 - (ViewConfiguration.getKeyRepeatDelay() >> 16))).intern(), jSONObject.optLong(m5106("\u000b\u0007\u008e", 3 - View.MeasureSpec.makeMeasureSpec(0, 0), (byte) (26 - ExpandableListView.getPackedPositionChild(0L))).intern()) + (j10 / 2));
                    return;
                } catch (JSONException unused) {
                }
            }
            int i10 = f364 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final void m5120(long j10) {
            jc jcVar;
            int iResolveSizeAndState;
            int iRed;
            int i10 = f364;
            f365 = (i10 + 15) % 128;
            if (!(!this.f370)) {
                return;
            }
            int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
            f365 = i11 % 128;
            if (i11 % 2 == 0) {
                jcVar = this.f388;
                iResolveSizeAndState = 51 - View.resolveSizeAndState(0, 1, 1);
                iRed = 110 << Color.red(0);
            } else {
                jcVar = this.f388;
                iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 37;
                iRed = 113 - Color.red(0);
            }
            jcVar.m7191(m5106("\u000b\u0017\n\u0001\u0010\r\u0000\u001a\u0011\u0003\u0010\u0006\t\u0012\r\u000b\u0006\u0001\u0000\t\u0017\u0011\u001b\u0007\u0000\u000e\f\u0006\u0014\n\u0002\u0001\u000b\u0007\r\u0000á", iResolveSizeAndState, (byte) iRed).intern(), String.valueOf(j10));
            this.f370 = true;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m5106(String str, int i10, byte b10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f363;
                    char c10 = f362;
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

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static void m5111(JSONObject jSONObject) {
            int mode;
            int packedPositionGroup;
            int i10 = f364 + 11;
            f365 = i10 % 128;
            if (i10 % 2 == 0) {
                mode = 36 >> View.MeasureSpec.getMode(1);
                packedPositionGroup = 111 - ExpandableListView.getPackedPositionGroup(0L);
            } else {
                mode = 6 - View.MeasureSpec.getMode(0);
                packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 64;
            }
            kb.m7438(jSONObject, jSONObject.optJSONObject(m5106("\u0007\u0006\u000e\u0006\u0007\u000b", mode, (byte) packedPositionGroup).intern()));
            int i11 = f365 + 45;
            f364 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 40 / 0;
            }
        }
    }

    /* synthetic */ ap(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized ap m5057() {
        try {
            if (f359 == null) {
                f359 = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f359;
    }

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public abstract List mo5058();

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public abstract boolean mo5059();

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public abstract boolean mo5060();

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public abstract long mo5061();

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public abstract int mo5062();

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public abstract int mo5063();

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public abstract int mo5064();

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public abstract void mo5065();

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public abstract String mo5066();

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public abstract JSONObject mo5067();

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public abstract au mo5068();

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public abstract String mo5069();

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public abstract as mo5070();

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public abstract aq mo5071();

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public abstract ao mo5072();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public abstract boolean mo5073();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public abstract double mo5074();

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public abstract boolean mo5075();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public abstract int mo5076();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public abstract double mo5077();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public abstract Map<String, aw> mo5078();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public abstract void mo5079(av avVar);

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public abstract void mo5080(JSONObject jSONObject);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract void mo5081(av avVar);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo5082();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo5083(String str, String str2);

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public abstract String mo5084(String str);

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public abstract void mo5085(Context context, ix ixVar, an anVar, d dVar, boolean z10);

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public abstract boolean mo5086();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract void mo5087(av avVar);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public abstract boolean mo5088();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract void mo5089(Context context, ar arVar, boolean z10);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract void mo5090(iv ivVar);

    private ap() {
    }
}
