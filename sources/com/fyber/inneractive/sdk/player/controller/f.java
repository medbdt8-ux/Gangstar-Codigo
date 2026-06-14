package com.fyber.inneractive.sdk.player.controller;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.player.exoplayer2.audio.MediaCodecAudioRenderer;
import com.fyber.inneractive.sdk.player.exoplayer2.video.MediaCodecVideoRenderer;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends q {
    public final boolean A;
    public final CopyOnWriteArrayList B;
    public com.fyber.inneractive.sdk.player.exoplayer2.source.u C;
    public boolean D;
    public int E;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f16429p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.config.global.r f16430q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f16431r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.g f16432s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16433t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16434u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f16435v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.a[] f16436w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Handler f16437x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b0 f16438y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16439z;

    public f(Context context, boolean z10, com.fyber.inneractive.sdk.config.global.r rVar) {
        Integer numA;
        super(context);
        this.f16433t = 0;
        this.f16434u = 0;
        this.f16435v = false;
        this.f16439z = false;
        this.B = new CopyOnWriteArrayList();
        this.C = null;
        this.E = 0;
        this.A = z10;
        this.f16430q = rVar;
        this.f16431r = IAConfigManager.O.f15250u.f15418b.a("extractor_source_retry_count", 6, 3);
        com.fyber.inneractive.sdk.config.global.features.u uVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.u) rVar.a(com.fyber.inneractive.sdk.config.global.features.u.class) : null;
        this.f16429p = (uVar == null || (numA = uVar.a("max_tries")) == null) ? 0 : numA.intValue();
        IAlog.a("Creating IAExoPlayer2Controller", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void a() {
        if (this.f16432s != null) {
            if (!this.f16439z) {
                this.f16439z = true;
                com.fyber.inneractive.sdk.util.r.f18827a.execute(new e(this));
            }
            b0 b0Var = this.f16438y;
            if (b0Var != null) {
                b0Var.f16417a.clear();
            }
            this.f16438y = null;
        }
        Iterator it = this.B.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.B.clear();
        super.a();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void b(boolean z10) {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar;
        this.f16467n = z10;
        com.fyber.inneractive.sdk.player.exoplayer2.a[] aVarArr = this.f16436w;
        if (aVarArr == null || (gVar = this.f16432s) == null || this.f16439z || aVarArr.length < 2) {
            return;
        }
        gVar.a(new com.fyber.inneractive.sdk.player.exoplayer2.e(aVarArr[1], 2, Float.valueOf(0.0f)));
        this.f16435v = true;
        c(true);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final int c() {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16432s;
        if (gVar == null || this.f16439z) {
            return 0;
        }
        return (int) (gVar.f17587m.c() ? -9223372036854775807L : com.fyber.inneractive.sdk.player.exoplayer2.b.a(gVar.f17587m.a(gVar.a(), gVar.f17580f).f18181f));
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void d(boolean z10) {
        this.f16467n = z10;
        if (this.f16432s == null || this.f16439z) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f16454a.getSystemService("audio");
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f10 = streamVolume / streamMaxVolume;
        IAlog.a(" unmute maxVolume = %d currentVolume = %d targetVolume = %s", Integer.valueOf(streamMaxVolume), Integer.valueOf(streamVolume), Float.valueOf(f10));
        if (streamVolume == 0) {
            IAlog.a("Avoided unmute - Device is muted", new Object[0]);
            return;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.a[] aVarArr = this.f16436w;
        if (aVarArr != null && aVarArr.length >= 2) {
            this.f16432s.a(new com.fyber.inneractive.sdk.player.exoplayer2.e(aVarArr[1], 2, Float.valueOf(f10)));
        }
        this.f16435v = false;
        c(false);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final int e() {
        return this.f16434u;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final int f() {
        return this.f16433t;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final boolean g() {
        return this.f16435v;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final boolean h() {
        return (this.f16432s == null || this.f16439z || this.f16458e != com.fyber.inneractive.sdk.player.enums.b.Playing) ? false : true;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void i() {
        com.fyber.inneractive.sdk.player.enums.b bVar;
        com.fyber.inneractive.sdk.player.enums.b bVar2 = this.f16458e;
        if (bVar2 == com.fyber.inneractive.sdk.player.enums.b.Idle || bVar2 == com.fyber.inneractive.sdk.player.enums.b.Completed || bVar2 == (bVar = com.fyber.inneractive.sdk.player.enums.b.Paused) || bVar2 == com.fyber.inneractive.sdk.player.enums.b.Prepared) {
            IAlog.a("%s paused called when player is in mState: %s ignoring", IAlog.a(this), bVar2);
            return;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16432s;
        if (gVar != null && !this.f16439z) {
            gVar.a(false);
        }
        k();
        a(bVar);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void j() {
        IAlog.a("%sstart called", IAlog.a(this));
        if (h()) {
            return;
        }
        a(com.fyber.inneractive.sdk.player.enums.b.Start_in_progress);
        this.f16432s.a(true);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final int b() {
        long jA;
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16432s;
        if (gVar == null || this.f16439z) {
            return 0;
        }
        if (!gVar.f17587m.c() && gVar.f17585k <= 0) {
            gVar.f17587m.a(gVar.f17591q.f17613a, gVar.f17581g, false);
            jA = com.fyber.inneractive.sdk.player.exoplayer2.b.a(gVar.f17591q.f17615c) + com.fyber.inneractive.sdk.player.exoplayer2.b.a(gVar.f17581g.f18106e);
        } else {
            jA = gVar.f17593s;
        }
        return (int) jA;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final String d() {
        return this.A ? "exo_c" : "exo";
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void a(int i10, boolean z10) {
        IAlog.a("%sseekTo called with %d playAfterSeek = %s", IAlog.a(this), Integer.valueOf(i10), Boolean.valueOf(z10));
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16432s;
        if (gVar == null || this.f16439z) {
            return;
        }
        gVar.a(z10);
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar2 = this.f16432s;
        gVar2.a(gVar2.a(), i10);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void a(Surface surface) {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar;
        IAlog.a("%ssetSurface called with %s", IAlog.a(this), surface);
        com.fyber.inneractive.sdk.player.exoplayer2.a[] aVarArr = this.f16436w;
        if (aVarArr == null || (gVar = this.f16432s) == null || this.f16439z) {
            return;
        }
        gVar.a(new com.fyber.inneractive.sdk.player.exoplayer2.e(aVarArr[0], 1, surface));
    }

    @Override // com.fyber.inneractive.sdk.player.controller.q
    public final void a(boolean z10) {
        if (this.f16432s != null || this.f16439z) {
            return;
        }
        this.D = z10;
        IAlog.a("%sMediaPlayerController: creating media player", IAlog.a(this));
        b0 b0Var = this.f16438y;
        if (b0Var != null) {
            b0Var.f16417a.clear();
        }
        this.f16438y = new b0(this);
        this.f16437x = new Handler(Looper.getMainLooper());
        com.fyber.inneractive.sdk.player.exoplayer2.a[] aVarArr = new com.fyber.inneractive.sdk.player.exoplayer2.a[z10 ? 2 : 1];
        this.f16436w = aVarArr;
        aVarArr[0] = new MediaCodecVideoRenderer(this.f16437x, this.f16438y);
        if (z10) {
            this.f16436w[1] = new MediaCodecAudioRenderer();
        }
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = new com.fyber.inneractive.sdk.player.exoplayer2.g(this.f16436w, new com.fyber.inneractive.sdk.player.exoplayer2.trackselection.d(), new com.fyber.inneractive.sdk.player.exoplayer2.c());
        this.f16432s = gVar;
        gVar.f17579e.add(this.f16438y);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    @Override // com.fyber.inneractive.sdk.player.controller.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r10, int r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.controller.f.a(java.lang.String, int):void");
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.source.u uVar) {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.f16432s;
        if (gVar == null || uVar == null) {
            return;
        }
        if (!gVar.f17587m.c() || gVar.f17588n != null) {
            gVar.f17587m = com.fyber.inneractive.sdk.player.exoplayer2.x.f18183a;
            gVar.f17588n = null;
            Iterator it = gVar.f17579e.iterator();
            while (it.hasNext()) {
                ((b0) it.next()).getClass();
            }
        }
        if (gVar.f17582h) {
            gVar.f17582h = false;
            int i10 = com.fyber.inneractive.sdk.player.exoplayer2.source.z.f17848d;
            gVar.f17589o = gVar.f17576b;
            ((com.fyber.inneractive.sdk.player.exoplayer2.trackselection.g) gVar.f17575a).getClass();
            Iterator it2 = gVar.f17579e.iterator();
            while (it2.hasNext()) {
                ((b0) it2.next()).getClass();
            }
        }
        gVar.f17586l++;
        gVar.f17578d.f17628f.obtainMessage(0, 1, 0, uVar).sendToTarget();
        a(com.fyber.inneractive.sdk.player.enums.b.Preparing);
    }
}
