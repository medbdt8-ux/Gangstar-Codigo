package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import com.unity3d.services.core.fid.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f43474r = "d";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static Map<String, Map<Long, Object>> f43475s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Map<String, Boolean> f43476t = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Map<String, k> f43477u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Map<String, Integer> f43478v = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Map<String, Integer> f43479w = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static d f43480x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f43481y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f43482z = -2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f43483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.click.a f43484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f43485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f43486e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f43490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Integer> f43491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected List<Integer> f43492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Integer> f43493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f43494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f43495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f43496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f43497p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Queue<Integer> f43487f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Queue<Long> f43488g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f43489h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f43498q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.n().d());

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }
    }

    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f43500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f43501d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f43502e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f43503f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f43504g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Runnable f43507j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private com.mbridge.msdk.preload.listenter.a f43509l;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<String> f43505h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f43506i = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f43508k = true;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f43511a;

            a(CampaignUnit campaignUnit) {
                this.f43511a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (b.this.f43507j != null) {
                    b bVar = b.this;
                    d.this.f43462a.removeCallbacks(bVar.f43507j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.f43511a);
                }
                if (d.f43475s.containsKey("0_" + b.this.unitId)) {
                    d.f43475s.remove("0_" + b.this.unitId);
                }
                if (b.this.f43504g > 0) {
                    if (this.f43511a.ads.size() > b.this.f43504g) {
                        b bVar2 = b.this;
                        bVar2.f43501d = bVar2.f43504g;
                    } else {
                        b.this.f43501d = this.f43511a.ads.size();
                    }
                } else if (b.this.f43504g == -1) {
                    b.this.f43501d = 0;
                } else if (b.this.f43504g == -3) {
                    b.this.f43501d = this.f43511a.ads.size();
                } else if (b.this.f43504g == -2) {
                    if (this.f43511a.getTemplate() == 3) {
                        if (b.this.f43503f != 0) {
                            b bVar3 = b.this;
                            bVar3.f43501d = bVar3.f43503f;
                        }
                    } else if (b.this.f43502e != 0) {
                        b bVar4 = b.this;
                        bVar4.f43501d = bVar4.f43502e;
                    }
                    if (b.this.f43501d <= 0) {
                        b.this.f43501d = ((Integer) d.f43478v.get(b.this.unitId)).intValue();
                    }
                }
                if (this.f43511a.ads.size() < b.this.f43501d) {
                    b.this.f43501d = this.f43511a.ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("adtp", 42);
                if (TextUtils.isEmpty(b.this.b())) {
                    eVar.a(CampaignEx.JSON_KEY_HB, 0);
                } else {
                    eVar.a(CampaignEx.JSON_KEY_HB, 1);
                }
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, b.this.b(), eVar, this.f43511a.getAds().get(0), b.this.unitId);
                for (int i10 = 0; i10 < this.f43511a.ads.size(); i10++) {
                    CampaignEx campaignEx = this.f43511a.ads.get(i10);
                    campaignEx.setLocalRequestId(cVarA.t());
                    campaignEx.setCampaignUnitId(b.this.unitId);
                    boolean zC = v0.c(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx);
                    if (arrayList.size() < b.this.f43501d && campaignEx.getOfferType() != 99) {
                        if (v0.c(campaignEx)) {
                            campaignEx.setRtinsType(zC ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.n().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            v0.a(b.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.f42476x);
                        }
                        b.this.a(campaignEx, null, null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.f43494m, campaignEx);
                }
                b bVar5 = b.this;
                d.this.a(arrayList2, bVar5.unitId);
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(this.f43511a.getAds().get(0) != null ? this.f43511a.getAds().get(0).getType() : 1);
                if (bVarA != null) {
                    bVarA.a(b.this.unitId, arrayList);
                }
                d.a(b.this.f43500c, b.this.unitId);
                if (Looper.myLooper() != null && z10) {
                    Looper.loop();
                }
                if (this.f43511a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.n().d(), this.f43511a.getAds().get(0).getMaitve(), this.f43511a.getAds().get(0).getMaitve_src());
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$b, reason: collision with other inner class name */
        class C0520b extends c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignEx f43513a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f43514b;

            C0520b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.f43513a = campaignEx;
                this.f43514b = context;
            }

            @Override // com.mbridge.msdk.foundation.same.c.a
            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.f43513a, this.f43514b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f43516a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f43517b;

            c(String str, int i10) {
                this.f43516a = str;
                this.f43517b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!b.this.f43506i) {
                    if (b.this.f43507j != null) {
                        b bVar = b.this;
                        d.this.f43462a.removeCallbacks(bVar.f43507j);
                    }
                    if (b.this.a() == 1 || b.this.f43508k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.f43516a;
                        int iA = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, iA, bVar3.unitId, bVar3.placementId, bVar3.f43509l);
                    }
                } else if (b.this.f43508k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.f43516a;
                    int iA2 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, iA2, bVar5.unitId, bVar5.placementId, bVar5.f43509l);
                }
                if (this.f43517b == -1) {
                    d.b(b.this.f43500c, b.this.unitId);
                }
                if (Looper.myLooper() == null || !z10) {
                    return;
                }
                Looper.loop();
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$d, reason: collision with other inner class name */
        class RunnableC0521d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f43519a;

            RunnableC0521d(List list) {
                this.f43519a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!b.this.f43506i && b.this.f43507j != null) {
                    b bVar = b.this;
                    d.this.f43462a.removeCallbacks(bVar.f43507j);
                }
                List list = this.f43519a;
                if (list != null && list.size() > 0) {
                    Iterator it = this.f43519a.iterator();
                    while (it.hasNext()) {
                        for (CampaignEx campaignEx : ((Frame) it.next()).getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.f43494m, campaignEx);
                        }
                    }
                    HashMap map = new HashMap();
                    map.put(Long.valueOf(System.currentTimeMillis()), this.f43519a);
                    if (d.f43475s.containsKey("1_" + b.this.unitId)) {
                        d.f43475s.remove("1_" + b.this.unitId);
                    }
                    d.f43475s.put("1_" + b.this.unitId, map);
                }
                if (Looper.myLooper() == null || !z10) {
                    return;
                }
                Looper.loop();
            }
        }

        public b(int i10) {
            this.f43500c = i10;
        }

        public void b(List<String> list) {
            this.f43505h = list;
        }

        public void c(int i10) {
            this.f43502e = i10;
        }

        public void d(int i10) {
            this.f43501d = i10;
        }

        public void e(int i10) {
            this.f43503f = i10;
        }

        public void b(int i10) {
            this.f43504g = i10;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f43509l = aVar;
        }

        public void b(boolean z10) {
            this.f43508k = z10;
        }

        @Override // com.mbridge.msdk.foundation.same.task.d
        public void a(boolean z10) {
            this.f43506i = z10;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<g> list, CampaignUnit campaignUnit) {
            d.this.f43495n = true;
            d.this.a(true, this.f43509l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, contextD, cVar, new C0520b(campaignEx, contextD, aVar));
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(int i10, String str) {
            d.this.a(new Thread(new c(str, i10)));
        }

        public void a(Runnable runnable) {
            this.f43507j = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<Frame> list) {
            d.this.a(new Thread(new RunnableC0521d(list)));
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f43521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.task.d f43522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f43523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f43524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f43525e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private com.mbridge.msdk.preload.listenter.a f43526f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f43527g = false;

        public c(int i10, com.mbridge.msdk.foundation.same.task.d dVar, int i11, String str, String str2) {
            this.f43521a = i10;
            this.f43522b = dVar;
            this.f43523c = i11;
            this.f43524d = str;
            this.f43525e = str2;
        }

        public void a(boolean z10) {
            this.f43527g = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43522b.a(true);
            int i10 = this.f43521a;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                d.this.a("REQUEST_TIMEOUT", this.f43523c, this.f43524d, this.f43525e, this.f43526f);
            } else {
                d.this.f43495n = true;
                if (this.f43527g || this.f43523c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.f43523c, this.f43524d, this.f43525e, this.f43526f);
                }
            }
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f43526f = aVar;
        }

        public void a(String str) {
            this.f43524d = str;
        }
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f43462a = new a();
    }

    public static Map<String, Integer> c() {
        return f43478v;
    }

    public static Map<String, Integer> d() {
        return f43479w;
    }

    public static Map<String, k> e() {
        return f43477u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return f43475s;
    }

    public static Map<String, Boolean> g() {
        return f43476t;
    }

    public static void b(int i10, String str) {
        if (f43477u.containsKey(str)) {
            k kVar = f43477u.get(str);
            if (i10 == 1) {
                kVar.a(0);
            } else if (i10 == 2) {
                kVar.b(0);
            }
            f43477u.put(str, kVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.Map<java.lang.String, java.lang.Object> r21, int r22) {
        /*
            Method dump skipped, instruction units count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i10);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e10) {
            q0.b(f43474r, com.mbridge.msdk.mbnative.common.a.a(e10));
        }
        return 0;
    }

    public List<Campaign> a(String str, int i10) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        l lVarE = h.b().e("", str);
        this.f43485d = lVarE;
        if (lVarE == null) {
            this.f43485d = l.i(str);
        }
        List<Integer> listB = this.f43485d.b();
        this.f43491j = listB;
        if (listB == null || listB.size() <= 0 || !this.f43491j.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return bVarA.a(str, i10);
    }

    public void a(int i10, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f43487f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int iIntValue = this.f43487f.poll().intValue();
            long jLongValue = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.f43488g;
            if (queue2 != null && queue2.size() > 0) {
                jLongValue = this.f43488g.poll().longValue();
            }
            q0.c(f43474r, "preload start queue adsource = " + iIntValue);
            a(iIntValue, jLongValue, str, str2, this.f43490i, i10, lVar, aVar);
        } catch (Throwable unused) {
            q0.b(f43474r, "queue poll exception");
        }
    }

    public void a(int i10, long j10, String str, String str2, Map<String, Object> map, int i11, l lVar, com.mbridge.msdk.preload.listenter.a aVar) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        if (i10 != 1 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i10)) != null) {
            List<Campaign> listA = bVarA.a(str, this.f43497p);
            if (listA != null && listA.size() > 0) {
                a(true, aVar, (String) null);
                return;
            }
        }
        if (i10 == 1) {
            a(i10, j10, i11, lVar, str, str2, true, aVar);
        } else if (i10 != 2) {
            a(i10, j10, i11, lVar, str, str2, aVar, false);
        } else {
            a(2, j10, i11, lVar, str, str2, aVar, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02b5 A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c4 A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ea A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032f A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037e A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x038b A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03bf A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x041a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x041c A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x044d A[Catch: Exception -> 0x009c, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x001c, B:6:0x0069, B:8:0x006f, B:10:0x0077, B:12:0x007f, B:14:0x0087, B:16:0x0091, B:19:0x009f, B:21:0x00a9, B:22:0x00b3, B:24:0x00bd, B:26:0x00c7, B:28:0x00cd, B:29:0x00d6, B:31:0x00ef, B:32:0x00f6, B:34:0x00fc, B:35:0x0101, B:37:0x0128, B:38:0x012d, B:45:0x0148, B:48:0x0150, B:50:0x0158, B:52:0x015e, B:54:0x0163, B:56:0x0167, B:60:0x017b, B:62:0x0183, B:64:0x0189, B:68:0x0194, B:69:0x01a6, B:71:0x01aa, B:72:0x01c0, B:74:0x01c8, B:76:0x01d7, B:77:0x01ed, B:80:0x01fe, B:82:0x0204, B:86:0x0211, B:88:0x0218, B:90:0x021e, B:115:0x0269, B:116:0x0276, B:124:0x028c, B:126:0x02b5, B:127:0x02bc, B:129:0x02c4, B:131:0x02d6, B:132:0x02df, B:134:0x02ea, B:140:0x02fa, B:144:0x030a, B:149:0x0317, B:153:0x0343, B:155:0x037e, B:156:0x0383, B:158:0x038b, B:160:0x0395, B:161:0x03b5, B:163:0x03bf, B:165:0x03c9, B:166:0x03e9, B:170:0x041f, B:172:0x044d, B:176:0x047f, B:175:0x0466, B:169:0x041c, B:152:0x032f, B:141:0x02ff, B:142:0x0304, B:98:0x022b, B:100:0x0231, B:109:0x0252, B:118:0x027d, B:177:0x0485), top: B:187:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0461  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.mbridge.msdk.mbnative.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r26, long r27, int r29, com.mbridge.msdk.setting.l r30, java.lang.String r31, java.lang.String r32, com.mbridge.msdk.preload.listenter.a r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.setting.l, java.lang.String, java.lang.String, com.mbridge.msdk.preload.listenter.a, boolean):void");
    }

    public static void a(int i10, String str) {
        k kVar;
        if (f43477u.containsKey(str)) {
            kVar = f43477u.get(str);
        } else {
            kVar = new k();
        }
        int iIntValue = f43478v.get(str).intValue();
        int iIntValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        if (i10 == 1) {
            int iA = iIntValue + kVar.a();
            kVar.a(iA <= iIntValue2 ? iA : 0);
        } else if (i10 == 2) {
            int iB = iIntValue + kVar.b();
            kVar.b(iB <= iIntValue2 ? iB : 0);
        }
        f43477u.put(str, kVar);
    }

    public void a(String str, int i10, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        Log.e(f43474r, str);
        try {
            Queue<Integer> queue = this.f43487f;
            if (queue == null || queue.size() > 0) {
                if (this.f43487f != null) {
                    a(i10, this.f43485d, str2, str3, aVar);
                    return;
                }
            }
            a(false, aVar, str);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                e10.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.f43483b == null) {
            this.f43483b = new j();
        }
        this.f43483b.a(com.mbridge.msdk.foundation.controller.c.n().d(), str, str2, str3);
    }

    public void a(boolean z10, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z10) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public void a(boolean z10, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z10 && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z10 && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<CampaignEx> list, String str) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    try {
                        int i10 = MBMediaView.f43787p0;
                        Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                        if (objInvoke != null) {
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.n().d(), str, new CopyOnWriteArrayList(list), 1, null);
                            com.mbridge.msdk.videocommon.download.b.class.getMethod("load", String.class).invoke(objInvoke, str);
                        }
                    } catch (Exception unused) {
                        q0.b(f43474r, "please import the videocommon aar");
                    }
                }
            } catch (Exception e10) {
                q0.b(f43474r, com.mbridge.msdk.mbnative.common.a.a(e10));
            }
        }
    }
}
