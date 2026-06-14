package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.C3698s2;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;

/* JADX INFO: loaded from: classes7.dex */
public class ISDemandOnlyBannerLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f37895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISBannerSize f37896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f37897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Activity f37898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C3698s2 f37900f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f37901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f37902b;

        a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f37901a = view;
            this.f37902b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.f37901a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f37901a);
            }
            ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = ISDemandOnlyBannerLayout.this;
            View view = this.f37901a;
            iSDemandOnlyBannerLayout.f37895a = view;
            iSDemandOnlyBannerLayout.addView(view, 0, this.f37902b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f37899e = false;
        this.f37898d = activity;
        this.f37896b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f37900f = new C3698s2();
    }

    public Activity getActivity() {
        return this.f37898d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return this.f37900f.a();
    }

    public View getBannerView() {
        return this.f37895a;
    }

    public C3698s2 getListener() {
        return this.f37900f;
    }

    public String getPlacementName() {
        return this.f37897c;
    }

    public ISBannerSize getSize() {
        return this.f37896b;
    }

    public boolean isDestroyed() {
        return this.f37899e;
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f37900f.b((Object) null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f37900f.b(iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.f37897c = str;
    }

    protected void a() {
        this.f37899e = true;
        this.f37898d = null;
        this.f37896b = null;
        this.f37897c = null;
        this.f37895a = null;
        removeBannerListener();
    }

    private ISDemandOnlyBannerLayout(Context context) {
        super(context);
        this.f37899e = false;
    }

    void a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(view, layoutParams));
    }
}
