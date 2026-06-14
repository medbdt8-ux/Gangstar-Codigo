package com.bytedance.sdk.openadsdk.core.exu.mml;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.utils.tvp;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.exu.mml.lnr;
import com.bytedance.sdk.openadsdk.core.exu.ud.mzz;
import com.bytedance.sdk.openadsdk.core.fs.mo;
import com.bytedance.sdk.openadsdk.core.model.aaj;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.rq.mml;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.mml.wd;
import com.bytedance.sdk.openadsdk.rdp.rdp;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.gy;
import com.bytedance.sdk.openadsdk.utils.jtx;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.a;
import l0.c;
import m0.f;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends com.bytedance.sdk.openadsdk.core.exu.qdl.qdl {
    private long ag;
    private long ax;
    private final AtomicBoolean cx;
    protected boolean fco;
    private InterfaceC0222qdl gt;
    private final wd gy;
    protected long hzv;
    final lnr.ud mrf;
    private final int om;
    private final Runnable wak;

    /* JADX INFO: renamed from: wc, reason: collision with root package name */
    private boolean f12789wc;
    private boolean yh;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.exu.mml.qdl$qdl, reason: collision with other inner class name */
    public interface InterfaceC0222qdl {
        void qdl(int i10);
    }

    public qdl(Context context, ViewGroup viewGroup, ljh ljhVar, wd wdVar) {
        super(context, ljhVar, viewGroup);
        this.ax = 0L;
        this.ag = 0L;
        this.f12789wc = false;
        this.hzv = 0L;
        this.fco = false;
        this.cx = new AtomicBoolean(false);
        this.mrf = new AnonymousClass1();
        this.wak = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa != null) {
                    qdl.this.jtx();
                    ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa.qdl();
                }
            }
        };
        this.gy = wdVar;
        this.om = ljhVar.fz();
        if (ljhVar.qh() && this.xmv != null) {
            if (this.vu == null) {
                this.vu = mo.qdl();
            }
            this.vu.qdl(this.xmv, ljhVar);
        }
        mzz mzzVar = new mzz(context.getApplicationContext(), new rdp(context), true, 17, this.jpc, this);
        this.f12798wd = mzzVar;
        mzzVar.qdl(this);
    }

    protected void jtx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl
    public boolean uw() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cx() {
        int i10 = this.bch.mo;
        int iXi = (i10 == 2 || i10 == 1) ? yt.mml().xi() * 1000 : i10 == 4 ? yt.mml().tvp(String.valueOf(this.om)) : 5000;
        this.lnr.removeCallbacks(this.wak);
        this.lnr.postDelayed(this.wak, iXi);
    }

    private boolean gt() {
        return gy() == null || this.mo == null || (!mml.qdl(this.jpc.ra()) ? this.jpc.xdk() != null : this.jpc.kr() != null) || this.jpc.gg() == 1;
    }

    private void om() {
        this.mo.lnr(ekw());
        this.mo.qdl(this.bch);
        this.ax = System.currentTimeMillis();
        this.f12798wd.lnr(8);
        this.f12798wd.lnr(0);
        qdl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).mo == null) {
                    return;
                }
                qdl.this.ax = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.mml(0);
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).mo.qdl(true, ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).tvp, ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jtx);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean wak() {
        return this.jpc.nv() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wc() {
        ud(this.gy);
        this.bch.mzz = this.mo.aaj();
        if (ljh.mo(this.jpc)) {
            com.bytedance.sdk.openadsdk.yt.lnr.qdl(new com.bytedance.sdk.openadsdk.yt.mml() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.2
                @Override // com.bytedance.sdk.openadsdk.yt.mml
                public com.bytedance.sdk.openadsdk.yt.ud.qdl generatorModel() {
                    com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVar = new com.bytedance.sdk.openadsdk.yt.ud.qdl();
                    try {
                        qdlVar.ud("video_player");
                        qdlVar.mml(gy.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc));
                        qdlVar.qdl(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return qdlVar;
                }
            });
        }
        kdv();
        this.aaj.set(false);
        this.cx.set(false);
        qdl(this.gy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh() {
        if (this.f12798wd == null) {
            return;
        }
        this.lnr.removeCallbacks(this.wak);
        this.f12798wd.ud();
        this.ag = System.currentTimeMillis() - this.ax;
        if (!this.f12789wc) {
            this.f12789wc = true;
            long j10 = this.ekw;
            ud(j10, j10);
            long j11 = this.ekw;
            this.tvp = j11;
            this.to = j11;
            ud(this.gy);
        }
        a.c cVar = this.koa;
        if (cVar != null) {
            cVar.qdl(this.ag, com.bykv.vk.openvk.qdl.qdl.ud.mml.qdl.qdl(this.tvp, this.ekw));
        }
        this.rdp = true;
    }

    public void ag() {
        mo moVar = this.vu;
        if (moVar != null) {
            moVar.qdl(13);
        }
    }

    public void ax() {
        mo moVar = this.vu;
        if (moVar != null) {
            moVar.qdl(2);
        }
    }

    public void fco() {
        this.mrf.qdl((k0.a) null, 0, 0);
    }

    public f gy() {
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            return mzzVar.exu();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public void mml() {
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return;
        }
        lnrVar.fs();
        this.mo = null;
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.tvp();
        }
        this.lnr.removeCallbacks(this.wak);
        this.lnr.removeCallbacksAndMessages(null);
        mo moVar = this.vu;
        if (moVar != null) {
            moVar.mml();
        }
    }

    public void mo(boolean z10) {
        this.yh = z10;
    }

    public void mrf() {
        com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
        if (this.f12789wc || !this.aaj.get()) {
            return;
        }
        vu();
        com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = this.jpc.zm();
        if (mmlVarZm == null || (mmlVarQdl = mmlVarZm.qdl()) == null) {
            return;
        }
        mmlVarQdl.lnr(mo());
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public void mzz() {
        mml();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.exu.mml.qdl$1, reason: invalid class name */
    class AnonymousClass1 implements lnr.ud {

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private boolean f12790ud = true;

        AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void lnr(k0.a aVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void mml(k0.a aVar) {
            com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
            com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.zm();
            if (mmlVarZm != null && (mmlVarQdl = mmlVarZm.qdl()) != null) {
                mmlVarQdl.ud(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).tvp);
            }
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 3);
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(0);
            }
            if (qdl.this.gt != null) {
                qdl.this.gt.qdl(2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void mzz(k0.a aVar) {
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 0);
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(1);
            }
            if (qdl.this.gt != null) {
                qdl.this.gt.qdl(1);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar) {
            com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
            if (qdl.this.cx.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(9);
                            } catch (Exception unused2) {
                            }
                        }
                        qdl.this.yh();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.zm();
                if (mmlVarZm != null && (mmlVarQdl = mmlVarZm.qdl()) != null) {
                    long jMo = qdl.this.mo();
                    mmlVarQdl.mml(jMo);
                    mmlVarQdl.mzz(jMo);
                }
                com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 5);
                com.bytedance.sdk.openadsdk.bch.qdl.lnr.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 5);
                if (qdl.this.gt != null) {
                    qdl.this.gt.qdl(3);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void ud(k0.a aVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.removeCallbacks(qdl.this.wak);
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.ud();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void ud(k0.a aVar, int i10) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, long j10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            if (!((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).aaj.get()) {
                qdl.this.koa();
            }
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).uw = false;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.removeCallbacks(qdl.this.wak);
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.ud();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).aaj.get()) {
                qdl qdlVar = qdl.this;
                qdlVar.hzv = j10;
                qdlVar.qdl(qdlVar.gy);
                qdl.this.hzv();
            }
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.lnr();
            }
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 0);
            if (qdl.this.gt != null) {
                qdl.this.gt.qdl(1);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar2) {
            com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            aVar2.qdl();
            aVar2.ud();
            aVar2.lnr();
            if (ljh.mo(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc)) {
                com.bytedance.sdk.openadsdk.yt.lnr.lnr(new com.bytedance.sdk.openadsdk.yt.mml() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.5
                    @Override // com.bytedance.sdk.openadsdk.yt.mml
                    public com.bytedance.sdk.openadsdk.yt.ud.qdl generatorModel() {
                        com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVar = new com.bytedance.sdk.openadsdk.yt.ud.qdl();
                        try {
                            qdlVar.ud("video_player");
                            qdlVar.mml(gy.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc));
                            qdlVar.qdl(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return qdlVar;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.removeCallbacks(qdl.this.wak);
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.ud();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa.ud(qdl.this.ag, com.bykv.vk.openvk.qdl.qdl.ud.mml.qdl.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).tvp, ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).ekw));
                    }
                }
            });
            qdl.this.qdl(aVar2);
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 6);
            com.bytedance.sdk.openadsdk.bch.qdl.lnr.ud(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc);
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(14);
            }
            if (qdl.this.gt != null) {
                qdl.this.gt.qdl(4);
            }
            com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.zm();
            if (mmlVarZm == null || (mmlVarQdl = mmlVarZm.qdl()) == null) {
                return;
            }
            mmlVarQdl.qdl(com.bytedance.sdk.openadsdk.core.fs.qdl.qdl.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, boolean z10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.removeCallbacks(qdl.this.wak);
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.ud();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, int i10, int i11) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            tvp.qdl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).mo == null) {
                        return;
                    }
                    try {
                        final float fMml = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).mo.mml();
                        final float fMzz = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).mo.mzz();
                        if (fMml == 0.0f || fMzz == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!qdl.this.wak()) {
                                    qdl.this.qdl(fMml, fMzz);
                                    return;
                                }
                                if (aaj.ud(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc) || ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).bch.mo == 4) {
                                    qdl.this.qdl(true, fMml, fMzz);
                                    return;
                                }
                                if (aaj.lnr(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc)) {
                                    qdl.this.qdl(true, fMml, fMzz);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.fzn() == 3) {
                                    qdl.this.qdl(true, fMml, fMzz);
                                } else if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.fzn() == 0) {
                                    qdl.this.lnr(fMml, fMzz);
                                } else {
                                    qdl.this.ud(fMml, fMzz);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.aaj.lnr(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, int i10, int i11, int i12) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).uw = true;
            qdl.this.cx();
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.yt();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 3);
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(k0.a aVar, int i10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).uw = false;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.removeCallbacks(qdl.this.wak);
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.ud();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.bch.ud.mzz.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc, 0);
            if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu.qdl(5);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud, k0.a.InterfaceC1062a
        public void qdl(final k0.a aVar, long j10, long j11) {
            com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
            if (Math.abs(j10 - ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).tvp) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).aaj.get()) {
                qdl.this.koa();
            }
            qdl qdlVar = qdl.this;
            qdlVar.qdl(qdlVar.gy);
            qdl.this.qdl(j10, j11);
            qdl.this.ud(j10, j11);
            com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).jpc.zm();
            if (mmlVarZm != null && (mmlVarQdl = mmlVarZm.qdl()) != null) {
                mmlVarQdl.qdl(j10, j11, ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).vu);
            }
            if (!this.f12790ud || j11 - j10 >= 500) {
                return;
            }
            this.f12790ud = false;
            ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).lnr.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.qdl(aVar);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.exu.mml.lnr.ud
        public void qdl(int i10, int i11) {
            qdl.this.wc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public void lnr() {
        com.bytedance.sdk.openadsdk.core.fs.mml mmlVarQdl;
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.qdl();
            this.f12798wd.bjy();
            this.f12798wd.jl();
        }
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            if (lnrVar.wd()) {
                if (this.exu) {
                    if (com.bytedance.sdk.openadsdk.core.tvp.oth()) {
                        this.mo.ud(3);
                        lnr lnrVar2 = this.mo;
                        lnrVar2.qdl(false, lnrVar2.yt(), this.jtx);
                    } else {
                        aaj();
                    }
                } else {
                    ud(this.hkc);
                }
            } else {
                this.mo.qdl(false, this.tvp, this.jtx);
            }
        }
        if (this.f12789wc || !this.aaj.get()) {
            return;
        }
        vu();
        com.bytedance.sdk.openadsdk.core.model.mml mmlVarZm = this.jpc.zm();
        if (mmlVarZm == null || (mmlVarQdl = mmlVarZm.qdl()) == null) {
            return;
        }
        mmlVarQdl.lnr(mo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud(float f10, float f11) {
        try {
            Objects.toString(this.jpc.ji());
            if (gt()) {
                return;
            }
            int[] iArrUd = ax.ud(yt.qdl());
            boolean z10 = false;
            boolean z11 = this.jpc.jb() == 1;
            float f12 = iArrUd[0];
            float f13 = iArrUd[1];
            if (z11) {
                if (f10 > f11) {
                    qdl(f12, f13, f10, f11, true);
                    return;
                }
            } else if (f10 < f11) {
                qdl(f12, f13, f10, f11, false);
                return;
            }
            float f14 = f10 / f11;
            float f15 = f12 / f13;
            if (z11) {
                if (f15 < 0.5625f && f14 == 0.5625f) {
                    f10 = (9.0f * f13) / 16.0f;
                    z10 = true;
                    f11 = f13;
                }
            } else if (f15 > 1.7777778f && f14 == 1.7777778f) {
                f11 = (9.0f * f12) / 16.0f;
                z10 = true;
                f10 = f12;
            }
            if (z10) {
                f12 = f10;
                f13 = f11;
            }
            int i10 = (int) f12;
            int i11 = (int) f13;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i11);
            layoutParams.addRule(13);
            if (gy() != null) {
                if (gy() instanceof TextureView) {
                    ((TextureView) gy()).setLayoutParams(layoutParams);
                } else if (gy() instanceof SurfaceView) {
                    ((SurfaceView) gy()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.xmv.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i11;
                    layoutParams2.width = i10;
                    this.xmv.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.aaj.qdl(this.qdl, "changeSize error", th);
        }
    }

    protected void qdl(boolean z10, float f10, float f11) {
        try {
            Objects.toString(this.jpc.ji());
            if (!gt() || z10) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f10, (int) f11);
                layoutParams.addRule(13);
                if (gy() != null) {
                    if (gy() instanceof TextureView) {
                        ((TextureView) gy()).setLayoutParams(layoutParams);
                    } else if (gy() instanceof SurfaceView) {
                        ((SurfaceView) gy()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.xmv.getLayoutParams();
                    if (this.xmv.getHeight() > 0) {
                        float fMin = Math.min(this.xmv.getWidth() / f10, this.xmv.getHeight() / f11);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f10 * fMin);
                            layoutParams.height = (int) (f11 * fMin);
                            if (gy() instanceof TextureView) {
                                ((TextureView) gy()).setLayoutParams(layoutParams);
                            } else if (gy() instanceof SurfaceView) {
                                ((SurfaceView) gy()).setLayoutParams(layoutParams);
                            }
                            if (this.bch.mo == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.xmv.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.aaj.qdl(this.qdl, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lnr(float f10, float f11) {
        try {
            if (gy() != null && this.mo != null) {
                boolean z10 = this.jpc.jb() == 1;
                int[] iArrUd = ax.ud(yt.qdl());
                qdl(iArrUd[0], iArrUd[1], f10, f11, z10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud(final long j10, final long j11) {
        this.jpc.lnr(j10);
        this.tvp = j10;
        this.ekw = j11;
        final int iQdl = com.bykv.vk.openvk.qdl.qdl.ud.mml.qdl.qdl(j10, j11);
        this.lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.mml.qdl.5
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.qdl(j10, j11);
                ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).f12798wd.qdl(iQdl);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa != null) {
                        ((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).koa.qdl(j10, j11);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.aaj.qdl(((com.bytedance.sdk.openadsdk.core.exu.qdl.qdl) qdl.this).qdl, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public boolean qdl(@NonNull com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        int iWs;
        super.qdl(lnrVar);
        if (this.mo != null) {
            return false;
        }
        lnrVar.jtx();
        if (TextUtils.isEmpty(lnrVar.jtx())) {
            return false;
        }
        lnrVar.ud(com.bytedance.sdk.openadsdk.jyq.qdl.qdl("player_force_raw_url", 0) == 1);
        ud(lnrVar);
        lnrVar.mml(1);
        this.fco = !lnrVar.jtx().startsWith(ProxyConfig.MATCH_HTTP);
        if (this.vu != null) {
            if (this.bch.mo == 1) {
                iWs = this.jpc.qg();
            } else {
                iWs = this.jpc.ws();
            }
            if (this.xmv != null) {
                try {
                    int iOk = this.jpc.ok();
                    if (iOk == 7 || iOk == 8) {
                        View viewQdl = ag.qdl(this.xmv, (Class<? extends View>) com.bytedance.sdk.openadsdk.component.reward.view.tvp.class);
                        if (viewQdl != null) {
                            View viewFindViewById = viewQdl.findViewById(jtx.fs);
                            View viewFindViewById2 = viewQdl.findViewById(jtx.uj);
                            View viewFindViewById3 = viewQdl.findViewById(jtx.f13458fc);
                            mo moVar = this.vu;
                            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                            moVar.qdl(viewFindViewById2, friendlyObstructionPurpose);
                            this.vu.qdl(viewFindViewById, friendlyObstructionPurpose);
                            this.vu.qdl(viewFindViewById3, friendlyObstructionPurpose);
                            if (this.yh) {
                                View viewQdl2 = ag.qdl(this.xmv, (Class<? extends View>) com.bytedance.sdk.openadsdk.core.rq.ud.mzz.qdl.class);
                                if (viewQdl2 instanceof com.bytedance.sdk.openadsdk.core.rq.ud.mzz.qdl) {
                                    this.vu.qdl(((com.bytedance.sdk.openadsdk.core.rq.ud.mzz.qdl) viewQdl2).getMarkView(), friendlyObstructionPurpose);
                                }
                            }
                        }
                        Iterator<View> it = ag.qdl(this.xmv, 1).iterator();
                        while (it.hasNext()) {
                            this.vu.qdl(it.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    } else if (iOk == 3) {
                        Iterator<View> it2 = ag.qdl(this.xmv, 2).iterator();
                        while (it2.hasNext()) {
                            this.vu.qdl(it2.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            this.vu.qdl(iWs > 0, iWs / 1000.0f);
        }
        kdv();
        if (lnrVar.to() > 0) {
            long j10 = lnrVar.to();
            this.tvp = j10;
            this.to = Math.max(this.to, j10);
        }
        if (this.tvp == this.ekw) {
            this.tvp = 0L;
        }
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.qdl();
            this.f12798wd.wd();
            this.f12798wd.lnr(lnrVar.jpc(), lnrVar.tvp());
            this.f12798wd.lnr(this.xmv);
        }
        lnr lnrVar2 = new lnr();
        this.mo = lnrVar2;
        lnrVar2.qdl(this.mrf);
        jl();
        this.ag = 0L;
        om();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public void qdl(boolean z10, int i10) {
        mml();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qdl(float f10, float f11) {
        ViewGroup viewGroup;
        try {
            if (gy() != null && this.mo != null && (viewGroup = this.xmv) != null) {
                float width = viewGroup.getWidth();
                float f12 = f10 / (width * 1.0f);
                float height = this.xmv.getHeight();
                if (f12 <= f11 / (1.0f * height)) {
                    width = f10 * (height / f11);
                } else {
                    height = f11 * (width / f10);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (gy() instanceof TextureView) {
                    ((TextureView) gy()).setLayoutParams(layoutParams);
                } else if (gy() instanceof SurfaceView) {
                    ((SurfaceView) gy()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.aaj.qdl(this.qdl, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void qdl(float f10, float f11, float f12, float f13, boolean z10) {
        RelativeLayout.LayoutParams layoutParams;
        if (f12 <= 0.0f || f13 <= 0.0f) {
            try {
                f12 = this.jpc.tdy().lnr();
                f13 = this.jpc.tdy().ud();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f13 > 0.0f && f12 > 0.0f) {
            if (z10) {
                if (f12 < f13) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f10, (int) ((f13 * f10) / f12));
            } else if (f12 > f13) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f12 * f11) / f13), (int) f11);
            }
            layoutParams.addRule(13);
            if (gy() != null) {
                if (gy() instanceof TextureView) {
                    ((TextureView) gy()).setLayoutParams(layoutParams);
                } else if (gy() instanceof SurfaceView) {
                    ((SurfaceView) gy()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.xmv.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.mml.ud.qdl(yt.qdl()) || this.xmv.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.xmv.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public void qdl(c cVar, View view) {
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return;
        }
        if (lnrVar.mo()) {
            ud();
            this.f12798wd.ud(true, false);
            this.f12798wd.mo();
            return;
        }
        if (!this.mo.wd()) {
            mzz mzzVar = this.f12798wd;
            if (mzzVar != null) {
                mzzVar.lnr(this.xmv);
            }
            mzz(this.tvp);
            mzz mzzVar2 = this.f12798wd;
            if (mzzVar2 != null) {
                mzzVar2.ud(false, false);
                return;
            }
            return;
        }
        lnr();
        mzz mzzVar3 = this.f12798wd;
        if (mzzVar3 != null) {
            mzzVar3.ud(false, false);
        }
    }

    public void qdl(InterfaceC0222qdl interfaceC0222qdl) {
        this.gt = interfaceC0222qdl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.qdl.qdl, l0.a
    public void qdl() {
        if (this.mo != null) {
            wc();
            this.mo.tvp();
        }
    }
}
