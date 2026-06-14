package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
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
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.i.az;
import com.ironsource.adqualitysdk.sdk.i.bb.AnonymousClass1;
import com.ironsource.adqualitysdk.sdk.i.bb.AnonymousClass5;
import com.ironsource.adqualitysdk.sdk.i.jd;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class at {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static int f430 = 0;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static char f431 = 22148;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static int f432 = 1;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    private static char f433 = 60539;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static char f434 = 25700;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static long f435 = 4348547212786249822L;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f436 = 46300;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private ISAdQualityInitListener f437;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private bc f438;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private iv f439;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private bb f442;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String f443;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private boolean f448 = false;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private List<cn> f449 = new ArrayList();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<gl> f446 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, JSONObject> f447 = new HashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, String> f445 = new HashMap();

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private dc f440 = new dc();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private ds f444 = ds.m6684();

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private Map<String, aw> f441 = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.at$1, reason: invalid class name */
    final class AnonymousClass1 extends it {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private /* synthetic */ String f450;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private /* synthetic */ List f451;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        final /* synthetic */ Runnable f452;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        final /* synthetic */ Map f453;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private /* synthetic */ String f454;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        final /* synthetic */ Context f456;

        AnonymousClass1(String str, Context context, String str2, List list, Map map, Runnable runnable) {
            this.f454 = str;
            this.f456 = context;
            this.f450 = str2;
            this.f451 = list;
            this.f453 = map;
            this.f452 = runnable;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            if (ap.m5057().mo5083(this.f454, at.m5160(at.this))) {
                at.m5208(at.this, this.f456, this.f450, this.f454, this.f451, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.3
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        if (at.m5159(at.this)) {
                            t.m7578(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.3.3
                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    at.m5209(at.this, anonymousClass1.f456, anonymousClass1.f453, anonymousClass1.f452);
                                }
                            }, ap.m5057().mo5062());
                        }
                    }
                });
                return;
            }
            JSONObject jSONObject = new JSONObject();
            at.m5185(at.this, this.f454, jSONObject);
            at.m5157(at.this).put(this.f454, jSONObject);
            t.m7578(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.1.4
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    at.m5209(at.this, anonymousClass1.f456, anonymousClass1.f453, anonymousClass1.f452);
                }
            }, ap.m5057().mo5062());
        }
    }

    public at(iv ivVar, af afVar, String str, bb bbVar, ISAdQualityInitListener iSAdQualityInitListener) {
        this.f439 = ivVar;
        bc bcVar = new bc(t.m7583(), afVar);
        this.f438 = bcVar;
        jz.m7381(bcVar);
        this.f438.m5389(new in() { // from class: com.ironsource.adqualitysdk.sdk.i.at.3

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f510 = 0;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f512 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char[] f509 = {54384, 4752, 22931, 32973, 53222, 13826, 32051, 42058};

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static long f511 = -6492756290972367132L;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m5227(int i10, char c10, int i11) {
                String str2;
                synchronized (d.f1646) {
                    try {
                        char[] cArr = new char[i11];
                        d.f1647 = 0;
                        while (true) {
                            int i12 = d.f1647;
                            if (i12 < i11) {
                                cArr[i12] = (char) ((((long) f509[i10 + i12]) ^ (((long) i12) * f511)) ^ ((long) c10));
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

            @Override // com.ironsource.adqualitysdk.sdk.i.in
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final JSONObject mo5228(String str2, JSONObject jSONObject) {
                if (!str2.equals(m5227(ViewConfiguration.getTouchSlop() >> 8, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 54275), View.getDefaultSize(0, 0) + 8).intern())) {
                    f510 = (f512 + 37) % 128;
                    return null;
                }
                JSONObject jSONObjectM5217 = at.this.m5217();
                int i10 = f510 + 85;
                f512 = i10 % 128;
                if (i10 % 2 != 0) {
                    return jSONObjectM5217;
                }
                throw null;
            }
        });
        this.f443 = str;
        this.f442 = bbVar;
        this.f437 = iSAdQualityInitListener;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private synchronized void m5153() {
        if (this.f442.m5368()) {
            m5213().adQualitySdkInitSuccess();
            return;
        }
        f430 = (f432 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        m5213().adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, m5197("뀟辡콨ຓ丗趈쵯೧䰦诒쭞ૂ䫺訾즢ज़䢚蠍쟽ܯ䛡虖엂Ս䔳蒮쐴Θ䌘芒숴Ǽ䅟胆쀈1徽鼽\udedcḟ嶉鵼\udcf4ᱢ寞鬑\udacd᪵婮馱\ud911ᢂ堇", 16267 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        int i10 = f432 + 71;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 23 / 0;
        }
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private synchronized boolean m5154() {
        boolean zMo5060;
        try {
            int i10 = f432 + 93;
            f430 = i10 % 128;
            if (i10 % 2 != 0) {
                zMo5060 = ap.m5057().mo5060();
                int i11 = 75 / 0;
            } else {
                zMo5060 = ap.m5057().mo5060();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zMo5060;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (m5154() != false) goto L19;
     */
    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean m5155() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.ironsource.adqualitysdk.sdk.i.ap r0 = com.ironsource.adqualitysdk.sdk.i.ap.m5057()     // Catch: java.lang.Throwable -> L25
            boolean r0 = r0.mo5059()     // Catch: java.lang.Throwable -> L25
            r1 = 0
            if (r0 == 0) goto L40
            int r0 = com.ironsource.adqualitysdk.sdk.i.at.f430     // Catch: java.lang.Throwable -> L25
            int r0 = r0 + 19
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f432 = r2     // Catch: java.lang.Throwable -> L25
            int r0 = r0 % 2
            r2 = 1
            if (r0 != 0) goto L27
            boolean r0 = r4.m5154()     // Catch: java.lang.Throwable -> L25
            r3 = 15
            int r3 = r3 / r1
            if (r0 == 0) goto L40
            goto L2e
        L23:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L25
        L25:
            r0 = move-exception
            goto L42
        L27:
            boolean r0 = r4.m5154()     // Catch: java.lang.Throwable -> L25
            if (r0 == r2) goto L2e
            goto L40
        L2e:
            int r0 = com.ironsource.adqualitysdk.sdk.i.at.f432     // Catch: java.lang.Throwable -> L25
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f430 = r1     // Catch: java.lang.Throwable -> L25
            int r0 = r0 % 2
            if (r0 != 0) goto L3c
            monitor-exit(r4)
            return r2
        L3c:
            r0 = 0
            throw r0     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L25
        L40:
            monitor-exit(r4)
            return r1
        L42:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L25
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.at.m5155():boolean");
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    static /* synthetic */ Map m5157(at atVar) {
        f430 = (f432 + 89) % 128;
        Map<String, JSONObject> mapM5164 = atVar.m5164();
        f432 = (f430 + 13) % 128;
        return mapM5164;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ boolean m5159(at atVar) {
        f432 = (f430 + 73) % 128;
        boolean zM5154 = atVar.m5154();
        int i10 = f432 + 109;
        f430 = i10 % 128;
        if (i10 % 2 == 0) {
            return zM5154;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ String m5160(at atVar) {
        int i10 = f432;
        f430 = (i10 + 91) % 128;
        String str = atVar.f443;
        int i11 = i10 + 67;
        f430 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ List m5163(at atVar) {
        int i10 = f430 + 21;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        List<gl> listM5156 = atVar.m5156();
        if (i11 == 0) {
            int i12 = 80 / 0;
        }
        f430 = (f432 + 89) % 128;
        return listM5156;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ void m5165(at atVar) {
        int i10 = f430 + 71;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5182();
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Map m5167(at atVar) {
        int i10 = f432 + 65;
        f430 = i10 % 128;
        int i11 = i10 % 2;
        Map<String, String> mapM5161 = atVar.m5161();
        if (i11 != 0) {
            int i12 = 65 / 0;
        }
        return mapM5161;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m5179(at atVar) {
        f432 = (f430 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        List<cn> listM5158 = atVar.m5158();
        int i10 = f432 + 37;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 57 / 0;
        }
        return listM5158;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ ds m5188(at atVar, ds dsVar) {
        int i10 = f430;
        f432 = (i10 + 103) % 128;
        atVar.f444 = dsVar;
        f432 = (i10 + 77) % 128;
        return dsVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ bb m5196(at atVar) {
        int i10 = (f430 + 5) % 128;
        f432 = i10;
        bb bbVar = atVar.f442;
        f430 = (i10 + 13) % 128;
        return bbVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ cn m5203(at atVar, Context context, String str, bg bgVar) {
        f430 = (f432 + 71) % 128;
        cn cnVarM5187 = atVar.m5187(context, str, bgVar);
        f432 = (f430 + 37) % 128;
        return cnVarM5187;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private synchronized List<gl> m5156() {
        List<gl> list;
        int i10 = f432;
        int i11 = i10 + 11;
        f430 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        list = this.f446;
        f430 = (i10 + 7) % 128;
        return list;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private synchronized List<cn> m5158() {
        int i10 = f432 + 85;
        int i11 = i10 % 128;
        f430 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        List<cn> list = this.f449;
        int i12 = i11 + 27;
        f432 = i12 % 128;
        if (i12 % 2 != 0) {
            return list;
        }
        int i13 = 94 / 0;
        return list;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private synchronized Map<String, String> m5161() {
        Map<String, String> map;
        int i10 = f430;
        map = this.f445;
        f432 = (i10 + 103) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private List<cn> m5162() {
        int i10 = f432 + 47;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (this.f449 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.f449);
        int i11 = f430 + 61;
        f432 = i11 % 128;
        if (i11 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private synchronized Map<String, JSONObject> m5164() {
        int i10 = f430;
        Map<String, JSONObject> map = this.f447;
        int i11 = i10 + 97;
        f432 = i11 % 128;
        if (i11 % 2 != 0) {
            return map;
        }
        int i12 = 94 / 0;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m5168(at atVar, cn cnVar) {
        int i10 = f432 + 41;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            m5181(cnVar);
            throw null;
        }
        JSONObject jSONObjectM5181 = m5181(cnVar);
        int i11 = f432 + 29;
        f430 = i11 % 128;
        if (i11 % 2 == 0) {
            return jSONObjectM5181;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m5180(at atVar, List list) {
        int i10 = f432;
        f430 = (i10 + 5) % 128;
        atVar.f449 = list;
        int i11 = i10 + 53;
        f430 = i11 % 128;
        if (i11 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ List m5190(at atVar) {
        int i10 = f432 + 99;
        f430 = i10 % 128;
        int i11 = i10 % 2;
        List<cn> listM5162 = atVar.m5162();
        if (i11 != 0) {
            int i12 = 94 / 0;
        }
        return listM5162;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5201(at atVar, Context context) {
        int i10 = f430 + 35;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5183(context);
        if (i11 == 0) {
            throw null;
        }
        f432 = (f430 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Map m5204(at atVar, Map map) {
        int i10 = f430 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        int i11 = i10 % 128;
        f432 = i11;
        int i12 = i10 % 2;
        atVar.f441 = map;
        if (i12 == 0) {
            throw null;
        }
        int i13 = i11 + 103;
        f430 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 15 / 0;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5174(at atVar, Context context, String str, String str2, List list, it itVar) {
        int i10 = f430 + 43;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5191(context, str, str2, (List<gl>) list, itVar);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5185(at atVar, String str, JSONObject jSONObject) {
        int i10 = f430 + 19;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5186(str, jSONObject);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5192(at atVar, Context context, String str, String str2, gl glVar, cn cnVar, boolean z10, bg bgVar, it itVar) {
        int i10 = f430 + 111;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5171(context, str, str2, glVar, cnVar, z10, bgVar, itVar);
        if (i11 == 0) {
            int i12 = 95 / 0;
        }
        f432 = (f430 + 11) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m5202(at atVar, String str) {
        int i10 = f430 + 65;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        boolean zM5195 = atVar.m5195(str);
        if (i11 == 0) {
            int i12 = 27 / 0;
        }
        return zM5195;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5206(at atVar) {
        f432 = (f430 + 109) % 128;
        atVar.m5153();
        int i10 = f432 + 27;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 89 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m5193(at atVar, Context context, List list, List list2, it itVar) {
        f430 = (f432 + 103) % 128;
        atVar.m5205(context, (List<gl>) list, (List<String>) list2, itVar);
        f430 = (f432 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5207(at atVar, Context context, String str, String str2, gl glVar, it itVar) {
        int i10 = f432 + 51;
        f430 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5172(context, str, str2, glVar, itVar);
        if (i11 != 0) {
            throw null;
        }
        f432 = (f430 + 65) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5214(ISAdQualityAdListener iSAdQualityAdListener) {
        int i10 = f430 + 89;
        f432 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f438.m5385(iSAdQualityAdListener);
        } else {
            this.f438.m5385(iSAdQualityAdListener);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized void m5216(final Context context, final Runnable runnable) {
        try {
            if (!this.f448) {
                String strIntern = m5197("뀟곃觽\ue6c0쏛⃯ᷡ童埯듌醠躦", 7416 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m5189("噆錫噆錫噆錫噆錫噆錫噆錫噆錫\udd46并\ue15f纕칕≱읝霎┌踡沝\uf8e3캤\ue9dfྟ羄⯯ꭲ蟾텹믢颕", 36 - TextUtils.getCapsMode("", 0, 0)).intern());
                sb2.append(IronSourceAdQuality.getSDKVersion());
                sb2.append(m5189("㛆\ua631噆錫噆錫噆錫噆錫噆錫噆錫뎍柕", 14 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
                k.m7394(strIntern, sb2.toString());
                it itVar = new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.10
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.10.1
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                runnable.run();
                            }
                        });
                        at.m5201(at.this, context);
                    }
                };
                if (!(!m5155())) {
                    int i10 = f430 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
                    f432 = i10 % 128;
                    if (i10 % 2 == 0) {
                        m5199(context, itVar);
                        throw null;
                    }
                    m5199(context, itVar);
                } else {
                    m5170(context, itVar);
                    f430 = (f432 + 95) % 128;
                }
                this.f448 = true;
                return;
            }
            t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.14
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    runnable.run();
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final JSONObject m5219() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator it = new HashSet(m5161().keySet()).iterator();
            while (it.hasNext()) {
                int i10 = f432 + 99;
                f430 = i10 % 128;
                if (i10 % 2 == 0) {
                    String str = (String) it.next();
                    jSONObject2.put(str, m5161().get(str));
                } else {
                    String str2 = (String) it.next();
                    jSONObject2.put(str2, m5161().get(str2));
                    throw null;
                }
            }
            jSONObject.put(m5189("絆耹綘粮", 4 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), jSONObject2);
            f432 = (f430 + 1) % 128;
        } catch (JSONException e10) {
            k.m7410(m5189("䎩艾й\uf5bcᎊ侟䏡㽾蹢⊶♣\ue5d3녎\ue2d5絆耹", 16 - (Process.myPid() >> 22)).intern(), m5197("뀛뾋꽢黄躰︽\uedd5\uddab촂㳨Ⲷᰔப筆欓嫹䩀먬ꦃ饏褽\uf89f\ue824\ud83a임㝣⛇ᚱ٩", Drawable.resolveOpacity(0, 0) + 4007).intern(), e10);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5170(Context context, it itVar) {
        int i10 = f432 + 37;
        f430 = i10 % 128;
        if (i10 % 2 == 0) {
            m5184(context, ay.m5264(), ay.m5270(), itVar);
            f432 = (f430 + 63) % 128;
        } else {
            m5184(context, ay.m5264(), ay.m5270(), itVar);
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5208(at atVar, Context context, String str, String str2, List list, it itVar) {
        f432 = (f430 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        atVar.m5200(context, str, str2, list, itVar);
        int i10 = f430 + 93;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 70 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject m5217() {
        int i10 = f430 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f432 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                return m5169(m5164());
            }
            m5169(m5164());
            throw null;
        } catch (JSONException e10) {
            k.m7410(m5189("䎩艾й\uf5bcᎊ侟䏡㽾蹢⊶♣\ue5d3녎\ue2d5絆耹", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16).intern(), m5197("뀛썓囒\uea4c緐\uf105Ӆ顃⯂뽀㋆䙌\ud98a济\ue0c3瑁蟀᭔껓≇뗝쥇岔큁揓\uf74bો鹒ᇕꕓ㣏", 29566 - MotionEvent.axisFromString("")).intern(), e10);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5209(at atVar, Context context, Map map, Runnable runnable) {
        f430 = (f432 + 49) % 128;
        atVar.m5173(context, map, runnable);
        int i10 = f432 + 87;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5210(at atVar, cn cnVar, String str) {
        int i10 = f430 + 47;
        f432 = i10 % 128;
        int i11 = i10 % 2;
        atVar.m5175(cnVar, str);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m5211(cn cnVar) {
        int i10 = f432 + 43;
        f430 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5177(cnVar);
        }
        m5177(cnVar);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private void m5191(Context context, String str, String str2, List<gl> list, it itVar) {
        Iterator<gl> it = list.iterator();
        while (it.hasNext()) {
            f430 = (f432 + 77) % 128;
            m5172(context, str, str2, it.next(), itVar);
        }
        int i10 = f430 + 49;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m5212(cn cnVar, String str) {
        f432 = (f430 + 97) % 128;
        boolean zM5194 = m5194(cnVar, str);
        int i10 = f432 + 1;
        f430 = i10 % 128;
        if (i10 % 2 == 0) {
            return zM5194;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m5220() {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.13
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                Iterator it = at.m5190(at.this).iterator();
                while (it.hasNext()) {
                    ((cn) it.next()).m6209();
                }
                at.m5179(at.this).clear();
                at.m5180(at.this, (List) null);
            }
        });
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.bb.2
            AnonymousClass2() {
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                bb.this.f729.clear();
                bb.this.f729 = null;
            }
        });
        this.f442 = null;
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.12
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() throws Exception {
                at.m5188(at.this, (ds) null);
            }
        });
        f430 = (f432 + 35) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0000 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m5173(android.content.Context r10, java.util.Map<java.lang.String, java.util.List<com.ironsource.adqualitysdk.sdk.i.gl>> r11, final java.lang.Runnable r12) {
        /*
            r9 = this;
        L0:
            if (r11 == 0) goto L5e
            int r0 = com.ironsource.adqualitysdk.sdk.i.at.f432
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f430 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L19
            int r0 = r11.size()
            r1 = 40
            int r1 = r1 / 0
            if (r0 <= 0) goto L5e
            goto L1f
        L19:
            int r0 = r11.size()
            if (r0 <= 0) goto L5e
        L1f:
            java.util.Set r0 = r11.keySet()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r11.remove(r5)
            r6 = r0
            java.util.List r6 = (java.util.List) r6
            java.lang.String r3 = m5166(r6)
            if (r3 == 0) goto L0
            com.ironsource.adqualitysdk.sdk.i.bb r0 = r9.f442
            r0.m5369(r3)
            com.ironsource.adqualitysdk.sdk.i.at$1 r0 = new com.ironsource.adqualitysdk.sdk.i.at$1
            r1 = r0
            r2 = r9
            r4 = r10
            r7 = r11
            r8 = r12
            r1.<init>(r3, r4, r5, r6, r7, r8)
            com.ironsource.adqualitysdk.sdk.i.t.m7584(r0)
            boolean r0 = r9.m5154()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == r1) goto L0
            int r10 = com.ironsource.adqualitysdk.sdk.i.at.f430
            int r10 = r10 + 85
            int r10 = r10 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f432 = r10
            return
        L5e:
            com.ironsource.adqualitysdk.sdk.i.at$4 r10 = new com.ironsource.adqualitysdk.sdk.i.at$4
            r10.<init>()
            com.ironsource.adqualitysdk.sdk.i.t.m7586(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.at.m5173(android.content.Context, java.util.Map, java.lang.Runnable):void");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private cn m5187(Context context, String str, bg bgVar) {
        f430 = (f432 + 49) % 128;
        if (str == null) {
            return null;
        }
        cn cnVar = new cn(context, new di(str, this.f444), this.f438, this.f440, bgVar);
        f430 = (f432 + 37) % 128;
        return cnVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5184(final Context context, final gl glVar, final String str, final it itVar) {
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.15
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                final String lowerCase = str.toLowerCase();
                at.m5196(at.this).m5369(lowerCase);
                t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.15.3

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static int f478 = 60;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int f479 = 0;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int f480 = 1;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static String m5221(String str2, int i10, boolean z10, int i11, int i12) {
                        String str3;
                        Object charArray = str2;
                        if (str2 != null) {
                            charArray = str2.toCharArray();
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
                                    cArr2[i14] = (char) (cArr2[i14] - f478);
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
                                str3 = new String(cArr2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str3;
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        String strIntern = m5221("�\uffff\b\b\t\uffdd\f\uffff\u0001\ufffb\b\ufffb\uffe7\f\t\u000e", AndroidCharacter.getMirror('0') - ' ', true, 7 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 163 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m5221("\u0004ﾽ\u0000\f\u000b\u000b\u0002\u0000\u0011\f\u000fﾽ￦\u000b\u0006\u0011\u0006\ufffe\t\u0006\u0017\u0006\u000b", (ViewConfiguration.getLongPressTimeout() >> 16) + 23, false, 12 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.lastIndexOf("", '0') + 160).intern());
                        sb2.append(lowerCase);
                        k.m7402(strIntern, sb2.toString());
                        try {
                            AnonymousClass15 anonymousClass15 = AnonymousClass15.this;
                            at.m5207(at.this, context, str, lowerCase, glVar, itVar);
                            f480 = (f479 + 35) % 128;
                        } catch (Throwable th) {
                            t.m7582(at.m5196(at.this).new AnonymousClass5(lowerCase, az.d.f629));
                            at.m5167(at.this).put(str, jz.m7386(th).toString());
                            String strIntern2 = m5221("�\uffff\b\b\t\uffdd\f\uffff\u0001\ufffb\b\ufffb\uffe7\f\t\u000e", View.resolveSizeAndState(0, 0, 0) + 16, true, 6 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), View.resolveSizeAndState(0, 0, 0) + 162).intern();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(m5221("￤\uffbf\u0011\u000e\u0013\u0002\u0004\r\r\u000e\u0002\uffbf\u0006\r\b\u0013\u0000\u0004\u0011\u0002\uffbf\u0011\u000e\u0011\u0011", (ViewConfiguration.getPressedStateDuration() >> 16) + 25, true, 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 156).intern());
                            sb3.append(lowerCase);
                            jz.m7389(strIntern2, sb3.toString(), th, true, true, true);
                        }
                    }
                });
            }
        });
        int i10 = f432 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m5205(final Context context, final List<gl> list, final List<String> list2, final it itVar) {
        f432 = (f430 + 73) % 128;
        if (list.isEmpty()) {
            return;
        }
        gl glVarRemove = list.remove(0);
        String strRemove = list2.remove(0);
        if (!list.isEmpty()) {
            it itVar2 = new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.11
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    t.m7587(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.11.4
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                            at.m5193(at.this, context, list, list2, itVar);
                        }
                    }, ap.m5057().mo5062());
                }
            };
            f432 = (f430 + 21) % 128;
            itVar = itVar2;
        }
        m5184(context, glVarRemove, strRemove, itVar);
        f430 = (f432 + 51) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5183(final Context context) {
        int i10 = f432 + 99;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            m5154();
            throw null;
        }
        if (!m5154()) {
            t.m7587(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.20
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.20.5
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            at.m5206(at.this);
                        }
                    });
                }
            }, ap.m5057().mo5064());
        }
        final Map<String, List<gl>> mapM5272 = ay.m5272();
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                at.m5204(at.this, ap.m5057().mo5078());
                at.m5209(at.this, context, mapM5272, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18.3
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        if (at.m5159(at.this)) {
                            at.m5206(at.this);
                        }
                    }
                });
                ap.m5057().mo5081(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.at.18.4

                    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                    private static int f487 = 1;

                    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                    private static char f488 = 0;

                    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                    private static long f489 = 5601327903439680702L;

                    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                    private static int f490;

                    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                    private static int f491;

                    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                    private static String m5222(String str, char c10, String str2, int i11, String str3) {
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
                                char[] cArr4 = (char[]) cArr.clone();
                                char[] cArr5 = (char[]) cArr2.clone();
                                cArr4[0] = (char) (c10 ^ cArr4[0]);
                                cArr5[2] = (char) (cArr5[2] + ((char) i11));
                                int length = cArr3.length;
                                char[] cArr6 = new char[length];
                                j.f2657 = 0;
                                while (true) {
                                    int i12 = j.f2657;
                                    if (i12 < length) {
                                        int i13 = (i12 + 2) % 4;
                                        int i14 = (i12 + 3) % 4;
                                        int i15 = cArr4[i12 % 4] * 32718;
                                        char c11 = cArr5[i13];
                                        char c12 = (char) ((i15 + c11) % 65535);
                                        j.f2656 = c12;
                                        cArr5[i14] = (char) (((cArr4[i14] * 32718) + c11) / 65535);
                                        cArr4[i14] = c12;
                                        int i16 = j.f2657;
                                        cArr6[i16] = (char) (((((long) (c12 ^ cArr3[i16])) ^ f489) ^ ((long) f490)) ^ ((long) f488));
                                        j.f2657 = i16 + 1;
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

                    @Override // com.ironsource.adqualitysdk.sdk.i.av
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4907() {
                        f491 = (f487 + 39) % 128;
                        at.m5204(at.this, ap.m5057().mo5078());
                        k.m7402(m5222("Ⲇ箮読셽ꋃȒቯ涑镙攔ⶴ怓抲튅\uf1ec≀", (char) (8106 - TextUtils.getOffsetBefore("", 0)), "璾ጁ\uea0d䶻", ViewConfiguration.getScrollBarSize() >> 8, "\ue9a8ꍍꪗ䘟").intern(), m5222("\ue94b笨䥒善\uf4a0邽怊㉠ᇝ쏻눢\uf6c0姈䴢䆉崒穚뀘\uf378㾎\uf26b볒▞첡ḓ硪컨眔鋐삝븷ꨌ", (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 60465), "璾ጁ\uea0d䶻", ViewConfiguration.getDoubleTapTimeout() >> 16, "ꌮ㹾ク䫬").intern());
                        at.m5165(at.this);
                        int i11 = f491 + 19;
                        f487 = i11 % 128;
                        if (i11 % 2 == 0) {
                            throw null;
                        }
                    }
                });
            }
        });
        f430 = (f432 + 9) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.ka.m7418(r4, r3.m6200()) <= 0) goto L16;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m5194(com.ironsource.adqualitysdk.sdk.i.cn r3, java.lang.String r4) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.at.f430
            int r0 = r0 + 105
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f432 = r0
            r0 = 0
            int r1 = android.view.View.resolveSizeAndState(r0, r0, r0)
            int r1 = r1 + 13411
            java.lang.String r2 = "뀛葳\ud8d9ⴵ憞뗴詈"
            java.lang.String r1 = m5197(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L58
            int r1 = com.ironsource.adqualitysdk.sdk.i.at.f432
            int r1 = r1 + 31
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f430 = r1
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L57
            int r1 = com.ironsource.adqualitysdk.sdk.i.at.f432
            int r1 = r1 + 43
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f430 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L4e
            java.lang.String r1 = r3.m6203()
            int r1 = com.ironsource.adqualitysdk.sdk.i.ka.m7418(r4, r1)
            if (r1 < 0) goto L57
            java.lang.String r3 = r3.m6200()
            int r3 = com.ironsource.adqualitysdk.sdk.i.ka.m7418(r4, r3)
            if (r3 > 0) goto L57
            goto L58
        L4e:
            java.lang.String r3 = r3.m6203()
            com.ironsource.adqualitysdk.sdk.i.ka.m7418(r4, r3)
            r3 = 0
            throw r3
        L57:
            return r0
        L58:
            int r3 = com.ironsource.adqualitysdk.sdk.i.at.f432
            int r3 = r3 + 93
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.at.f430 = r3
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.at.m5194(com.ironsource.adqualitysdk.sdk.i.cn, java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m5199(Context context, it itVar) {
        m5205(context, new ArrayList(ay.m5271()), new ArrayList(ay.m5267()), itVar);
        f430 = (f432 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m5200(final Context context, final String str, final String str2, final List<gl> list, final it itVar) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.5

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f516 = 0;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f517 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static long f518 = -2297746208810989878L;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m5229(String str3, int i10) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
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
                                cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f518);
                                f.f2027++;
                            } else {
                                str4 = new String(cArr2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str4;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                String strIntern = m5229("ډꥪ夺\u09c9릓榢ᡤ젌磀⣀\ud8bd譁㬟\ueb2e鯽䮙", 45008 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m5229("ڃ룝穑㷕ｇ뻶灰㏬\uf578듢瘞⦞\ueb46ꪌ氻⾳\ue134ꂦ戫⑅\ue7d1饕墌", 48762 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern());
                sb2.append(str2);
                k.m7402(strIntern, sb2.toString());
                try {
                    at.m5174(at.this, context, str, str2, list, itVar);
                } catch (Throwable th) {
                    if (at.m5196(at.this) != null) {
                        t.m7582(at.m5196(at.this).new AnonymousClass5(str2, az.d.f629));
                    }
                    at.m5167(at.this).put(str, jz.m7386(th).toString());
                    String strIntern2 = m5229("ډꥪ夺\u09c9릓榢ᡤ젌磀⣀\ud8bd譁㬟\ueb2e鯽䮙", 45007 - View.combineMeasuredStates(0, 0)).intern();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m5229("ڏ䛕虢쟢܌䓋萧쑃ׇ䕾苼숌θ䌤茜샊u䆙脎캸อ乏迻콳\u0cd2", 16493 - View.getDefaultSize(0, 0)).intern());
                    sb3.append(str2);
                    jz.m7389(strIntern2, sb3.toString(), th, true, true, true);
                    int i10 = f516 + 105;
                    f517 = i10 % 128;
                    if (i10 % 2 == 0) {
                        throw null;
                    }
                }
            }
        });
        int i10 = f432 + 111;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5166(List<gl> list) {
        if (list != null) {
            int i10 = f432 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f430 = i10 % 128;
            if (i10 % 2 != 0) {
                list.isEmpty();
                throw null;
            }
            if (!list.isEmpty() && list.get(0) != null) {
                int i11 = f432 + 23;
                f430 = i11 % 128;
                return (i11 % 2 != 0 ? list.get(1) : list.get(0)).mo6789();
            }
        }
        f432 = (f430 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static JSONObject m5198(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ii.f2499, str);
            f432 = (f430 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        } catch (JSONException e10) {
            k.m7410(m5189("䎩艾й\uf5bcᎊ侟䏡㽾蹢⊶♣\ue5d3녎\ue2d5絆耹", 16 - Color.argb(0, 0, 0, 0)).intern(), m5197("뀛鿋\uefe2㾄ྰ忽꽗ｽ켃ἠ漬뻚軤\ude82⻜纴乁鹧\uee0e㸞ั巙귫\ufded췖ᶧ浍뵱赩\udd1cⴣ糉䲞鳳\uec83㲤ౌ", TextUtils.getOffsetAfter("", 0) + 12263).intern(), e10);
        }
        int i10 = f432 + 111;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 19 / 0;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5186(String str, JSONObject jSONObject) {
        t.m7582(this.f442.new AnonymousClass1(str, az.e.f637));
        if (jSONObject != null) {
            int i10 = f430 + 29;
            f432 = i10 % 128;
            try {
                if (i10 % 2 == 0) {
                    jSONObject.put(m5197("뀺堼怯", 59393 >>> (TypedValue.complexToFloat(1) > 0.0f ? 1 : (TypedValue.complexToFloat(1) == 0.0f ? 0 : -1))).intern(), false);
                } else {
                    jSONObject.put(m5197("뀺堼怯", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 59393).intern(), true);
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5175(final cn cnVar, final String str) {
        final String strM6208 = cnVar.m6208();
        t.m7582(this.f442.new AnonymousClass1(strM6208, az.e.f635));
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.2

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f493 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static long f494 = 811077123593991183L;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f495 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f496 = 6;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m5223(String str2, int i10, boolean z10, int i11, int i12) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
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
                            cArr2[i14] = (char) (cArr2[i14] - f496);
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
                        str3 = new String(cArr2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() throws Exception {
                f493 = (f495 + 63) % 128;
                JSONObject jSONObjectM5168 = at.m5168(at.this, cnVar);
                jSONObjectM5168.put(m5223("\ufff7\n", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3, false, (-16777214) - Color.rgb(0, 0, 0), TextUtils.indexOf("", "", 0, 0) + 116).intern(), true);
                at.m5157(at.this).put(cnVar.m6208(), jSONObjectM5168);
                String strM6204 = cnVar.m6204();
                if (m5223("\f\u0002��\ufffe\u0005\ufffb\ufffa", 8 - (ViewConfiguration.getScrollBarSize() >> 8), true, (ViewConfiguration.getTouchSlop() >> 8) + 3, 77 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern().equals(strM6204)) {
                    String strIntern = m5223("\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t\f\uffe7\ufffb\b\ufffb", 16 - TextUtils.getCapsMode("", 0, 0), false, 4 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), KeyEvent.normalizeMetaState(0) + 108).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(cnVar.m6205());
                    sb2.append(m5223("\n\u0014\u0002\u0003\r\u0006\u0005\uffc1\u0004\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013\uffc1\n\u0014\uffc1\u0005", 22 - TextUtils.getOffsetAfter("", 0), false, 7 - TextUtils.indexOf("", "", 0), KeyEvent.keyCodeFromString("") + 101).intern());
                    k.m7402(strIntern, sb2.toString());
                    t.m7582(at.m5196(at.this).new AnonymousClass1(strM6208, az.e.f637));
                } else if (at.m5202(at.this, strM6208)) {
                    String strIntern2 = m5223("\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t\f\uffe7\ufffb\b\ufffb", 16 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), false, TextUtils.getOffsetBefore("", 0) + 3, 108 - View.MeasureSpec.getSize(0)).intern();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(cnVar.m6205());
                    sb3.append(m5223("\u0007\uffc1\u0005\u0006\r\u0003\u0002\u0014\n\u0005\uffc1\u0014\u0002\u0018\uffc1\u0013\u0010\u0015\u0004\u0006\u000f\u000f\u0010\u0004\uffc1\u0013\u0006\u0017\u0013\u0006\u0014\uffc1\u0006\t\u0015\uffc1\u000e\u0010\u0013", View.resolveSize(0, 0) + 39, true, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 26, 101 - Color.alpha(0)).intern());
                    k.m7402(strIntern2, sb3.toString());
                    t.m7582(at.m5196(at.this).new AnonymousClass1(strM6208, az.e.f637));
                    jSONObjectM5168.put(m5223("\u000b\ufffb￼", 3 - View.MeasureSpec.getSize(0), true, 2 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 111 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), true);
                } else if (at.m5212(cnVar, strM6204)) {
                    t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.2.1

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f501 = 1;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static int f502 = 0;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static char f503 = 7199;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static long f504;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static int f505;

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static String m5226(String str2, char c10, String str3, int i10, String str4) {
                            String str5;
                            Object charArray = str4;
                            if (str4 != null) {
                                charArray = str4.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            Object charArray2 = str3;
                            if (str3 != null) {
                                charArray2 = str3.toCharArray();
                            }
                            char[] cArr2 = (char[]) charArray2;
                            Object charArray3 = str2;
                            if (str2 != null) {
                                charArray3 = str2.toCharArray();
                            }
                            char[] cArr3 = (char[]) charArray3;
                            synchronized (j.f2655) {
                                try {
                                    char[] cArr4 = (char[]) cArr.clone();
                                    char[] cArr5 = (char[]) cArr2.clone();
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
                                            cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f504) ^ ((long) f502)) ^ ((long) f503));
                                            j.f2657 = i15 + 1;
                                        } else {
                                            str5 = new String(cArr6);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str5;
                        }

                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            cnVar.m6206();
                            t.m7582(at.m5196(at.this).new AnonymousClass1(strM6208, az.e.f638));
                            String strIntern3 = m5226("悔\ufb0f窀\u2cf5㡮ᜫ\u0e6f◰窎詫ﬣ롴賯\ueaccྒ\ue331", (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 25806), "\u0000\u0000\u0000\u0000", Process.myTid() >> 22, "끀礒컮ꅤ").intern();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(cnVar.m6205());
                            sb4.append(m5226("뜔곊淔櫳윪䁒熃划甬듲鶲쯧ဤ므㫙쏯\ue0cdᅚ萻ꖒ\ufdd8ᄳ൦㕸킃㭖霬犯ỿ栮睂呢\ue9db\udb4f噞", (char) Drawable.resolveOpacity(0, 0), "\u0000\u0000\u0000\u0000", 1679750418 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "ᄂỵ\u0d64婛").intern());
                            k.m7402(strIntern3, sb4.toString());
                            int i10 = f505 + 33;
                            f501 = i10 % 128;
                            if (i10 % 2 == 0) {
                                throw null;
                            }
                        }

                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ﾒ */
                        public final void mo5225(Throwable th) {
                            try {
                                ((JSONObject) at.m5157(at.this).get(cnVar.m6208())).put(m5226("㷯끼ツ氏", (char) (23822 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), "\u0000\u0000\u0000\u0000", ViewConfiguration.getScrollDefaultDelay() >> 16, "\ue3a1\udf57ෳ띝").intern(), false);
                                f501 = (f505 + 59) % 128;
                            } catch (JSONException e10) {
                                k.m7410(m5226("悔\ufb0f窀\u2cf5㡮ᜫ\u0e6f◰窎詫ﬣ롴賯\ueaccྒ\ue331", (char) (25806 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "\u0000\u0000\u0000\u0000", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1, "끀礒컮ꅤ").intern(), m5226("쐑朓퓿웏謍뾥淢ʏ횥䫣줱᷄䡯믤䫅뮆ភ都䕕䌮垻\ua7e2魳ᢥ䁁鐧\uf2e3汯맆露У\uf235囿菦∄뱾虸输䁤䥪⬜\ue2ab喥\ueb6e", (char) (MotionEvent.axisFromString("") + 6386), "\u0000\u0000\u0000\u0000", View.MeasureSpec.getSize(0), "\udf18嫸\uf108┘").intern(), e10);
                            }
                            t.m7582(at.m5196(at.this).new AnonymousClass5(strM6208, az.d.f628));
                            String strIntern3 = m5226("悔\ufb0f窀\u2cf5㡮ᜫ\u0e6f◰窎詫ﬣ롴賯\ueaccྒ\ue331", (char) (25805 - TextUtils.lastIndexOf("", '0', 0, 0)), "\u0000\u0000\u0000\u0000", (Process.getThreadPriority(0) + 20) >> 6, "끀礒컮ꅤ").intern();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(m5226("\u0eed赍\uf887ʇ癋\ud9d3ퟜ\uf7aa홚켜宿剻\u0e66ῲ쿩㢲撝㴴溺", (char) (12532 - TextUtils.getOffsetAfter("", 0)), "\u0000\u0000\u0000\u0000", 1115351567 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "༧竪\uf442ꬰ").intern());
                            sb4.append(cnVar.m6205());
                            sb4.append(m5226("﮸劧㯈㘼맿\ud901攎\u0cd4租쭩", (char) TextUtils.indexOf("", ""), "\u0000\u0000\u0000\u0000", ViewConfiguration.getMinimumFlingVelocity() >> 16, "葟\ude7e쨺꤉").intern());
                            jz.m7389(strIntern3, sb4.toString(), th, true, true, true);
                            String strIntern4 = m5226("埂\ue9a1踜熲핿운ℒ\uf75f畔餻\uee26\udb32", (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "\u0000\u0000\u0000\u0000", View.resolveSize(0, 0), "儸\u192dꗱꡩ").intern();
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(m5226("\udc10⳼쒍⛨諣攀\ud886台㺬⤃䯈⺞䶒ގ徟丿⢆ᦫ맬纂ࢅԽ簬\ud99e傻疰䦬쨎玲郞屨鈖▛仱ꋸ\uf520췖\ud907ᛎ吷텔糩﹌쓾\uefbb랜似凪㈉쀞䭨♵邎", (char) (3060 - ExpandableListView.getPackedPositionGroup(0L)), "\u0000\u0000\u0000\u0000", 349432349 - MotionEvent.axisFromString(""), "Ṽ폪\uf414唋").intern());
                            sb5.append(cnVar.m6205());
                            sb5.append(m5226("\ue586\uef1e㩊䲚㬱Д䡾恅獫쥉ᔄ", (char) View.resolveSizeAndState(0, 0, 0), "\u0000\u0000\u0000\u0000", (-264972592) - View.MeasureSpec.getMode(0), "킿㓖淰喽").intern());
                            k.m7397(strIntern4, sb5.toString());
                            int i10 = f501 + 105;
                            f505 = i10 % 128;
                            if (i10 % 2 != 0) {
                                int i11 = 98 / 0;
                            }
                        }
                    });
                    at.m5179(at.this).add(cnVar);
                } else {
                    jSONObjectM5168.put(m5223("\uffff\u0002\uffff", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 4, true, AndroidCharacter.getMirror('0') - '-', 122 - Color.argb(0, 0, 0, 0)).intern(), false);
                    t.m7582(at.m5196(at.this).new AnonymousClass5(strM6208, az.d.f625));
                    String strIntern3 = m5223("\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t\f\uffe7\ufffb\b\ufffb", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, false, 3 - View.MeasureSpec.makeMeasureSpec(0, 0), 108 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str);
                    sb4.append(m5223("\u0011\u0010\u0013\u0015\u0006\u0005ￍ\uffc1\u001a\u0006\u0015\uffc1\u000f\u0010\u0015\uffc1\u0014\u0016\u0011", KeyEvent.keyCodeFromString("") + 19, false, 11 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 101 - KeyEvent.normalizeMetaState(0)).intern());
                    jz.m7389(strIntern3, sb4.toString(), null, true, true, true);
                    ISAdQualityInitListener iSAdQualityInitListenerM5213 = at.this.m5213();
                    ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET;
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(cnVar.m6205());
                    sb5.append(m5224("\uf42f싱餑偃⺛\ue518뱤諆䄔ᡳ횢괎搳", Color.rgb(0, 0, 0) + 16791213).intern());
                    sb5.append(cnVar.m6204());
                    sb5.append(m5224("\uf42f\u2e6f䁮稴鱅뙍\ue84dȐ\u243e帻瀡ꩌ찐\ue60f᠁㋸哰軤ꃙ\udac1ﳟᚒ䢫抹蓷뺚킍ઙⳓ䝩祮鍶땁\uef43Ş㭀崤眰", ((Process.getThreadPriority(0) + 20) >> 6) + 55817).intern());
                    iSAdQualityInitListenerM5213.adQualitySdkInitFailed(iSAdQualityInitError, sb5.toString());
                    f495 = (f493 + 63) % 128;
                }
                jSONObjectM5168.remove(m5223("\ufff7\n", 2 - View.getDefaultSize(0, 0), false, 2 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE).intern());
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            public final void mo5225(Throwable th) {
                t.m7582(at.m5196(at.this).new AnonymousClass5(strM6208, az.d.f622));
                String strIntern = m5223("\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t\f\uffe7\ufffb\b\ufffb", (ViewConfiguration.getLongPressTimeout() >> 16) + 16, false, 4 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 107 - TextUtils.lastIndexOf("", '0', 0, 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m5224("\uf44a띺牳㵵\uf861묌晌⅐\uec5e꽄樠ᔣ퀷錽帗ᤏ쐑蜟䉑෩죬诲㛻\uf1cb별翔㫖\ue5c0ꃫ", 17159 - Color.blue(0)).intern());
                sb2.append(strM6208);
                jz.m7389(strIntern, sb2.toString(), th, true, true, true);
                int i10 = f493 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
                f495 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m5224(String str2, int i10) {
                String str3;
                Object charArray = str2;
                if (str2 != null) {
                    charArray = str2.toCharArray();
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
                                cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f494);
                                f.f2027++;
                            } else {
                                str3 = new String(cArr2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str3;
            }
        });
        int i10 = f430 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 11 / 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean m5195(String str) {
        if (!this.f441.containsKey(str) || (!this.f441.get(str).m5246(this.f443))) {
            return false;
        }
        int i10 = f430 + 1;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 28 / 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5197(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f435);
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
    public final void m5218(String str, List<Object> list) {
        Iterator<cn> it;
        int i10 = f430 + 15;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            it = m5162().iterator();
            int i11 = 60 / 0;
        } else {
            it = m5162().iterator();
        }
        while (!(!it.hasNext())) {
            it.next().m6210(str, list);
            f432 = (f430 + 29) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static JSONObject m5181(cn cnVar) {
        f430 = (f432 + 97) % 128;
        JSONObject jSONObjectM5198 = m5198(cnVar.m6204());
        try {
            jSONObjectM5198.put(ii.f2498, cnVar.m6207());
        } catch (JSONException e10) {
            k.m7410(m5189("䎩艾й\uf5bcᎊ侟䏡㽾蹢⊶♣\ue5d3녎\ue2d5絆耹", 16 - Drawable.resolveOpacity(0, 0)).intern(), m5197("뀛鿋\uefe2㾄ྰ忽꽗ｽ켃ἠ漬뻚軤\ude82⻜纴乁鹧\uee0e㸞ั巙귫\ufded췖ᶧ浍뵱赩\udd1cⴣ糉䲞鳳\uec83㲤ౌ", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 12263).intern(), e10);
        }
        int i10 = f430 + 17;
        f432 = i10 % 128;
        if (i10 % 2 != 0) {
            return jSONObjectM5198;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5172(final Context context, final String str, final String str2, final gl glVar, final it itVar) {
        f430 = (f432 + 53) % 128;
        jd.b bVarM6810 = glVar.m6810();
        if (bVarM6810 == null) {
            t.m7586(itVar);
            return;
        }
        final bg bgVarMo6787 = glVar.mo6787();
        m5176(str2, bgVarMo6787);
        t.m7582(this.f442.new AnonymousClass1(str2, az.e.f636));
        final String strM7117 = this.f439.m7117(bVarM6810, new ip() { // from class: com.ironsource.adqualitysdk.sdk.i.at.6
            @Override // com.ironsource.adqualitysdk.sdk.i.ip
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo5230(String str3) {
                at.m5192(at.this, context, str, str2, glVar, at.m5203(at.this, context, str3, bgVarMo6787), false, bgVarMo6787, itVar);
            }
        });
        t.m7587(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.9
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                cn cnVarM5203 = at.m5203(at.this, context, strM7117, bgVarMo6787);
                if (cnVarM5203 != null) {
                    at.m5192(at.this, context, str, str2, glVar, cnVarM5203, true, bgVarMo6787, itVar);
                } else {
                    t.m7586(itVar);
                }
            }
        }, m5178(bVarM6810));
        int i10 = f430 + 81;
        f432 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 41 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private void m5182() {
        ArrayList<cn> arrayList = new ArrayList();
        f432 = (f430 + 109) % 128;
        for (cn cnVar : m5162()) {
            if (m5195(cnVar.m6208())) {
                arrayList.add(cnVar);
            }
            f430 = (f432 + 67) % 128;
        }
        for (final cn cnVar2 : arrayList) {
            String strIntern = m5189("䎩艾й\uf5bcᎊ侟䏡㽾蹢⊶♣\ue5d3녎\ue2d5絆耹", (ViewConfiguration.getFadingEdgeLength() >> 16) + 16).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m5197("뀚籶⢯퓼脸䵷禱◷툱鸷", View.MeasureSpec.getSize(0) + 52289).intern());
            sb2.append(cnVar2.m6205());
            sb2.append(m5189("\u0dfe⌔뼨\u2066繎\ued1a컇襵╽ⲻ", 10 - View.MeasureSpec.getSize(0)).intern());
            k.m7394(strIntern, sb2.toString());
            String strM6208 = cnVar2.m6208();
            m5186(strM6208, m5164().get(strM6208));
            t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.7
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    cnVar2.m6209();
                }
            });
            m5158().remove(cnVar2);
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5189(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f431)) ^ ((c11 >>> 5) + f433)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f434) ^ ((c12 + i12) ^ ((c12 << 4) + f436))));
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5171(final Context context, final String str, final String str2, final gl glVar, final cn cnVar, final boolean z10, final bg bgVar, final it itVar) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.8

            /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
            private static int f533 = 1;

            /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
            private static byte[] f534 = {-77, 13, -2, 6, -13, 13, 20, -37, 3, -5, 17, -2, -9, 0, -1, 44, -80, -71, -7, 5, -17, 17, -3, 11, -8, -11, 11, -5, 37, -75, -82, 3, -5, 17, -2, -9, 0, -1, 12, 67, -69, -15, 5, 2, 8, -13, 82, -85, -59, -1, -3, 5, 2, -2, 59, -84, -59, -1, -3, 5, -17, 15, -1, 62};

            /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
            private static int f535 = 0;

            /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
            private static int f536 = 271213007;

            /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
            private static short[] f537 = null;

            /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
            private static int f538 = 93;

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f539 = -139928913;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m5231(int i10, short s10, int i11, byte b10, int i12) {
                String string;
                synchronized (o.f2973) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        int i13 = f538;
                        int i14 = i12 + i13;
                        int i15 = i14 == -1 ? 1 : 0;
                        if (i15 != 0) {
                            byte[] bArr = f534;
                            i14 = bArr != null ? (byte) (bArr[f539 + i10] + i13) : (short) (f537[f539 + i10] + i13);
                        }
                        if (i14 > 0) {
                            o.f2975 = ((i10 + i14) - 2) + f539 + i15;
                            o.f2977 = b10;
                            char c10 = (char) (i11 + f536);
                            o.f2976 = c10;
                            sb2.append(c10);
                            o.f2978 = o.f2976;
                            o.f2974 = 1;
                            while (o.f2974 < i14) {
                                byte[] bArr2 = f534;
                                if (bArr2 != null) {
                                    int i16 = o.f2975;
                                    o.f2975 = i16 - 1;
                                    o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                } else {
                                    short[] sArr = f537;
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

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                String strIntern;
                int i10 = f535 + 35;
                f533 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 65 / 0;
                    if (cnVar == null) {
                        return;
                    }
                } else if (cnVar == null) {
                    return;
                }
                if (at.m5163(at.this).contains(glVar)) {
                    return;
                }
                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.bb.3

                    /* JADX INFO: renamed from: ﻛ */
                    private /* synthetic */ boolean f734;

                    /* JADX INFO: renamed from: ｋ */
                    private /* synthetic */ String f735;

                    /* JADX INFO: renamed from: ﾒ */
                    private /* synthetic */ cn f737;

                    AnonymousClass3(String str3, cn cnVar2, boolean z11) {
                        str = str3;
                        cnVar = cnVar2;
                        z = z11;
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        az azVarM5364 = bb.m5364(bb.this, str);
                        if (azVarM5364 != null) {
                            azVarM5364.m5283(cnVar);
                        }
                    }
                });
                if (!cnVar.m6198()) {
                    f535 = (f533 + 21) % 128;
                    it itVar2 = itVar;
                    if (itVar2 != null) {
                        t.m7586(itVar2);
                        f533 = (f535 + 3) % 128;
                    }
                }
                if (!at.m5211(cnVar)) {
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.at.8.4

                        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                        private static int f549 = 1;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static int f550 = 0;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static int f551 = 92;

                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            f549 = (f550 + 103) % 128;
                            if (at.m5167(at.this).containsKey(cnVar.m6208())) {
                                return;
                            }
                            t.m7582(at.m5196(at.this).new AnonymousClass5(cnVar.m6208(), az.d.f627));
                            AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                            JSONObject jSONObjectM5168 = at.m5168(at.this, cnVar);
                            try {
                                jSONObjectM5168.put(m5232("\b\ufff3\u0005", 3 - (ViewConfiguration.getJumpTapTimeout() >> 16), true, 2 - View.MeasureSpec.getMode(0), 202 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), false);
                            } catch (JSONException unused) {
                            }
                            at.m5157(at.this).put(cnVar.m6208(), jSONObjectM5168);
                            String strM5367 = at.m5196(at.this).m5367(cnVar.m6208());
                            at.m5167(at.this).put(cnVar.m6208(), strM5367);
                            ISAdQualityInitListener iSAdQualityInitListenerM5213 = at.this.m5213();
                            ISAdQualityInitError iSAdQualityInitError = ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cnVar.m6205());
                            sb2.append(m5232("\u000e\u0014\u0013ￅￅ\u0018\t\u0010ￅ\u001b\n\u0017\u0018", (ViewConfiguration.getEdgeSlop() >> 16) + 13, false, Gravity.getAbsoluteGravity(0, 0) + 4, 183 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern());
                            sb2.append(cnVar.m6204());
                            sb2.append(m5232("\r\u0002\uffc1\u0014\u0005\f\uffc1\u0017\u0006\u0013\u0014\n\u0010\u000f\uffc1\uffc1\u0013\u0006\u0012\u0016\n\u0013\u0006\u0014\uffc1\ufff4\u0010\u0010\u000e", 30 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), false, (ViewConfiguration.getPressedStateDuration() >> 16) + 15, (ViewConfiguration.getLongPressTimeout() >> 16) + 187).intern());
                            sb2.append(cnVar.m6202());
                            sb2.append(m5232("\u001b\t\u0016ￄ\u0013\u0016ￄ\u0012\t", 9 - Color.red(0), false, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3, 184 - (Process.myTid() >> 22)).intern());
                            iSAdQualityInitListenerM5213.adQualitySdkInitFailed(iSAdQualityInitError, sb2.toString());
                            jz.m7389(m5232("\ufffb\u0001\uffff\f\uffdd\t\b\b\uffff�\u000e\t\f\uffe7\ufffb\b", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, false, 4 - TextUtils.getOffsetBefore("", 0), 195 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), strM5367, null, true, true, true);
                            f550 = (f549 + 25) % 128;
                        }

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static String m5232(String str3, int i12, boolean z11, int i13, int i14) {
                            String str4;
                            Object charArray = str3;
                            if (str3 != null) {
                                charArray = str3.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (b.f640) {
                                try {
                                    char[] cArr2 = new char[i12];
                                    b.f641 = 0;
                                    while (true) {
                                        int i15 = b.f641;
                                        if (i15 >= i12) {
                                            break;
                                        }
                                        b.f643 = cArr[i15];
                                        cArr2[b.f641] = (char) (b.f643 + i14);
                                        int i16 = b.f641;
                                        cArr2[i16] = (char) (cArr2[i16] - f551);
                                        b.f641 = i16 + 1;
                                    }
                                    if (i13 > 0) {
                                        b.f642 = i13;
                                        char[] cArr3 = new char[i12];
                                        System.arraycopy(cArr2, 0, cArr3, 0, i12);
                                        int i17 = b.f642;
                                        System.arraycopy(cArr3, 0, cArr2, i12 - i17, i17);
                                        int i18 = b.f642;
                                        System.arraycopy(cArr3, i18, cArr2, 0, i12 - i18);
                                    }
                                    if (z11) {
                                        char[] cArr4 = new char[i12];
                                        b.f641 = 0;
                                        while (true) {
                                            int i19 = b.f641;
                                            if (i19 >= i12) {
                                                break;
                                            }
                                            cArr4[i19] = cArr2[(i12 - i19) - 1];
                                            b.f641 = i19 + 1;
                                        }
                                        cArr2 = cArr4;
                                    }
                                    str4 = new String(cArr2);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str4;
                        }
                    });
                    return;
                }
                String strIntern2 = m5231(139928913 - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) (TextUtils.lastIndexOf("", '0') + 1), (-271212940) - (Process.myPid() >> 22), (byte) View.combineMeasuredStates(0, 0), (-94) - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m5231(139928929 - TextUtils.getOffsetAfter("", 0), (short) KeyEvent.keyCodeFromString(""), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 271212935, (byte) TextUtils.getTrimmedLength(""), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 95).intern());
                sb2.append(str);
                sb2.append(m5231((ViewConfiguration.getWindowTouchSlop() >> 8) + 139928942, (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), (-271212975) - KeyEvent.normalizeMetaState(0), (byte) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 94).intern());
                if (z10) {
                    strIntern = m5231(139928960 - TextUtils.indexOf("", "", 0, 0), (short) (ViewConfiguration.getEdgeSlop() >> 16), (-271212968) - TextUtils.indexOf((CharSequence) "", '0'), (byte) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (-94) - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern();
                } else {
                    strIntern = m5231(TextUtils.indexOf((CharSequence) "", '0') + 139928969, (short) KeyEvent.getDeadChar(0, 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 271212967, (byte) (Color.rgb(0, 0, 0) + 16777216), View.combineMeasuredStates(0, 0) - 94).intern();
                    f533 = (f535 + 71) % 128;
                }
                sb2.append(strIntern);
                co.m6211(strIntern2, sb2.toString());
                bgVar.m5403();
                if (cnVar.m6198()) {
                    int i12 = f535 + 19;
                    f533 = i12 % 128;
                    if (i12 % 2 == 0) {
                        throw null;
                    }
                    it itVar3 = itVar;
                    if (itVar3 != null) {
                        t.m7586(itVar3);
                    }
                }
                if (!s.m7541().m7568()) {
                    at.m5210(at.this, cnVar, str);
                    if (at.m5202(at.this, cnVar.m6208())) {
                        return;
                    }
                    at.m5163(at.this).add(glVar);
                }
            }
        });
        f432 = (f430 + 33) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m5177(cn cnVar) {
        f430 = (f432 + 93) % 128;
        String strM6202 = cnVar.m6202();
        if (strM6202 == null) {
            return true;
        }
        f432 = (f430 + 7) % 128;
        return ka.m7418(IronSourceAdQuality.getSDKVersion(), strM6202) >= 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m5176(String str, bg bgVar) {
        int i10 = f432 + 19;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 31 / 0;
            if (bgVar == null) {
                return;
            }
        } else if (bgVar == null) {
            return;
        }
        m5164().put(str, m5198(bgVar.m5410()));
        f432 = (f430 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private long m5178(jd.b bVar) {
        f430 = (f432 + 51) % 128;
        if (ap.m5057().mo5086()) {
            return 2000L;
        }
        if (bVar == null || this.f439.m7118(bVar)) {
            return 0L;
        }
        int i10 = f432 + 53;
        f430 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 71 / 0;
        }
        return 2000L;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static JSONObject m5169(Map<String, JSONObject> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator it = new HashSet(map.keySet()).iterator();
        int i10 = f432 + 51;
        while (true) {
            f430 = i10 % 128;
            if (it.hasNext()) {
                f432 = (f430 + 61) % 128;
                String str = (String) it.next();
                jSONObject2.put(str.toLowerCase(), map.get(str));
                i10 = f432 + 5;
            } else {
                jSONObject.put(m5197("뀨嵔櫂硆", 60793 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), jSONObject2);
                return jSONObject;
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5215(String str) {
        m5218(str, new ArrayList());
        f430 = (f432 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized ISAdQualityInitListener m5213() {
        ISAdQualityInitListener iSAdQualityInitListener;
        try {
            int i10 = f432;
            int i11 = i10 + 17;
            f430 = i11 % 128;
            if (i11 % 2 != 0) {
                iSAdQualityInitListener = this.f437;
                int i12 = 55 / 0;
            } else {
                iSAdQualityInitListener = this.f437;
            }
            f430 = (i10 + 53) % 128;
        } catch (Throwable th) {
            throw th;
        }
        return iSAdQualityInitListener;
    }
}
