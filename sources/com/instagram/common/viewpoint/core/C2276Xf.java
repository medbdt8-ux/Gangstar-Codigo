package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2276Xf implements ViewpointAction<C2220Uw, V1> {
    public XM A00;

    public C2276Xf(XM xm) {
        this.A00 = xm;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.rN != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.instagram.common.viewpoint.core.ViewpointAction
    public final void A6R(C3372rN<C2220Uw, V1> c3372rN, InterfaceC3363rD interfaceC3363rD) {
        switch (interfaceC3363rD.A9U(c3372rN)) {
            case A02:
            case A04:
                this.A00.A02(c3372rN, interfaceC3363rD);
                break;
        }
    }
}
