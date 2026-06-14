package com.tapjoy;

import com.tapjoy.internal.e2;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements TJOfferwallDiscoverRequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJOfferwallDiscoverView f53202a;

    public b0(TJOfferwallDiscoverView tJOfferwallDiscoverView) {
        this.f53202a = tJOfferwallDiscoverView;
    }

    @Override // com.tapjoy.TJOfferwallDiscoverRequestListener
    public final void onContentRequestFailure(TJError tJError) {
        TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.f53202a.f53046c;
        if (tJOfferwallDiscoverListener != null) {
            tJOfferwallDiscoverListener.requestFailure(tJError);
        }
        this.f53202a.clearContent();
    }

    @Override // com.tapjoy.TJOfferwallDiscoverRequestListener
    public final void onContentRequestSuccess(e2 e2Var) {
        TJOfferwallDiscoverView tJOfferwallDiscoverView = this.f53202a;
        tJOfferwallDiscoverView.f53047d = e2Var;
        TJWebView tJWebView = tJOfferwallDiscoverView.f53044a;
        if (tJWebView == null) {
            TapjoyLog.d("Webview is null");
            return;
        }
        String placementURL = TapjoyConnectCore.getInstance().getPlacementURL();
        String str = e2Var.f53290b;
        if (str == null) {
            str = "";
        }
        tJWebView.loadDataWithBaseURL(placementURL, str, "text/html", "charset=UTF-8", null);
    }
}
