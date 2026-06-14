package com.kpadplayer.general.parentalLock.CustomCardView;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
class KPCardViewApi21 {
    KPCardViewApi21() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float getElevation(KPCardViewDelegate kPCardViewDelegate) {
        return ((View) kPCardViewDelegate).getElevation();
    }

    public float getMaxElevation(KPCardViewDelegate kPCardViewDelegate) {
        return ((KPRoundRectDrawable) kPCardViewDelegate.getBackground()).getPadding();
    }

    public float getMinHeight(KPCardViewDelegate kPCardViewDelegate) {
        return getRadius(kPCardViewDelegate) * 2.0f;
    }

    public float getMinWidth(KPCardViewDelegate kPCardViewDelegate) {
        return getRadius(kPCardViewDelegate) * 2.0f;
    }

    public float getRadius(KPCardViewDelegate kPCardViewDelegate) {
        return ((KPRoundRectDrawable) kPCardViewDelegate.getBackground()).getRadius();
    }

    public void initStatic() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initialize(KPCardViewDelegate kPCardViewDelegate, Context context, int i10, float f10, float f11, float f12) {
        kPCardViewDelegate.setBackgroundDrawable(new KPRoundRectDrawable(i10, f10));
        View view = (View) kPCardViewDelegate;
        view.setClipToOutline(true);
        view.setElevation(f11);
        setMaxElevation(kPCardViewDelegate, f12);
    }

    public void onCompatPaddingChanged(KPCardViewDelegate kPCardViewDelegate) {
        setMaxElevation(kPCardViewDelegate, getMaxElevation(kPCardViewDelegate));
    }

    public void onPreventCornerOverlapChanged(KPCardViewDelegate kPCardViewDelegate) {
        setMaxElevation(kPCardViewDelegate, getMaxElevation(kPCardViewDelegate));
    }

    public void setBackgroundColor(KPCardViewDelegate kPCardViewDelegate, int i10) {
        ((KPRoundRectDrawable) kPCardViewDelegate.getBackground()).setColor(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setElevation(KPCardViewDelegate kPCardViewDelegate, float f10) {
        ((View) kPCardViewDelegate).setElevation(f10);
    }

    public void setMaxElevation(KPCardViewDelegate kPCardViewDelegate, float f10) {
        ((KPRoundRectDrawable) kPCardViewDelegate.getBackground()).setPadding(f10, kPCardViewDelegate.getUseCompatPadding(), kPCardViewDelegate.getPreventCornerOverlap());
        updatePadding(kPCardViewDelegate);
    }

    public void setRadius(KPCardViewDelegate kPCardViewDelegate, float f10) {
        ((KPRoundRectDrawable) kPCardViewDelegate.getBackground()).setRadius(f10);
    }

    public void updatePadding(KPCardViewDelegate kPCardViewDelegate) {
        if (!kPCardViewDelegate.getUseCompatPadding()) {
            kPCardViewDelegate.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float maxElevation = getMaxElevation(kPCardViewDelegate);
        float radius = getRadius(kPCardViewDelegate);
        int iCeil = (int) Math.ceil(KPRoundRectDrawableWithShadow.calculateHorizontalPadding(maxElevation, radius, kPCardViewDelegate.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(KPRoundRectDrawableWithShadow.calculateVerticalPadding(maxElevation, radius, kPCardViewDelegate.getPreventCornerOverlap()));
        kPCardViewDelegate.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }
}
