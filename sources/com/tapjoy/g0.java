package com.tapjoy;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f53217a;

    public g0(float f10) {
        this.f53217a = f10;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width = view.getWidth();
        float height = view.getHeight();
        float f10 = this.f53217a;
        outline.setRoundRect(0, 0, width, (int) (height + f10), f10);
    }
}
