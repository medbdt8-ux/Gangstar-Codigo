package com.fyber.inneractive.sdk.renderers;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;

/* JADX INFO: loaded from: classes5.dex */
public enum k {
    BANNER_WIDTH(320),
    BANNER_HEIGHT(50),
    BANNER_TABLET_HEIGHT(90),
    BANNER_TABLET_WIDTH(JavaUtils.Constants.TABLET_WIDTH_DP),
    RECTANGLE_HEIGHT(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION),
    RECTANGLE_WIDTH(300);

    final int value;

    k(int i10) {
        this.value = i10;
    }
}
