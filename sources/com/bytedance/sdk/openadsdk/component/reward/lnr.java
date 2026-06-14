package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.b;
import com.bytedance.sdk.openadsdk.core.exu.mml.qdl;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy;
import l0.a;
import l0.c;

/* JADX INFO: loaded from: classes4.dex */
public class lnr implements a {
    private qdl.InterfaceC0222qdl jpc;
    private final p0.a lnr;
    private final qdl qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final ljh f12663ud;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private long f12664wd;
    private boolean mml = true;
    private long mzz = 0;
    private boolean mo = false;

    private static class qdl implements k0.a {
        private long jpc;
        private final com.bytedance.sdk.openadsdk.mml.wd lnr;
        private long mml;
        private CountDownTimer mo;
        private int mzz = 0;
        private final long qdl;
        private long tvp;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private final p0.a f12665ud;

        /* JADX INFO: renamed from: wd, reason: collision with root package name */
        private a.c f12666wd;

        public qdl(long j10, p0.a aVar, com.bytedance.sdk.openadsdk.mml.wd wdVar) {
            this.qdl = j10;
            this.f12665ud = aVar;
            this.lnr = wdVar;
        }

        public int bjy() {
            return 0;
        }

        public void exu() {
            this.mzz = 0;
            CountDownTimer countDownTimer = this.mo;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.mo = null;
            }
            if (this.f12666wd != null) {
                this.f12666wd = null;
            }
        }

