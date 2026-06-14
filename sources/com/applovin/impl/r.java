package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes3.dex */
public class r extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f8794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppLovinSdkUtils.Size f8795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f8796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RelativeLayout f8797d;

    public r(ViewGroup viewGroup, AppLovinSdkUtils.Size size, Activity activity) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f8794a = viewGroup;
        this.f8795b = size;
        this.f8796c = activity;
        requestWindowFeature(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f8797d.removeView(this.f8794a);
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this.f8796c, this.f8795b.getWidth()), AppLovinSdkUtils.dpToPx(this.f8796c, this.f8795b.getHeight()));
        layoutParams.addRule(13);
        this.f8794a.setLayoutParams(layoutParams);
        int iDpToPx = AppLovinSdkUtils.dpToPx(this.f8796c, 60);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        ImageButton imageButton = new ImageButton(this.f8796c);
        imageButton.setLayoutParams(layoutParams2);
        imageButton.setImageDrawable(this.f8796c.getResources().getDrawable(com.applovin.sdk.R.drawable.applovin_ic_x_mark));
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setColorFilter(-1);
        imageButton.setBackground(null);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.vd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9686a.a(view);
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(this.f8796c);
        this.f8797d = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f8797d.setBackgroundColor(Integer.MIN_VALUE);
        this.f8797d.addView(imageButton);
        this.f8797d.addView(this.f8794a);
        this.f8797d.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.wd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9773a.b(view);
            }
        });
        setContentView(this.f8797d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        dismiss();
    }
}
