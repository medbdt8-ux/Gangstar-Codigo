package com.kpadplayer.general.parentalLock;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.kpadplayer.general.utils.SdkDeviceUtils;

/* JADX INFO: loaded from: classes7.dex */
public class CloseButtonView extends RelativeLayout {
    private int mColor;

    public CloseButtonView(Context context, int i10) {
        super(context);
        Color.parseColor("#ffffff");
        this.mColor = i10;
        initView(context, -1, -1);
    }

    private void initView(Context context, int i10, int i11) {
        if (i10 == -1 || i11 == -1) {
            Point screenSize = SdkDeviceUtils.getScreenSize(context);
            i10 = (int) (((double) Math.min(screenSize.x, screenSize.y)) * 0.058d);
            i11 = i10;
        }
        XViewDrawable xViewDrawable = new XViewDrawable(getContext(), this.mColor);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(xViewDrawable);
        addView(imageView, new RelativeLayout.LayoutParams(i10, i11));
    }

    public CloseButtonView(Context context, int i10, int i11, int i12) {
        super(context);
        Color.parseColor("#ffffff");
        this.mColor = i12;
        initView(context, i10, i11);
    }

    public CloseButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mColor = Color.parseColor("#ffffff");
        initView(context, -1, -1);
    }

    public CloseButtonView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mColor = Color.parseColor("#ffffff");
        initView(context, -1, -1);
    }
}
