package com.tapjoy;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.ironsource.D5;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f53203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJPlacementData f53204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f53205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TJAdUnit f53206d;

    public c(TJAdUnit tJAdUnit, Context context, TJPlacementData tJPlacementData, boolean z10) {
        this.f53206d = tJAdUnit;
        this.f53203a = context;
        this.f53204b = tJPlacementData;
        this.f53205c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        TJAdUnit tJAdUnit = this.f53206d;
        Context context = this.f53203a;
        if (Looper.myLooper() != Looper.getMainLooper() || tJAdUnit.f52964i || context == null) {
            z10 = tJAdUnit.f52964i;
        } else {
            TapjoyLog.d("Constructing ad unit");
            tJAdUnit.f52964i = true;
            try {
                tJAdUnit.f52959d = new View(context);
                TJWebView tJWebView = new TJWebView(context);
                tJAdUnit.f52960e = tJWebView;
                tJWebView.setWebViewClient(tJAdUnit.f52968m);
                tJAdUnit.f52960e.setWebChromeClient(tJAdUnit.f52969n);
                tJAdUnit.f52958c = new TJAdUnitJSBridge(new k(tJAdUnit));
                if (context instanceof TJAdUnitActivity) {
                    tJAdUnit.setAdUnitActivity((TJAdUnitActivity) context);
                }
                tJAdUnit.f52967l = new TapjoyCache(context);
                z10 = tJAdUnit.f52964i;
            } catch (Exception e10) {
                TapjoyLog.w(e10.getMessage());
                z10 = false;
            }
        }
        if (z10) {
            TapjoyLog.i("Loading ad unit content");
            this.f53206d.f52962g = true;
            try {
                if (TextUtils.isEmpty(this.f53204b.getRedirectURL())) {
                    if (this.f53204b.getBaseURL() == null || this.f53204b.getHttpResponse() == null) {
                        TapjoyLog.e("Error loading ad unit content");
                        this.f53206d.f52962g = false;
                    } else {
                        this.f53206d.f52960e.loadDataWithBaseURL(this.f53204b.getBaseURL(), this.f53204b.getHttpResponse(), "text/html", D5.N, null);
                    }
                } else if (this.f53204b.isPreloadDisabled()) {
                    this.f53206d.f52960e.postUrl(this.f53204b.getRedirectURL(), null);
                } else {
                    this.f53206d.f52960e.loadUrl(this.f53204b.getRedirectURL());
                }
            } catch (Exception unused) {
                TapjoyLog.e("Error loading ad unit content");
                this.f53206d.f52962g = false;
            }
            TJAdUnit tJAdUnit2 = this.f53206d;
            tJAdUnit2.f52963h = tJAdUnit2.f52962g && this.f53205c;
        }
    }
}
