package com.mbridge.msdk.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.a;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.impl.i;
import com.mbridge.msdk.video.signal.impl.j;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.impl.m;
import com.mbridge.msdk.video.signal.impl.n;
import com.mbridge.msdk.video.signal.impl.o;
import com.mbridge.msdk.video.signal.impl.q;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Activity f46969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WebView f46970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MBridgeVideoView f46971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MBridgeContainerView f46972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CampaignEx f46973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MBridgeBTContainer f46974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a.InterfaceC0581a f46975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f46976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<CampaignEx> f46977p;

    public b(Activity activity) {
        this.f46969h = activity;
    }

    public void a(k kVar) {
        this.f46963b = kVar;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        WebView webView = this.f46970i;
        if (webView == null) {
            return super.getActivityProxy();
        }
        if (this.f46962a == null) {
            this.f46962a = new i(webView);
        }
        return this.f46962a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.i getIJSRewardVideoV1() {
        Activity activity;
        MBridgeContainerView mBridgeContainerView = this.f46972k;
        if (mBridgeContainerView == null || (activity = this.f46969h) == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.f46967f == null) {
            this.f46967f = new o(activity, mBridgeContainerView);
        }
        return this.f46967f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSBTModule() {
        if (this.f46969h == null || this.f46974m == null) {
            return super.getJSBTModule();
        }
        if (this.f46968g == null) {
            this.f46968g = new j(this.f46969h, this.f46974m);
        }
        return this.f46968g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        CampaignEx campaignEx;
        List<CampaignEx> list;
        Activity activity = this.f46969h;
        if (activity == null || (campaignEx = this.f46973l) == null) {
            return super.getJSCommon();
        }
        if (this.f46963b == null) {
            this.f46963b = new k(activity, campaignEx);
        }
        if (this.f46973l.getDynamicTempCode() == 5 && (list = this.f46977p) != null) {
            d dVar = this.f46963b;
            if (dVar instanceof k) {
                ((k) dVar).a(list);
            }
        }
        this.f46963b.setActivity(this.f46969h);
        this.f46963b.setUnitId(this.f46976o);
        this.f46963b.a(this.f46975n);
        return this.f46963b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSContainerModule() {
        MBridgeContainerView mBridgeContainerView = this.f46972k;
        if (mBridgeContainerView == null) {
            return super.getJSContainerModule();
        }
        if (this.f46966e == null) {
            this.f46966e = new m(mBridgeContainerView);
        }
        return this.f46966e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        WebView webView = this.f46970i;
        if (webView == null) {
            return super.getJSNotifyProxy();
        }
        if (this.f46965d == null) {
            this.f46965d = new n(webView);
        }
        return this.f46965d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.a, com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.j getJSVideoModule() {
        MBridgeVideoView mBridgeVideoView = this.f46971j;
        if (mBridgeVideoView == null) {
            return super.getJSVideoModule();
        }
        if (this.f46964c == null) {
            this.f46964c = new q(mBridgeVideoView);
        }
        return this.f46964c;
    }

    public void a(List<CampaignEx> list) {
        this.f46977p = list;
    }

    public b(Activity activity, MBridgeBTContainer mBridgeBTContainer, WebView webView) {
        this.f46969h = activity;
        this.f46974m = mBridgeBTContainer;
        this.f46970i = webView;
    }

    public b(Activity activity, WebView webView, MBridgeVideoView mBridgeVideoView, MBridgeContainerView mBridgeContainerView, CampaignEx campaignEx, a.InterfaceC0581a interfaceC0581a) {
        this.f46969h = activity;
        this.f46970i = webView;
        this.f46971j = mBridgeVideoView;
        this.f46972k = mBridgeContainerView;
        this.f46973l = campaignEx;
        this.f46975n = interfaceC0581a;
        this.f46976o = mBridgeVideoView.getUnitId();
    }
}
