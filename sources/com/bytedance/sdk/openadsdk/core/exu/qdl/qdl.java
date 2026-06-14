package com.bytedance.sdk.openadsdk.core.exu.qdl;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.koa;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.exu.mml.lnr;
import com.bytedance.sdk.openadsdk.core.exu.ud.mzz;
import com.bytedance.sdk.openadsdk.core.fs.mo;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.widget.aaj;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy;
import com.bytedance.sdk.openadsdk.mml.wd;
import com.bytedance.sdk.openadsdk.utils.gy;
import com.bytedance.sdk.openadsdk.yt.mml;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.a;
import l0.c;
import m0.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qdl implements a, koa.qdl, com.bytedance.sdk.openadsdk.core.exu.ud.qdl {
    protected ud bch;
    protected WeakReference<a.d> bqt;
    protected long ekw;
    private long hzv;

    @NonNull
    protected final ljh jpc;
    protected boolean jtx;
    protected a.c koa;
    protected SurfaceHolder mml;
    protected lnr mo;
    protected SurfaceTexture mzz;
    protected boolean oth;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    protected long f12796rc;

    @NonNull
    protected final Context rq;
    protected boolean uw;
    protected mo vu;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    protected mzz f12798wd;
    protected final ViewGroup xmv;
    protected String qdl = "TTAD.VideoController";

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    protected final int f12797ud = 100;
    protected final koa lnr = new koa(Looper.getMainLooper(), this);
    protected long tvp = 0;
    protected long to = 0;
    protected final List<Runnable> fs = new ArrayList();
    protected boolean exu = false;
    protected boolean rdp = false;
    protected boolean bjy = true;
    protected boolean yt = false;
    protected boolean jl = false;
    protected boolean exc = false;
    protected AtomicBoolean aaj = new AtomicBoolean(false);
    protected AtomicBoolean jyq = new AtomicBoolean(false);
    protected boolean ljh = true;
    protected boolean kdv = false;
    protected Runnable hkc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl.1
        @Override // java.lang.Runnable
        public void run() {
            boolean z10 = qdl.this.exu;
            qdl.this.aaj();
        }
    };
    private long fco = 0;
    private boolean mrf = true;
    private int gy = 1;
    private final AtomicBoolean ax = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] qdl;

        static {
            int[] iArr = new int[aaj.qdl.values().length];
            qdl = iArr;
            try {
                iArr[aaj.qdl.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                qdl[aaj.qdl.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                qdl[aaj.qdl.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public qdl(Context context, @NonNull ljh ljhVar, ViewGroup viewGroup) {
        this.jpc = ljhVar;
        this.rq = context;
        this.xmv = viewGroup;
        this.qdl += hashCode();
    }

    private void fco() {
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.mml(0);
            this.f12798wd.qdl(false, false);
            this.f12798wd.lnr(false);
            this.f12798wd.mzz();
            this.f12798wd.wd();
        }
    }

    private boolean jtx() {
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            return mzzVar.exu() instanceof b;
        }
        return false;
    }

    protected void aaj() {
        this.lnr.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl.3
            @Override // java.lang.Runnable
            public void run() {
                qdl qdlVar = qdl.this;
                if (qdlVar.mo != null) {
                    boolean z10 = qdlVar.exu;
                    qdl.this.mo.to();
                }
            }
        });
    }

    public boolean bch() {
        return this.jtx;
    }

    @Override // l0.a
    public boolean bjy() {
        return true;
    }

    public final boolean bqt() {
        lnr lnrVar = this.mo;
        return lnrVar != null && lnrVar.mo();
    }

    public int ekw() {
        return this.gy;
    }

    protected void exc() {
        if (this.fs.isEmpty()) {
            return;
        }
        Iterator it = new ArrayList(this.fs).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.fs.clear();
    }

    @Override // l0.a
    public boolean exu() {
        return this.rdp;
    }

    public final long hkc() {
        return mo() + wd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void hzv() {
        com.bytedance.sdk.openadsdk.mml.qdl.ud.qdl(com.bytedance.sdk.openadsdk.bch.qdl.qdl(this.jpc.auu(), true, this.jpc), 5, this.jpc.yre());
    }

    protected void jl() {
        if (this.mo == null) {
            return;
        }
        if (jtx()) {
            SurfaceTexture surfaceTexture = this.mzz;
            if (surfaceTexture == null || surfaceTexture == this.mo.exc()) {
                return;
            }
            this.mo.qdl(this.mzz);
            return;
        }
        SurfaceHolder surfaceHolder = this.mml;
        if (surfaceHolder == null || surfaceHolder == this.mo.jl()) {
            return;
        }
        this.mo.qdl(this.mml);
    }

    @Override // l0.a
    public final int jpc() {
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return 0;
        }
        return lnrVar.bjy();
    }

    @Override // l0.a
    /* JADX INFO: renamed from: jyq, reason: merged with bridge method [inline-methods] */
    public final mzz fs() {
        return this.f12798wd;
    }

    protected final void kdv() {
        this.kdv = true;
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(this.jpc, this.f12798wd, this.bch);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void koa() {
        if (ljh.mo(this.jpc) && this.jyq.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.yt.lnr.ud(new mml() { // from class: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl.5
                @Override // com.bytedance.sdk.openadsdk.yt.mml
                public com.bytedance.sdk.openadsdk.yt.ud.qdl generatorModel() {
                    com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVar = new com.bytedance.sdk.openadsdk.yt.ud.qdl();
                    try {
                        qdlVar.ud("video_player");
                        qdlVar.mml(gy.qdl(qdl.this.jpc));
                        qdlVar.qdl(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return qdlVar;
                }
            });
        }
    }

    public boolean ljh() {
        return this.yt;
    }

    @Override // l0.a
    public abstract /* synthetic */ void lnr();

    public void lnr(long j10) {
        this.fco = j10;
    }

    @Override // l0.a
    public abstract /* synthetic */ void mml();

    public void mml(long j10) {
        this.ekw = j10;
    }

    @Override // l0.a
    public long mo() {
        return this.tvp;
    }

    @Override // l0.a
    public abstract /* synthetic */ void mzz();

    public void mzz(boolean z10) {
        this.ljh = z10;
    }

    public boolean oth() {
        return this.bjy;
    }

    @Override // l0.a
    public abstract /* synthetic */ void qdl();

    @Override // com.bytedance.sdk.component.utils.koa.qdl
    public void qdl(Message message) {
    }

    public abstract /* synthetic */ void qdl(c cVar, View view);

    @Override // l0.a
    public abstract /* synthetic */ void qdl(boolean z10, int i10);

    protected final void rc() {
        this.kdv = true;
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.ud(mo());
        qdlVar.mml(tvp() / ((long) ekw()));
        qdlVar.lnr(wd());
        qdlVar.qdl(yt());
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(this.f12798wd, qdlVar);
    }

    @Override // l0.a
    public final boolean rdp() {
        return this.uw;
    }

    @Override // l0.a
    public k0.a rq() {
        return this.mo;
    }

    @Override // l0.a
    public final int to() {
        return com.bykv.vk.openvk.qdl.qdl.ud.mml.qdl.qdl(this.to, this.ekw);
    }

    @Override // l0.a
    public final long tvp() {
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return 0L;
        }
        return lnrVar.jtx();
    }

    public void ud(long j10) {
        this.tvp = j10;
        this.to = Math.max(this.to, j10);
    }

    public boolean uw() {
        return this.mrf;
    }

    protected final void vu() {
        this.kdv = true;
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.ud(mo());
        qdlVar.mml(tvp() / ((long) ekw()));
        qdlVar.lnr(wd());
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.ud(fs(), qdlVar);
    }

    @Override // l0.a
    public final long wd() {
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return 0L;
        }
        return lnrVar.rdp();
    }

    public final boolean xmv() {
        lnr lnrVar = this.mo;
        return lnrVar == null || lnrVar.ud();
    }

    public long yt() {
        return this.f12796rc;
    }

    protected void lnr(boolean z10) {
        this.exc = z10;
    }

    public final void mml(boolean z10) {
        this.mrf = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void mzz(c cVar, View view) {
        qdl(cVar, view, false);
    }

    @Override // l0.a
    public boolean qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        if (!ljh.mo(this.jpc)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.yt.lnr.qdl(new mml() { // from class: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl.2
            @Override // com.bytedance.sdk.openadsdk.yt.mml
            public com.bytedance.sdk.openadsdk.yt.ud.qdl generatorModel() {
                com.bytedance.sdk.openadsdk.yt.ud.qdl qdlVar = new com.bytedance.sdk.openadsdk.yt.ud.qdl();
                try {
                    qdlVar.ud("video_player");
                    qdlVar.mml(gy.qdl(qdl.this.jpc));
                    qdlVar.qdl(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return qdlVar;
            }
        });
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void lnr(c cVar, View view) {
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.tvp();
        }
        qdl(true, 3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void mml(c cVar, View view) {
        if (this.exc) {
            lnr(false);
            mzz mzzVar = this.f12798wd;
            if (mzzVar != null) {
                mzzVar.ud(this.xmv);
            }
            qdl(1);
            return;
        }
        qdl(true, 3);
    }

    public final void mzz(long j10) {
        this.tvp = j10;
        this.to = Math.max(this.to, j10);
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.qdl();
        }
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.qdl(true, this.tvp, this.jtx);
        }
    }

    protected void ud(Runnable runnable) {
        this.fs.add(runnable);
    }

    protected void qdl(Runnable runnable) {
        if (this.f12798wd.oth() && this.exu) {
            runnable.run();
        } else {
            ud(runnable);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public void ud(c cVar, SurfaceHolder surfaceHolder) {
        this.exu = false;
        this.mml = null;
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.qdl(false);
        }
    }

    private boolean lnr(int i10) {
        return this.f12798wd.ud(i10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public void qdl(c cVar, SurfaceHolder surfaceHolder) {
        this.exu = true;
        this.mml = surfaceHolder;
        lnr lnrVar = this.mo;
        if (lnrVar == null) {
            return;
        }
        lnrVar.qdl(surfaceHolder);
        exc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public void ud(c cVar, SurfaceTexture surfaceTexture) {
        this.exu = false;
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.qdl(false);
        }
        this.mzz = null;
        exc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public void qdl(c cVar, SurfaceTexture surfaceTexture) {
        this.exu = true;
        this.mzz = surfaceTexture;
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.qdl(surfaceTexture);
            this.mo.qdl(this.exu);
        }
        exc();
    }

    public final void ud(boolean z10) {
        this.rdp = z10;
    }

    public void ud(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        ud udVar = (ud) lnrVar;
        this.bch = udVar;
        this.jtx = udVar.rq();
        lnrVar.mml(String.valueOf(this.jpc.fz()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void ud(c cVar, View view) {
        ud(cVar, view, false, false);
    }

    public void qdl(boolean z10) {
        this.bjy = z10;
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.mml(z10);
        }
    }

    public final void ud(c cVar, View view, boolean z10, boolean z11) {
        lnr(!this.exc);
        Context context = this.rq;
        if (context != null && (context instanceof Activity)) {
            if (this.exc) {
                qdl(z10 ? 8 : 0);
                mzz mzzVar = this.f12798wd;
                if (mzzVar != null) {
                    mzzVar.qdl(this.xmv);
                    this.f12798wd.lnr(false);
                }
            } else {
                qdl(1);
                mzz mzzVar2 = this.f12798wd;
                if (mzzVar2 != null) {
                    mzzVar2.ud(this.xmv);
                    this.f12798wd.lnr(false);
                }
            }
            WeakReference<a.d> weakReference = this.bqt;
            a.d dVar = weakReference != null ? weakReference.get() : null;
            if (dVar != null) {
                dVar.qdl(this.exc);
            }
        }
    }

    @Override // l0.a
    public final void qdl(final boolean z10, String str) {
        this.jtx = z10;
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.ud(z10);
            com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(this.f12798wd, z10, str);
        }
        if (this.vu != null) {
            if (com.bykv.vk.openvk.qdl.qdl.ud.ud.qdl.qdl()) {
                this.vu.qdl(z10);
            } else {
                this.lnr.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.exu.qdl.qdl.4
                    @Override // java.lang.Runnable
                    public void run() {
                        qdl.this.vu.qdl(z10);
                    }
                });
            }
        }
    }

    public final void qdl(a.d dVar) {
        this.bqt = new WeakReference<>(dVar);
    }

    public void qdl(c cVar, View view, boolean z10) {
    }

    public final void qdl(int i10) {
        Context context = this.rq;
        if (context == null) {
            return;
        }
        boolean z10 = i10 == 0 || i10 == 8;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            try {
                activity.setRequestedOrientation(i10);
            } catch (Throwable unused) {
            }
            if (!z10) {
                activity.getWindow().setFlags(1024, 1024);
            } else {
                activity.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void ud(c cVar, int i10) {
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.mo();
        }
    }

    protected final void ud(wd wdVar) {
        this.kdv = true;
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.ud(mo());
        qdlVar.mml(tvp() / ((long) ekw()));
        qdlVar.lnr(wd());
        qdlVar.mml(jpc());
        qdlVar.qdl(yt());
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.ud(this.f12798wd, qdlVar, wdVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void qdl(c cVar, View view, boolean z10, boolean z11) {
        if (this.bjy) {
            ud();
        }
        if (z10 && !this.bjy && !xmv()) {
            this.f12798wd.ud(!bqt(), false);
            this.f12798wd.qdl(z11, true, false);
        }
        lnr lnrVar = this.mo;
        if (lnrVar != null && lnrVar.mo()) {
            this.f12798wd.mo();
            this.f12798wd.mzz();
        } else {
            this.f12798wd.mo();
        }
    }

    public void ud(int i10) {
        this.gy = i10;
    }

    @Override // l0.a
    public final void ud() {
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            lnrVar.rq();
        }
        if (this.oth || !this.aaj.get()) {
            return;
        }
        rc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void qdl(c cVar, int i10, boolean z10) {
        if (this.rq == null) {
            return;
        }
        long j10 = (long) (((((long) i10) * r0) * 1.0f) / 100.0f);
        if (this.ekw > 0) {
            this.hzv = (int) j10;
        } else {
            this.hzv = 0L;
        }
        mzz mzzVar = this.f12798wd;
        if (mzzVar != null) {
            mzzVar.qdl(this.hzv);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl, l0.b
    public final void qdl(c cVar, int i10) {
        if (this.mo == null) {
            return;
        }
        qdl(this.hzv, lnr(i10));
    }

    private void qdl(long j10, boolean z10) {
        if (this.mo == null) {
            return;
        }
        if (z10) {
            fco();
        }
        this.mo.qdl(j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void qdl(wd wdVar) {
        if (this.aaj.compareAndSet(false, true)) {
            this.kdv = true;
            mo moVar = this.vu;
            if (moVar != null) {
                moVar.qdl(tvp(), bch());
            }
            bjy.qdl qdlVar = new bjy.qdl();
            qdlVar.qdl(uw());
            qdlVar.mml(tvp());
            com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(yt.qdl(), this.f12798wd, qdlVar, wdVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.a aVar) {
        this.kdv = true;
        bjy.qdl qdlVar = new bjy.qdl();
        qdlVar.lnr(wd());
        qdlVar.mml(tvp() / ((long) ekw()));
        qdlVar.ud(mo());
        qdlVar.qdl(aVar);
        com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.lnr(fs(), qdlVar);
    }

    @Override // l0.a
    public final void qdl(a.c cVar) {
        this.koa = cVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.exu.ud.qdl
    public final void qdl(aaj.qdl qdlVar, String str) {
        int i10 = AnonymousClass6.qdl[qdlVar.ordinal()];
        if (i10 == 1) {
            ud();
            return;
        }
        if (i10 == 2) {
            mml();
        } else {
            if (i10 != 3) {
                return;
            }
            lnr();
            this.yt = false;
            this.jl = true;
        }
    }

    public void qdl(a.b bVar) {
    }

    @Override // l0.a
    public void qdl(long j10) {
        this.f12796rc = j10;
    }

    @Override // l0.a
    public boolean qdl(float f10) {
        lnr lnrVar = this.mo;
        if (lnrVar != null) {
            return lnrVar.qdl(f10);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void qdl(long j10, long j11) {
        if (!this.ax.get() && com.bytedance.sdk.openadsdk.mo.qdl.qdl().lnr() && (j10 * 1.0d) / j11 > 0.3d) {
            this.ax.set(true);
            if (this.jpc != null) {
                com.bytedance.sdk.openadsdk.mo.ud.qdl().qdl("videoPercent30", this.jpc);
            }
        }
    }
}
