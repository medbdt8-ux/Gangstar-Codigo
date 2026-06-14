package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f43187g = "a";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile a f43188h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f43189a = com.mbridge.msdk.foundation.controller.c.n().d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.util.a f43190b = new com.mbridge.msdk.mbbanner.common.util.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.mbbanner.common.data.b> f43191c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Boolean> f43192d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Handler> f43193e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, Integer> f43194f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.manager.a$a, reason: collision with other inner class name */
    class C0510a implements com.mbridge.msdk.mbbanner.common.listener.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a f43195a;

        C0510a(com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.f43195a = aVar;
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.d
        public void a(String str) {
            synchronized (a.b()) {
                this.f43195a.a("");
                a.this.f43192d.put(str, Boolean.FALSE);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBridgeIds f43198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b f43199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f43200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a f43201e;

        b(String str, MBridgeIds mBridgeIds, com.mbridge.msdk.mbbanner.common.listener.b bVar, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.f43197a = str;
            this.f43198b = mBridgeIds;
            this.f43199c = bVar;
            this.f43200d = str2;
            this.f43201e = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Boolean bool;
            if (a.this.f43192d == null || !a.this.f43192d.containsKey(this.f43197a) || (bool = (Boolean) a.this.f43192d.get(this.f43197a)) == null || !bool.booleanValue()) {
                if (a.this.f43194f.containsKey(this.f43197a)) {
                    Integer num = (Integer) a.this.f43194f.get(this.f43197a);
                    int iIntValue = num != null ? num.intValue() : 0;
                    if (iIntValue == 2 || iIntValue == 4) {
                        q0.b(a.f43187g, "doUnitRotation: autoRotationStatus=" + iIntValue + " && unitId=" + this.f43197a);
                        if (a.this.f43190b != null) {
                            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880026);
                            bVar.a(this.f43198b);
                            a.this.f43190b.a(this.f43199c, bVar);
                            return;
                        }
                        return;
                    }
                }
                a.this.b(this.f43200d, this.f43197a, this.f43201e, this.f43199c);
            }
        }
    }

    private a() {
    }

    public static a b() {
        if (f43188h == null) {
            synchronized (a.class) {
                try {
                    if (f43188h == null) {
                        f43188h = new a();
                    }
                } finally {
                }
            }
        }
        return f43188h;
    }

    public void c() {
        Map<String, com.mbridge.msdk.mbbanner.common.data.b> map = this.f43191c;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.f43192d;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.f43193e;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.f43193e.clear();
        }
        Map<String, Integer> map4 = this.f43194f;
        if (map4 != null) {
            map4.clear();
        }
    }

    private com.mbridge.msdk.mbbanner.common.data.b a(String str) {
        if (this.f43191c.containsKey(str)) {
            return this.f43191c.get(str);
        }
        l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), str);
        if (lVarE == null) {
            lVarE = l.i(str);
        }
        com.mbridge.msdk.mbbanner.common.data.b bVar = new com.mbridge.msdk.mbbanner.common.data.b(str, "", 0, lVarE.y());
        this.f43191c.put(str, bVar);
        return bVar;
    }

    public void b(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Boolean bool;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        String strB = aVar.b();
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(str2, strB);
        cVarA.h(!TextUtils.isEmpty(aVar.a()) ? "1" : "0");
        cVarA.g(aVar.a());
        cVarA.f(aVar.f() ? "1" : "2");
        cVarA.b(aVar.f() ? 1 : 2);
        cVarA.c(aVar.d());
        com.mbridge.msdk.mbbanner.common.report.a.a("2000123", cVarA, (e) null);
        if (this.f43189a == null) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880025);
            bVar2.a(mBridgeIds);
            bVar2.b(strB);
            this.f43190b.a(bVar, bVar2);
            return;
        }
        if (bVar == null) {
            com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880001);
            bVar3.a(mBridgeIds);
            bVar3.b(strB);
            this.f43190b.a(bVar, bVar3);
            return;
        }
        Map<String, Boolean> map = this.f43192d;
        if (map != null && map.containsKey(str2) && (bool = this.f43192d.get(str2)) != null && bool.booleanValue()) {
            com.mbridge.msdk.foundation.error.b bVar4 = new com.mbridge.msdk.foundation.error.b(880016, "Current unit is loading!");
            bVar4.a(mBridgeIds);
            bVar4.b(strB);
            this.f43190b.a(bVar, bVar4);
            return;
        }
        this.f43192d.put(str2, Boolean.TRUE);
        com.mbridge.msdk.mbbanner.common.data.b bVarA = a(str2);
        bVarA.a(strB);
        new com.mbridge.msdk.mbbanner.common.manager.b(this.f43189a, bVarA, bVar, this.f43190b).a(str, str2, aVar, new C0510a(aVar));
        com.mbridge.msdk.mbbanner.common.report.a.a("2000125", cVarA, (e) null);
    }

    public void a(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Handler handler;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        if (aVar != null && aVar.d() > 0) {
            if (TextUtils.isEmpty(aVar.b())) {
                aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
            }
            if (this.f43193e.containsKey(str2)) {
                handler = this.f43193e.get(str2);
            } else {
                handler = new Handler();
                this.f43193e.put(str2, handler);
            }
            Handler handler2 = handler;
            b bVar2 = new b(str2, mBridgeIds, bVar, str, aVar);
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                handler2.postDelayed(bVar2, aVar.d());
                return;
            }
            return;
        }
        q0.b(f43187g, "doUnitRotation: Illegal banner request parameters! && unitId=" + str2);
    }

    public void a(int i10, String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Integer num;
        int iIntValue = (!this.f43194f.containsKey(str2) || (num = this.f43194f.get(str2)) == null) ? 0 : num.intValue();
        if (i10 == 1) {
            if (this.f43193e.containsKey(str2) && (handler = this.f43193e.get(str2)) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f43194f.put(str2, Integer.valueOf(i10));
            return;
        }
        if (i10 == 2) {
            if (iIntValue == 1) {
                if (this.f43193e.containsKey(str2) && (handler2 = this.f43193e.get(str2)) != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                this.f43194f.put(str2, Integer.valueOf(i10));
                return;
            }
            return;
        }
        if (i10 == 3) {
            if (iIntValue == 2 || iIntValue == 4) {
                this.f43194f.put(str2, 1);
                a(str, str2, aVar, bVar);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        if (iIntValue == 0) {
            this.f43194f.put(str2, 0);
            return;
        }
        if (this.f43193e.containsKey(str2) && (handler3 = this.f43193e.get(str2)) != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        this.f43194f.put(str2, Integer.valueOf(i10));
    }

    public void b(String str) {
        if (this.f43193e.containsKey(str)) {
            Handler handler = this.f43193e.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f43193e.remove(str);
        }
    }
}
