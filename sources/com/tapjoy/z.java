package com.tapjoy;

import com.tapjoy.TJAdUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements TJAdUnit.TJAdUnitWebViewListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJCorePlacement f53541a;

    public z(TJCorePlacement tJCorePlacement) {
        this.f53541a = tJCorePlacement;
    }

    @Override // com.tapjoy.TJAdUnit.TJAdUnitWebViewListener
    public final void onClosed() {
        TJPlacementData tJPlacementData = this.f53541a.f53003c;
        if (tJPlacementData != null && tJPlacementData.isDidIncrementCache()) {
            TJPlacementManager.decrementPlacementCacheCount();
            this.f53541a.f53003c.setDidIncrementCache(false);
        }
        TJPlacementData tJPlacementData2 = this.f53541a.f53003c;
        if (tJPlacementData2 == null || !tJPlacementData2.isDidIncrementPreRender()) {
            return;
        }
        TJPlacementManager.decrementPlacementPreRenderCount();
        this.f53541a.f53003c.setDidIncrementPreRender(false);
    }

    @Override // com.tapjoy.TJAdUnit.TJAdUnitWebViewListener
    public final void onContentReady() {
        this.f53541a.a();
    }
}
