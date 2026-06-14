package com.mbridge.msdk.video.dynview.util.time;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f46280a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f46281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.util.time.a f46282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f46283d;

    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.video.dynview.util.time.a f46284a;

        public a(long j10, long j11) {
            super(j10, j11);
        }

        void a(com.mbridge.msdk.video.dynview.util.time.a aVar) {
            this.f46284a = aVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.video.dynview.util.time.a aVar = this.f46284a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            com.mbridge.msdk.video.dynview.util.time.a aVar = this.f46284a;
            if (aVar != null) {
                aVar.onTick(j10);
            }
        }
    }

    public b a(long j10) {
        if (j10 < 0) {
            j10 = 1000;
        }
        this.f46281b = j10;
        return this;
    }

    public b b(long j10) {
        this.f46280a = j10;
        return this;
    }

    public void c() {
        if (this.f46283d == null) {
            b();
        }
        this.f46283d.start();
    }

    public b a(com.mbridge.msdk.video.dynview.util.time.a aVar) {
        this.f46282c = aVar;
        return this;
    }

    public void b() {
        a aVar = this.f46283d;
        if (aVar != null) {
            aVar.cancel();
            this.f46283d = null;
        }
        if (this.f46281b <= 0) {
            this.f46281b = this.f46280a + 1000;
        }
        a aVar2 = new a(this.f46280a, this.f46281b);
        this.f46283d = aVar2;
        aVar2.a(this.f46282c);
    }

    public void a(long j10, com.mbridge.msdk.video.dynview.util.time.a aVar) {
        this.f46280a = j10;
        this.f46282c = aVar;
        b();
        a aVar2 = this.f46283d;
        if (aVar2 != null) {
            aVar2.start();
        }
    }

    public void a() {
        a aVar = this.f46283d;
        if (aVar != null) {
            aVar.cancel();
            this.f46283d = null;
        }
    }
}
