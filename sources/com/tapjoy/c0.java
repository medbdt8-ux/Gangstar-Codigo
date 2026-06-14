package com.tapjoy;

import android.content.Context;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends TJJSBridgeDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJOfferwallDiscoverView f53207a;

    public c0(TJOfferwallDiscoverView tJOfferwallDiscoverView) {
        this.f53207a = tJOfferwallDiscoverView;
    }

    public final void a(TJTaskHandler tJTaskHandler) {
        try {
            TJWebView tJWebView = this.f53207a.f53044a;
            if (tJWebView == null || tJWebView.getSettings() == null) {
                tJTaskHandler.onComplete(Float.valueOf(1.0f));
            } else {
                tJTaskHandler.onComplete(Float.valueOf(this.f53207a.f53044a.getSettings().getTextZoom() / 100.0f));
            }
        } catch (Exception e10) {
            TapjoyLog.d("Error getting text zoom: " + e10.getMessage());
            tJTaskHandler.onComplete(Float.valueOf(1.0f));
        }
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean fireContentError(final TJError tJError) {
        super.fireContentError(tJError);
        if (this.f53207a.f53046c == null) {
            return true;
        }
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81908a.a(tJError);
            }
        });
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final boolean fireContentReady() {
        super.fireContentReady();
        if (this.f53207a.f53046c == null) {
            return true;
        }
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81906a.a();
            }
        });
        return true;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Context getContext() {
        return this.f53207a.f53044a.getContext();
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Object getData(String str, Class cls) {
        return str.equalsIgnoreCase(TJAdUnitConstants.String.HTML) ? this.f53207a.f53047d.f53290b : super.getData(str, cls);
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final Map getOrientation() {
        DisplayMetrics displayMetrics = this.f53207a.getResources().getDisplayMetrics();
        String str = displayMetrics.widthPixels > displayMetrics.heightPixels ? "landscape" : "portrait";
        HashMap map = new HashMap();
        map.put("orientation", str);
        map.put("width", Integer.valueOf(this.f53207a.getWidth()));
        map.put("height", Integer.valueOf(this.f53207a.getHeight()));
        return map;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void getTextZoom(final TJTaskHandler tJTaskHandler) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.v0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81911a.a(tJTaskHandler);
            }
        });
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final WebView getWebView() {
        return this.f53207a.f53044a;
    }

    @Override // com.tapjoy.TJJSBridgeDelegate
    public final void setTextZoom(final float f10) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: q5.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81903a.a(f10);
            }
        });
    }

    public final void a(float f10) {
        TJWebView tJWebView = this.f53207a.f53044a;
        if (tJWebView == null || tJWebView.getSettings() == null) {
            return;
        }
        this.f53207a.f53044a.getSettings().setTextZoom((int) (f10 * 100.0f));
    }

    public final /* synthetic */ void a() {
        this.f53207a.f53046c.contentReady();
    }

    public final /* synthetic */ void a(TJError tJError) {
        this.f53207a.f53046c.contentError(tJError);
    }
}
