package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearGradient f41832e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public int textSize = 40;
        public float shadowRadius = 3.0f;
        public float shadowDx = 1.5f;
        public float shadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.f41828a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41829b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41830c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41831d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.f41831d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f41832e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f41828a, this.f41829b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f41830c);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f41832e);
        super.onDraw(canvas);
    }

    public MBGradientAndShadowTextView(Context context, GradientAndShadowParameters gradientAndShadowParameters) {
        super(context);
        this.f41828a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41829b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41830c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41831d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (gradientAndShadowParameters != null) {
            this.f41828a = gradientAndShadowParameters.gradientStartColor;
            this.f41829b = gradientAndShadowParameters.gradientEndColor;
            this.f41830c = gradientAndShadowParameters.shadowColor;
            this.f41831d = gradientAndShadowParameters.textSize;
            this.mShadowRadius = gradientAndShadowParameters.shadowRadius;
            this.mShadowDx = gradientAndShadowParameters.shadowDx;
            this.mShadowDy = gradientAndShadowParameters.shadowDy;
        }
        a();
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41828a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41829b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41830c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41831d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41828a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41829b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41830c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41831d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi(api = 21)
    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f41828a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41829b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41830c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41831d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
