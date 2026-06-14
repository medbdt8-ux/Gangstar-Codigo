package com.mbridge.msdk.config.component.common.network.retry;

import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduledFuture<?> f40690d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f40692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.nori.model.a f40693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.network.a f40694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f40695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.mbridge.msdk.config.component.nori.monitor.b f40696j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.connect.socket.a f40687a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.connect.okhttp.a f40688b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f40689c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduledExecutorService f40691e = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f40697k = new AtomicInteger(0);

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f40698a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Retry-InstanceScheduler-" + System.currentTimeMillis() + "-" + this.f40698a.getAndIncrement());
            thread.setDaemon(true);
            return thread;
        }
    }

    class b implements com.mbridge.msdk.config.component.common.network.retry.a {
        b() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.a
        public void a() {
            c.this.a();
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.a
        public void b() {
            c.this.g();
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.common.network.retry.c$c, reason: collision with other inner class name */
    class C0479c implements com.mbridge.msdk.config.component.common.network.retry.b {
        C0479c() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.b
        public void a() {
            c.this.a();
        }
    }

    class d implements com.mbridge.msdk.config.component.common.network.retry.a {
        d() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.a
        public void a() {
            c.this.a();
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.a
        public void b() {
            c.this.g();
        }
    }

    class e implements com.mbridge.msdk.config.component.common.network.retry.b {
        e() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.retry.b
        public void a() {
            c.this.a();
        }
    }

    private static class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final f f40704b = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f40705a = new ThreadPoolExecutor(3, 5, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(100), new a(), new ThreadPoolExecutor.DiscardOldestPolicy());

        class a implements ThreadFactory {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicInteger f40706a = new AtomicInteger(1);

            a() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "Retry-NetworkThread-" + this.f40706a.getAndIncrement());
                thread.setDaemon(true);
                return thread;
            }
        }

        private f() {
        }

        public static f a() {
            return f40704b;
        }

        public ThreadPoolExecutor b() {
            return this.f40705a;
        }
    }

    public c(String str, com.mbridge.msdk.config.component.nori.model.a aVar, com.mbridge.msdk.config.component.common.network.a aVar2, com.mbridge.msdk.config.component.common.network.result.a aVar3) {
        this.f40692f = str;
        this.f40693g = aVar;
        this.f40694h = aVar2;
        this.f40695i = aVar3;
        this.f40696j = aVar3.a();
        b();
    }

    private void d() {
        com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar;
        try {
            try {
                this.f40688b = new com.mbridge.msdk.config.component.common.network.connect.okhttp.a(this.f40693g, this.f40695i, this.f40694h);
                h();
                this.f40688b.a(this.f40692f);
                aVar = this.f40688b;
                if (aVar == null) {
                    return;
                }
            } catch (Exception e10) {
                this.f40695i.c(0);
                this.f40695i.b(0);
                this.f40695i.a(e10.getMessage());
                g();
                aVar = this.f40688b;
                if (aVar == null) {
                    return;
                }
            }
            aVar.a();
        } catch (Throwable th) {
            com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar2 = this.f40688b;
            if (aVar2 != null) {
                aVar2.a();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f40689c) {
            q0.c("RequestRetry", "重试任务已被取消，停止执行");
            return;
        }
        String strI = this.f40693g.i();
        strI.hashCode();
        if (strI.equals("TCP")) {
            f();
        } else if (strI.equals("HTTP")) {
            d();
        }
    }

    private void f() {
        com.mbridge.msdk.config.component.common.network.connect.socket.a aVar;
        try {
            try {
                this.f40687a = new com.mbridge.msdk.config.component.common.network.connect.socket.a(this.f40693g, this.f40695i, this.f40694h);
                i();
                this.f40687a.a(this.f40692f);
                aVar = this.f40687a;
                if (aVar == null) {
                    return;
                }
            } catch (Exception e10) {
                this.f40695i.c(0);
                this.f40695i.b(0);
                this.f40695i.a(e10.getMessage());
                g();
                aVar = this.f40687a;
                if (aVar == null) {
                    return;
                }
            }
            aVar.a();
        } catch (Throwable th) {
            com.mbridge.msdk.config.component.common.network.connect.socket.a aVar2 = this.f40687a;
            if (aVar2 != null) {
                aVar2.a();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f40689c) {
            q0.c("RequestRetry", "重试任务已被取消，停止调度重试");
            return;
        }
        this.f40697k.incrementAndGet();
        if (this.f40697k.get() >= this.f40693g.g()) {
            q0.c("RequestRetry", "重试次数已达上限: " + this.f40697k.get());
            com.mbridge.msdk.config.component.common.network.a aVar = this.f40694h;
            if (aVar != null) {
                aVar.d(this.f40695i);
            }
            a();
            return;
        }
        q0.b("RequestRetry", "重试 次数 " + this.f40697k.get());
        try {
            ScheduledExecutorService scheduledExecutorService = this.f40691e;
            if (scheduledExecutorService != null) {
                this.f40690d = scheduledExecutorService.schedule(new Runnable() { // from class: com.mbridge.msdk.config.component.common.network.retry.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f40708a.c();
                    }
                }, this.f40693g.h(), TimeUnit.SECONDS);
                q0.c("RequestRetry", "已调度第 " + this.f40697k.get() + " 次重试");
            }
        } catch (Exception e10) {
            q0.b("RequestRetry", "调度重试任务失败: " + e10.getMessage());
            com.mbridge.msdk.config.component.common.network.a aVar2 = this.f40694h;
            if (aVar2 != null) {
                aVar2.d(this.f40695i);
            }
            a();
        }
    }

    private void h() {
        com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar = this.f40688b;
        if (aVar != null) {
            aVar.a(new d());
        }
        com.mbridge.msdk.config.component.nori.monitor.b bVar = this.f40696j;
        if (bVar != null) {
            bVar.a(new e());
        }
    }

    private void i() {
        com.mbridge.msdk.config.component.common.network.connect.socket.a aVar = this.f40687a;
        if (aVar != null) {
            aVar.a(new b());
        }
        com.mbridge.msdk.config.component.nori.monitor.b bVar = this.f40696j;
        if (bVar != null) {
            bVar.a(new C0479c());
        }
    }

    private void j() {
        ScheduledExecutorService scheduledExecutorService = this.f40691e;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        try {
            q0.c("RequestRetry", "正在关闭独立调度器");
            this.f40691e.shutdown();
            if (this.f40691e.awaitTermination(5L, TimeUnit.SECONDS)) {
                q0.c("RequestRetry", "独立调度器已成功关闭");
            } else {
                q0.d("RequestRetry", "独立调度器未能在5秒内关闭，强制关闭");
                this.f40691e.shutdownNow();
            }
        } catch (InterruptedException e10) {
            q0.b("RequestRetry", "关闭独立调度器时被中断: " + e10.getMessage());
            this.f40691e.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f40689c) {
            return;
        }
        q0.c("RequestRetry", "取消所有重试任务");
        this.f40689c = true;
        ScheduledFuture<?> scheduledFuture = this.f40690d;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.f40690d.cancel(true);
            q0.c("RequestRetry", "已取消当前重试调度任务");
        }
        com.mbridge.msdk.config.component.common.network.connect.socket.a aVar = this.f40687a;
        if (aVar != null) {
            aVar.a();
            q0.c("RequestRetry", "已取消TCP连接");
        }
        com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar2 = this.f40688b;
        if (aVar2 != null) {
            aVar2.a();
            q0.c("RequestRetry", "已取消HTTP连接");
        }
        j();
    }

    private void b() {
        try {
            this.f40691e = Executors.newSingleThreadScheduledExecutor(new a());
            q0.c("RequestRetry", "创建独立调度器成功");
        } catch (Exception e10) {
            q0.b("RequestRetry", "创建独立调度器失败: " + e10.getMessage());
        }
    }

    public void c() {
        if (this.f40689c) {
            q0.c("RequestRetry", "重试任务已被取消，跳过执行");
        } else {
            f.a().b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.common.network.retry.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40709a.e();
                }
            });
        }
    }
}
