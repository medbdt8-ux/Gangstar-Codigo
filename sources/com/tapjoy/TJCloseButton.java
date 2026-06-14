package com.tapjoy;

import android.content.Context;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes8.dex */
public class TJCloseButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f52999b;

    public enum ClosePosition {
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,
        CENTER,
        BOTTOM_LEFT,
        BOTTOM_CENTER,
        BOTTOM_RIGHT;

        ClosePosition() {
        }
    }

    public TJCloseButton(Context context) {
        this(context, ClosePosition.TOP_RIGHT);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAlpha(0.0f);
        setVisibility(0);
        this.f52999b = true;
        setClickable(false);
        new Handler().postDelayed(new x(this), 2000L);
    }

    public void setClickableRequested(boolean z10) {
        this.f52998a = z10;
        if (this.f52999b) {
            return;
        }
        setClickable(z10);
    }

    public TJCloseButton(Context context, ClosePosition closePosition) {
        super(context);
        this.f52998a = true;
        float density = TJDeviceUtils.INSTANCE.getDensity(getContext());
        setImageBitmap(TapjoyIcons.getCloseCircularImage(density));
        setScaleType(ImageView.ScaleType.FIT_XY);
        setBackgroundColor(ViewCompat.MEASURED_SIZE_MASK);
        int i10 = (int) (((double) density) * 75.0d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        switch (y.f53540a[closePosition.ordinal()]) {
            case 1:
                layoutParams.addRule(10);
                layoutParams.addRule(9);
                break;
            case 2:
                layoutParams.addRule(10);
                layoutParams.addRule(14);
                break;
            case 3:
                layoutParams.addRule(10);
                layoutParams.addRule(11);
                break;
            case 4:
                layoutParams.addRule(13);
                break;
            case 5:
                layoutParams.addRule(12);
                layoutParams.addRule(9);
                break;
            case 6:
                layoutParams.addRule(12);
                layoutParams.addRule(14);
                break;
            case 7:
                layoutParams.addRule(12);
                layoutParams.addRule(11);
                break;
        }
        int i11 = (int) (density * (-10.0f));
        layoutParams.setMargins(0, i11, i11, 0);
        setLayoutParams(layoutParams);
    }
}
