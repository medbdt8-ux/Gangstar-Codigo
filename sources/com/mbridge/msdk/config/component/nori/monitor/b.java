package com.mbridge.msdk.config.component.nori.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.audiomob.sdk.data.responses.TimeValue;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f41071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f41072b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f41073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerThread f41074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f41075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f41076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f41077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.b f41078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.retry.b f41079i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.b("MonitorNetworkTimeout", "超时结束触发");
            if (b.this.f41076f != null && !b.this.f41077g.h()) {
                b.this.a();
                b.this.f41076f.d(b.this.f41077g);
            }
            b.this.e();
        }
    }

    public b(long j10) {
        if (this.f41071a < 0) {
            this.f41071a = 30L;
        } else {
            this.f41071a = j10;
        }
    }

    public void d() {
        Runnable runnable;
        if (this.f41072b) {
            q0.d("MonitorNetworkTimeout", "已经启动监控条件 不满足");
            return;
        }
        this.f41072b = true;
        try {
            HandlerThread handlerThread = new HandlerThread("NetComponentThread");
            this.f41074d = handlerThread;
            handlerThread.start();
            this.f41073c = new Handler(this.f41074d.getLooper());
            c();
        } catch (Exception e10) {
            q0.b("MonitorNetworkTimeout", "初始化MonitorPlayerTimeout失败：" + e10.getMessage());
            this.f41073c = new Handler(Looper.getMainLooper());
            c();
        }
        if (this.f41073c == null) {
            e();
            com.mbridge.msdk.config.component.common.network.a aVar = this.f41076f;
            if (aVar != null) {
                aVar.d(this.f41077g);
            }
        }
        q0.c("MonitorNetworkTimeout", "开始网络请求，超时时间：" + this.f41071a + TimeValue.UNIT_MILLISECOND);
        Handler handler = this.f41073c;
        if (handler == null || (runnable = this.f41075e) == null) {
            return;
        }
        handler.postDelayed(runnable, this.f41071a * 1000);
    }

    public void e() {
        Runnable runnable;
        if (this.f41072b) {
            this.f41072b = false;
            Handler handler = this.f41073c;
            if (handler != null && (runnable = this.f41075e) != null) {
                handler.removeCallbacks(runnable);
            }
            q0.c("MonitorNetworkTimeout", "停止net超时监控");
        }
    }

    private void c() {
        this.f41075e = new a();
    }

    public void a(com.mbridge.msdk.config.component.common.network.b bVar) {
        this.f41078h = bVar;
    }

    public void b() {
        try {
            e();
            Handler handler = this.f41073c;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f41073c = null;
            }
            HandlerThread handlerThread = this.f41074d;
            try {
                if (handlerThread != null) {
                    try {
                        handlerThread.quitSafely();
                        this.f41074d.join(1000L);
                    } catch (InterruptedException e10) {
                        q0.d("MonitorNetworkTimeout", "等待HandlerThread退出时被中断：" + e10.getMessage());
                        Thread.currentThread().interrupt();
                    } catch (Exception e11) {
                        q0.b("MonitorNetworkTimeout", "清理HandlerThread时发生异常：" + e11.getMessage());
                    }
                    this.f41074d = null;
                }
                this.f41075e = null;
                this.f41072b = false;
                q0.c("MonitorNetworkTimeout", "MonitorNetworkTimeout资源已完全清理");
            } catch (Throwable th) {
                this.f41074d = null;
                throw th;
            }
        } catch (Exception e12) {
            q0.b("MonitorNetworkTimeout", "销毁MonitorNetworkTimeout时发生异常：" + e12.getMessage());
        }
    }

    public void a(com.mbridge.msdk.config.component.common.network.retry.b bVar) {
        this.f41079i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            if (this.f41078h != null) {
                q0.c("MonitorNetworkTimeout", "取消网络请求");
                this.f41078h.a();
            }
            if (this.f41079i != null) {
                q0.c("MonitorNetworkTimeout", "取消重试任务");
                this.f41079i.a();
            }
        } catch (Exception e10) {
            q0.b("MonitorNetworkTimeout", "取消任务时发生异常：" + e10.getMessage());
        }
    }

    public void a(com.mbridge.msdk.config.component.common.network.result.a aVar) {
        this.f41077g = aVar;
    }

    public void a(com.mbridge.msdk.config.component.common.network.a aVar) {
        this.f41076f = aVar;
    }
}
