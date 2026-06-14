package com.mbridge.msdk.config.dynamic.baseview.video;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.SimpleExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultDataSourceFactory;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f41404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SimpleExoPlayer f41405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f41406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.video.a f41407e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41403a = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f41408f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f41409g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f41410h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f41411i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Handler f41412j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f41413k = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.b();
        }
    }

    public c(Context context, SimpleExoPlayer simpleExoPlayer) {
        this.f41404b = context;
        this.f41405c = simpleExoPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        q0.b("LocalVideoFileMonitor", " 触发 一次检查");
        try {
            File file = new File(this.f41406d);
            if (file.exists()) {
                a(file);
            } else {
                q0.b("LocalVideoFileMonitor", " 资源异常 原因 地址文件不存在");
                if (System.currentTimeMillis() - this.f41408f < this.f41403a) {
                    this.f41412j.postDelayed(this.f41413k, 1000L);
                } else {
                    a("resource buffer exception file is not found");
                }
            }
        } catch (Exception e10) {
            a("resource buffer exception" + e10.getMessage());
        }
    }

    private void d() {
        this.f41408f = 0L;
        this.f41409g = 0L;
        this.f41410h = 0L;
        this.f41411i = 0L;
    }

    private void e() {
        if (this.f41405c != null) {
            com.mbridge.msdk.config.dynamic.baseview.video.a aVar = this.f41407e;
            if (aVar != null) {
                aVar.onBufferingEnd();
            }
            ExtractorMediaSource extractorMediaSourceCreateMediaSource = new ExtractorMediaSource.Factory(new DefaultDataSourceFactory(this.f41404b, "MBridge_ExoPlayer")).createMediaSource(Uri.parse(this.f41406d));
            this.f41405c.setRepeatMode(0);
            this.f41405c.prepare(extractorMediaSourceCreateMediaSource);
            this.f41405c.seekTo(this.f41409g);
            this.f41405c.setPlayWhenReady(true);
        }
        a();
    }

    public void c() {
        a();
        this.f41409g = 0L;
        this.f41410h = 0L;
        this.f41411i = 0L;
        this.f41404b = null;
        this.f41405c = null;
        this.f41407e = null;
    }

    public void a(String str, com.mbridge.msdk.config.dynamic.baseview.video.a aVar, int i10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f41407e = aVar;
        if (i10 > 0) {
            this.f41403a = i10 * 1000;
        }
        this.f41406d = str;
    }

    public boolean a(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException == null || exoPlaybackException.type != 0) {
            return false;
        }
        q0.b("LocalVideoFileMonitor", " 触发 资源异常 监控");
        d();
        com.mbridge.msdk.config.dynamic.baseview.video.a aVar = this.f41407e;
        if (aVar != null) {
            aVar.onBufferingStart();
        }
        this.f41408f = System.currentTimeMillis();
        SimpleExoPlayer simpleExoPlayer = this.f41405c;
        if (simpleExoPlayer != null) {
            this.f41409g = simpleExoPlayer.getCurrentPosition();
        }
        this.f41412j.post(this.f41413k);
        return true;
    }

    private void a(File file) {
        q0.b("LocalVideoFileMonitor", " 资源异常 原因 地址文件存在 但是不完整");
        long length = file.length();
        long jLastModified = file.lastModified();
        long j10 = this.f41410h;
        boolean z10 = false;
        boolean z11 = (j10 == 0 || length == j10) ? false : true;
        long j11 = this.f41411i;
        if (j11 != 0 && jLastModified != j11) {
            z10 = true;
        }
        this.f41410h = length;
        this.f41411i = jLastModified;
        if (z11 || z10) {
            q0.b("LocalVideoFileMonitor", " 资源状态发生过变化 触发播放");
            e();
        } else if (System.currentTimeMillis() - this.f41408f < this.f41403a) {
            this.f41412j.postDelayed(this.f41413k, 1000L);
        } else {
            a("resource buffer time out");
        }
    }

    private void a() {
        this.f41412j.removeCallbacks(this.f41413k);
    }

    private void a(String str) {
        q0.b("LocalVideoFileMonitor", "通知外部 规定时间内 缓冲未成功");
        com.mbridge.msdk.config.dynamic.baseview.video.a aVar = this.f41407e;
        if (aVar != null) {
            aVar.onBufferingTimeOut(str);
            this.f41407e.onPlayError(str);
        }
    }
}
