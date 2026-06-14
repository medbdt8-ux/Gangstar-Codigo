package com.bytedance.sdk.openadsdk.core.lnr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.jl;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.tvp.jpc;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.utils.gy;
import com.bytedance.sdk.openadsdk.utils.jtx;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends ud {
    private int fco;
    private WeakReference<InterfaceC0229qdl> hkc;
    private boolean hzv;
    private boolean lnr;
    private boolean qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private boolean f12911ud;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.lnr.qdl$qdl, reason: collision with other inner class name */
    public interface InterfaceC0229qdl {
        long getVideoProgress();
    }

    public qdl(@NonNull Context context, @NonNull ljh ljhVar, @NonNull String str, int i10) {
        super(context, ljhVar, str, i10);
        this.qdl = true;
        this.f12911ud = false;
        this.lnr = false;
        this.hzv = false;
    }

    private boolean jpc() {
        return this instanceof jpc;
    }

    private boolean tvp() {
        ljh ljhVar = ((ud) this).mo;
        if (ljhVar == null || jpc()) {
            return false;
        }
        if (ljhVar.vxg() != 5 && ljhVar.vxg() != 15) {
            return false;
        }
        if (this.fco == 0) {
            this.fco = ljhVar.vz();
        }
        ud();
        qdl();
        lnr();
        if (this.fco == 5 && wd() && qdl() && !ud() && !lnr()) {
            return false;
        }
        int i10 = this.fco;
        return i10 == 1 || i10 == 2 || i10 == 5;
    }

    private boolean wd() {
        ljh ljhVar = ((ud) this).mo;
        return ljh.mzz(ljhVar) && ljhVar.kab() == 1;
    }

    public boolean lnr() {
        return false;
    }

    public void mml(boolean z10) {
        this.hzv = z10;
    }

    public void qdl(boolean z10) {
        this.qdl = z10;
    }

    public boolean ud() {
        return false;
    }

    private boolean lnr(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.exu.ud.mo) || view.getId() == jtx.tdy || view.getId() == jtx.ax || view.getId() == jtx.ag || view.getId() == jtx.f13466wc || view.getId() == jtx.om || view.getId() == 520093726 || view.getId() == jtx.f13459hd) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i10 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 >= viewGroup.getChildCount()) {
                return false;
            }
            if (lnr(viewGroup.getChildAt(i10))) {
                return true;
            }
            i10++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0358 A[Catch: Exception -> 0x036a, TryCatch #0 {Exception -> 0x036a, blocks: (B:190:0x034b, B:192:0x0354, B:196:0x0367, B:194:0x0358), top: B:220:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0367 A[Catch: Exception -> 0x036a, TRY_LEAVE, TryCatch #0 {Exception -> 0x036a, blocks: (B:190:0x034b, B:192:0x0354, B:196:0x0367, B:194:0x0358), top: B:220:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    @Override // com.bytedance.sdk.openadsdk.core.lnr.ud, com.bytedance.sdk.openadsdk.core.lnr.lnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void qdl(android.view.View r31, float r32, float r33, float r34, float r35, android.util.SparseArray<com.bytedance.sdk.openadsdk.core.lnr.lnr.qdl> r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 951
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.lnr.qdl.qdl(android.view.View, float, float, float, float, android.util.SparseArray, boolean):void");
    }

    public void ud(boolean z10) {
        this.f12911ud = z10;
    }

    private String ud(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void lnr(boolean z10) {
        this.lnr = z10;
    }

    protected boolean qdl() {
        ljh ljhVar = ((ud) this).mo;
        if (ljhVar == null) {
            return true;
        }
        int iUd = yt.mml().ud(ljhVar.fz());
        int iLnr = jl.lnr(yt.qdl());
        if (iUd == 1) {
            return gy.mml(iLnr);
        }
        if (iUd == 2) {
            return gy.mzz(iLnr) || gy.mml(iLnr) || gy.mo(iLnr);
        }
        if (iUd != 3) {
            return iUd != 5 || gy.mml(iLnr) || gy.mo(iLnr);
        }
        return false;
    }

    public void qdl(InterfaceC0229qdl interfaceC0229qdl) {
        this.hkc = new WeakReference<>(interfaceC0229qdl);
    }
}
