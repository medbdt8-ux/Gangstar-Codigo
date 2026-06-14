package com.tapjoy;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes8.dex */
public class TJAdUnitActivity extends TJActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static TJAdUnitActivity f52970i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TJAdUnit f52972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TJPlacementData f52973g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f52971e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f52974h = false;

    @Override // com.tapjoy.TJActivity
    public final void a() {
        a(false);
    }

    public final void b() {
        TJPlacement tJPlacementA;
        f52970i = null;
        this.f52974h = true;
        TJAdUnit tJAdUnit = this.f52972f;
        if (tJAdUnit != null) {
            tJAdUnit.destroy();
        }
        TJPlacementData tJPlacementData = this.f52973g;
        if (tJPlacementData != null) {
            if (tJPlacementData.getContentViewId() != null) {
                TapjoyConnectCore.getInstance().viewDidClose(this.f52973g.getContentViewId());
            }
            TJCorePlacement tJCorePlacementA = TJPlacementManager.a(this.f52973g.getKey());
            if (tJCorePlacementA == null || (tJPlacementA = tJCorePlacementA.a("SHOW")) == null || tJPlacementA.getListener() == null) {
                return;
            }
            TapjoyLog.i("Content dismissed for placement " + tJCorePlacementA.f53006f);
            if (tJPlacementA.getListener() != null) {
                tJPlacementA.getListener().onContentDismiss(tJPlacementA);
            }
        }
    }

    @Override // com.tapjoy.TJActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        a(false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TJAdUnit tJAdUnit = this.f52972f;
        if (tJAdUnit != null) {
            tJAdUnit.notifyOrientationChanged();
            this.f52972f.notifyThemeChanged();
        }
    }

    @Override // com.tapjoy.TJActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TapjoyLog.d("TJAdUnitActivity onCreate: " + bundle);
        super.onCreate(bundle);
        f52970i = this;
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(TJAdUnitConstants.EXTRA_TJ_PLACEMENT_NAME) : null;
        TJPlacementData tJPlacementData = string != null ? (TJPlacementData) TJMemoryDataStorage.getInstance().get(string) : null;
        this.f52973g = tJPlacementData;
        if (tJPlacementData == null) {
            TapjoyLog.e("Failed to launch AdUnit Activity");
            finish();
            return;
        }
        if (tJPlacementData.getContentViewId() != null) {
            TapjoyConnectCore.getInstance().viewWillOpen(this.f52973g.getContentViewId());
        }
        if (TJPlacementManager.a(this.f52973g.getKey()) != null) {
            this.f52972f = TJPlacementManager.a(this.f52973g.getKey()).getAdUnit();
        } else {
            this.f52972f = new TJAdUnit();
        }
        if (!this.f52972f.hasCalledLoad()) {
            TapjoyLog.d("No content loaded for ad unit -- loading now");
            this.f52972f.load(this.f52973g, false, this);
        }
        this.f52972f.setAdUnitActivity(this);
        try {
            setRequestedOrientation(TJDeviceUtils.INSTANCE.getScreenOrientation(this));
            View backgroundView = this.f52972f.getBackgroundView();
            backgroundView.setLayoutParams(this.f52953b);
            if (backgroundView.getParent() != null) {
                ((ViewGroup) backgroundView.getParent()).removeView(backgroundView);
            }
            TJWebView webView = this.f52972f.getWebView();
            webView.setLayoutParams(this.f52953b);
            if (webView.getParent() != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
            }
            this.f52952a.addView(backgroundView);
            this.f52952a.addView(webView);
            if (this.f52973g.hasProgressSpinner()) {
                setProgressSpinnerVisibility(true);
            } else {
                setProgressSpinnerVisibility(false);
            }
            this.f52952a.addView(this.f52955d);
            this.f52952a.addView(this.f52954c);
            setContentView(this.f52952a);
            this.f52972f.setVisible(true);
        } catch (Exception e10) {
            TapjoyLog.e(e10.getMessage());
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!this.f52974h) {
            b();
        }
        f52970i = null;
    }

    @Override // android.app.Activity
    public final void onPause() {
        TJPlacementData tJPlacementData;
        super.onPause();
        TapjoyLog.d(C3411b4.i.f36681t0);
        TJAdUnit tJAdUnit = this.f52972f;
        if (tJAdUnit != null) {
            tJAdUnit.pause();
        } else {
            finish();
        }
        if (isFinishing() && (tJPlacementData = this.f52973g) != null && tJPlacementData.shouldHandleDismissOnPause()) {
            TapjoyLog.d("is Finishing");
            b();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        TapjoyLog.d(C3411b4.i.f36683u0);
        super.onResume();
        TJAdUnit tJAdUnit = this.f52972f;
        if (tJAdUnit != null) {
            tJAdUnit.resume();
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        TapjoyLog.d("onStart");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        TapjoyLog.d("onStop");
    }

    public final void a(boolean z10) {
        TJAdUnit tJAdUnit = this.f52972f;
        if (tJAdUnit == null) {
            finish();
        } else if (!tJAdUnit.getCloseRequested()) {
            TapjoyLog.d(TJAdUnitConstants.String.CLOSE_REQUESTED);
            this.f52972f.closeRequested(z10);
            this.f52971e.postDelayed(new l(this), 1000L);
        }
        if (this.f52973g != null) {
            TJMemoryDataStorage.getInstance().remove(this.f52973g.getPlacementName());
        }
    }
}
