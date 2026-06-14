package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.tapjoy.internal.d1;
import com.tapjoy.internal.e2;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public class TJOfferwallDiscoverView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJWebView f53044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TJAdUnitJSBridge f53045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TJOfferwallDiscoverListener f53046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e2 f53047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f53048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f53050g;

    public TJOfferwallDiscoverView(Context context) {
        super(context);
        this.f53048e = Executors.newSingleThreadExecutor();
        this.f53049f = false;
        this.f53050g = false;
    }

    public final /* synthetic */ void a(String str) {
        new d1().a(str, new b0(this));
    }

    public void clearContent() {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f81889a.a();
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchVisibilityChanged(View view, int i10) {
        super.dispatchVisibilityChanged(view, i10);
        if (i10 == 0) {
            TJAdUnitJSBridge tJAdUnitJSBridge = this.f53045b;
            if (tJAdUnitJSBridge != null) {
                tJAdUnitJSBridge.resume();
                return;
            }
            return;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.f53045b;
        if (tJAdUnitJSBridge2 != null) {
            tJAdUnitJSBridge2.pause();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53045b;
        if (tJAdUnitJSBridge == null || this.f53049f || !this.f53050g) {
            return;
        }
        tJAdUnitJSBridge.display();
        this.f53049f = true;
    }

    public void requestContent(Context context, final String str) {
        if (!TapjoyConnectCore.getInstance().isConnected()) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.f53046c;
            if (tJOfferwallDiscoverListener != null) {
                tJOfferwallDiscoverListener.requestFailure(new TJError(-1, "Tapjoy SDK is not connected"));
                return;
            }
            return;
        }
        if (context == null) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener2 = this.f53046c;
            if (tJOfferwallDiscoverListener2 != null) {
                tJOfferwallDiscoverListener2.requestFailure(new TJError(0, "Context is null"));
            }
            clearContent();
            return;
        }
        if (str == null || str.length() == 0) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener3 = this.f53046c;
            if (tJOfferwallDiscoverListener3 != null) {
                tJOfferwallDiscoverListener3.requestFailure(new TJError(0, "Placement is null"));
            }
            clearContent();
            return;
        }
        clearContent();
        TJWebView tJWebView = new TJWebView(context);
        this.f53044a = tJWebView;
        tJWebView.setWebViewClient(new d0(this));
        this.f53045b = new TJAdUnitJSBridge(new c0(this));
        addView(this.f53044a, -1, -1);
        this.f53048e.submit(new Runnable() { // from class: q5.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f81890a.a(str);
            }
        });
    }

    public void setListener(TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        this.f53046c = tJOfferwallDiscoverListener;
    }

    public final /* synthetic */ void a() {
        removeAllViews();
        TJWebView tJWebView = this.f53044a;
        if (tJWebView != null) {
            tJWebView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.f53044a.destroy();
            this.f53045b.destroy();
            this.f53044a = null;
            this.f53045b = null;
        }
        this.f53049f = false;
        this.f53050g = false;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53048e = Executors.newSingleThreadExecutor();
        this.f53049f = false;
        this.f53050g = false;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f53048e = Executors.newSingleThreadExecutor();
        this.f53049f = false;
        this.f53050g = false;
    }

    @TargetApi(21)
    public TJOfferwallDiscoverView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f53048e = Executors.newSingleThreadExecutor();
        this.f53049f = false;
        this.f53050g = false;
    }
}
