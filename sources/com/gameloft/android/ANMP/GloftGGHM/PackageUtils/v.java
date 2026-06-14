package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes5.dex */
class v extends ImageView {
    public v(Activity activity, int i10, int i11, int i12) {
        super(activity);
        setImageResource(i10);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        SetScreenSize(i11, i12);
    }

    public void SetScreenSize(int i10, int i11) {
        setMinimumWidth(i10);
        setMinimumHeight(i11);
        setMaxWidth(i10);
        setMaxHeight(i11);
    }
}
