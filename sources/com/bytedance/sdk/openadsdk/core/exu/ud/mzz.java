package com.bytedance.sdk.openadsdk.core.exu.ud;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.jpc.jpc;
import com.bytedance.sdk.component.utils.koa;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.exu.ud.mo;
import com.bytedance.sdk.openadsdk.core.lnr.qdl;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.widget.aaj;
import com.bytedance.sdk.openadsdk.core.widget.exc;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.bytedance.sdk.openadsdk.utils.gy;
import com.bytedance.sdk.openadsdk.utils.jtx;
import com.bytedance.sdk.openadsdk.utils.rq;
import com.facebook.internal.security.CertificateUtil;
import java.lang.ref.WeakReference;
import l0.a;
import l0.c;
import m0.b;
import m0.e;
import m0.f;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class mzz implements c, e, koa.qdl, qdl.InterfaceC0229qdl, aaj.ud, exc.qdl {
    int aaj;
    int bch;
    TextView bjy;
    aaj bqt;
    com.bytedance.sdk.openadsdk.core.lnr.qdl ekw;
    int exc;
    com.bytedance.sdk.openadsdk.core.widget.qdl exu;
    private mo.qdl fco;
    View fs;
    private final String gy;
    com.bytedance.sdk.openadsdk.core.lnr.qdl hkc;
    boolean hzv;
    int jl;
    ImageView jpc;
    TextView jtx;
    boolean jyq;
    a kdv;
    qdl koa;
    int ljh;
    ViewGroup lnr;
    f mml;
    View mo;
    private long mrf;
    ImageView mzz;
    boolean oth;
    protected final int qdl;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.exc.qdl.qdl.mo f12812rc;
    TextView rdp;
    ImageView rq;
    View to;
    View tvp;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    protected final int f12813ud;
    ljh uw;
    boolean vu;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    View f12814wd;
    Context xmv;
    int yt;

    public mzz(Context context, ViewGroup viewGroup, boolean z10, int i10, ljh ljhVar, a aVar, boolean z11) {
        this.qdl = 228;
        this.f12813ud = 160;
        this.jyq = true;
        this.vu = true;
        this.hzv = true;
        this.gy = Build.MODEL;
        if (this instanceof mml) {
            return;
        }
        this.xmv = yt.qdl().getApplicationContext();
        mml(z11);
        this.lnr = viewGroup;
        this.jyq = z10;
        this.bch = i10;
        this.kdv = aVar;
        this.uw = ljhVar;
        mml(8);
        qdl(context, this.lnr);
        mml();
        fs();
    }

    private boolean uw() {
        return ljh.mzz(this.uw) && (!com.bytedance.sdk.openadsdk.core.rq.mml.qdl(this.uw.ra()) ? this.uw.xdk() == null : this.uw.kr() == null) && this.uw.kab() == 1;
    }

    public void aaj() {
        ImageView imageView = this.rq;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.qdl qdlVar = this.exu;
        if (qdlVar != null) {
            qdlVar.setImageBitmap(null);
        }
    }

    boolean bch() {
        return (this.bch & 4) != 4 || this.jyq;
    }

    public void bjy() {
        aaj aajVar = this.bqt;
        if (aajVar != null) {
            aajVar.qdl(false);
        }
    }

    void exc() {
        try {
            ax.qdl(this.to, 8);
            ax.qdl((View) this.rq, 8);
            ax.qdl(this.fs, 8);
            ax.qdl((View) this.exu, 8);
            ax.qdl((View) this.rdp, 8);
            ax.qdl((View) this.bjy, 8);
            ax.qdl((View) this.jtx, 8);
        } catch (Exception unused) {
        }
    }

    public f exu() {
        return this.mml;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void fs() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.exu.ud.mzz.fs():void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.lnr.qdl.InterfaceC0229qdl
    public long getVideoProgress() {
        if (this.mrf <= 0) {
            ljh ljhVar = this.uw;
            if (ljhVar != null && ljhVar.tdy() != null) {
                this.mrf = (long) (this.uw.tdy().mo() * 1000.0d);
            }
            a aVar = this.kdv;
            if (aVar != null) {
                this.mrf = aVar.tvp();
            }
        }
        return this.mrf;
    }

    @TargetApi(14)
    public void jl() {
        ax.qdl((View) this.lnr, 0);
        f fVar = this.mml;
        if (fVar != null) {
            ax.qdl(fVar.getView(), 0);
        }
    }

    public void jpc() {
        ax.mzz(this.mo);
    }

    boolean jtx() {
        return this.koa != null;
    }

    public boolean jyq() {
        return this.jyq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.exc.qdl
    public boolean ljh() {
        aaj aajVar = this.bqt;
        return aajVar != null && aajVar.qdl();
    }

    public void lnr(boolean z10) {
    }

    void mml() {
        this.mml.qdl(this);
        this.mzz.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.exu.ud.mzz.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (mzz.this.jtx()) {
                    TextView textView = mzz.this.jtx;
                    if (textView == null || textView.getVisibility() != 0) {
                        mzz mzzVar = mzz.this;
                        mzzVar.koa.qdl(mzzVar, view);
                    }
                }
            }
        });
    }

    public void mo() {
    }

    public void mzz() {
    }

    public boolean oth() {
        return this.oth;
    }

    public void qdl(int i10) {
    }

    void rdp() {
        if (this.koa == null || this.bqt != null) {
            return;
        }
        System.currentTimeMillis();
        aaj aajVar = new aaj();
        this.bqt = aajVar;
        aajVar.qdl(this.xmv, this.lnr);
        this.bqt.qdl(this.koa, this);
        System.currentTimeMillis();
    }

    public void rq() {
        qdl(true, false);
    }

    public boolean to() {
        return false;
    }

    public void tvp() {
        mml(8);
        if (bch()) {
            this.mml.setVisibility(8);
        }
        ImageView imageView = this.jpc;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        mml(8);
        ax.qdl(this.to, 8);
        ax.qdl((View) this.rq, 8);
        ax.qdl(this.fs, 8);
        ax.qdl((View) this.exu, 8);
        ax.qdl((View) this.rdp, 8);
        ax.qdl((View) this.bjy, 8);
        aaj aajVar = this.bqt;
        if (aajVar != null) {
            aajVar.qdl(true);
        }
    }

    public void ud(@Nullable ViewGroup viewGroup) {
    }

    public void wd() {
        ljh ljhVar;
        ax.mo(this.mo);
        ax.mo(this.f12814wd);
        if (this.jpc != null && (ljhVar = this.uw) != null && ljhVar.tdy() != null && this.uw.tdy().to() != null) {
            ax.mo(this.jpc);
            com.bytedance.sdk.openadsdk.jl.ud.ud().qdl(this.uw.tdy().to(), this.uw.tdy().lnr(), this.uw.tdy().ud(), this.jpc, this.uw);
        }
        if (this.mzz.getVisibility() == 0) {
            ax.qdl((View) this.mzz, 8);
        }
    }

    public void yt() {
        ax.mo(this.mo);
        ax.mo(this.f12814wd);
        if (this.mzz.getVisibility() == 0) {
            ax.qdl((View) this.mzz, 8);
        }
    }

    private void mo(int i10) {
        ax.qdl(this.fs, i10);
    }

    private int mzz(int i10) {
        if (this.exc <= 0 || this.aaj <= 0) {
            return 0;
        }
        int iUd = ax.ud(this.xmv, 228.0f);
        int iUd2 = ax.ud(this.xmv, 160.0f);
        int i11 = (int) (this.aaj * ((i10 * 1.0f) / this.exc));
        return i11 > iUd ? iUd : i11 < iUd2 ? iUd2 : i11;
    }

    public void lnr(int i10) {
        ax.qdl((View) this.lnr, 0);
        f fVar = this.mml;
        if (fVar != null) {
            fVar.setVisibility(i10);
        }
    }

    public void qdl(long j10) {
    }

    public void ud(boolean z10) {
    }

    public void mml(boolean z10) {
        this.vu = z10;
        if (z10) {
            com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar = this.ekw;
            if (qdlVar != null) {
                qdlVar.qdl(true);
            }
            com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar2 = this.hkc;
            if (qdlVar2 != null) {
                qdlVar2.qdl(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar3 = this.ekw;
        if (qdlVar3 != null) {
            qdlVar3.qdl(false);
        }
        com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar4 = this.hkc;
        if (qdlVar4 != null) {
            qdlVar4.qdl(false);
        }
    }

    public void qdl(long j10, long j11) {
    }

    public boolean ud(int i10) {
        return false;
    }

    public void qdl(Message message) {
    }

    public void ud(boolean z10, boolean z11) {
        ImageView imageView = this.mzz;
        if (imageView != null) {
            if (z10) {
                imageView.setImageDrawable(rq.qdl(this.xmv, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(rq.qdl(this.xmv, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void lnr(int i10, int i11) {
        this.exc = i10;
        this.aaj = i11;
    }

    public void qdl(View view, boolean z10) {
    }

    public void qdl(@Nullable ViewGroup viewGroup) {
    }

    public void lnr(@Nullable ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.lnr.getParent() == null) {
            viewGroup.addView(this.lnr);
        }
        mml(0);
    }

    public void qdl(String str) {
    }

    public void ud(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = this.lnr.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i10 == -1 || i10 == -2 || i10 > 0) {
            layoutParams.width = i10;
        }
        if (i11 == -1 || i11 == -2 || i11 > 0) {
            layoutParams.height = i11;
        }
        this.lnr.setLayoutParams(layoutParams);
    }

    @Override // l0.c
    public View lnr() {
        return this.lnr;
    }

    @Override // l0.c
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void qdl(Object obj, WeakReference weakReference, boolean z10) {
        qdl((ljh) obj, (WeakReference<Context>) weakReference, z10);
    }

    public void qdl(mo.qdl qdlVar) {
        this.fco = qdlVar;
    }

    @Override // l0.c
    public void ud() {
        ax.mzz(this.mo);
        ax.mzz(this.f12814wd);
        ImageView imageView = this.jpc;
        if (imageView != null) {
            ax.mzz(imageView);
        }
    }

    public void mml(int i10) {
        this.ljh = i10;
        ax.qdl((View) this.lnr, i10);
    }

    public void qdl(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar = this.ekw;
        if (qdlVar != null) {
            qdlVar.qdl(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.lnr.qdl qdlVar2 = this.hkc;
        if (qdlVar2 != null) {
            qdlVar2.qdl(pAGNativeAd);
        }
    }

    @Override // m0.e
    public void ud(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.mml.getHolder()) {
            return;
        }
        this.oth = false;
        if (jtx()) {
            this.koa.ud(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, m0.f] */
    void qdl(Context context, View view) {
        ?? aVar;
        System.currentTimeMillis();
        ljh ljhVar = this.uw;
        if ((ljhVar == null || ((!ljhVar.xa() && !this.uw.oy()) || com.bytedance.sdk.openadsdk.core.settings.rq.lnr().kr())) && view != null) {
            view.setKeepScreenOn(true);
        }
        a aVar2 = this.kdv;
        if (aVar2 != null && aVar2.bjy()) {
            aVar = new b(this.xmv);
        } else {
            aVar = new m0.a(this.xmv);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(aVar, 0, layoutParams);
        }
        ax.qdl((View) aVar, 8);
        this.mml = aVar;
        this.mzz = (ImageView) view.findViewById(jtx.f13459hd);
        this.mo = view.findViewById(jtx.gsp);
        this.f12814wd = view.findViewById(jtx.hr);
        this.jpc = (ImageView) view.findViewById(jtx.ygv);
        this.tvp = view.findViewById(jtx.syy);
        System.currentTimeMillis();
    }

    public mzz(Context context, ViewGroup viewGroup, boolean z10, int i10, ljh ljhVar, a aVar) {
        this(context, viewGroup, z10, i10, ljhVar, aVar, true);
    }

    void qdl(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.tvp) == null || view2.getParent() == null || this.to != null) {
            return;
        }
        this.to = this.tvp;
        this.rq = (ImageView) view.findViewById(jtx.f13457ca);
        this.fs = view.findViewById(jtx.tdy);
        this.exu = (com.bytedance.sdk.openadsdk.core.widget.qdl) view.findViewById(jtx.ax);
        this.rdp = (TextView) view.findViewById(jtx.ag);
        this.bjy = (TextView) view.findViewById(jtx.f13466wc);
        this.jtx = (TextView) view.findViewById(jtx.om);
    }

    public boolean qdl(int i10, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.b bVar, boolean z10) {
        aaj aajVar = this.bqt;
        return aajVar == null || aajVar.qdl(i10, bVar, z10);
    }

    public void qdl(l0.b bVar) {
        if (bVar instanceof qdl) {
            this.koa = (qdl) bVar;
            rdp();
        }
    }

    public void qdl(int i10, int i11) {
        if (i10 == -1) {
            i10 = ax.lnr(this.xmv);
        }
        if (i10 <= 0) {
            return;
        }
        this.yt = i10;
        if (!jyq() && !to() && (this.bch & 8) != 8) {
            this.jl = mzz(i10);
        } else {
            this.jl = i11;
        }
        ud(this.yt, this.jl);
    }

    @Override // l0.c
    public void qdl() {
        qdl(false, this.jyq);
        exc();
    }

    @Override // l0.c
    public void qdl(boolean z10) {
        this.hzv = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0218  */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void qdl(final com.bytedance.sdk.openadsdk.core.model.ljh r7, java.lang.ref.WeakReference<android.content.Context> r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.exu.ud.mzz.qdl(com.bytedance.sdk.openadsdk.core.model.ljh, java.lang.ref.WeakReference, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qdl(final int i10, final String str, final ljh ljhVar) {
        com.bytedance.sdk.openadsdk.mml.lnr.qdl(new jpc("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.exu.ud.mzz.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i10);
                    jSONObject.put("description", i10 + CertificateUtil.DELIMITER + str);
                    jSONObject.put("url", mzz.this.uw.hcs().qdl());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.mml.lnr.ud(mzz.this.uw, mzz.this.uw != null ? gy.lnr(ljhVar.vz()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // m0.e
    public void qdl(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.mml.getHolder()) {
            return;
        }
        this.oth = true;
        if (jtx()) {
            this.koa.qdl(this, surfaceHolder);
        }
    }

    @Override // m0.e
    public void qdl(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (surfaceHolder != this.mml.getHolder()) {
            return;
        }
        jtx();
    }

    @Override // m0.e
    public void qdl(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.oth = true;
        if (jtx()) {
            this.koa.qdl(this, surfaceTexture);
        }
    }

    @Override // m0.e
    public boolean qdl(SurfaceTexture surfaceTexture) {
        this.oth = false;
        if (!jtx()) {
            return true;
        }
        this.koa.ud(this, surfaceTexture);
        return true;
    }

    public void qdl(boolean z10, boolean z11, boolean z12) {
        ax.qdl((View) this.mzz, (!z10 || this.mo.getVisibility() == 0) ? 8 : 0);
    }

    public void qdl(boolean z10, boolean z11) {
        ax.qdl((View) this.mzz, 8);
    }

    @Override // l0.c
    public void qdl(Drawable drawable) {
        ViewGroup viewGroup = this.lnr;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
