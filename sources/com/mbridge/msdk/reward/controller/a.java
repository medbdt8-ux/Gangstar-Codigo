package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static String f44205b0 = "";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static String f44206c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static ConcurrentHashMap<String, Integer> f44207d0 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f44208e0 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static ConcurrentHashMap<String, i> f44209f0 = new ConcurrentHashMap<>();
    private Queue<Integer> I;
    private String J;
    private CopyOnWriteArrayList<CampaignEx> S;
    private List<CampaignEx> T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f44210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.reward.adapter.c f44212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.c f44213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.a f44214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile InterVideoOutListener f44215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile h f44216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f44217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f44218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBridgeIds f44219i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    g f44220j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f44221k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile String f44222l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f44223m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f44228r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f44229s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f44234x;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f44224n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f44226p = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f44230t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f44231u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f44232v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f44233w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f44235y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f44236z = "";
    private String A = "";
    private ArrayList<Integer> B = new ArrayList<>(7);
    private boolean C = false;
    private final Object D = new Object();
    public boolean E = false;
    int F = 25;
    int G = 1;
    private List<CampaignEx> H = new ArrayList();
    private com.mbridge.msdk.foundation.db.g K = null;
    private volatile boolean L = true;
    private volatile boolean M = false;
    private volatile boolean N = false;
    private volatile boolean O = false;
    private volatile boolean P = false;
    private volatile boolean Q = false;
    private volatile boolean R = false;
    volatile boolean U = false;
    volatile boolean V = false;
    volatile boolean W = false;
    volatile boolean X = false;
    volatile boolean Y = false;
    private JSONArray Z = new JSONArray();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f44211a0 = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f44225o = new com.mbridge.msdk.reward.controller.b(this);

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$a, reason: collision with other inner class name */
    class C0538a implements com.mbridge.msdk.videocommon.net.c {
        C0538a() {
        }

        @Override // com.mbridge.msdk.videocommon.net.c
        public void a(String str) {
        }

        @Override // com.mbridge.msdk.videocommon.net.c
        public void onFailed(String str) {
        }
    }

    class c implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f44257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f44259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f44260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f44261e;

        c(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, boolean z10, int i10) {
            this.f44258b = campaignEx;
            this.f44259c = copyOnWriteArrayList;
            this.f44260d = z10;
            this.f44261e = i10;
            this.f44257a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String unitId = bVar == null ? "" : bVar.j().getUnitId();
            a aVar = a.this;
            aVar.c(unitId, (List<CampaignEx>) aVar.T);
            if (bVar != null) {
                bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (this.f44257a == null) {
                this.f44257a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f44257a.b(this.f44259c);
            this.f44257a.a(bVar);
            if (!this.f44260d && a.this.f44216f != null) {
                if (a.this.X) {
                    return;
                }
                a.this.X = true;
                a.this.f44216f.b(bVar, this.f44257a);
                return;
            }
            if (this.f44261e != 1 || a.this.X || a.this.f44216f == null) {
                return;
            }
            a.this.X = true;
            a.this.f44216f.b(bVar, this.f44257a);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.K == null) {
                    a.this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d());
                }
                com.mbridge.msdk.foundation.db.h hVarA = com.mbridge.msdk.foundation.db.h.a(a.this.K);
                if (hVarA != null) {
                    hVarA.b(a.this.f44218h);
                }
            } catch (Throwable unused) {
                q0.b("RewardVideoController", "can't find DailyPlayCapDao");
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.mbridge.msdk.reward.adapter.c f44276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f44278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f44279d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f44280e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f44281f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f44282g;

        public f(com.mbridge.msdk.reward.adapter.c cVar, int i10, boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar2) {
            this.f44276a = cVar;
            this.f44277b = i10;
            this.f44278c = z10;
            if (cVar != null) {
                cVar.c(false);
            }
            this.f44281f = str;
            this.f44282g = cVar2;
        }

        public void a() {
            this.f44279d = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f44279d) {
                return;
            }
            com.mbridge.msdk.reward.adapter.c cVar = this.f44276a;
            if (cVar != null) {
                cVar.c(true);
            }
            q0.b("RewardVideoController", "adSource=" + this.f44277b + " CommonCancelTimeTask mIsDevCall：" + this.f44278c);
            a.this.a(com.mbridge.msdk.foundation.error.a.a(880023, "v3 is timeout"), this.f44282g);
        }

        public void a(int i10) {
            this.f44280e = i10;
        }
    }

    public class g implements com.mbridge.msdk.reward.adapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.reward.adapter.c f44284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f44285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f f44286c;

        public g(com.mbridge.msdk.reward.adapter.c cVar, boolean z10) {
            this.f44284a = cVar;
            this.f44285b = z10;
        }

        public void a(f fVar) {
            this.f44286c = fVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f44286c;
            if (fVar != null) {
                fVar.a();
                a.this.f44225o.removeCallbacks(this.f44286c);
            }
            if (a.this.f44216f != null) {
                a.this.f44216f.a(a.this.f44222l, a.this.f44218h, cVar);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f44286c;
            if (fVar != null) {
                fVar.a();
                a.this.f44225o.removeCallbacks(this.f44286c);
            }
            a.this.a(list);
            if (a.this.f44216f != null) {
                if (list != null && list.size() == 1) {
                    CampaignEx campaignEx = list.get(0);
                    if (!com.mbridge.msdk.foundation.same.c.a(a.this.f44210a, campaignEx) && campaignEx.getFilterAdsVideoCallState() == 0) {
                        if (a.this.f44211a0 <= 1) {
                            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load exception second");
                            if (cVar != null) {
                                cVar.a(bVarA);
                                cVar.b(true);
                            }
                            a.this.f44216f.a(bVarA, cVar);
                            return;
                        }
                        a.m(a.this);
                        return;
                    }
                }
                a.this.f44216f.c(a.this.f44222l, a.this.f44218h, cVar);
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            f fVar = this.f44286c;
            if (fVar != null) {
                fVar.a();
                a.this.f44225o.removeCallbacks(this.f44286c);
            }
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f44284a;
            if (cVar2 != null) {
                cVar2.a((com.mbridge.msdk.reward.adapter.a) null);
                this.f44284a = null;
            }
            a.this.a(list);
            if (a.this.f44216f != null) {
                a.this.f44216f.a(bVar, cVar);
            }
        }
    }

    public final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<InterVideoOutListener> f44288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile AtomicInteger f44289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f44290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f44292e;

        /* synthetic */ h(a aVar, InterVideoOutListener interVideoOutListener, Handler handler, String str, C0538a c0538a) {
            this(interVideoOutListener, handler, str);
        }

        public void c(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.f44290c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f44289b.get() == 2 || this.f44290c == null) {
                return;
            }
            a.m(a.this);
            this.f44289b.set(2);
            if (a.this.O) {
                return;
            }
            a.this.O = true;
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar.b(a.this.H);
            a.this.a("2000048", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putString("metrics_data_lrid", cVar.t());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f44290c.sendMessage(messageObtain);
            }
        }

        public void d(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            Handler handler = this.f44290c;
            if (handler != null) {
                handler.removeMessages(1001002);
            }
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f44289b.get() == 2 || this.f44290c == null) {
                return;
            }
            if (this.f44289b.get() == 1) {
                this.f44289b.set(3);
            }
            if (a.this.O) {
                return;
            }
            a.this.O = true;
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar.a(true);
            cVar.b(a.this.H);
            a.this.a("2000048", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putSerializable("metrics_data_lrid", cVar.t());
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.f44290c.sendMessage(messageObtain);
            }
            if (a.this.P) {
                this.f44289b.set(2);
            }
        }

        private h(InterVideoOutListener interVideoOutListener, Handler handler, String str) {
            this.f44288a = new WeakReference<>(interVideoOutListener);
            this.f44289b = new AtomicInteger(0);
            this.f44290c = handler;
            this.f44291d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f44290c == null || a.this.N) {
                return;
            }
            a.this.N = true;
            a.this.a("2000127", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, true);
                if (cVar != null) {
                    bundle.putString("metrics_data_lrid", cVar.t());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                this.f44290c.sendMessage(messageObtain);
                if (s0.a().a("l_s_i_l_v_s", false)) {
                    d(str, str2, cVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a() {
            return this.f44289b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i10) {
            this.f44289b.set(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if ((this.f44289b.get() != 1 && this.f44289b.get() != 3) || this.f44290c == null || a.this.N) {
                return;
            }
            a.this.N = true;
            a.this.a("2000127", cVar, interVideoOutListener);
            if (interVideoOutListener != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                bundle.putBoolean(MBridgeConstans.PROPERTIES_IS_CACHED_CAMPAIGN, false);
                if (cVar != null) {
                    bundle.putString("metrics_data_lrid", cVar.t());
                }
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 17;
                this.f44290c.sendMessage(messageObtain);
                if (s0.a().a("l_s_i_l_v_s", false)) {
                    c(str, str2, cVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            a.this.a("2000047", cVar, weakReference != null ? weakReference.get() : null);
            if (this.f44290c != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                if (cVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", cVar.t());
                    messageObtain.setData(bundle);
                }
                this.f44290c.sendMessage(messageObtain);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(com.mbridge.msdk.foundation.error.b r12, com.mbridge.msdk.foundation.same.report.metrics.c r13) {
            /*
                Method dump skipped, instruction units count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.h.a(com.mbridge.msdk.foundation.error.b, com.mbridge.msdk.foundation.same.report.metrics.c):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            String strL;
            WeakReference<InterVideoOutListener> weakReference = this.f44288a;
            InterVideoOutListener interVideoOutListener = weakReference != null ? weakReference.get() : null;
            if (this.f44289b.get() == 2 || this.f44290c == null) {
                return;
            }
            a.this.Q = true;
            if (bVar != null) {
                strL = bVar.l();
            } else {
                strL = "";
            }
            if (strL.contains("resource load timeout")) {
                a.this.P = true;
            }
            if (a.this.Q && a.this.P && !a.this.O) {
                this.f44289b.set(2);
                if (interVideoOutListener != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = strL;
                    messageObtain.what = 16;
                    if (cVar != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("metrics_data_lrid", cVar.t());
                        messageObtain.setData(bundle);
                    }
                    this.f44290c.sendMessage(messageObtain);
                }
                if (cVar == null) {
                    cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                cVar.a(true);
                a.this.a("2000047", cVar, interVideoOutListener);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.f44289b.set(2);
            b(str, cVar);
        }

        public void a(boolean z10) {
            this.f44292e = z10;
        }
    }

    public final class i extends com.mbridge.msdk.video.bt.module.orglistener.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f44294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Handler f44295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f44296e;

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$i$a, reason: collision with other inner class name */
        class RunnableC0545a implements Runnable {
            RunnableC0545a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f44294c != null) {
                    i.this.f44294c.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, a.this.f44230t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, a.this.f44218h, true, 1));
                }
            }
        }

        /* synthetic */ i(a aVar, a aVar2, Handler handler, C0538a c0538a) {
            this(aVar2, handler);
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void b(String str, String str2) {
            try {
                a aVar = this.f44294c;
                if (aVar == null || aVar.f44215e == null) {
                    return;
                }
                try {
                    this.f44294c.f44215e.onVideoComplete(a.this.f44219i);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e10.getMessage());
                    }
                }
                this.f44296e = 5;
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e11.getMessage());
                }
            }
        }

        public void e() {
            a.this.B.clear();
            this.f44294c = null;
        }

        private i(a aVar, Handler handler) {
            this.f44296e = 0;
            this.f44294c = aVar;
            this.f44295d = handler;
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.E = false;
            try {
                com.mbridge.msdk.reward.candidate.a aVar = new com.mbridge.msdk.reward.candidate.a(a.this.f44218h, a.this.f44230t);
                a aVar2 = this.f44294c;
                aVar.a(cVar.t(), (aVar2 == null || aVar2.f44212b == null) ? "" : this.f44294c.f44212b.H, 3, a.f44205b0);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e10.getMessage());
                }
            }
            try {
                a aVar3 = this.f44294c;
                if (aVar3 != null) {
                    aVar3.C = true;
                    if (this.f44294c.f44212b != null) {
                        this.f44294c.f44212b.H = "";
                    }
                    this.f44294c.q();
                    if (a.this.f44231u) {
                        a.this.a();
                    }
                    a aVar4 = a.this;
                    aVar4.a("2000130", cVar, aVar4.f44215e, "");
                    b();
                    if (this.f44294c.f44215e != null) {
                        this.f44294c.f44215e.onAdShow(a.this.f44219i);
                        this.f44296e = 2;
                    }
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z10, com.mbridge.msdk.videocommon.entity.c cVar2) {
            try {
                a aVar = this.f44294c;
                if (aVar != null && aVar.f44215e != null) {
                    if (cVar2 == null) {
                        cVar2 = com.mbridge.msdk.videocommon.entity.c.a(this.f44294c.f44223m);
                    }
                    if (a.this.f44231u) {
                        a.this.a();
                        a.this.v();
                        com.mbridge.msdk.foundation.same.buffer.b.d(a.this.f44218h, a.this.m());
                    }
                    this.f44294c.f44215e.onAdClose(a.this.f44219i, new RewardInfo(z10, cVar2.c(), String.valueOf(cVar2.a())));
                    this.f44296e = 7;
                    this.f44294c.C = false;
                    e();
                }
                com.mbridge.msdk.foundation.same.report.metrics.d.b().b("2000152", cVar, null);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
            try {
                a aVar = a.this;
                aVar.E = false;
                if (this.f44294c != null) {
                    if (aVar.f44231u) {
                        a.this.a();
                    }
                    this.f44294c.C = false;
                    a.this.a("2000131", cVar, this.f44294c.f44215e, str);
                    a();
                    if (this.f44294c.f44215e != null) {
                        try {
                            this.f44294c.f44215e.onShowFail(cVar, a.this.f44219i, str);
                        } catch (Exception e10) {
                            if (MBridgeConstans.DEBUG) {
                                q0.b("RewardVideoController", e10.getMessage());
                            }
                        }
                        this.f44296e = 4;
                    }
                }
            } catch (Exception e11) {
                this.f44296e = 0;
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e11.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(boolean z10, String str, String str2) {
            try {
                a aVar = this.f44294c;
                if (aVar == null || aVar.f44215e == null) {
                    return;
                }
                if (a.this.f44231u) {
                    a.this.a();
                }
                this.f44294c.C = false;
                try {
                    this.f44294c.f44215e.onVideoAdClicked(z10, a.this.f44219i);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e10.getMessage());
                    }
                }
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e11.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(boolean z10, int i10) {
            try {
                a aVar = this.f44294c;
                if (aVar != null && aVar.f44215e != null) {
                    try {
                        this.f44294c.f44215e.onAdCloseWithIVReward(a.this.f44219i, new RewardInfo(z10, i10));
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardVideoController", e10.getMessage());
                        }
                    }
                }
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e11.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(String str, String str2) {
            try {
                a aVar = this.f44294c;
                if (aVar == null || aVar.f44215e == null) {
                    return;
                }
                try {
                    this.f44294c.f44215e.onEndcardShow(a.this.f44219i);
                    com.mbridge.msdk.foundation.feedback.b.b().a(str2 + "_2", 2);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e10.getMessage());
                    }
                }
                this.f44296e = 6;
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e11.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.orglistener.b, com.mbridge.msdk.video.bt.module.orglistener.h
        public void a(int i10, String str, String str2) {
            this.f44296e = i10;
            a aVar = this.f44294c;
            if (aVar == null || aVar.f44231u || this.f44294c.f44230t || this.f44294c.f44213c == null || !this.f44294c.f44213c.a(this.f44296e) || this.f44294c.f44216f == null || this.f44294c.f44216f.a() == 1 || this.f44294c.f44216f.a() == 3 || a.this.B.contains(Integer.valueOf(this.f44296e))) {
                return;
            }
            a.this.B.add(Integer.valueOf(this.f44296e));
            int iF = this.f44294c.f44213c.f() * 1000;
            if (this.f44296e == 4) {
                iF = 3000;
            }
            Handler handler = this.f44295d;
            if (handler != null) {
                handler.removeMessages(1001001);
                this.f44295d.sendEmptyMessageDelayed(1001001, iF);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0545a(), iF);
            }
        }
    }

    public class j {
        public j() {
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.f44211a0++;
            a aVar = a.this;
            aVar.b(aVar.f44234x, str, cVar);
        }
    }

    static /* synthetic */ int m(a aVar) {
        int i10 = aVar.f44211a0;
        aVar.f44211a0 = i10 - 1;
        return i10;
    }

    private void w() {
        com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f44210a)).b(this.f44218h);
    }

    private void x() {
        try {
            List<CampaignEx> listC = com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f44210a)).c(this.f44218h);
            if (listC == null || listC.size() <= 0) {
                return;
            }
            for (CampaignEx campaignEx : listC) {
                if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                    com.mbridge.msdk.videocommon.a.b(campaignEx.getAdType(), campaignEx);
                } else {
                    com.mbridge.msdk.videocommon.a.e(this.f44218h + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl());
                    if (campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j())) {
                        com.mbridge.msdk.videocommon.a.e(this.f44218h + "_" + campaignEx.getId() + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().j());
                    }
                }
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    public void f(boolean z10) {
        this.f44235y = z10;
    }

    public MBridgeIds g() {
        return this.f44219i;
    }

    public List<CampaignEx> h() {
        return this.T;
    }

    public CopyOnWriteArrayList<CampaignEx> i() {
        return this.S;
    }

    public String j() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f44212b;
        return cVar != null ? cVar.g() : "";
    }

    public h k() {
        return this.f44216f;
    }

    public String l() {
        return this.f44222l;
    }

    public String m() {
        com.mbridge.msdk.reward.adapter.c cVar = this.f44212b;
        return cVar != null ? cVar.a(this.C) : "";
    }

    public com.mbridge.msdk.reward.adapter.c n() {
        return this.f44212b;
    }

    public InterVideoOutListener o() {
        return this.f44215e;
    }

    public String p() {
        return this.f44218h;
    }

    public void q() {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e());
    }

    public boolean r() {
        return this.f44231u;
    }

    public boolean s() {
        return this.f44234x;
    }

    public boolean t() {
        return this.f44230t;
    }

    public boolean u() {
        return (this.f44215e == null || this.f44216f == null) ? false : true;
    }

    public void v() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.C || (concurrentHashMap = f44208e0) == null || concurrentHashMap.containsKey(m())) {
            return;
        }
        f44208e0.remove(m());
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c b(boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        String strA;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
        try {
            b(z10);
            if (TextUtils.isEmpty(str)) {
                strA = SameMD5.getMD5(v0.d());
            } else {
                strA = a(str);
            }
            this.A = strA;
            cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(strA);
            if (cVar2 == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(strA, cVar);
                    cVar.d(true);
                    cVar2 = cVar;
                } catch (Exception e10) {
                    e = e10;
                }
            }
            cVar2.i(strA);
            cVar2.n(this.f44218h);
            if (eVar != null) {
                if (eVar.a("adtp")) {
                    cVar2.a(Integer.parseInt((String) eVar.b("adtp")));
                }
                if (eVar.a(CampaignEx.JSON_KEY_HB)) {
                    String str2 = (String) eVar.b(CampaignEx.JSON_KEY_HB);
                    cVar2.h(str2);
                    if (str2.equals("1")) {
                        cVar2.g(str);
                    }
                }
            }
            cVar2.f(z10 ? "2" : "1");
            if (!z10) {
                return cVar2;
            }
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000123", cVar2);
            return cVar2;
        } catch (Exception e11) {
            e = e11;
            cVar = cVar2;
        }
        if (MBridgeConstans.DEBUG) {
            q0.b("RewardVideoController", e.getMessage());
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() <= 0 || this.O) {
                    return;
                }
                com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d())).b(list, str);
            } catch (Throwable th) {
                q0.b("RewardVideoController", th.getMessage());
            }
        }
    }

    private void f() {
        com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(this.f44210a, this.f44222l, this.f44218h);
        this.f44212b = cVar;
        cVar.d(this.f44230t);
        this.f44212b.e(this.f44231u);
        if (this.f44230t) {
            this.f44212b.a(this.f44227q, this.f44228r, this.f44229s);
        }
        this.f44212b.a(this.f44213c);
    }

    public void d(boolean z10) {
        this.f44230t = z10;
        if (z10) {
            this.f44226p = com.mbridge.msdk.foundation.same.a.X;
        } else {
            this.f44226p = com.mbridge.msdk.foundation.same.a.W;
        }
    }

    public void e(boolean z10) {
        this.f44231u = z10;
    }

    class d implements b.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f44263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f44265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f44266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f44267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f44268f;

        d(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar, boolean z10, int i10) {
            this.f44264b = campaignEx;
            this.f44265c = copyOnWriteArrayList;
            this.f44266d = cVar;
            this.f44267e = z10;
            this.f44268f = i10;
            this.f44263a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, String str3, String str4) {
            a.this.V = true;
            if (!a.this.U || a.this.W || a.this.f44225o == null) {
                return;
            }
            a.this.W = true;
            a.this.f44225o.post(new RunnableC0543a(str3, str, str2));
        }

        @Override // com.mbridge.msdk.reward.adapter.b.n
        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            String unitId;
            if (bVar != null) {
                unitId = bVar.j().getUnitId();
                bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
            } else {
                unitId = "";
            }
            a aVar = a.this;
            aVar.c(unitId, (List<CampaignEx>) aVar.T);
            if (this.f44263a == null) {
                this.f44263a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f44263a.a(bVar);
            this.f44263a.b(this.f44265c);
            a.this.V = false;
            if (a.this.f44216f == null || a.this.X) {
                return;
            }
            a.this.X = true;
            a.this.f44216f.b(bVar, this.f44263a);
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$d$a, reason: collision with other inner class name */
        class RunnableC0543a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f44270a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f44271b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44272c;

            RunnableC0543a(String str, String str2, String str3) {
                this.f44270a = str;
                this.f44271b = str2;
                this.f44272c = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b bVarB = com.mbridge.msdk.reward.adapter.b.b();
                boolean z10 = a.this.f44235y;
                Handler handler = a.this.f44225o;
                boolean z11 = a.this.f44230t;
                boolean z12 = a.this.f44231u;
                String str = this.f44270a;
                String requestIdNotice = d.this.f44264b.getRequestIdNotice();
                String str2 = this.f44271b;
                String str3 = this.f44272c;
                String cMPTEntryUrl = d.this.f44264b.getCMPTEntryUrl();
                int i10 = a.this.f44226p;
                d dVar = d.this;
                bVarB.a(z10, handler, z11, z12, str, requestIdNotice, str2, str3, cMPTEntryUrl, i10, dVar.f44264b, dVar.f44265c, H5DownLoadManager.getInstance().getH5ResAddress(d.this.f44264b.getCMPTEntryUrl()), this.f44272c, a.this.f44213c, new C0544a(), true);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$d$a$a, reason: collision with other inner class name */
            class C0544a implements b.o {
                C0544a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0583a c0583a) {
                    d dVar = d.this;
                    com.mbridge.msdk.reward.adapter.c cVar = dVar.f44266d;
                    if (cVar != null && cVar.a(dVar.f44265c, dVar.f44267e, dVar.f44268f)) {
                        if (a.this.f44216f == null || a.this.Y) {
                            return;
                        }
                        a.this.Y = true;
                        q0.a("RewardVideoController", "Cache onVideoLoadSuccess");
                        d dVar2 = d.this;
                        a.this.a(dVar2.f44265c);
                        d dVar3 = d.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = dVar3.f44263a;
                        if (cVar2 != null) {
                            cVar2.b(dVar3.f44265c);
                        }
                        a.this.f44216f.d(str2, str3, d.this.f44263a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                    d dVar4 = d.this;
                    if (dVar4.f44263a == null) {
                        dVar4.f44263a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar5 = d.this;
                    dVar5.f44263a.b(dVar5.f44265c);
                    d.this.f44263a.a(bVarA);
                    a.this.f44216f.b(bVarA, d.this.f44263a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0583a c0583a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0543a runnableC0543a = RunnableC0543a.this;
                    a aVar = a.this;
                    aVar.c(runnableC0543a.f44272c, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    if (bVar != null) {
                        bVar.c("errorCode: 3303 errorMessage: tpl temp preload failed");
                    }
                    d dVar = d.this;
                    if (dVar.f44263a == null) {
                        dVar.f44263a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar2 = d.this;
                    dVar2.f44263a.b(dVar2.f44265c);
                    d.this.f44263a.a(bVar);
                    a.this.f44216f.b(bVar, d.this.f44263a);
                }
            }
        }
    }

    public void e() {
        o0.b();
    }

    private boolean d() {
        if (this.f44212b == null) {
            f();
        }
        com.mbridge.msdk.reward.adapter.c cVar = this.f44212b;
        if (cVar != null) {
            return cVar.b(true);
        }
        return false;
    }

    public void c(String str, String str2) {
        try {
            this.f44210a = com.mbridge.msdk.foundation.controller.c.n().d();
            this.f44218h = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.f44222l = str;
            this.f44219i = new MBridgeIds(this.f44222l, this.f44218h);
            this.f44214d = com.mbridge.msdk.videocommon.setting.b.b().c();
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new com.mbridge.msdk.reward.controller.c(this.f44210a, this.f44218h));
            if (this.K == null) {
                this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d());
            }
        } catch (Throwable th) {
            q0.b("RewardVideoController", th.getMessage(), th);
        }
    }

    public void a(int i10) {
        this.f44226p = i10;
    }

    private void d(String str, String str2) {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.n(this.f44218h);
            cVar.a(this.f44230t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("event_name", str);
            eVar.a("reason", str2);
            cVar.a("m_temp_is_ready_check", eVar);
            com.mbridge.msdk.reward.report.metrics.a.a().a("m_temp_is_ready_check", cVar);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            y0.b(this.f44210a, "MBridge_ConfirmTitle" + this.f44218h, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            y0.b(this.f44210a, "MBridge_ConfirmContent" + this.f44218h, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            y0.b(this.f44210a, "MBridge_CancelText" + this.f44218h, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        y0.b(this.f44210a, "MBridge_ConfirmText" + this.f44218h, str3.trim());
    }

    class b implements b.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.mbridge.msdk.foundation.same.report.metrics.c f44238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f44239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f44240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f44241d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f44242e;

        b(CampaignEx campaignEx, boolean z10, com.mbridge.msdk.reward.adapter.c cVar, int i10) {
            this.f44239b = campaignEx;
            this.f44240c = z10;
            this.f44241d = cVar;
            this.f44242e = i10;
            this.f44238a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            a.this.U = true;
            if (this.f44240c) {
                if (!a.this.V || a.this.W || a.this.f44225o == null) {
                    return;
                }
                a.this.W = true;
                a.this.f44225o.post(new RunnableC0541b(str3, str, str2, copyOnWriteArrayList));
                return;
            }
            for (CampaignEx campaignEx : copyOnWriteArrayList) {
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j()) || campaignEx.getRewardTemplateMode().j().contains(CampaignEx.KEY_IS_CMPT_ENTRY) || a.this.f44225o == null) {
                    com.mbridge.msdk.reward.adapter.c cVar = this.f44241d;
                    if (cVar == null || !cVar.a(copyOnWriteArrayList, this.f44240c, this.f44242e)) {
                        a aVar = a.this;
                        aVar.c(str2, (List<CampaignEx>) aVar.T);
                        if (a.this.f44216f != null && !a.this.X) {
                            a.this.X = true;
                            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            if (this.f44238a == null) {
                                this.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            this.f44238a.b(a.this.S);
                            this.f44238a.a(bVarA);
                            a.this.f44216f.b(bVarA, this.f44238a);
                        }
                    } else if (a.this.f44216f != null && !a.this.Y) {
                        a.this.Y = true;
                        q0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        a.this.a(copyOnWriteArrayList);
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = this.f44238a;
                        if (cVar2 != null) {
                            cVar2.b(copyOnWriteArrayList);
                        }
                        a.this.f44216f.d(str, str2, this.f44238a);
                    }
                } else {
                    a.this.f44225o.post(new RunnableC0539a(campaignEx, copyOnWriteArrayList, str, str2, str3));
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$a, reason: collision with other inner class name */
        class RunnableC0539a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f44244a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f44245b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44246c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44247d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44248e;

            RunnableC0539a(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, String str2, String str3) {
                this.f44244a = campaignEx;
                this.f44245b = copyOnWriteArrayList;
                this.f44246c = str;
                this.f44247d = str2;
                this.f44248e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b.b().a(a.this.f44235y, a.this.f44225o, a.this.f44230t, a.this.f44231u, null, this.f44244a.getRewardTemplateMode().j(), a.this.f44226p, b.this.f44239b, this.f44245b, H5DownLoadManager.getInstance().getH5ResAddress(this.f44244a.getRewardTemplateMode().j()), this.f44246c, this.f44247d, this.f44248e, this.f44244a.getRequestIdNotice(), a.this.f44213c, new C0540a());
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$a$a, reason: collision with other inner class name */
            class C0540a implements b.o {
                C0540a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0583a c0583a) {
                    RunnableC0539a runnableC0539a = RunnableC0539a.this;
                    b bVar = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar.f44241d;
                    if (cVar != null && cVar.a(runnableC0539a.f44245b, bVar.f44240c, bVar.f44242e)) {
                        if (a.this.f44216f == null || a.this.Y) {
                            return;
                        }
                        a.this.Y = true;
                        RunnableC0539a runnableC0539a2 = RunnableC0539a.this;
                        a.this.a(runnableC0539a2.f44245b);
                        a.this.f44216f.d(str2, str3, b.this.f44238a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                    b bVar2 = b.this;
                    if (bVar2.f44238a == null) {
                        bVar2.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    RunnableC0539a runnableC0539a3 = RunnableC0539a.this;
                    b.this.f44238a.b(runnableC0539a3.f44245b);
                    b.this.f44238a.a(bVarA);
                    a.this.f44216f.b(bVarA, b.this.f44238a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0583a c0583a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0539a runnableC0539a = RunnableC0539a.this;
                    a aVar = a.this;
                    aVar.c(runnableC0539a.f44247d, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    bVar.c("errorCode: 3301 errorMessage: temp preload failed");
                    b bVar2 = b.this;
                    if (bVar2.f44238a == null) {
                        bVar2.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    b bVar3 = b.this;
                    bVar3.f44238a.b(a.this.S);
                    b.this.f44238a.a(bVar);
                    a.this.f44216f.b(bVar, b.this.f44238a);
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$b, reason: collision with other inner class name */
        class RunnableC0541b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f44251a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f44252b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44253c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ CopyOnWriteArrayList f44254d;

            RunnableC0541b(String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.f44251a = str;
                this.f44252b = str2;
                this.f44253c = str3;
                this.f44254d = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.mbridge.msdk.reward.adapter.b.b().a(a.this.f44235y, a.this.f44225o, a.this.f44230t, a.this.f44231u, this.f44251a, b.this.f44239b.getRequestIdNotice(), this.f44252b, this.f44253c, b.this.f44239b.getCMPTEntryUrl(), a.this.f44226p, b.this.f44239b, this.f44254d, H5DownLoadManager.getInstance().getH5ResAddress(b.this.f44239b.getCMPTEntryUrl()), this.f44253c, a.this.f44213c, new C0542a(), true);
            }

            /* JADX INFO: renamed from: com.mbridge.msdk.reward.controller.a$b$b$a, reason: collision with other inner class name */
            class C0542a implements b.o {
                C0542a() {
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, String str4, String str5, a.C0583a c0583a) {
                    RunnableC0541b runnableC0541b = RunnableC0541b.this;
                    b bVar = b.this;
                    com.mbridge.msdk.reward.adapter.c cVar = bVar.f44241d;
                    if (cVar != null && cVar.a(runnableC0541b.f44254d, bVar.f44240c, bVar.f44242e)) {
                        if (a.this.f44216f == null || a.this.Y) {
                            return;
                        }
                        a.this.Y = true;
                        q0.a("RewardVideoController", "Cache onVideoLoadSuccessForCache");
                        RunnableC0541b runnableC0541b2 = RunnableC0541b.this;
                        a.this.a(runnableC0541b2.f44254d);
                        RunnableC0541b runnableC0541b3 = RunnableC0541b.this;
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = b.this.f44238a;
                        if (cVar2 != null) {
                            cVar2.b(runnableC0541b3.f44254d);
                        }
                        a.this.f44216f.d(str2, str3, b.this.f44238a);
                        return;
                    }
                    a aVar = a.this;
                    aVar.c(str3, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3504 errorMessage: tpl temp preload success but isReady false");
                    b bVar2 = b.this;
                    if (bVar2.f44238a == null) {
                        bVar2.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    b.this.f44238a.a(bVarA);
                    RunnableC0541b runnableC0541b4 = RunnableC0541b.this;
                    b.this.f44238a.b(runnableC0541b4.f44254d);
                    a.this.f44216f.b(bVarA, b.this.f44238a);
                }

                @Override // com.mbridge.msdk.reward.adapter.b.o
                public void a(String str, String str2, String str3, a.C0583a c0583a, com.mbridge.msdk.foundation.error.b bVar) {
                    RunnableC0541b runnableC0541b = RunnableC0541b.this;
                    a aVar = a.this;
                    aVar.c(runnableC0541b.f44253c, (List<CampaignEx>) aVar.T);
                    if (a.this.f44216f == null || a.this.X) {
                        return;
                    }
                    a.this.X = true;
                    if (bVar != null) {
                        bVar.c("errorCode: 3302 errorMessage: tpl preload failed");
                    }
                    b bVar2 = b.this;
                    if (bVar2.f44238a == null) {
                        bVar2.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    RunnableC0541b runnableC0541b2 = RunnableC0541b.this;
                    b.this.f44238a.b(runnableC0541b2.f44254d);
                    b.this.f44238a.a(bVar);
                    a.this.f44216f.b(bVar, b.this.f44238a);
                }
            }
        }

        @Override // com.mbridge.msdk.reward.adapter.b.h
        public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
            a.this.U = false;
            a aVar = a.this;
            aVar.c(aVar.f44218h, (List<CampaignEx>) a.this.T);
            if (a.this.f44216f == null || a.this.X) {
                return;
            }
            a.this.X = true;
            if (this.f44238a == null) {
                this.f44238a = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f44238a.b(copyOnWriteArrayList);
            if (bVar != null) {
                bVar.c("errorCode: 3201 errorMessage: campaign resource download failed");
            }
            this.f44238a.a(bVar);
            a.this.f44216f.b(bVar, this.f44238a);
        }
    }

    public boolean c(boolean z10) {
        boolean zA;
        try {
            if (c()) {
                if (!z10) {
                    return false;
                }
                d("is_ready_start", "over cap check error");
                com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 10);
                cVar.a("m_offer_ready", eVar);
                a(false, cVar, (List<CampaignEx>) this.f44212b.h());
                return false;
            }
            if (this.f44231u) {
                try {
                    zA = a(z10);
                } catch (Exception e10) {
                    if (!MBridgeConstans.DEBUG) {
                        return false;
                    }
                    q0.b("RewardVideoController", e10.getMessage());
                    return false;
                }
            } else {
                zA = d();
            }
            return zA;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            q0.b("RewardVideoController", th.getMessage());
            return false;
        }
    }

    public void a(int i10, int i11, int i12) {
        this.f44227q = i10;
        this.f44228r = i11;
        if (i11 == com.mbridge.msdk.foundation.same.a.K) {
            this.f44229s = i12 < 0 ? 5 : i12;
        }
        if (i11 == com.mbridge.msdk.foundation.same.a.J) {
            this.f44229s = i12 < 0 ? 80 : i12;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i10 == com.mbridge.msdk.foundation.same.a.H ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i11 == com.mbridge.msdk.foundation.same.a.J ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i12);
            com.mbridge.msdk.setting.h.b().i(this.f44218h, jSONObject.toString());
        } catch (Exception unused) {
            q0.b("RewardVideoController", "setIVRewardEnable to SP was ERROR");
        }
    }

    private void b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f44216f != null) {
            String strB = com.mbridge.msdk.foundation.error.a.b(880001, "");
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880001, "");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f44216f.a(strB, cVar);
        }
    }

    private boolean c() {
        try {
            if (this.K == null) {
                this.K = com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d());
            }
            com.mbridge.msdk.foundation.db.h hVarA = com.mbridge.msdk.foundation.db.h.a(this.K);
            if (this.f44213c == null) {
                this.f44213c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44218h, this.f44230t);
            }
            int iK = this.f44213c.k();
            if (hVarA != null) {
                if (hVarA.a(this.f44218h, iK)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
            q0.b("RewardVideoController", "cap check error");
        }
        return false;
    }

    public static void a(String str, int i10) {
        try {
            if (f44207d0 == null || !a1.b(str)) {
                return;
            }
            f44207d0.put(str, Integer.valueOf(i10));
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    private CopyOnWriteArrayList<CampaignEx> b(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    int vcn = 1;
                    for (CampaignEx campaignEx : list) {
                        if (campaignEx != null) {
                            if (campaignEx.getVcn() > vcn) {
                                vcn = campaignEx.getVcn();
                            }
                            if (campaignEx.getTokenRule() == 1) {
                                String requestId = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId)) {
                                    if (linkedHashMap.containsKey(requestId)) {
                                        List list2 = (List) linkedHashMap.get(requestId);
                                        if (list2 != null) {
                                            list2.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(campaignEx);
                                        linkedHashMap.put(requestId, arrayList);
                                    }
                                }
                            } else {
                                String requestId2 = campaignEx.getRequestId();
                                if (!TextUtils.isEmpty(requestId2)) {
                                    if (linkedHashMap2.containsKey(requestId2)) {
                                        List list3 = (List) linkedHashMap2.get(requestId2);
                                        if (list3 != null) {
                                            list3.add(campaignEx);
                                        }
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(campaignEx);
                                        linkedHashMap2.put(requestId2, arrayList2);
                                    }
                                }
                            }
                        }
                    }
                    if (linkedHashMap2.size() + linkedHashMap.size() >= vcn && linkedHashMap.size() > 0 && linkedHashMap.entrySet() != null && linkedHashMap.entrySet().iterator() != null && linkedHashMap.entrySet().iterator().next() != null && ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue() != null) {
                        copyOnWriteArrayList.addAll((Collection) ((Map.Entry) linkedHashMap.entrySet().iterator().next()).getValue());
                        com.mbridge.msdk.foundation.same.buffer.b.a(this.f44218h, str, vcn);
                    }
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e10.getMessage());
                }
            }
        }
        return copyOnWriteArrayList;
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = f44208e0) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        f44208e0.put(str, str2);
    }

    public void a() {
        try {
            String str = "";
            MBridgeIds mBridgeIds = this.f44219i;
            if (mBridgeIds != null) {
                if (!this.C) {
                    mBridgeIds.setBidToken("");
                    return;
                }
                String strM = m();
                if (TextUtils.isEmpty(strM)) {
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = f44208e0;
                if (concurrentHashMap != null && concurrentHashMap.containsKey(strM) && !TextUtils.isEmpty(f44208e0.get(strM))) {
                    str = f44208e0.get(strM);
                }
                this.f44219i.setBidToken(str);
            }
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void a(InterVideoOutListener interVideoOutListener) {
        this.f44215e = interVideoOutListener;
        this.f44216f = new h(this, interVideoOutListener, this.f44225o, this.f44218h, null);
    }

    public void a(boolean z10, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        a(z10, "", eVar);
    }

    public void a(boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = b(z10, str, eVar);
        this.f44236z = str;
        if (this.f44216f == null) {
            this.f44216f = new h(this, null, this.f44225o, this.f44218h, null);
        }
        if (this.f44216f != null && this.f44216f.a() == 1) {
            a(z10, cVarB);
            return;
        }
        this.f44211a0 = 1;
        if (this.f44216f != null && this.f44216f.a() == 3) {
            this.L = false;
        } else {
            this.L = true;
            if (this.f44216f != null) {
                this.f44216f.a(1);
            }
        }
        this.f44234x = z10;
        this.f44225o.removeMessages(1001001);
        this.O = false;
        this.N = false;
        this.P = false;
        this.Q = false;
        x();
        w();
        com.mbridge.msdk.reward.adapter.b.b().c();
        try {
            if (TextUtils.isEmpty(str)) {
                if (this.f44230t) {
                    com.mbridge.msdk.timer.b.getInstance().addInterstitialList(this.f44222l, this.f44218h);
                } else {
                    com.mbridge.msdk.timer.b.getInstance().addRewardList(this.f44222l, this.f44218h);
                }
            }
            if (this.f44231u && TextUtils.isEmpty(str)) {
                a(cVarB);
                return;
            }
            if (com.mbridge.msdk.system.a.map == null) {
                b(cVarB);
                return;
            }
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44218h);
            this.f44213c = cVarC;
            if (cVarC == null) {
                this.J = com.mbridge.msdk.foundation.controller.c.n().b();
                com.mbridge.msdk.videocommon.setting.b.b().a(this.J, com.mbridge.msdk.foundation.controller.c.n().c(), this.f44218h, new C0538a());
                this.f44213c = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.n().b(), this.f44218h, this.f44230t);
            }
            if (!TextUtils.isEmpty(this.f44222l)) {
                this.f44213c.f(this.f44222l);
            }
            int iN = this.f44213c.n() * 1000;
            if (this.f44225o != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1001002;
                if (cVarB != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("metrics_data_lrid", cVarB.t());
                    messageObtain.setData(bundle);
                }
                this.f44225o.sendMessageDelayed(messageObtain, iN);
            }
            this.I = this.f44213c.z();
            try {
                a(z10, str, cVarB);
            } catch (Exception e10) {
                if (this.f44216f != null) {
                    com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load exception");
                    if (cVarB != null) {
                        cVarB.a(bVarA);
                        cVarB.b(true);
                    }
                    this.f44216f.a(bVarA, cVarB);
                }
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e10.getMessage());
                }
            }
        } catch (Exception e11) {
            if (this.f44216f != null) {
                com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880001, "");
                if (cVarB != null) {
                    cVarB.a(bVarA2);
                    cVarB.b(true);
                }
                this.f44216f.a(bVarA2, cVarB);
            }
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e11.getMessage());
            }
        }
    }

    private boolean b(String str, String str2) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar = this.f44212b;
            if (cVar == null || !str.equals(cVar.j())) {
                com.mbridge.msdk.reward.adapter.c cVar2 = new com.mbridge.msdk.reward.adapter.c(this.f44210a, this.f44222l, str);
                this.f44212b = cVar2;
                cVar2.d(this.f44230t);
                this.f44212b.e(this.f44231u);
            }
            this.f44212b.a(this.f44226p);
            this.f44212b.a(this.f44213c);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e10.getMessage());
            }
        }
        List<CampaignEx> listB = com.mbridge.msdk.videocommon.cache.a.a().b(str, 1, this.f44231u);
        this.T = com.mbridge.msdk.videocommon.cache.a.a().a(str, 1, this.f44231u);
        if (listB != null && listB.size() > 0) {
            com.mbridge.msdk.videocommon.cache.a.a().a(str, listB, str2);
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.S;
            if (copyOnWriteArrayList == null) {
                this.S = new CopyOnWriteArrayList<>();
            } else {
                copyOnWriteArrayList.clear();
            }
            for (CampaignEx campaignEx : listB) {
                campaignEx.setLocalRequestId(str2);
                this.S.add(campaignEx);
            }
            a(this.S);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.S;
        if (copyOnWriteArrayList2 == null) {
            return false;
        }
        copyOnWriteArrayList2.clear();
        return false;
    }

    public void b(boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(cVar);
        String str2 = cVarA.t() + "label_second";
        cVarA.i(str2);
        com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(str2, cVarA);
        try {
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f44212b;
            if (cVar2 == null || !this.f44218h.equals(cVar2.j())) {
                com.mbridge.msdk.reward.adapter.c cVar3 = new com.mbridge.msdk.reward.adapter.c(this.f44210a, this.f44222l, this.f44218h);
                this.f44212b = cVar3;
                cVar3.d(this.f44230t);
                this.f44212b.e(this.f44231u);
            }
            if (this.f44230t) {
                this.f44212b.a(this.f44227q, this.f44228r, this.f44229s);
            }
            if (cVarA.o() != null && !cVarA.o().isEmpty()) {
                this.Z.put(cVarA.o().get(0).getId());
            }
            this.f44212b.a(this.f44226p);
            this.f44212b.a(this.f44213c);
            f fVar = new f(this.f44212b, this.G, z10, str, cVarA);
            fVar.a(this.F);
            this.f44220j.a(fVar);
            this.f44212b.a(this.f44220j);
            this.f44212b.a(1, this.Z.toString());
            this.f44212b.a(this.G, this.F, z10, str, this.f44235y, cVarA);
            this.f44225o.postDelayed(fVar, this.F * 1000);
        } catch (Exception e10) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, e10.getMessage());
            cVarA.a(bVarA);
            cVarA.b(true);
            a(bVarA, cVarA);
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f44216f != null) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880035, "");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f44216f.a("bidToken is empty", cVar);
        }
    }

    private boolean b() {
        if (this.f44212b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> listA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f44218h);
        if (listA == null || listA.size() <= 0) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar : listA) {
            if (cVar != null) {
                this.f44212b.c(cVar.a());
                this.f44212b.b(cVar.d());
                if (this.f44212b.m()) {
                    return true;
                }
                com.mbridge.msdk.videocommon.cache.a.a().d(this.f44218h, cVar.a());
            }
        }
        return false;
    }

    private void a(boolean z10, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (!this.f44234x) {
            if (z10) {
                this.f44234x = z10;
            }
        } else if (z10) {
            String strB = com.mbridge.msdk.foundation.error.a.b(880016, "errorCode: 3501 errorMessage: current unit is loading");
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880016, "errorCode: 3501 errorMessage: current unit is loading");
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            this.f44216f.b(strB, cVar);
        }
    }

    private void b(boolean z10) {
        List<String> listE;
        if (z10) {
            try {
                com.mbridge.msdk.foundation.db.e eVarA = com.mbridge.msdk.foundation.db.e.a(com.mbridge.msdk.foundation.db.g.a(this.f44210a));
                if (eVarA != null && (listE = eVarA.e(this.f44218h)) != null && listE.size() > 0) {
                    Iterator<String> it = listE.iterator();
                    while (it.hasNext()) {
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().d(it.next());
                    }
                }
                LinkedHashMap<String, com.mbridge.msdk.foundation.same.report.metrics.c> linkedHashMapC = com.mbridge.msdk.foundation.same.report.metrics.d.b().c();
                if (linkedHashMapC == null || linkedHashMapC.size() <= 0) {
                    return;
                }
                Iterator<Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c>> it2 = linkedHashMapC.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, com.mbridge.msdk.foundation.same.report.metrics.c> next = it2.next();
                    if (next != null && next.getValue().E()) {
                        it2.remove();
                    }
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private void a(boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.reward.candidate.a aVar;
        com.mbridge.msdk.reward.candidate.a aVar2;
        if (this.f44216f != null) {
            if (!this.f44231u) {
                this.R = b(this.f44218h, cVar.t());
                if (this.R) {
                    if (!c()) {
                        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.S;
                        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                            return;
                        }
                        try {
                            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                            eVar.a("cache", 1);
                            cVar.a("2000127", eVar);
                            cVar.a("2000048", eVar);
                            cVar.a(copyOnWriteArrayList);
                        } catch (Exception e10) {
                            if (MBridgeConstans.DEBUG) {
                                q0.b("RewardVideoController", e10.getMessage());
                            }
                        }
                        this.f44216f.b(this.f44222l, this.f44218h, cVar);
                        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
                        this.f44216f.a(this.f44231u);
                        com.mbridge.msdk.reward.adapter.c cVar2 = this.f44212b;
                        if (cVar2 != null && cVar2.a(copyOnWriteArrayList, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
                            a(copyOnWriteArrayList);
                            this.f44216f.d(this.f44222l, this.f44218h, cVar);
                        } else {
                            a(copyOnWriteArrayList, this.f44212b);
                        }
                        if (this.L) {
                            com.mbridge.msdk.reward.adapter.c cVar3 = this.f44212b;
                            if (cVar3 != null) {
                                cVar3.c(this.S);
                            }
                            a(this.I, z10, str, cVar);
                            return;
                        }
                        return;
                    }
                    q0.a("RewardVideoController", "非BID，本地存在可用的缓存，超过上限");
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.S;
                    if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
                        Iterator<CampaignEx> it = this.S.iterator();
                        while (it.hasNext()) {
                            com.mbridge.msdk.videocommon.cache.a.a().a(it.next(), this.f44218h);
                        }
                    }
                    com.mbridge.msdk.reward.adapter.c cVar4 = this.f44212b;
                    if (cVar4 != null) {
                        cVar4.c(this.S);
                    }
                    if (z10) {
                        if (this.f44216f != null) {
                            String strB = com.mbridge.msdk.foundation.error.a.b(880019, "");
                            cVar.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                            cVar.b(true);
                            this.f44216f.a(strB, cVar);
                            return;
                        }
                        return;
                    }
                    this.R = false;
                    this.f44216f.a(this.f44231u);
                    a(this.I, z10, str, cVar);
                    return;
                }
                if (!c()) {
                    this.R = false;
                    com.mbridge.msdk.reward.adapter.c cVar5 = this.f44212b;
                    if (cVar5 != null) {
                        cVar5.c(this.S);
                    }
                    this.f44216f.a(this.f44231u);
                    a(this.I, z10, str, cVar);
                    return;
                }
                if (z10) {
                    if (this.f44216f != null) {
                        String strB2 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                        cVar.a(com.mbridge.msdk.foundation.error.a.a(880019, ""));
                        cVar.b(true);
                        this.f44216f.a(strB2, cVar);
                        return;
                    }
                    return;
                }
                this.R = false;
                com.mbridge.msdk.reward.adapter.c cVar6 = this.f44212b;
                if (cVar6 != null) {
                    cVar6.c(this.S);
                }
                this.f44216f.a(this.f44231u);
                a(this.I, z10, str, cVar);
                return;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.cache.a.a().b(this.f44218h, 1, this.f44231u, "");
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB2 = null;
            if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                if (!c()) {
                    if (this.f44212b == null) {
                        f();
                    }
                    CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListA = a(str, copyOnWriteArrayListB);
                    if (copyOnWriteArrayListA != null && copyOnWriteArrayListA.size() > 0) {
                        a(copyOnWriteArrayListA, str, cVar);
                        return;
                    }
                    try {
                        com.mbridge.msdk.reward.candidate.a aVar3 = new com.mbridge.msdk.reward.candidate.a(this.f44218h, this.f44230t);
                        com.mbridge.msdk.foundation.cache.c cVar7 = new com.mbridge.msdk.foundation.cache.c();
                        if (aVar3.a(str)) {
                            aVar2 = aVar3;
                            cVar7 = aVar3.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f44212b);
                            if (cVar7 != null && cVar7.g() == com.mbridge.msdk.foundation.cache.c.f42110l && cVar7.c() != null && cVar7.c().size() > 0 && this.f44212b != null) {
                                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListC = cVar7.c();
                                ArrayList arrayList = new ArrayList();
                                Iterator<CampaignEx> it2 = copyOnWriteArrayListB.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    CampaignEx next = it2.next();
                                    if (next != null) {
                                        String requestId = next.getRequestId();
                                        if (!TextUtils.isEmpty(requestId)) {
                                            for (int i10 = 0; i10 < copyOnWriteArrayListC.size(); i10++) {
                                                CampaignEx campaignEx2 = copyOnWriteArrayListC.get(i10);
                                                if (campaignEx2 != null) {
                                                    if (requestId.equals(campaignEx2.getRequestId())) {
                                                        break;
                                                    } else if (i10 == copyOnWriteArrayListC.size() - 1) {
                                                        arrayList.add(next);
                                                    }
                                                }
                                            }
                                            if (copyOnWriteArrayListC.size() == 0) {
                                                arrayList.add(next);
                                            }
                                        }
                                    }
                                }
                                this.f44212b.c(arrayList);
                                this.f44212b.a(cVar7.c(), false, true, true);
                                copyOnWriteArrayListB2 = new CopyOnWriteArrayList<>(cVar7.c());
                            }
                        } else {
                            aVar2 = aVar3;
                            copyOnWriteArrayListB2 = b(str, copyOnWriteArrayListB);
                            if (copyOnWriteArrayListB2.size() > 0) {
                                com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(str, copyOnWriteArrayListB2);
                            }
                            cVar7.d("cb is closed");
                            cVar7.a(com.mbridge.msdk.foundation.cache.c.f42109k);
                        }
                        aVar2.a(cVar, str, cVar7, (List<a.b>) null, (JSONObject) null, 1);
                        if (copyOnWriteArrayListB2 != null && copyOnWriteArrayListB2.size() > 0) {
                            a(copyOnWriteArrayListB2, str, cVar);
                            if (this.f44212b != null && !aVar2.a(str)) {
                                this.f44212b.c(copyOnWriteArrayListB2);
                            }
                        }
                    } catch (Exception e11) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardVideoController", e11.getMessage());
                        }
                    }
                    this.R = false;
                    this.f44216f.a(this.f44231u);
                    a(this.I, z10, str, cVar);
                    return;
                }
                com.mbridge.msdk.videocommon.cache.a.a().b(this.f44218h, str);
                if (!z10 || this.f44216f == null) {
                    return;
                }
                String strB3 = com.mbridge.msdk.foundation.error.a.b(880019, "");
                com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880019, "");
                if (cVar != null) {
                    cVar.a(bVarA);
                    cVar.b(true);
                }
                this.f44216f.a(strB3, cVar);
                return;
            }
            if (!c()) {
                try {
                    com.mbridge.msdk.reward.candidate.a aVar4 = new com.mbridge.msdk.reward.candidate.a(this.f44218h, this.f44230t);
                    com.mbridge.msdk.foundation.cache.c cVar8 = new com.mbridge.msdk.foundation.cache.c();
                    if (aVar4.a(str)) {
                        if (this.f44212b == null) {
                            com.mbridge.msdk.reward.adapter.c cVar9 = new com.mbridge.msdk.reward.adapter.c(this.f44210a, this.f44222l, this.f44218h);
                            this.f44212b = cVar9;
                            cVar9.d(this.f44230t);
                            this.f44212b.e(this.f44231u);
                            if (this.f44230t) {
                                this.f44212b.a(this.f44227q, this.f44228r, this.f44229s);
                            }
                            this.f44212b.a(this.f44226p);
                            this.f44212b.a(this.f44213c);
                        }
                        aVar = aVar4;
                        cVar8 = aVar4.a(str, cVar, (CampaignEx) null, new com.mbridge.msdk.foundation.error.b(880038), 1, this.f44212b);
                        if (cVar8 != null && cVar8.g() == com.mbridge.msdk.foundation.cache.c.f42110l && cVar8.c() != null && cVar8.c().size() > 0 && this.f44212b != null) {
                            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListC2 = cVar8.c();
                            if (copyOnWriteArrayListB != null) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<CampaignEx> it3 = copyOnWriteArrayListB.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    CampaignEx next2 = it3.next();
                                    if (next2 != null) {
                                        String requestId2 = next2.getRequestId();
                                        if (!TextUtils.isEmpty(requestId2)) {
                                            for (int i11 = 0; i11 < copyOnWriteArrayListC2.size(); i11++) {
                                                CampaignEx campaignEx3 = copyOnWriteArrayListC2.get(i11);
                                                if (campaignEx3 != null) {
                                                    if (requestId2.equals(campaignEx3.getRequestId())) {
                                                        break;
                                                    } else if (i11 == copyOnWriteArrayListC2.size() - 1) {
                                                        arrayList2.add(next2);
                                                    }
                                                }
                                            }
                                            if (copyOnWriteArrayListC2.size() == 0) {
                                                arrayList2.add(next2);
                                            }
                                        }
                                    }
                                }
                                this.f44212b.c(arrayList2);
                            }
                            this.f44212b.a(cVar8.c(), false, true, true);
                            copyOnWriteArrayListB2 = new CopyOnWriteArrayList<>(cVar8.c());
                        }
                    } else {
                        aVar = aVar4;
                        copyOnWriteArrayListB2 = b(str, copyOnWriteArrayListB);
                        if (copyOnWriteArrayListB2.size() > 0) {
                            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(str, copyOnWriteArrayListB2);
                        }
                        cVar8.d("cb is closed 2");
                        cVar8.a(com.mbridge.msdk.foundation.cache.c.f42109k);
                    }
                    aVar.a(cVar, str, cVar8, (List<a.b>) null, (JSONObject) null, 1);
                    if (copyOnWriteArrayListB2 != null && copyOnWriteArrayListB2.size() > 0) {
                        a(copyOnWriteArrayListB2, str, cVar);
                        if (this.f44212b != null && !aVar.a(str)) {
                            this.f44212b.c(copyOnWriteArrayListB2);
                        }
                    }
                } catch (Exception e12) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e12.getMessage());
                    }
                }
                this.R = false;
                this.f44216f.a(this.f44231u);
                a(this.I, z10, str, cVar);
                return;
            }
            com.mbridge.msdk.videocommon.cache.a.a().b(this.f44218h, str);
            if (!z10 || this.f44216f == null) {
                return;
            }
            String strB4 = com.mbridge.msdk.foundation.error.a.b(880019, "");
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880019, "");
            if (cVar != null) {
                cVar.a(bVarA2);
                cVar.b(true);
            }
            this.f44216f.a(strB4, cVar);
        }
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("cache", 1);
            cVar.a("2000127", eVar);
            cVar.a("2000048", eVar);
            cVar.a(copyOnWriteArrayList);
        } catch (Exception e10) {
            q0.b("RewardVideoController", e10.getMessage());
        }
        this.R = true;
        this.f44216f.a(this.f44231u);
        this.f44216f.b(this.f44222l, this.f44218h, cVar);
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        a(campaignEx.getRequestId(), str);
        com.mbridge.msdk.reward.adapter.c cVar2 = this.f44212b;
        if (cVar2 != null && cVar2.a(copyOnWriteArrayList, true ^ TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt())) {
            a(copyOnWriteArrayList);
            this.f44216f.d(this.f44222l, this.f44218h, cVar);
        } else {
            a(copyOnWriteArrayList, this.f44212b);
        }
    }

    private CopyOnWriteArrayList<CampaignEx> a(String str, List<CampaignEx> list) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (CampaignEx campaignEx : list) {
                if (campaignEx != null && str.equals(campaignEx.getBidToken())) {
                    copyOnWriteArrayList.add(campaignEx);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.reward.adapter.c cVar) {
        CampaignEx campaignEx = copyOnWriteArrayList.get(0);
        boolean zIsEmpty = TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        boolean z10 = !zIsEmpty;
        int nscpt = campaignEx.getNscpt();
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        com.mbridge.msdk.reward.adapter.b.b().a(this.f44210a, z10, nscpt, this.f44231u, this.f44230t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, this.f44222l, this.f44218h, campaignEx.getRequestId(), copyOnWriteArrayList, new b(campaignEx, z10, cVar, nscpt), new c(campaignEx, copyOnWriteArrayList, z10, nscpt));
        if (zIsEmpty) {
            return;
        }
        com.mbridge.msdk.reward.adapter.b.b().a(this.f44210a, campaignEx, this.f44222l, this.f44218h, campaignEx.getRequestId(), new d(campaignEx, copyOnWriteArrayList, cVar, z10, nscpt));
    }

    private void a(Queue<Integer> queue, boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        Integer numPoll;
        try {
            this.F = 25;
            this.G = 1;
            if (queue != null && queue.size() > 0 && (numPoll = queue.poll()) != null) {
                this.F = numPoll.intValue();
            }
            try {
                a(this.G, this.F, z10, str, cVar);
            } catch (Exception e10) {
                com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e10.getMessage());
                if (cVar != null) {
                    cVar.a(bVarA);
                    cVar.b(true);
                }
                a(bVarA, cVar);
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardVideoController", e10.getMessage());
                }
            }
        } catch (Exception e11) {
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880020, "load mv api error:" + e11.getMessage());
            if (cVar != null) {
                cVar.a(bVarA2);
                cVar.b(true);
            }
            a(bVarA2, cVar);
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e11.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.f44216f != null) {
            this.Q = true;
            this.f44216f.a(bVar, cVar);
        }
    }

    public void a(int i10, int i11, boolean z10, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            com.mbridge.msdk.reward.adapter.c cVar2 = this.f44212b;
            if (cVar2 == null || !this.f44218h.equals(cVar2.j())) {
                com.mbridge.msdk.reward.adapter.c cVar3 = new com.mbridge.msdk.reward.adapter.c(this.f44210a, this.f44222l, this.f44218h);
                this.f44212b = cVar3;
                cVar3.d(this.f44230t);
                this.f44212b.e(this.f44231u);
            }
            if (this.f44230t) {
                this.f44212b.a(this.f44227q, this.f44228r, this.f44229s);
            }
            this.H = new ArrayList();
            this.f44212b.a(this.f44226p);
            this.f44212b.a(this.f44213c);
            f fVar = new f(this.f44212b, i10, z10, str, cVar);
            fVar.a(i11);
            g gVar = new g(this.f44212b, z10);
            this.f44220j = gVar;
            gVar.a(fVar);
            this.f44212b.a(this.f44220j);
            this.f44212b.a(0, "");
            this.f44212b.a(new j());
            this.f44212b.a(i10, i11, z10, str, this.f44235y, cVar);
            this.f44225o.postDelayed(fVar, i11 * 1000);
        } catch (Exception e10) {
            com.mbridge.msdk.foundation.error.b bVarA = com.mbridge.msdk.foundation.error.a.a(880020, e10.getMessage());
            if (cVar != null) {
                cVar.a(bVarA);
                cVar.b(true);
            }
            a(bVarA, cVar);
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e10.getMessage());
            }
        }
    }

    private void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.videocommon.setting.c cVar2;
        com.mbridge.msdk.videocommon.setting.c cVar3;
        boolean zL;
        boolean zM;
        try {
            if (this.f44212b == null) {
                f();
            }
            if (this.f44212b != null) {
                q0.b("RewardVideoController", "controller 819");
                if (this.f44231u) {
                    zL = a(false);
                } else {
                    zL = this.f44212b.l();
                }
                C0538a c0538a = null;
                if (zL) {
                    q0.c("RewardVideoController", "invoke adapter show isReady");
                    i iVar = new i(this, this, this.f44225o, c0538a);
                    f44209f0.put(this.f44218h, iVar);
                    this.f44212b.a(iVar, str, this.f44217g, this.f44226p, this.f44221k, cVar);
                    this.E = false;
                    return;
                }
                if (this.f44231u) {
                    zM = b();
                } else {
                    zM = this.f44212b.m();
                }
                if (zM) {
                    q0.c("RewardVideoController", "invoke adapter show isSpareOfferReady");
                    i iVar2 = new i(this, this, this.f44225o, c0538a);
                    f44209f0.put(this.f44218h, iVar2);
                    this.f44212b.a(iVar2, str, this.f44217g, this.f44226p, this.f44221k, cVar);
                    this.E = false;
                    return;
                }
            }
            this.E = false;
            a("2000131", cVar, this.f44215e, "can't show because load is failed");
            if (this.f44215e != null) {
                try {
                    this.f44215e.onShowFail(cVar, this.f44219i, "can't show because load is failed");
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e10.getMessage());
                    }
                }
            }
            if (this.f44230t || this.f44231u || (cVar3 = this.f44213c) == null || !cVar3.a(4) || this.f44216f == null || this.f44216f.a() == 1 || this.f44216f.a() == 3) {
                return;
            }
            a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.f44218h, true, 1));
        } catch (Exception e11) {
            this.E = false;
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e11.getLocalizedMessage());
            }
            a("2000131", cVar, this.f44215e, "show exception");
            if (this.f44215e != null) {
                try {
                    this.f44215e.onShowFail(cVar, this.f44219i, "show exception");
                } catch (Exception unused) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardVideoController", e11.getMessage());
                    }
                }
            }
            if (this.f44230t || this.f44231u || (cVar2 = this.f44213c) == null || !cVar2.a(4) || this.f44216f == null || this.f44216f.a() == 1 || this.f44216f.a() == 3) {
                return;
            }
            a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, 94, this.f44218h, true, 1));
        }
    }

    private boolean a(boolean z10) {
        if (this.f44212b == null) {
            f();
        }
        List<com.mbridge.msdk.foundation.entity.c> listA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f44218h);
        String str = this.A;
        if (listA == null || listA.size() <= 0) {
            if (!z10) {
                return false;
            }
            d("is_ready_ctir_false", "no effective campaign list");
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar.i(str);
            cVar.g(this.f44236z);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 8);
            cVar.a("m_offer_ready", eVar);
            a(false, cVar, (List<CampaignEx>) this.f44212b.h());
            return false;
        }
        String strD = com.mbridge.msdk.foundation.same.buffer.b.d(this.f44218h);
        boolean zA = TextUtils.isEmpty(strD) ? false : a(listA, strD, z10);
        if (z10) {
            d("is_ready_ctir_" + zA, "");
        }
        if (zA) {
            if (!z10) {
                return zA;
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar2.i(str);
            a(zA, cVar2, this.f44212b.h());
            return zA;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar3 : listA) {
            if (cVar3 != null) {
                this.f44212b.c(cVar3.a());
                this.f44212b.b(cVar3.d());
                if (this.f44212b.b(z10)) {
                    cVar3.d();
                    return true;
                }
            }
        }
        return zA;
    }

    private boolean a(List<com.mbridge.msdk.foundation.entity.c> list, String str, boolean z10) {
        if (list == null) {
            return false;
        }
        for (com.mbridge.msdk.foundation.entity.c cVar : list) {
            if (cVar != null && str.equals(cVar.b())) {
                this.f44212b.c(cVar.a());
                this.f44212b.b(cVar.d());
                if (this.f44212b.l()) {
                    if (z10) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        cVar2.i(cVar.d());
                        a(false, cVar2, (List<CampaignEx>) this.f44212b.h());
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r11, java.lang.String r12, java.lang.String r13, com.mbridge.msdk.foundation.same.report.metrics.e r14) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.e):void");
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c a(com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB;
        String currentLocalRid;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2;
        CampaignEx campaignEx;
        try {
            copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f44218h);
            currentLocalRid = "";
            if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0 && (campaignEx = copyOnWriteArrayListB.get(0)) != null) {
                currentLocalRid = campaignEx.getCurrentLocalRid();
            }
            cVar2 = TextUtils.isEmpty(currentLocalRid) ? null : com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(currentLocalRid);
        } catch (Exception e10) {
            e = e10;
            cVar = null;
        }
        if (cVar2 != null) {
            cVar2.b(copyOnWriteArrayListB);
            cVar2.a("2000128", eVar);
            cVar2.i(currentLocalRid);
            cVar2.n(this.f44218h);
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000128", cVar2);
            return cVar2;
        }
        cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        try {
            cVar.n(this.f44218h);
            eVar.a("metrics_data_reason", "未获取到待展示的campaign信息 本地new metricsData");
            cVar.a("2000128", eVar);
            if (TextUtils.isEmpty(currentLocalRid)) {
                cVar.i(SameMD5.getMD5(v0.d()));
            } else {
                cVar.i(currentLocalRid);
                cVar.b(copyOnWriteArrayListB);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(currentLocalRid, cVar);
            }
            com.mbridge.msdk.reward.report.metrics.a.a().a("2000128", cVar);
        } catch (Exception e11) {
            e = e11;
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardVideoController", e.getMessage());
            }
        }
        return cVar;
    }

    public void a(List<CampaignEx> list) {
        if (list != null && list.size() > 0) {
            this.H = list;
        } else {
            this.H = new ArrayList();
        }
    }

    private String a(String str) {
        String md5 = "";
        try {
            if (TextUtils.isEmpty(str)) {
                md5 = SameMD5.getMD5(v0.d());
            }
            String[] strArrSplit = str.split("_");
            if (strArrSplit != null && strArrSplit.length >= 3) {
                md5 = strArrSplit[2];
            }
            return TextUtils.isEmpty(md5) ? SameMD5.getMD5(v0.d()) : md5;
        } catch (Exception e10) {
            if (!MBridgeConstans.DEBUG) {
                return "";
            }
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(android.os.Message r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1f
            android.os.Bundle r3 = r3.getData()     // Catch: java.lang.Exception -> L17
            if (r3 == 0) goto L1f
            com.mbridge.msdk.foundation.same.report.metrics.d r0 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L17
            java.lang.String r1 = "metrics_data_lrid"
            java.lang.String r3 = r3.getString(r1)     // Catch: java.lang.Exception -> L17
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = r0.b(r3)     // Catch: java.lang.Exception -> L17
            goto L20
        L17:
            r3 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L1f
            r3.printStackTrace()
        L1f:
            r3 = 0
        L20:
            if (r3 != 0) goto L27
            com.mbridge.msdk.foundation.same.report.metrics.c r3 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r3.<init>()
        L27:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(android.os.Message):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener) {
        if (this.f44234x) {
            if (cVar == null) {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                if (interVideoOutListener != null) {
                    eVar.a("listener_state", 1);
                } else {
                    eVar.a("listener_state", 2);
                }
                cVar.a(str, eVar);
                com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar, InterVideoOutListener interVideoOutListener, String str2) {
        if (cVar == null) {
            try {
                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                cVar.b(this.H);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                    return;
                }
                return;
            }
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        if (!TextUtils.isEmpty(str2)) {
            eVar.a("reason", str2);
        }
        if (interVideoOutListener != null) {
            eVar.a("listener_state", 1);
        } else {
            eVar.a("listener_state", 2);
        }
        cVar.a(str, eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r5, com.mbridge.msdk.foundation.same.report.metrics.c r6) {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.same.report.metrics.c r0 = new com.mbridge.msdk.foundation.same.report.metrics.c
            r0.<init>()
            java.lang.String r1 = ""
            if (r5 == 0) goto L38
            int r2 = r5.size()     // Catch: java.lang.Exception -> L2b
            if (r2 <= 0) goto L38
            r2 = 0
            java.lang.Object r3 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            if (r3 == 0) goto L2e
            java.lang.Object r1 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = r1.getLocalRequestId()     // Catch: java.lang.Exception -> L2b
            java.lang.Object r2 = r5.get(r2)     // Catch: java.lang.Exception -> L2b
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch: java.lang.Exception -> L2b
            java.lang.String r2 = r2.getNLRid()     // Catch: java.lang.Exception -> L2b
            goto L2f
        L2b:
            r5 = move-exception
            goto La2
        L2e:
            r2 = r1
        L2f:
            r0.i(r1)     // Catch: java.lang.Exception -> L2b
            r0.b(r5)     // Catch: java.lang.Exception -> L2b
            r5 = r1
            r1 = r2
            goto L39
        L38:
            r5 = r1
        L39:
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L2b
            if (r1 == 0) goto L40
            return r6
        L40:
            com.mbridge.msdk.foundation.same.report.metrics.e r6 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch: java.lang.Exception -> L2b
            r6.<init>()     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "cache"
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r3)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "hb"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "auto_load"
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2b
            r6.a(r1, r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "2000127"
            r0.a(r1, r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "2000048"
            r0.a(r1, r6)     // Catch: java.lang.Exception -> L2b
            boolean r6 = r4.f44230t     // Catch: java.lang.Exception -> L2b
            if (r6 == 0) goto L73
            r6 = 287(0x11f, float:4.02E-43)
            goto L75
        L73:
            r6 = 94
        L75:
            r0.a(r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = "1"
            r0.h(r6)     // Catch: java.lang.Exception -> L2b
            java.lang.String r6 = "2"
            r0.f(r6)     // Catch: java.lang.Exception -> L2b
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L2b
            if (r6 != 0) goto La9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L2b
            java.util.LinkedHashMap r6 = r6.c()     // Catch: java.lang.Exception -> L2b
            boolean r6 = r6.containsKey(r5)     // Catch: java.lang.Exception -> L2b
            if (r6 != 0) goto La9
            com.mbridge.msdk.foundation.same.report.metrics.d r6 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch: java.lang.Exception -> L2b
            java.util.LinkedHashMap r6 = r6.c()     // Catch: java.lang.Exception -> L2b
            r6.put(r5, r0)     // Catch: java.lang.Exception -> L2b
            goto La9
        La2:
            boolean r6 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r6 == 0) goto La9
            r5.printStackTrace()
        La9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.controller.a.a(java.util.List, com.mbridge.msdk.foundation.same.report.metrics.c):com.mbridge.msdk.foundation.same.report.metrics.c");
    }

    private void a(boolean z10, com.mbridge.msdk.foundation.same.report.metrics.c cVar, List<CampaignEx> list) {
        if (cVar == null) {
            cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                cVar.i(campaignEx.getLocalRequestId());
                cVar.g(campaignEx.getBidToken());
            }
            cVar.b(list);
        }
        a(z10, cVar, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
    }

    private void a(boolean z10, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (eVar == null) {
            eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        }
        cVar.n(this.f44218h);
        cVar.a(this.f44230t ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
        eVar.a("result", Integer.valueOf(z10 ? 1 : 2));
        eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.f44231u ? 1 : 0));
        cVar.a("m_offer_ready", eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a("m_offer_ready", cVar);
    }
}
