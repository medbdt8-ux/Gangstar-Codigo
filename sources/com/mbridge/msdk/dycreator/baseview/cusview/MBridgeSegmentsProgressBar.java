package com.mbridge.msdk.dycreator.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MBridgeSegmentsProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f41747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f41748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f41749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f41750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f41751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<ProgressBar> f41752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f41753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f41754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f41755l;

    public MBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f41744a = "MBridgeSegmentsProgressBar";
        this.f41746c = 1;
        this.f41747d = 20;
        this.f41748e = 10;
        this.f41749f = 1;
        this.f41750g = -1711276033;
        this.f41751h = -1;
        this.f41752i = new ArrayList();
        this.f41755l = false;
    }

    private void a() {
        Drawable drawable;
        try {
            this.f41755l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        try {
            if (this.f41746c == 1) {
                setOrientation(1);
                if (TextUtils.isEmpty(this.f41754k)) {
                    this.f41754k = this.f41755l ? "正在播放第%s个，共%s个视频" : "The %s is playing, %s videos.";
                }
            }
            if (this.f41746c == 2) {
                setOrientation(0);
                if (TextUtils.isEmpty(this.f41754k)) {
                    this.f41754k = this.f41755l ? "广告 %s/%s" : "ADS %s/%s";
                }
            }
            this.f41752i.clear();
            removeAllViews();
            setBackground(getBackgroundDrawable());
            TextView textView = new TextView(getContext());
            this.f41753j = textView;
            textView.setTextColor(-1);
            this.f41753j.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.f41753j.setLayoutParams(layoutParams);
            if (this.f41746c == 1) {
                layoutParams.gravity = 5;
                TextView textView2 = this.f41753j;
                int i10 = this.f41747d;
                textView2.setPadding(i10 / 2, 15, i10 / 2, 5);
            }
            if (this.f41746c == 2) {
                this.f41753j.setGravity(16);
                TextView textView3 = this.f41753j;
                int i11 = this.f41747d;
                textView3.setPadding(i11 / 2, 0, i11 / 2, 0);
            }
            try {
                int iA = i0.a(getContext(), "mbridge_reward_video_icon", "drawable");
                if (i0.a(iA) && (drawable = getContext().getResources().getDrawable(iA)) != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.f41753j.setCompoundDrawables(drawable, null, null, null);
                    this.f41753j.setCompoundDrawablePadding(5);
                }
            } catch (Throwable th2) {
                q0.b("MBridgeSegmentsProgressBar", th2.getMessage());
            }
            this.f41753j.setText(a(this.f41749f));
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
            linearLayout.setLayoutParams(layoutParams2);
            for (int i12 = 0; i12 < this.f41745b; i12++) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                progressBar.setProgressDrawable(getSegmentLayerDrawable());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                int i13 = this.f41747d;
                layoutParams3.leftMargin = i13 / 2;
                layoutParams3.rightMargin = i13 / 2;
                progressBar.setLayoutParams(layoutParams3);
                linearLayout.addView(progressBar);
                this.f41752i.add(progressBar);
            }
            int i14 = this.f41746c;
            if (i14 == 1) {
                setPadding(15, 10, 15, 25);
                addView(this.f41753j);
                addView(linearLayout);
            } else {
                if (i14 != 2) {
                    addView(linearLayout);
                    return;
                }
                setPadding(15, 0, 15, 25);
                layoutParams2.gravity = 16;
                layoutParams2.weight = 1.0f;
                addView(linearLayout);
                addView(this.f41753j);
            }
        } catch (Throwable th3) {
            q0.b("MBridgeSegmentsProgressBar", th3.getMessage());
        }
    }

    private GradientDrawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }

    private LayerDrawable getSegmentLayerDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.f41748e);
        gradientDrawable.setColor(this.f41750g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.f41748e);
        gradientDrawable2.setColor(this.f41751h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MBridgeSegmentsProgressBar.this.setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        startAnimation(alphaAnimation);
    }

    public void init(int i10, int i11) {
        this.f41745b = i10;
        this.f41746c = i11;
        a();
    }

    public void setIndicatorText(String str) {
        this.f41754k = str;
    }

    public void setProgress(int i10, int i11) {
        try {
            if (this.f41752i.size() == 0) {
                return;
            }
            if (i11 < this.f41752i.size()) {
                this.f41752i.get(i11).setProgress(i10);
            }
            int i12 = i11 + 1;
            if (i12 > this.f41749f) {
                this.f41749f = i12;
                TextView textView = this.f41753j;
                if (textView != null) {
                    textView.setText(a(i12));
                }
            }
        } catch (Throwable th) {
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
    }

    public void init(int i10, int i11, int i12, int i13) {
        this.f41745b = i10;
        this.f41746c = i11;
        this.f41751h = i12;
        this.f41750g = i13;
        a();
    }

    public void init(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f41745b = i10;
        this.f41746c = i11;
        this.f41751h = i12;
        this.f41750g = i13;
        this.f41747d = i14;
        this.f41748e = i15;
        a();
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41744a = "MBridgeSegmentsProgressBar";
        this.f41746c = 1;
        this.f41747d = 20;
        this.f41748e = 10;
        this.f41749f = 1;
        this.f41750g = -1711276033;
        this.f41751h = -1;
        this.f41752i = new ArrayList();
        this.f41755l = false;
    }

    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41744a = "MBridgeSegmentsProgressBar";
        this.f41746c = 1;
        this.f41747d = 20;
        this.f41748e = 10;
        this.f41749f = 1;
        this.f41750g = -1711276033;
        this.f41751h = -1;
        this.f41752i = new ArrayList();
        this.f41755l = false;
    }

    @RequiresApi(api = 21)
    public MBridgeSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f41744a = "MBridgeSegmentsProgressBar";
        this.f41746c = 1;
        this.f41747d = 20;
        this.f41748e = 10;
        this.f41749f = 1;
        this.f41750g = -1711276033;
        this.f41751h = -1;
        this.f41752i = new ArrayList();
        this.f41755l = false;
    }

    private StringBuilder a(int i10) {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append(String.format(this.f41754k, Integer.valueOf(i10), Integer.valueOf(this.f41745b)));
        } catch (Throwable th) {
            sb2.append(this.f41745b);
            sb2.append("videos, the");
            sb2.append(i10);
            sb2.append(" is playing.");
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        return sb2;
    }
}
