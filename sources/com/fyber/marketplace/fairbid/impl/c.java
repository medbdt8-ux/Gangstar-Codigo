package com.fyber.marketplace.fairbid.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e implements r1.c, InneractiveAdViewEventsListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InneractiveAdViewUnitController f19040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FrameLayout f19041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19042i;

    public c(String str, JSONObject jSONObject, Map<String, String> map, boolean z10, r1.a aVar, r1.b bVar) {
        super(str, jSONObject, map, z10, bVar);
        this.f19042i = false;
        InneractiveAdViewUnitController inneractiveAdViewUnitController = new InneractiveAdViewUnitController(true);
        this.f19040g = inneractiveAdViewUnitController;
        inneractiveAdViewUnitController.setEventsListener(this);
    }

    @Override // r1.c
    public boolean canRefresh() {
        return !this.f19042i && this.f19040g.canRefreshAd();
    }

    @Override // r1.c, r1.f
    public void destroy() {
        if (this.f19040g != null) {
            FrameLayout frameLayout = this.f19041h;
            if (frameLayout != null) {
                ViewParent parent = frameLayout.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeAllViews();
                }
                this.f19040g.unbindView(this.f19041h);
                this.f19041h = null;
            }
            InneractiveAdSpot adSpot = this.f19040g.getAdSpot();
            if (adSpot != null) {
                adSpot.destroy();
            }
        }
    }

    @Override // r1.c
    public int getAdHeight() {
        InneractiveAdViewUnitController inneractiveAdViewUnitController = this.f19040g;
        if (inneractiveAdViewUnitController != null) {
            return inneractiveAdViewUnitController.getAdContentHeight();
        }
        return 0;
    }

    @Override // r1.c
    public int getAdWidth() {
        return this.f19040g != null ? -1 : 0;
    }

    @Override // com.fyber.marketplace.fairbid.impl.e
    public void internalOnAdLoaded(e eVar, s1.e eVar2) {
        if (this.f19040g == null || eVar2 == null) {
            return;
        }
        InneractiveAdSpotManager.get().bindSpot(eVar2);
        this.f19040g.setAdSpot(eVar2);
    }

    @Override // com.fyber.marketplace.fairbid.impl.e
    public boolean isFullscreen() {
        return false;
    }

    @Override // r1.c
    public boolean isUsingFullWidth() {
        return true;
    }

    @Override // r1.c, r1.f
    public void load() {
        loadAd(this.f19040g, null);
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
        this.f19042i = true;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdCollapsed(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot, InneractiveUnitController.AdDisplayError adDisplayError) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdExpanded(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
    public void onAdResized(InneractiveAdSpot inneractiveAdSpot) {
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot) {
        this.f19042i = false;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
    public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot) {
        this.f19042i = false;
    }

    @Override // r1.c
    public void showInView(ViewGroup viewGroup, r1.d dVar) {
        if (this.f19040g == null || this.f19045b == null) {
            IAlog.b("Banner is not ready to be shown", new Object[0]);
            return;
        }
        this.f19041h = new s1.d(viewGroup.getContext());
        viewGroup.removeAllViews();
        viewGroup.addView(this.f19041h);
        this.f19040g.bindView(this.f19041h);
    }
}
