package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: loaded from: classes4.dex */
public class xmv extends wd implements com.bytedance.sdk.component.adexpress.dynamic.lnr {
    private boolean aaj;
    private boolean qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private boolean f11980ud;

    public xmv(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.mml.jpc jpcVar) {
        super(context, dynamicRootView, jpcVar);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(jpcVar.to().ud())) {
            dynamicRootView.setTimedown(this.jpc);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mzz
    public void mo() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", this.exu.to().ud()) && !TextUtils.equals("skip-with-time-countdown", this.exu.to().ud())) {
            super.mo();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f11974wd, this.jpc);
        layoutParams.gravity = NavigationBarView.ITEM_GRAVITY_START_CENTER;
        if (com.bytedance.sdk.component.adexpress.mml.ud()) {
            layoutParams.leftMargin = this.tvp;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (TextUtils.isEmpty(((TextView) this.bjy).getText())) {
            setMeasuredDimension(0, this.jpc);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lnr
    public void qdl(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        if (z11 || this.aaj) {
            ((TextView) this.bjy).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z10 && this.rdp.getRenderRequest().qdl() && com.bytedance.sdk.component.adexpress.mml.mo.ud(this.rdp.getRenderRequest().mml())) {
            if (com.bytedance.sdk.component.adexpress.mml.ud()) {
                ((TextView) this.bjy).setText(i10 + "s");
            } else {
                ((TextView) this.bjy).setText(String.format(com.bytedance.sdk.component.utils.ljh.qdl(com.bytedance.sdk.component.adexpress.mml.qdl(), "tt_reward_full_skip"), Integer.valueOf(i10)));
            }
            this.qdl = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.mml.ud() && !"open_ad".equals(this.rdp.getRenderRequest().mml()) && this.rdp.getRenderRequest().qdl()) {
            this.aaj = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.exu.to().ud())) {
            ((TextView) this.bjy).setText(charSequence);
            return;
        }
        ((TextView) this.bjy).setText(((Object) charSequence) + "s");
        this.f11980ud = true;
        if (this.qdl) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.mzz.rq.ud(((TextView) this.bjy).getText() != null ? r5.toString() : "", this.fs.mzz(), true)[0] + com.bytedance.sdk.component.adexpress.mml.wd.qdl(com.bytedance.sdk.component.adexpress.mml.qdl(), this.fs.lnr() + this.fs.mml())), this.jpc);
            layoutParams.gravity = 8388629;
            this.bjy.setLayoutParams(layoutParams);
            this.qdl = false;
            requestLayout();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.wd, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mo, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hkc
    public boolean tvp() {
        super.tvp();
        if (com.bytedance.sdk.component.adexpress.mml.mo.ud(this.rdp.getRenderRequest().mml())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.exu.to().ud())) {
            ((TextView) this.bjy).setText(String.valueOf((int) Double.parseDouble(this.fs.to())));
            return true;
        }
        ((TextView) this.bjy).setText(((int) Double.parseDouble(this.fs.to())) + "s");
        return true;
    }
}
