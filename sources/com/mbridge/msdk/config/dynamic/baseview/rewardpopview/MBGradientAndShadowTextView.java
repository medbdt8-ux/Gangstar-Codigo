package com.mbridge.msdk.config.dynamic.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewConst;

/* JADX INFO: loaded from: classes7.dex */
public class MBGradientAndShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearGradient f41356e;
    public float mShadowDx;
    public float mShadowDy;
    public float mShadowRadius;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f41358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f41359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f41360d = 40;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f41361e = 3.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f41362f = 1.5f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f41363g = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.f41352a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41353b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41354c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41355d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        a();
    }

    private void a() {
        setTextSize(this.f41355d);
        setTypeface(Typeface.defaultFromStyle(3));
        this.f41356e = new LinearGradient(0.0f, 0.0f, 0.0f, getTextSize(), this.f41352a, this.f41353b, Shader.TileMode.CLAMP);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        getPaint().setShader(null);
        getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.f41354c);
        super.onDraw(canvas);
        getPaint().clearShadowLayer();
        getPaint().setShader(this.f41356e);
        super.onDraw(canvas);
    }

    public MBGradientAndShadowTextView(Context context, a aVar) {
        super(context);
        this.f41352a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41353b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41354c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41355d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
        if (aVar != null) {
            this.f41352a = aVar.f41357a;
            this.f41353b = aVar.f41358b;
            this.f41354c = aVar.f41359c;
            this.f41355d = aVar.f41360d;
            this.mShadowRadius = aVar.f41361e;
            this.mShadowDx = aVar.f41362f;
            this.mShadowDy = aVar.f41363g;
        }
        a();
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41352a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41353b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41354c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41355d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41352a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41353b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41354c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41355d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }

    @RequiresApi(api = 21)
    public MBGradientAndShadowTextView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f41352a = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.f41353b = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.f41354c = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.f41355d = 40;
        this.mShadowRadius = 3.0f;
        this.mShadowDx = 1.5f;
        this.mShadowDy = 1.8f;
    }
}
