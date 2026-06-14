package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.C3715t2;
import com.ironsource.Da;

/* JADX INFO: loaded from: classes7.dex */
public class q extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ISBannerSize f38184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f38187d;

    public interface a {
        void onWindowFocusChanged(boolean z10);
    }

    public q(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f38186c = false;
        this.f38184a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    protected void a() {
        this.f38186c = true;
        this.f38184a = null;
        this.f38185b = null;
        this.f38187d = null;
        C3715t2.a().a((Da) null);
    }

    public boolean b() {
        return this.f38186c;
    }

    protected q c() {
        q qVar = new q(getContext(), this.f38184a);
        qVar.f38185b = this.f38185b;
        return qVar;
    }

    public ISBannerSize getSize() {
        return this.f38184a;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        a aVar = this.f38187d;
        if (aVar != null) {
            aVar.onWindowFocusChanged(z10);
        }
    }

    public void setBannerSize(ISBannerSize iSBannerSize) {
        this.f38184a = iSBannerSize;
    }

    public q(Context context, ISBannerSize iSBannerSize) {
        super(context);
        this.f38186c = false;
        this.f38184a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    public q(Context context) {
        super(context);
        this.f38186c = false;
    }
}
