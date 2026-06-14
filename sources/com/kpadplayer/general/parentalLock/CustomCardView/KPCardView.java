package com.kpadplayer.general.parentalLock.CustomCardView;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public class KPCardView extends FrameLayout implements KPCardViewDelegate {
    private static final KPCardViewApi21 IMPL;
    private boolean mCompatPadding;
    private final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    private final Rect mShadowBounds;

    static {
        KPCardViewApi21 kPCardViewApi21 = new KPCardViewApi21();
        IMPL = kPCardViewApi21;
        kPCardViewApi21.initStatic();
    }

    public KPCardView(Context context) {
        super(context);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        initialize(context, null, 0);
    }

    private void initialize(Context context, AttributeSet attributeSet, int i10) {
        this.mCompatPadding = false;
        this.mPreventCornerOverlap = true;
        Rect rect = this.mContentPadding;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        IMPL.initialize(this, context, -1, 0.0f, 0.0f, 0.0f);
    }

    public float getCardElevation() {
        return IMPL.getElevation(this);
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public float getMaxCardElevation() {
        return IMPL.getMaxElevation(this);
    }

    @Override // com.kpadplayer.general.parentalLock.CustomCardView.KPCardViewDelegate
    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    @Override // com.kpadplayer.general.parentalLock.CustomCardView.KPCardViewDelegate
    public float getRadius() {
        return IMPL.getRadius(this);
    }

    @Override // com.kpadplayer.general.parentalLock.CustomCardView.KPCardViewDelegate
    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (IMPL != null) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.getMinWidth(this)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.getMinHeight(this)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        IMPL.setBackgroundColor(this, i10);
    }

    public void setCardElevation(float f10) {
        IMPL.setElevation(this, f10);
    }

    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.mContentPadding.set(i10, i11, i12, i13);
        IMPL.updatePadding(this);
    }

    public void setMaxCardElevation(float f10) {
        IMPL.setMaxElevation(this, f10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 == this.mPreventCornerOverlap) {
            return;
        }
        this.mPreventCornerOverlap = z10;
        IMPL.onPreventCornerOverlapChanged(this);
    }

    public void setRadius(float f10) {
        IMPL.setRadius(this, f10);
    }

    @Override // com.kpadplayer.general.parentalLock.CustomCardView.KPCardViewDelegate
    public void setShadowPadding(int i10, int i11, int i12, int i13) {
        this.mShadowBounds.set(i10, i11, i12, i13);
        Rect rect = this.mContentPadding;
        super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.mCompatPadding == z10) {
            return;
        }
        this.mCompatPadding = z10;
        IMPL.onCompatPaddingChanged(this);
    }

    public KPCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        initialize(context, attributeSet, 0);
    }

    public KPCardView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        initialize(context, attributeSet, i10);
    }
}
