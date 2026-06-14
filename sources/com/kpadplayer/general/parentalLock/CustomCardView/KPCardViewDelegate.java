package com.kpadplayer.general.parentalLock.CustomCardView;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes7.dex */
interface KPCardViewDelegate {
    Drawable getBackground();

    boolean getPreventCornerOverlap();

    float getRadius();

    boolean getUseCompatPadding();

    void setBackgroundDrawable(Drawable drawable);

    void setShadowPadding(int i10, int i11, int i12, int i13);
}
