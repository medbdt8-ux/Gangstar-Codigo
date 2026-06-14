package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.RewardedVideoAdListener;

/* JADX INFO: loaded from: classes7.dex */
public class Pd extends C3632o3<U0> implements RewardedVideoAdListener {
    public Pd(InterfaceC3606md interfaceC3606md, C3576l0 c3576l0, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, C3595m2 c3595m2, U0 u02) {
        super(interfaceC3606md, c3576l0, baseAdAdapter, new C3408b1(c3576l0.g(), c3576l0.g().getRewardedVideoSettings(), IronSource.a.REWARDED_VIDEO), c3595m2, u02);
    }
}
