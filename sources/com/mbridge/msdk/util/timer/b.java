package com.mbridge.msdk.util.timer;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.util.timer.a f45930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f45932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f45933d = 0;

    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.util.timer.a f45934a;

        public a(long j10, long j11) {
            super(j10, j11);
        }

        void a(com.mbridge.msdk.util.timer.a aVar) {
            this.f45934a = aVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.mbridge.msdk.util.timer.a aVar = this.f45934a;
            if (aVar != null) {
                aVar.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            com.mbridge.msdk.util.timer.a aVar = this.f45934a;
            if (aVar != null) {
                aVar.onTick(j10);
            }
        }
    }

    public void a() {
        a aVar = this.f45932c;
        if (aVar != null) {
            aVar.cancel();
            this.f45932c = null;
        }
    }

    public b b(long j10) {
        this.f45933d = j10;
        return this;
    }

    public void c() {
        if (this.f45932c == null) {
            b();
        }
        this.f45932c.start();
    }

    public void b() {
        a aVar = this.f45932c;
        if (aVar != null) {
            aVar.cancel();
            this.f45932c = null;
        }
        if (this.f45931b <= 0) {
            this.f45931b = this.f45933d + 1000;
        }
        a aVar2 = new a(this.f45933d, this.f45931b);
        this.f45932c = aVar2;
        aVar2.a(this.f45930a);
    }

    public b a(long j10) {
        if (j10 < 0) {
            j10 = 1000;
        }
        this.f45931b = j10;
        return this;
    }

    public b a(com.mbridge.msdk.util.timer.a aVar) {
        this.f45930a = aVar;
        return this;
    }
}
