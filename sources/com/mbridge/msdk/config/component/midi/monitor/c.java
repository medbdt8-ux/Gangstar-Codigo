package com.mbridge.msdk.config.component.midi.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.C;
import androidx.webkit.ProxyConfig;
import com.audiomob.sdk.data.responses.TimeValue;
import com.mbridge.msdk.foundation.tools.q0;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f41008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f41009c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f41013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f41014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f41015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f41016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.config.component.midi.monitor.a f41017k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f41019m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41010d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f41011e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41012f = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f41018l = 0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f41017k != null) {
                c.this.f41017k.a("播放超时：从创建到第一帧播放超过 " + c.this.f41008b + TimeValue.UNIT_MILLISECOND);
            }
            c.this.g();
        }
    }

    public c(int i10, String str) {
        this.f41007a = 3;
        this.f41019m = str;
        this.f41008b = i10 > 0 ? i10 : C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        this.f41007a = i10 / 1000;
        try {
            HandlerThread handlerThread = new HandlerThread("PlayerComponentThread");
            this.f41014h = handlerThread;
            handlerThread.start();
            this.f41013g = new Handler(this.f41014h.getLooper());
            d();
        } catch (Exception e10) {
            q0.b("MonitorPlayerTimeout", "初始化MonitorPlayerTimeout失败：" + e10.getMessage());
            this.f41013g = new Handler(Looper.getMainLooper());
            d();
        }
    }

    private void d() {
        this.f41015i = new a();
        this.f41016j = new b();
    }

    public void e() {
        Runnable runnable;
        if (!this.f41010d || this.f41012f) {
            return;
        }
        this.f41012f = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f41009c;
        q0.c("MonitorPlayerTimeout", "第一帧播放完成，耗时：" + jCurrentTimeMillis + TimeValue.UNIT_MILLISECOND);
        Handler handler = this.f41013g;
        if (handler != null && (runnable = this.f41016j) != null) {
            handler.removeCallbacks(runnable);
        }
        if (jCurrentTimeMillis > this.f41008b) {
            q0.d("MonitorPlayerTimeout", "播放超时，但第一帧已播放，耗时：" + jCurrentTimeMillis + TimeValue.UNIT_MILLISECOND);
        }
        g();
    }

    public void f() {
        Runnable runnable;
        if (this.f41013g == null) {
            g();
            com.mbridge.msdk.config.component.midi.monitor.a aVar = this.f41017k;
            if (aVar != null) {
                aVar.a(" playerHandler 异常 ");
            }
        }
        if (this.f41010d) {
            q0.d("MonitorPlayerTimeout", "已经启动监控条件 不满足");
            return;
        }
        this.f41010d = true;
        this.f41011e = false;
        this.f41012f = false;
        this.f41018l = 0;
        this.f41009c = System.currentTimeMillis();
        q0.c("MonitorPlayerTimeout", "开始播放超时监控，超时时间：" + this.f41008b + TimeValue.UNIT_MILLISECOND);
        Handler handler = this.f41013g;
        if (handler != null && (runnable = this.f41016j) != null) {
            handler.postDelayed(runnable, this.f41008b);
        }
        a();
    }

    public void g() {
        if (this.f41010d) {
            this.f41010d = false;
            Handler handler = this.f41013g;
            if (handler != null) {
                Runnable runnable = this.f41015i;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                Runnable runnable2 = this.f41016j;
                if (runnable2 != null) {
                    this.f41013g.removeCallbacks(runnable2);
                }
            }
            q0.c("MonitorPlayerTimeout", "停止播放超时监控");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        if (!this.f41010d || this.f41011e || TextUtils.isEmpty(this.f41019m)) {
            q0.b("MonitorPlayerTimeout", "check 条件 不满足");
            return;
        }
        try {
            String strC = c();
            if (TextUtils.isEmpty(strC)) {
                this.f41018l++;
                q0.d("MonitorPlayerTimeout", "检查本地地址次数 " + this.f41018l);
                if (this.f41018l >= this.f41007a) {
                    q0.d("MonitorPlayerTimeout", "检查本地地址次数已达上限，停止检查");
                    return;
                }
                Handler handler = this.f41013g;
                if (handler == null || (runnable2 = this.f41015i) == null) {
                    return;
                }
                handler.postDelayed(runnable2, 1000L);
                return;
            }
            this.f41011e = true;
            q0.c("MonitorPlayerTimeout", "本地视频地址准备完成：" + strC);
            com.mbridge.msdk.config.component.midi.monitor.a aVar = this.f41017k;
            if (aVar != null) {
                aVar.b(strC);
            }
            Handler handler2 = this.f41013g;
            if (handler2 == null || (runnable3 = this.f41015i) == null) {
                return;
            }
            handler2.removeCallbacks(runnable3);
        } catch (Exception e10) {
            q0.b("MonitorPlayerTimeout", "检查本地地址异常：" + e10.getMessage());
            Handler handler3 = this.f41013g;
            if (handler3 == null || (runnable = this.f41015i) == null) {
                return;
            }
            handler3.postDelayed(runnable, 1000L);
        }
    }

    private String c() {
        try {
            if (this.f41019m.startsWith(AdPayload.FILE_SCHEME) || this.f41019m.startsWith("/")) {
                File file = new File(this.f41019m.replace(AdPayload.FILE_SCHEME, ""));
                if (file.exists() && file.isFile()) {
                    return this.f41019m;
                }
            }
            if (this.f41019m.startsWith(ProxyConfig.MATCH_HTTP)) {
                com.mbridge.msdk.config.component.common.file.b bVarE = com.mbridge.msdk.config.component.common.file.a.e(this.f41019m);
                String strA = bVarE != null ? bVarE.a() : "";
                File file2 = new File(strA.replace(AdPayload.FILE_SCHEME, ""));
                if (file2.exists() && file2.isFile()) {
                    return strA;
                }
            }
            return null;
        } catch (Exception e10) {
            q0.b("MonitorPlayerTimeout", "获取本地视频地址异常：" + e10.getMessage());
            return null;
        }
    }

    public void b() {
        try {
            g();
            Handler handler = this.f41013g;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f41013g = null;
            }
            HandlerThread handlerThread = this.f41014h;
            try {
                if (handlerThread != null) {
                    try {
                        handlerThread.quitSafely();
                        this.f41014h.join(1000L);
                    } catch (InterruptedException e10) {
                        q0.d("MonitorPlayerTimeout", "等待HandlerThread退出时被中断：" + e10.getMessage());
                        Thread.currentThread().interrupt();
                    } catch (Exception e11) {
                        q0.b("MonitorPlayerTimeout", "清理HandlerThread时发生异常：" + e11.getMessage());
                    }
                    this.f41014h = null;
                }
                this.f41015i = null;
                this.f41016j = null;
                this.f41017k = null;
                this.f41010d = false;
                this.f41011e = false;
                this.f41012f = false;
                this.f41018l = 0;
                q0.c("MonitorPlayerTimeout", "MonitorPlayerTimeout资源已完全清理");
            } catch (Throwable th) {
                this.f41014h = null;
                throw th;
            }
        } catch (Exception e12) {
            q0.b("MonitorPlayerTimeout", "销毁MonitorPlayerTimeout时发生异常：" + e12.getMessage());
        }
    }

    public void a(com.mbridge.msdk.config.component.midi.monitor.a aVar) {
        this.f41017k = aVar;
    }
}
