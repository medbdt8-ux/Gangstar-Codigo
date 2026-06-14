package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f45878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f45879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f45880e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f45884i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicInteger f45881f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f45882g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f45883h = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45885j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f45886k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile boolean f45887l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f45888m = false;

    private static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f45891a;

        public b(Looper looper, s sVar) {
            super(looper);
            this.f45891a = sVar;
        }

        private void a(String str) {
            Log.d("TrackManager", this.f45891a.f45880e.v() + " " + str + this.f45891a.f45882g.addAndGet(0) + " 数据库记录数：" + this.f45891a.f45876a.b());
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e10) {
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    Log.e("TrackManager", this.f45891a.f45880e.v() + " removeMessages failed ", e10);
                }
            }
            if (this.f45891a.g()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.f45891a.f45881f.get(), this.f45891a.f45886k, this.f45891a.f45878c));
            } catch (Exception e11) {
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    Log.e("TrackManager", this.f45891a.f45880e.v() + " sendMessageDelayed failed ", e11);
                }
            }
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i10 = message.what;
            if (i10 == 2 || i10 == 3) {
                b();
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
                return;
            }
            if (i10 == 5) {
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.f45891a.a();
                sendMessageDelayed(Message.obtain(this, 5), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                return;
            }
            if (i10 != 6) {
                if (i10 != 7) {
                    b();
                    if (com.mbridge.msdk.tracker.a.f45661a) {
                        a("触发上报（timer）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                this.f45891a.k();
                b();
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    a("触发上报（flush）当前 Event 数量：");
                }
                a();
                return;
            }
            Object obj = message.obj;
            e eVar = obj instanceof e ? (e) obj : null;
            if (com.mbridge.msdk.tracker.a.f45661a && !y.b(eVar)) {
                a(String.format("收到 Event( %s )，当前 Event 数量：", eVar.g()));
            }
            if (y.a(eVar) || this.f45891a.f()) {
                b();
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    a("触发上报（notice check）当前 Event 数量：");
                }
                a();
            }
        }

        private synchronized void a() {
            try {
                this.f45891a.h();
            } catch (Exception e10) {
                if (com.mbridge.msdk.tracker.a.f45661a) {
                    Log.e("TrackManager", this.f45891a.f45880e.v() + " report failed ", e10);
                }
            }
        }
    }

    public s(k kVar) {
        this.f45876a = kVar.d();
        this.f45877b = kVar.i();
        this.f45878c = kVar.l();
        this.f45879d = kVar.j();
        this.f45880e = kVar;
    }

    private void l() {
        this.f45876a.c();
    }

    public void k() {
        synchronized (this.f45883h) {
            try {
                if (!this.f45887l) {
                    this.f45887l = true;
                    l();
                }
                if (!this.f45888m) {
                    this.f45888m = true;
                    this.f45882g.addAndGet(this.f45876a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<i> c() {
        return this.f45876a.a(this.f45877b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        return this.f45881f.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<i> listC = c();
        if (y.b((List<?>) listC)) {
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.d("TrackManager", this.f45880e.v() + " report: 没有可以上报的数据");
                return;
            }
            return;
        }
        a(listC);
        int size = listC.size();
        this.f45882g.addAndGet(-size);
        boolean zA = false;
        if (com.mbridge.msdk.tracker.a.f45661a) {
            Log.d("TrackManager", this.f45880e.v() + " report: 上报的数量 = " + size + " 当前剩余事件数 = " + this.f45882g.addAndGet(0) + " 数据库中剩余事件数 = " + this.f45876a.b());
        }
        try {
            zA = this.f45880e.a();
        } catch (IllegalStateException e10) {
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", this.f45880e.v() + " report environment check failed ", e10);
            }
        }
        if (!zA) {
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", this.f45880e.v() + " report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        o oVarM = this.f45880e.m();
        oVarM.a(new a(this.f45884i, this));
        Map<String, String> map = new HashMap<>();
        try {
            map = this.f45880e.f().a(this.f45880e.u(), listC, this.f45880e.o());
        } catch (Exception e11) {
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", this.f45880e.v() + " report decorate request params failed ", e11);
            }
        }
        oVarM.b(new t(listC), map, y.a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f45881f.set(0);
    }

    public void b() {
        this.f45884i.removeMessages(1);
        Handler handler = this.f45884i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.f45882g.incrementAndGet();
    }

    protected boolean f() {
        return this.f45882g.addAndGet(0) >= this.f45877b;
    }

    boolean g() {
        return this.f45885j;
    }

    public void j() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.f45884i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), 5000L);
        Handler handler = this.f45884i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.f45878c);
        this.f45885j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<i> list) {
        if (y.b((List<?>) list)) {
            return;
        }
        this.f45876a.c(list);
    }

    public void a(e eVar) {
        if (this.f45884i.hasMessages(6)) {
            return;
        }
        long jA = y.a(this.f45881f.get(), this.f45886k, this.f45878c);
        if (jA > this.f45878c) {
            Handler handler = this.f45884i;
            handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (jA * 0.1f));
        } else {
            Handler handler2 = this.f45884i;
            handler2.sendMessage(Message.obtain(handler2, 6, eVar));
        }
    }

    private static final class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f45889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s f45890b;

        public a(Handler handler, s sVar) {
            this.f45889a = handler;
            this.f45890b = sVar;
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar) {
            this.f45890b.b(tVar.a());
            this.f45890b.i();
            this.f45890b.f45886k = 0L;
            if (this.f45890b.f()) {
                Handler handler = this.f45889a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.d("TrackManager", this.f45890b.f45880e.v() + " report success " + tVar.a().size() + " 剩余事件数：" + this.f45890b.f45882g.addAndGet(0) + " 个，数据库记录数：" + this.f45890b.f45876a.b() + " 个");
            }
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar, int i10, String str) {
            this.f45890b.a(tVar.a(), str);
            this.f45890b.f45886k = System.currentTimeMillis();
            int iD = this.f45890b.d();
            if (iD <= 10) {
                this.f45889a.removeMessages(3);
                Handler handler = this.f45889a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iD) * 1000);
            }
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.d("TrackManager", this.f45890b.f45880e.v() + " report failed " + tVar.a().size() + " 剩余事件数：" + this.f45890b.f45882g.addAndGet(0) + " 个，数据库记录数：" + this.f45890b.f45876a.b() + " 个 连续失败次数： " + iD);
            }
        }
    }

    private void a(List<i> list) {
        this.f45876a.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.mbridge.msdk.tracker.a.f45661a) {
            return;
        }
        int iA = this.f45876a.a();
        if (com.mbridge.msdk.tracker.a.f45661a) {
            Log.d("TrackManager", this.f45880e.v() + " 删除无效数据的数量 = " + iA + " 当前剩余事件数 = " + this.f45882g.addAndGet(0) + " 数据库中剩余事件数 = " + this.f45876a.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (y.b((List<?>) list)) {
            return;
        }
        int i10 = 0;
        for (i iVar : list) {
            if (!y.b(iVar)) {
                boolean z10 = !iVar.l() && iVar.h() >= this.f45879d;
                boolean z11 = !iVar.m() && iVar.g() < System.currentTimeMillis();
                if (!z10 && !z11) {
                    iVar.a(iVar.h() + 1);
                    iVar.b(3);
                    iVar.a(str);
                    i10++;
                } else {
                    iVar.b(-1);
                }
            }
        }
        this.f45876a.a(list);
        this.f45882g.addAndGet(i10);
    }
}
