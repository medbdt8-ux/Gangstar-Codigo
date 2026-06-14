package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class QB extends AbstractRunnableC2250Wc {
    public final /* synthetic */ ViewOnSystemUiVisibilityChangeListenerC2294Xx A00;

    public QB(ViewOnSystemUiVisibilityChangeListenerC2294Xx viewOnSystemUiVisibilityChangeListenerC2294Xx) {
        this.A00 = viewOnSystemUiVisibilityChangeListenerC2294Xx;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A00.A02(false);
    }
}