        public void fs() {
            this.mzz = 2;
            this.mml = this.jpc;
            CountDownTimer countDownTimer = this.mo;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.mo = null;
            }
        }

        @Override // k0.a
        public boolean jpc() {
            return this.mzz == 0;
        }

        public long jtx() {
            return this.qdl;
        }

        @Override // k0.a
        public boolean lnr() {
            return false;
        }

        @Override // k0.a
        public int mml() {
            return 0;
        }

        @Override // k0.a
        public int mzz() {
            return 0;
        }

        @Override // k0.a
        public boolean qdl() {
            return false;
        }

        public long rdp() {
            return 0L;
        }

        public void rq() {
            if (this.mzz == 1) {
                return;
            }
            this.mzz = 1;
            final long jJtx = jtx();
            if (this.mml >= jJtx) {
                this.mml = 0L;
            }
            final long j10 = jJtx - this.mml;
            CountDownTimer countDownTimer = new CountDownTimer(j10, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.lnr.qdl.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (qdl.this.f12666wd != null) {
                        a.c cVar = qdl.this.f12666wd;
                        long j11 = jJtx;
                        cVar.qdl(j11, j11);
                    }
                    qdl.this.mzz = 4;
                    qdl.this.jpc = jJtx;
                    qdl.this.mml = jJtx;
                    if (qdl.this.f12666wd != null) {
                        qdl.this.f12666wd.qdl(qdl.this.yt(), 100);
                    }
                    bjy.qdl qdlVar = new bjy.qdl();
                    qdlVar.ud(jJtx);
                    qdlVar.mml(jJtx);
                    qdlVar.lnr(qdl.this.rdp());
                    qdlVar.mml(qdl.this.bjy());
                    qdlVar.qdl(qdl.this.tvp());
                    com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.ud(qdl.this.f12665ud, qdlVar, qdl.this.lnr);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j11) {
                    long j12 = (j10 - j11) + qdl.this.mml;
                    qdl.this.jpc = j12;
                    if (qdl.this.f12666wd != null) {
                        qdl.this.f12666wd.qdl(j12, jJtx);
                    }
                }
            };
            this.mo = countDownTimer;
            countDownTimer.start();
        }

        public void to() {
            this.jpc = 0L;
            rq();
        }

        public long tvp() {
            return this.tvp;
        }

        @Override // k0.a
        public boolean wd() {
            return this.mzz == 2;
        }

        public long yt() {
            return this.jpc;
        }

        @Override // k0.a
        public boolean mo() {
            return this.mzz == 1;
        }

        @Override // k0.a
        public boolean ud() {
            return this.mzz == 4;
        }

        public void ud(long j10) {
            this.mml = j10;
        }

        public void qdl(long j10) {
            this.tvp = j10;
        }

        public void qdl(a.c cVar) {
            this.f12666wd = cVar;
        }
    }

    public lnr(ljh ljhVar, com.bytedance.sdk.openadsdk.mml.wd wdVar) {
        p0.a aVar = new p0.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.lnr.1
        };
        this.lnr = aVar;
        this.f12663ud = ljhVar;
        b bVarTdy = ljhVar.tdy();
        long j10 = 10;
        long jMo = bVarTdy != null ? (long) bVarTdy.mo() : 10L;
        if (jMo <= 0) {
            bVarTdy.qdl(10.0d);
        } else {
            j10 = jMo;
        }
        this.qdl = new qdl(j10 * 1000, aVar, wdVar);
    }

    @Override // l0.a
    public boolean bjy() {
        return false;
    }

    @Override // l0.a
    public boolean exu() {
        return this.qdl.ud();
    }

    @Override // l0.a
    public c fs() {
        return null;
    }

    @Override // l0.a
    public int jpc() {
        return 0;
    }

    public long jtx() {
        return this.f12664wd;
    }

    @Override // l0.a
    public void lnr() {
        this.qdl.rq();
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.ud(mo());
        qdlVar.mml(tvp());
        qdlVar.lnr(wd());
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.ud(this.lnr, qdlVar);
        qdl.InterfaceC0222qdl interfaceC0222qdl = this.jpc;
        if (interfaceC0222qdl != null) {
            interfaceC0222qdl.qdl(1);
        }
    }

    @Override // l0.a
    public void mml() {
        this.qdl.exu();
    }

    @Override // l0.a
    public long mo() {
        return this.qdl.yt();
    }

    @Override // l0.a
    public void mzz() {
        mml();
    }

    @Override // l0.a
    public boolean qdl(float f10) {
        return false;
    }

    @Override // l0.a
    public boolean rdp() {
        return false;
    }

    @Override // l0.a
    public k0.a rq() {
        return this.qdl;
    }

    @Override // l0.a
    public int to() {
        return com.bykv.vk.openvk.qdl.qdl.ud.mml.qdl.qdl(this.qdl.jpc, this.qdl.qdl);
    }

    @Override // l0.a
    public long tvp() {
        return this.qdl.jtx();
    }

    @Override // l0.a
    public void ud() {
        this.qdl.fs();
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.ud(mo());
        qdlVar.mml(tvp());
        qdlVar.lnr(wd());
        qdlVar.qdl(jtx());
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(this.lnr, qdlVar);
        qdl.InterfaceC0222qdl interfaceC0222qdl = this.jpc;
        if (interfaceC0222qdl != null) {
            interfaceC0222qdl.qdl(2);
        }
    }

    @Override // l0.a
    public long wd() {
        return 0L;
    }

    public p0.a yt() {
        return this.lnr;
    }

    @Override // l0.a
    public void qdl(long j10) {
        this.f12664wd = j10;
        qdl qdlVar = this.qdl;
        if (qdlVar != null) {
            qdlVar.qdl(j10);
        }
    }

    @Override // l0.a
    public void qdl(boolean z10, int i10) {
        mml();
    }

    @Override // l0.a
    public boolean qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        this.mo = lnrVar.rq();
        if (lnrVar.to() > 0) {
            this.qdl.ud(lnrVar.to());
        }
        lnrVar.ud(com.bytedance.sdk.openadsdk.jyq.qdl.qdl("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(this.f12663ud, this.lnr, lnrVar);
        this.qdl.rq();
        qdl.InterfaceC0222qdl interfaceC0222qdl = this.jpc;
        if (interfaceC0222qdl != null) {
            interfaceC0222qdl.qdl(1);
        }
        return true;
    }

    @Override // l0.a
    public void qdl(boolean z10, String str) {
        this.mo = z10;
    }

    @Override // l0.a
    public void qdl(a.c cVar) {
        this.qdl.qdl(cVar);
    }

    public void qdl(qdl.InterfaceC0222qdl interfaceC0222qdl) {
        this.jpc = interfaceC0222qdl;
    }

    @Override // l0.a
    public void qdl() {
        this.qdl.to();
    }
}
