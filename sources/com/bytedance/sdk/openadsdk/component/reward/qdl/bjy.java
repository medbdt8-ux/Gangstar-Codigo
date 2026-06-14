package com.bytedance.sdk.openadsdk.component.reward.qdl;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.aaj;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.exu.mml.qdl;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.model.vu;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy;
import com.bytedance.sdk.openadsdk.utils.gy;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import l0.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class bjy {
    private String aaj;
    private boolean bch;
    private boolean bjy;
    private long exc;
    private boolean exu;
    private long fs;
    private long jl;
    private final ljh jpc;
    private final qdl ljh;
    boolean lnr;
    final boolean mml;
    a mo;
    private boolean oth;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.mml.wd f12687rc;
    private boolean rdp;
    private long rq;
    private final String to;
    private FrameLayout tvp;
    private qdl.InterfaceC0222qdl vu;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private final Activity f12689wd;
    protected boolean qdl = false;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    boolean f12688ud = false;
    protected boolean mzz = false;
    private long jtx = -1;
    private int yt = -1;
    private boolean uw = false;
    private int xmv = 0;
    private float bqt = 1.0f;
    private boolean koa = false;
    private HashSet<String> jyq = new HashSet<>();

    public bjy(qdl qdlVar) {
        this.ljh = qdlVar;
        this.f12689wd = qdlVar.ag;
        this.jpc = qdlVar.f12713ud;
        this.mml = qdlVar.mml;
        this.to = qdlVar.mzz;
    }

    private void yh() {
        a aVar = this.mo;
        if (aVar == null || aVar.rq() == null) {
            return;
        }
        this.rq = this.mo.mo();
        if (this.mo.rq().lnr() || !this.mo.rq().ud()) {
            this.mo.ud();
            this.mo.mml();
            this.qdl = true;
        }
    }

    public void aaj() {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.lnr();
        }
    }

    public void ag() {
        a aVar = this.mo;
        if (aVar instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar).ag();
        }
    }

    public void ax() {
        a aVar = this.mo;
        if (aVar instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar).ax();
        }
    }

    public int bch() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.jpc();
        }
        return 0;
    }

    public void bjy() {
        try {
            if (mo()) {
                this.mo.ud();
            }
        } catch (Throwable th) {
            aaj.lnr("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage(), new Object[0]);
        }
    }

    public boolean bqt() {
        a aVar = this.mo;
        if (aVar != null) {
            if (aVar.rq() != null) {
                k0.a aVarRq = this.mo.rq();
                if (aVarRq.wd() || aVarRq.jpc()) {
                    a aVar2 = this.mo;
                    if (aVar2 instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
                        ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar2).mrf();
                    }
                    return true;
                }
            } else if (rq()) {
                qdl(false);
                a aVar3 = this.mo;
                if (aVar3 instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
                    ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar3).mrf();
                }
                return true;
            }
        }
        return false;
    }

    public boolean cx() {
        return this.exu;
    }

    public void ekw() {
        this.uw = false;
        jl();
    }

    public void exc() {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.mzz();
        }
    }

    public long exu() {
        return this.fs;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double fco() {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.core.model.ljh r0 = r5.jpc
            com.bytedance.sdk.openadsdk.core.model.jyq r0 = r0.aaj()
            com.bytedance.sdk.openadsdk.core.model.ljh r1 = r5.jpc
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.aaj.mml(r1)
            if (r1 == 0) goto L16
            if (r0 == 0) goto L16
            long r0 = r0.ud()
        L14:
            double r0 = (double) r0
            goto L3b
        L16:
            com.bytedance.sdk.openadsdk.core.model.ljh r1 = r5.jpc
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.aaj.wd(r1)
            if (r1 == 0) goto L25
            if (r0 == 0) goto L25
            long r0 = r0.mml()
            goto L14
        L25:
            com.bytedance.sdk.openadsdk.core.model.ljh r0 = r5.jpc
            com.bykv.vk.openvk.qdl.qdl.qdl.lnr.b r0 = r0.tdy()
            if (r0 == 0) goto L39
            double r1 = r0.mo()
            int r0 = r0.oth()
            double r3 = (double) r0
            double r0 = r1 * r3
            goto L3b
        L39:
            r0 = 0
        L3b:
            com.bytedance.sdk.openadsdk.component.reward.qdl.qdl r2 = r5.ljh
            com.bytedance.sdk.openadsdk.component.reward.rq r2 = r2.gg
            if (r2 == 0) goto L45
            long r3 = (long) r0
            r2.qdl(r3)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.qdl.bjy.fco():double");
    }

    public long fs() {
        a aVar = this.mo;
        return aVar != null ? aVar.mo() : this.rq;
    }

    public View gy() {
        a aVar = this.mo;
        if (aVar instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            return (View) ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar).gy();
        }
        return null;
    }

    public void hkc() {
        try {
            if (mo()) {
                this.mzz = true;
                jyq();
            }
        } catch (Exception e10) {
            aaj.lnr("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e10.getMessage());
        }
    }

    public boolean hzv() {
        a aVar = this.mo;
        if (aVar == null || aVar.rq() == null) {
            return false;
        }
        return this.mo.rq().qdl();
    }

    public void jl() {
        a aVar = this.mo;
        if (aVar == null) {
            return;
        }
        aVar.mml();
        this.mo = null;
    }

    public p0.a jpc() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar instanceof com.bytedance.sdk.openadsdk.component.reward.lnr ? ((com.bytedance.sdk.openadsdk.component.reward.lnr) aVar).yt() : aVar.fs();
        }
        return null;
    }

    public long jtx() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.wd();
        }
        return 0L;
    }

    public void jyq() {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.ud();
        }
    }

    public boolean kdv() {
        return this.lnr;
    }

    public boolean koa() {
        return this.mo != null;
    }

    public int ljh() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.to();
        }
        return 0;
    }

    public boolean mml() {
        int i10;
        return this.koa ? this.uw && this.xmv == 1 : this.uw && ((i10 = this.xmv) == 2 || i10 == 1);
    }

    public boolean mo() {
        a aVar = this.mo;
        return (aVar == null || aVar.rq() == null || !this.mo.rq().mo()) ? false : true;
    }

    public void mrf() {
        a aVar = this.mo;
        if (aVar instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar).fco();
        }
    }

    public com.bytedance.sdk.openadsdk.mml.wd mzz() {
        return this.f12687rc;
    }

    public void om() {
        a aVar = this.mo;
        if (aVar == null || aVar.rq() == null) {
            return;
        }
        this.rq = this.mo.mo();
        exc();
        qdl(true);
        this.exu = true;
    }

    public long oth() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.tvp();
        }
        return 0L;
    }

    public void rc() {
        int i10 = this.xmv;
        if (i10 == 1 || i10 == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                qdl(jSONObject);
            } catch (Throwable th) {
                aaj.qdl("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public long rdp() {
        return this.rq;
    }

    public boolean rq() {
        return this.qdl;
    }

    public boolean to() {
        a aVar = this.mo;
        return aVar != null && aVar.rdp();
    }

    public boolean tvp() {
        a aVar = this.mo;
        return (aVar == null || aVar.rq() == null || !this.mo.rq().wd()) ? false : true;
    }

    public long uw() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.tvp() + this.mo.wd();
        }
        return 0L;
    }

    public boolean vu() {
        a aVar = this.mo;
        return aVar != null && aVar.rq() == null;
    }

    public void wc() {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.qdl();
        }
    }

    public boolean wd() {
        a aVar = this.mo;
        return aVar != null && aVar.exu();
    }

    public long xmv() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.tvp();
        }
        return 0L;
    }

    public k0.a yt() {
        a aVar = this.mo;
        if (aVar != null) {
            return aVar.rq();
        }
        return null;
    }

    public boolean lnr() {
        return this.uw;
    }

    public void mzz(boolean z10) {
        this.bjy = z10;
        a aVar = this.mo;
        if (aVar instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) aVar).mo(z10);
        }
    }

    public long qdl() {
        return this.jtx;
    }

    public long ud() {
        return this.jl;
    }

    private void ud(long j10, long j11) {
        int iAbs = (int) Math.abs(((long) this.yt) - j10);
        int i10 = this.yt;
        if (i10 < 0 || iAbs > 500 || i10 > j11 || iAbs >= 500 || this.jyq.contains(this.aaj)) {
            return;
        }
        if (this.yt > j10) {
            com.bytedance.sdk.openadsdk.core.rdp.lnr().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.qdl.bjy.1
                @Override // java.lang.Runnable
                public void run() {
                    bjy.this.hkc();
                    bjy.this.ljh.bqt.qdl(bjy.this.yt, bjy.this.aaj);
                }
            }, iAbs);
        } else {
            hkc();
            this.ljh.bqt.qdl(this.yt, this.aaj);
        }
        this.jyq.add(this.aaj);
    }

    public void lnr(boolean z10) {
        this.lnr = z10;
    }

    public void qdl(long j10) {
        this.jtx = j10;
    }

    public void mml(boolean z10) {
        this.bch = z10;
        if (this.mo instanceof com.bytedance.sdk.openadsdk.core.exu.mml.qdl) {
            if (z10) {
                ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) this.mo).ud(this.jpc.tdy().oth());
            } else {
                this.jpc.tdy().to(1);
                ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) this.mo).ud(1);
            }
        }
    }

    public void qdl(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.mml.wd wdVar) {
        if (this.oth) {
            return;
        }
        this.oth = true;
        this.tvp = frameLayout;
        if (this.jpc.eu() != null) {
            this.xmv = this.jpc.eu().ud();
            this.bqt = this.jpc.eu().qdl();
        }
        this.f12687rc = wdVar;
        if (ljh.mzz(this.jpc)) {
            this.koa = true;
            this.mo = new com.bytedance.sdk.openadsdk.core.exu.mml.qdl(this.f12689wd, this.tvp, this.jpc, wdVar);
            mml(this.bch);
            qdl.InterfaceC0222qdl interfaceC0222qdl = this.vu;
            if (interfaceC0222qdl != null) {
                ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) this.mo).qdl(interfaceC0222qdl);
            }
            ((com.bytedance.sdk.openadsdk.core.exu.mml.qdl) this.mo).mo(this.bjy);
            return;
        }
        this.koa = false;
        com.bytedance.sdk.openadsdk.component.reward.lnr lnrVar = new com.bytedance.sdk.openadsdk.component.reward.lnr(this.jpc, wdVar);
        this.mo = lnrVar;
        qdl.InterfaceC0222qdl interfaceC0222qdl2 = this.vu;
        if (interfaceC0222qdl2 != null) {
            lnrVar.qdl(interfaceC0222qdl2);
        }
    }

    public void ud(long j10) {
        this.rq = j10;
    }

    public void ud(boolean z10) {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.ud();
            this.rdp = z10;
        }
    }

    protected void ud(com.bytedance.sdk.openadsdk.core.exu.mml.ud udVar) {
        if (!bqt() || udVar == null) {
            return;
        }
        udVar.qdl(rdp(), true);
    }

    public void qdl(com.bytedance.sdk.openadsdk.mml.wd wdVar) {
        this.f12687rc = wdVar;
    }

    public void qdl(long j10, long j11) {
        this.fs = j10;
        ud(j10, j11);
    }

    public void qdl(int i10, String str) {
        this.yt = i10;
        this.aaj = str;
    }

    public void qdl(boolean z10) {
        this.qdl = z10;
    }

    public void qdl(int i10, int i11) {
        if (this.mo != null) {
            bjy.qdl qdlVar = new bjy.qdl();
            qdlVar.lnr(jtx());
            qdlVar.mml(uw());
            qdlVar.ud(fs());
            qdlVar.qdl(i10);
            qdlVar.ud(i11);
            com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.mml(this.mo.fs(), qdlVar);
        }
    }

    public void qdl(a.c cVar) {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.qdl(cVar);
        }
    }

    public void qdl(boolean z10, String str) {
        a aVar = this.mo;
        if (aVar != null) {
            aVar.qdl(z10, str);
        }
    }

    public void qdl(String str, boolean z10) {
        if (this.mo != null) {
            long jFs = fs();
            if (this.jpc.yh()) {
                jFs = this.ljh.lnr();
            }
            long j10 = jFs;
            JSONObject jSONObjectQdl = gy.qdl(this.jpc, this.mo.wd(), this.mo.rq());
            try {
                jSONObjectQdl.put("auto_click", z10);
                if (!z10) {
                    qdl qdlVar = this.ljh;
                    com.bytedance.sdk.openadsdk.mml.lnr.qdl(jSONObjectQdl, qdlVar.mml ? qdlVar.f12713ud.qg() : qdlVar.f12713ud.ws(), (int) j10);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.mml.lnr.qdl(this.jpc, this.to, str, j10, ljh(), jSONObjectQdl, this.f12687rc);
            uw();
            ljh();
        }
        ax();
    }

    public boolean qdl(long j10, boolean z10, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.ud.ud udVar) {
        boolean zQdl;
        boolean z11 = false;
        if (!koa()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.aaj.mml(this.ljh.f12713ud) || com.bytedance.sdk.openadsdk.core.model.aaj.wd(this.ljh.f12713ud)) {
            return true;
        }
        if (!z10 || !vu()) {
            qdl(udVar);
        }
        try {
            zQdl = qdl(j10, this.ljh.gt);
        } catch (Exception e10) {
            e = e10;
        }
        try {
            this.exu = false;
        } catch (Exception e11) {
            e = e11;
            z11 = zQdl;
            Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
            zQdl = z11;
        }
        if (zQdl && !z10) {
            this.ljh.vu.qdl(map);
        }
        return zQdl;
    }

    public void qdl(com.bytedance.sdk.openadsdk.component.reward.ud.ud udVar) {
        if (this.ljh.to.get()) {
            return;
        }
        qdl qdlVar = this.ljh;
        if (!qdlVar.irn || vu.lnr(qdlVar.f12713ud)) {
            return;
        }
        if ((!ljh.mzz(this.ljh.f12713ud) && com.bytedance.sdk.openadsdk.core.yt.mml().exu(String.valueOf(this.ljh.mo)) == 1 && this.ljh.bqt.mml()) || com.bytedance.sdk.openadsdk.core.model.aaj.mml(this.ljh.f12713ud) || com.bytedance.sdk.openadsdk.core.model.aaj.wd(this.ljh.f12713ud) || this.mzz || !udVar.mo()) {
            return;
        }
        this.ljh.cx.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.ljh.cx.sendMessageDelayed(messageObtain, 5000L);
    }

    public boolean qdl(JSONObject jSONObject) {
        int i10;
        if (this.mo != null && jSONObject != null && ((i10 = this.xmv) == 1 || i10 == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.bqt = fOptDouble;
            if (fOptDouble <= 0.0f && this.ljh.f12713ud.eu() != null) {
                this.bqt = this.ljh.f12713ud.eu().qdl();
            }
            if (iOptInt == 0) {
                this.bqt = 1.0f;
                if (this.uw) {
                    long jCurrentTimeMillis = this.jl + (System.currentTimeMillis() - this.exc);
                    this.jl = jCurrentTimeMillis;
                    a aVar = this.mo;
                    if (aVar != null) {
                        aVar.qdl(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.exu.mml.ud udVar = this.ljh.f12714wc;
                    if (udVar != null) {
                        udVar.mml(false);
                    }
                }
            } else if (iOptInt == 1 && !this.uw) {
                this.exc = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.exu.mml.ud udVar2 = this.ljh.f12714wc;
                if (udVar2 != null) {
                    udVar2.mml(true);
                }
            }
            this.uw = iOptInt == 1;
            if (this.xmv == 1) {
                return true;
            }
            a aVar2 = this.mo;
            if (aVar2 == null) {
                return false;
            }
            return aVar2.qdl(this.bqt);
        }
        this.uw = false;
        return false;
    }

    private boolean qdl(long j10, boolean z10) {
        if (this.mo == null || this.jpc.tdy() == null) {
            return false;
        }
        String strQdl = CacheDirFactory.getICacheDir(this.jpc.lhl()).qdl();
        File file = new File(strQdl, this.jpc.tdy().rdp());
        if (file.exists() && file.length() > 0) {
            this.f12688ud = true;
        }
        com.bytedance.sdk.openadsdk.core.exu.qdl.ud udVarQdl = ljh.qdl(strQdl, this.jpc);
        udVarQdl.ud(this.jpc.yre());
        udVarQdl.ud(this.tvp.getWidth());
        udVarQdl.lnr(this.tvp.getHeight());
        udVarQdl.lnr(this.jpc.ir());
        udVarQdl.qdl(j10);
        udVarQdl.qdl(z10);
        return this.mo.qdl(udVarQdl);
    }

    public void qdl(com.bytedance.sdk.openadsdk.core.exu.mml.ud udVar) {
        try {
            this.mzz = false;
            if (rq()) {
                yh();
                ud(udVar);
            } else if (tvp()) {
                aaj();
            }
        } catch (Throwable th) {
            aaj.lnr("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void qdl(boolean z10, com.bytedance.sdk.openadsdk.core.exu.mml.ud udVar, boolean z11) {
        if (this.rdp || !(!z11 || z10 || this.mzz)) {
            if (tvp()) {
                aaj();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                yh();
                ud(udVar);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.rdp = false;
        }
    }

    public void qdl(qdl.InterfaceC0222qdl interfaceC0222qdl) {
        this.vu = interfaceC0222qdl;
    }
}
