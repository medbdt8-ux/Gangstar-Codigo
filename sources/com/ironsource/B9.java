package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.InterstitialAdListener;

/* JADX INFO: loaded from: classes7.dex */
public class B9 extends AbstractC3579l3<I0> implements InterstitialAdListener {
    public B9(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, C3595m2 c3595m2, I0 i02) {
        super(interfaceC3606md, c3576l0, baseAdAdapter, new C3408b1(c3576l0.g(), c3576l0.g().getInterstitialSettings(), IronSource.a.INTERSTITIAL), c3595m2, i02);
    }
}
