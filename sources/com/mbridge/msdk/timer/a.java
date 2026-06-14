package com.mbridge.msdk.timer;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.i;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f45645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f45646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<i> f45647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinkedList<i> f45648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f45649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f45650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f45651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.a f45652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f45653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f45654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f45655k;

    /* JADX INFO: renamed from: com.mbridge.msdk.timer.a$a, reason: collision with other inner class name */
    class HandlerC0564a extends Handler {
        HandlerC0564a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (a.this) {
                try {
                    int i10 = message.what;
                    if (i10 != 1) {
                        if (i10 == 2) {
                            a.this.c();
                        }
                    } else {
                        if (a.this.f45646b) {
                            return;
                        }
                        a aVar = a.this;
                        aVar.a(aVar.f45645a);
                        sendMessageDelayed(obtainMessage(1), a.this.f45645a);
                    }
                } finally {
                }
            }
        }
    }

    class b implements com.mbridge.msdk.reward.adapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f45657a;

        b(com.mbridge.msdk.reward.adapter.c cVar) {
            this.f45657a = cVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.f45655k.sendMessage(a.this.f45655k.obtainMessage(2));
            this.f45657a.a((com.mbridge.msdk.reward.adapter.a) null);
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.f45655k.sendMessage(a.this.f45655k.obtainMessage(2));
            this.f45657a.a((com.mbridge.msdk.reward.adapter.a) null);
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static a f45659a = new a(null);
    }

    /* synthetic */ a(HandlerC0564a handlerC0564a) {
        this();
    }

    private a() {
        this.f45646b = false;
        this.f45647c = new LinkedList<>();
        this.f45648d = new LinkedList<>();
        this.f45649e = 0;
        this.f45650f = 0;
        this.f45655k = new HandlerC0564a();
    }

    private void b() {
        if (this.f45654j == null) {
            this.f45654j = g.a(com.mbridge.msdk.foundation.controller.c.n().d());
        }
        if (this.f45653i == null) {
            this.f45653i = l.a(this.f45654j);
        }
        List<i> listA = this.f45653i.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO);
        if (listA != null) {
            this.f45648d.addAll(listA);
            for (i iVar : listA) {
                a(iVar.d(), iVar.g());
            }
        }
        List<i> listA2 = this.f45653i.a(94);
        if (listA2 != null) {
            this.f45647c.addAll(listA2);
            for (i iVar2 : listA2) {
                b(iVar2.d(), iVar2.g());
            }
        }
        if (this.f45651g == null) {
            this.f45651g = e.a(this.f45654j);
        }
        if (this.f45652h == null) {
            this.f45652h = com.mbridge.msdk.videocommon.setting.b.b().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            LinkedList<i> linkedList = this.f45647c;
            if (linkedList == null || linkedList.size() <= 0 || this.f45649e >= this.f45647c.size()) {
                LinkedList<i> linkedList2 = this.f45648d;
                if (linkedList2 != null && linkedList2.size() > 0 && this.f45650f < this.f45648d.size()) {
                    i iVar = this.f45648d.get(this.f45650f);
                    this.f45650f++;
                    if (a(iVar)) {
                        c(iVar.d(), iVar.g());
                    }
                }
            } else {
                i iVar2 = this.f45647c.get(this.f45649e);
                this.f45649e++;
                if (a(iVar2)) {
                    a(iVar2.d(), iVar2.g(), false);
                }
            }
        } catch (Throwable th) {
            q0.b("LoopTimer", th.getMessage(), th);
        }
    }

    public static a a() {
        return c.f45659a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        LinkedList<i> linkedList = this.f45647c;
        if (linkedList == null || linkedList.size() <= 0 || this.f45649e == 0 || this.f45647c.size() <= this.f45649e) {
            LinkedList<i> linkedList2 = this.f45648d;
            if (linkedList2 == null || linkedList2.size() <= 0 || this.f45650f == 0 || this.f45648d.size() == this.f45650f) {
                this.f45650f = 0;
                this.f45649e = 0;
                Handler handler = this.f45655k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    private boolean a(i iVar) {
        boolean z10 = false;
        if (iVar == null || TextUtils.isEmpty(iVar.g())) {
            return false;
        }
        String strG = iVar.g();
        try {
            if (this.f45651g != null) {
                com.mbridge.msdk.videocommon.setting.a aVar = this.f45652h;
                int iA = this.f45651g.a(strG, aVar != null ? aVar.e() : 0L);
                if (iA == -1) {
                    a(strG);
                } else if (iA != 1) {
                }
                try {
                    Handler handler = this.f45655k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    q0.b("LoopTimer", th.getMessage(), th);
                    return z10;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z10 = true;
        }
    }

    private void c(String str, String str2) {
        a(str, str2, true);
    }

    private void a(String str, String str2, boolean z10) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            if (contextD == null) {
                return;
            }
            com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(contextD, str, str2);
            cVar.d(z10);
            cVar.a(new b(cVar));
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar2.i(SameMD5.getMD5(v0.d()));
            cVar2.n(str2);
            if (z10) {
                cVar2.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO);
            } else {
                cVar2.a(94);
            }
            cVar2.h("0");
            cVar2.f("1");
            cVar.a(1, 8000, false, cVar2);
        } catch (Exception e10) {
            q0.b("LoopTimer", e10.getMessage(), e10);
        }
    }

    public void b(long j10) {
        b();
        this.f45645a = j10;
        this.f45646b = false;
        Handler handler = this.f45655k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.f45645a);
    }

    public void b(String str, String str2) {
        if (this.f45647c.contains(str2)) {
            return;
        }
        this.f45647c.add(new i(str, str2, 94));
        l lVar = this.f45653i;
        if (lVar != null) {
            lVar.a(str, str2, 94);
        }
    }

    private void b(String str) {
        l lVar = this.f45653i;
        if (lVar != null) {
            lVar.a(str);
        }
    }

    public void a(String str, String str2) {
        if (this.f45648d.contains(str2)) {
            return;
        }
        this.f45648d.add(new i(str, str2, MBSupportMuteAdType.INTERSTITIAL_VIDEO));
        l lVar = this.f45653i;
        if (lVar != null) {
            lVar.a(str, str2, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LinkedList<i> linkedList = this.f45647c;
        if (linkedList != null && linkedList.contains(str)) {
            this.f45647c.remove(str);
        } else {
            LinkedList<i> linkedList2 = this.f45648d;
            if (linkedList2 != null && linkedList2.contains(str)) {
                this.f45648d.remove(str);
            }
        }
        b(str);
    }
}
