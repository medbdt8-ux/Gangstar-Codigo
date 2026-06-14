package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements TJPlacementRequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJPlacement f53199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJCorePlacement f53200b;

    public a0(TJCorePlacement tJCorePlacement, TJPlacement tJPlacement) {
        this.f53200b = tJCorePlacement;
        this.f53199a = tJPlacement;
    }

    @Override // com.tapjoy.TJPlacementRequestListener
    public final void onCachingCompleted() {
        TJCorePlacement tJCorePlacement = this.f53200b;
        TJPlacementData tJPlacementData = tJCorePlacement.f53003c;
        if (tJPlacementData != null) {
            TJAdUnit adUnit = tJCorePlacement.getAdUnit();
            TJCorePlacement tJCorePlacement2 = this.f53200b;
            tJPlacementData.setDidIncrementPreRender(adUnit.preload(tJCorePlacement2.f53003c, tJCorePlacement2.f53002b));
        }
    }

    @Override // com.tapjoy.TJPlacementRequestListener
    public final void onContentReady() {
        this.f53200b.a();
    }

    @Override // com.tapjoy.TJPlacementRequestListener
    public final void onContentRequestFailure(TJError tJError) {
        this.f53200b.a(this.f53199a, tJError);
    }

    @Override // com.tapjoy.TJPlacementRequestListener
    public final void onContentRequestSuccess(TJPlacementData tJPlacementData) {
        TJCorePlacement tJCorePlacement = this.f53200b;
        tJCorePlacement.f53003c = tJPlacementData;
        tJCorePlacement.f53013m = true;
        tJCorePlacement.a(tJCorePlacement.a("REQUEST"));
    }

    @Override // com.tapjoy.TJPlacementRequestListener
    public final void onPlacementRequestSuccess() {
        this.f53200b.a(this.f53199a);
    }
}
