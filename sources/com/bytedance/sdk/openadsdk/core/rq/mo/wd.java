package com.bytedance.sdk.openadsdk.core.rq.mo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.bjy;
import com.bytedance.adsdk.ugeno.core.fs;
import com.bytedance.adsdk.ugeno.core.jtx;
import com.bytedance.adsdk.ugeno.core.rq;
import com.bytedance.adsdk.ugeno.mml.mo;
import com.bytedance.sdk.component.utils.aaj;
import com.bytedance.sdk.openadsdk.core.model.ekw;
import com.bytedance.sdk.openadsdk.core.model.jtx;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class wd extends mml {
    private com.bytedance.adsdk.ugeno.ud.lnr bqt;
    private boolean ekw;
    private float hkc;
    private float kdv;
    private com.bytedance.sdk.openadsdk.core.widget.mzz koa;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    private boolean f13044rc;
    private com.bytedance.adsdk.ugeno.ud.lnr uw;
    private float vu;
    private com.bytedance.adsdk.ugeno.ud.lnr xmv;

    public wd(Context context, ljh ljhVar, boolean z10, qdl qdlVar, ViewGroup viewGroup) {
        super(context, ljhVar, z10, qdlVar, viewGroup);
        this.f13044rc = false;
        this.ekw = true;
        if (TextUtils.equals(this.oth, "fullscreen_interstitial_ad")) {
            this.vu = this.mzz.ws();
        } else if (TextUtils.equals(this.oth, "rewarded_video")) {
            this.vu = this.mzz.qg();
        }
    }

    private boolean bjy() {
        ljh ljhVar = this.mzz;
        return ljhVar != null && ljhVar.iw() == 1;
    }

    private void exu() {
        rq rqVar = new rq();
        HashMap map = new HashMap();
        map.put("image_info", this.mo.rq());
        map.put("cache_dir", this.mo.rdp());
        rqVar.qdl(map);
        rqVar.qdl(this.f13034ud);
        rqVar.qdl(this.mml);
        rqVar.ud(this.bch);
        this.qdl.qdl("ad", rqVar);
    }

    private void fs() {
        com.bytedance.adsdk.ugeno.ud.lnr lnrVar = this.uw;
        if (lnrVar != null) {
            lnrVar.lnr(8);
        }
        com.bytedance.adsdk.ugeno.ud.lnr lnrVar2 = this.xmv;
        if (lnrVar2 != null) {
            lnrVar2.lnr(8);
        }
    }

    private void lnr(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        com.bytedance.adsdk.ugeno.ud.lnr lnrVar = this.xmv;
        if (lnrVar != null && (lnrVar instanceof com.bytedance.sdk.openadsdk.core.rq.ud.mo)) {
            int i11 = 0;
            if (!z10 && !z11) {
                i11 = 8;
            }
            lnrVar.lnr(i11);
        }
    }

    private int rdp() {
        exu();
        try {
            this.qdl.qdl(this.bch, this.lnr);
            if (this.lnr != null) {
                if (TextUtils.equals(this.oth, "rewarded_video")) {
                    this.uw = this.lnr.mo("RVCountdown");
                    this.xmv = this.lnr.mo("RVSkipView");
                } else {
                    this.uw = this.lnr.mo("FVCountdown");
                    this.xmv = this.lnr.mo("FVSkipView");
                }
                fs();
            }
            if (this instanceof com.bytedance.sdk.openadsdk.core.rq.mo.qdl.mml) {
                return 0;
            }
            this.mo.ekw().ud();
            this.mo.ekw().lnr();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    protected com.bytedance.adsdk.ugeno.ud.lnr jpc() {
        com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVar = this.lnr;
        if (lnrVar == null) {
            return null;
        }
        return lnrVar.mo("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    protected int mml() {
        if (!this.mo.hkc()) {
            return tvp();
        }
        aaj.qdl("UGenRender", "renderWidget: only update data");
        return rdp();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    protected JSONObject qdl() {
        JSONObject jSONObjectLnr = this.mo.lnr();
        if (jSONObjectLnr != null) {
            return jSONObjectLnr.optJSONObject("xTemplate");
        }
        return null;
    }

    public void rq() {
        fs fsVar = this.qdl;
        if (fsVar != null) {
            fsVar.qdl(this.lnr, "show", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml, com.bytedance.sdk.component.adexpress.dynamic.mml
    public void setSoundMute(boolean z10) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml, com.bytedance.sdk.component.adexpress.dynamic.mml
    public void setTime(CharSequence charSequence, int i10, int i11, boolean z10) {
        if (this.lnr == null) {
            return;
        }
        boolean z11 = i10 == 1;
        ud(charSequence, z11, i11, z10);
        qdl(charSequence, z11, i11, z10);
        lnr(charSequence, z11, i11, z10);
    }

    public void to() {
        fs fsVar = this.qdl;
        if (fsVar != null) {
            fsVar.qdl(this.lnr, "videoFail", new Object[0]);
        }
    }

    protected int tvp() {
        exu();
        this.qdl.qdl((bjy) this);
        this.qdl.qdl((jtx) this);
        if (bjy()) {
            this.qdl.qdl(new lnr());
        }
        ekw ekwVarKr = this.mzz.kr();
        if (ekwVarKr == null) {
            try {
                if (com.bytedance.sdk.openadsdk.core.rq.mo.qdl.mml.qdl(this.oth)) {
                    this.lnr = this.qdl.qdl(this.mml, this.bch, qdl(ekwVarKr));
                } else {
                    this.lnr = this.qdl.qdl(this.mml, this.bch, (JSONObject) null);
                }
            } catch (NoClassDefFoundError unused) {
                return 140;
            } catch (UnsatisfiedLinkError unused2) {
                return 139;
            } catch (Throwable unused3) {
                return 141;
            }
        } else {
            this.lnr = this.qdl.qdl(this.mml, this.bch, qdl(ekwVarKr));
        }
        com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVar = this.lnr;
        if (lnrVar != null) {
            com.bytedance.adsdk.ugeno.ud.lnr<T> lnrVarMo = lnrVar.mo("RVCountdown");
            this.uw = lnrVarMo;
            if (lnrVarMo == 0) {
                this.uw = this.lnr.mo("FVCountdown");
            }
            com.bytedance.adsdk.ugeno.ud.lnr<T> lnrVarMo2 = this.lnr.mo("RVSkipView");
            this.xmv = lnrVarMo2;
            if (lnrVarMo2 == 0) {
                this.xmv = this.lnr.mo("FVSkipView");
            }
            this.bqt = this.lnr.mo("ProgressBar");
            fs();
        }
        if (this instanceof com.bytedance.sdk.openadsdk.core.rq.mo.qdl.mml) {
            return 0;
        }
        this.mo.ekw().ud();
        this.mo.ekw().lnr();
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    protected JSONObject ud() {
        return this.mo.lnr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    public com.bytedance.adsdk.ugeno.ud.lnr wd() {
        com.bytedance.adsdk.ugeno.ud.lnr<View> lnrVar = this.lnr;
        if (lnrVar == null) {
            return null;
        }
        return lnrVar.mo("Playable");
    }

    private void ud(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        int i11;
        com.bytedance.adsdk.ugeno.ud.lnr lnrVar = this.bqt;
        if (lnrVar != null && (lnrVar instanceof com.bytedance.sdk.openadsdk.core.rq.ud.lnr.lnr)) {
            try {
                i11 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                aaj.lnr("UGenRender", "parse duration exception", charSequence);
                i11 = 0;
            }
            if (z11 || i11 <= 0 || z10) {
                ((com.bytedance.sdk.openadsdk.core.rq.ud.lnr.lnr) this.bqt).lnr(8);
                return;
            }
            if (this.ekw) {
                this.kdv = i10;
                this.ekw = false;
            }
            float f10 = (float) (((double) this.hkc) + ((0.5d / ((double) this.kdv)) * 100.0d));
            this.hkc = f10;
            this.qdl.ud(this.lnr, "ProgressBar://progress", Float.valueOf(f10), Float.valueOf(this.vu));
            ((com.bytedance.sdk.openadsdk.core.rq.ud.lnr.lnr) this.bqt).wd(500);
            ((com.bytedance.sdk.openadsdk.core.rq.ud.lnr.lnr) this.bqt).qdl((int) this.hkc);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    public void qdl(com.bytedance.sdk.openadsdk.core.widget.mzz mzzVar) {
        this.koa = mzzVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml, com.bytedance.adsdk.ugeno.core.bjy
    public void qdl(com.bytedance.adsdk.ugeno.ud.lnr lnrVar, String str, mo.qdl qdlVar) {
        int i10 = 7;
        int i11 = 5;
        int i12 = -1;
        if (this.jpc == null || qdlVar == null) {
            return;
        }
        String strUd = qdlVar.ud();
        strUd.hashCode();
        switch (strUd) {
            case "sendLogExtra":
                new jpc().qdl("sendLogExtra", this.mzz, this.oth, qdlVar.lnr());
                break;
            case "sendAdExtra":
                new jpc().qdl("sendAdExtra", this.mzz, this.oth, qdlVar.lnr());
                break;
            case "openPrivacy":
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "pauseVideo":
            case "videoControl":
                i10 = 4;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "skip":
                i10 = 6;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "openPlayable":
                com.bytedance.sdk.openadsdk.core.tvp.bjy bjyVar = this.tvp;
                if (bjyVar != null) {
                    bjyVar.ud((JSONObject) null);
                    break;
                }
                break;
            case "convert":
                i10 = 2;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "muteVideo":
                i10 = i11;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "openLinks":
                new mo().qdl(qdl(lnrVar.rq()), this.f13034ud instanceof Activity, this.mzz, this.oth, qdlVar.lnr(), this.koa);
                break;
            case "speedVideoOrTimer":
                aaj.ud("UGenRender", "onUGenEvent: " + qdlVar.lnr());
                i11 = 13;
                if (qdlVar.lnr() != null && !qdlVar.lnr().isEmpty()) {
                    try {
                        i12 = Integer.parseInt(qdlVar.lnr().get("switch"));
                    } catch (Throwable th) {
                        aaj.lnr("UGenRender", th);
                    }
                    break;
                }
                i10 = i11;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            case "dislike":
                i10 = 3;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
            default:
                i10 = 0;
                this.jpc.qdl(lnrVar.rq(), i10, new jtx.qdl().mml(this.rdp).lnr(this.bjy).ud(this.jtx).qdl(this.yt).ud(this.jl).qdl(this.exc).lnr(i12).qdl(this.ljh).qdl(true).qdl(lnrVar.hzv()).ud(false).qdl());
                break;
        }
    }

    private void qdl(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        int i11;
        com.bytedance.adsdk.ugeno.ud.lnr lnrVar = this.uw;
        if (lnrVar != null && (lnrVar instanceof com.bytedance.sdk.openadsdk.core.rq.ud.ud)) {
            try {
                i11 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                aaj.lnr("UGenRender", "parse duration exception", charSequence);
                i11 = 0;
            }
            if (!z11 && i11 > 0 && !this.f13044rc) {
                this.uw.lnr(0);
                if (!z10 && this.mo.qdl() && com.bytedance.sdk.component.adexpress.mml.mo.ud(this.mo.mml())) {
                    ((com.bytedance.sdk.openadsdk.core.rq.ud.ud) this.uw).rdp(String.valueOf(i10));
                    return;
                } else if (!"open_ad".equals(this.mo.mml()) && this.mo.qdl()) {
                    this.f13044rc = true;
                    this.uw.lnr(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.rq.ud.ud) this.uw).rdp(String.valueOf(charSequence));
                    return;
                }
            }
            this.uw.lnr(8);
        }
    }

    private Context qdl(View view) {
        Activity activityQdl = view != null ? com.bytedance.sdk.component.utils.ud.qdl(view) : null;
        return activityQdl == null ? this.f13034ud : activityQdl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rq.mo.mml
    public void qdl(long j10, long j11) {
        super.qdl(j10, j11);
        fs fsVar = this.qdl;
        if (fsVar != null) {
            fsVar.qdl(this.lnr, "videoProgress", Long.valueOf(j10), Long.valueOf(j11));
        }
    }

    public JSONObject qdl(ekw ekwVar) {
        if (ekwVar != null) {
            return ekwVar.mzz();
        }
        return null;
    }
}
