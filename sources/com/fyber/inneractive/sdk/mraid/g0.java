package com.fyber.inneractive.sdk.mraid;

import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16199a;

    public g0(boolean z10) {
        this.f16199a = z10;
    }

    @Override // com.fyber.inneractive.sdk.mraid.y
    public final String a() {
        return "viewable: ".concat(this.f16199a ? "true" : TJAdUnitConstants.String.FALSE);
    }
}
