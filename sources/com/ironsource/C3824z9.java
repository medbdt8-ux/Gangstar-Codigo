package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3824z9 extends AbstractC3562k3<B9, AdapterAdInteractionListener> {
    public C3824z9(List<NetworkSettings> list, E9 e92, String str, C3603ma c3603ma, C3417ba c3417ba) {
        super(new A9(str, list, e92), c3603ma, c3417ba);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.AbstractC3596m3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public B9 a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdInteractionListener> baseAdAdapter, int i10, String str, C3595m2 c3595m2) {
        return new B9(this, new C3576l0(IronSource.a.INTERSTITIAL, this.f37693o.o(), i10, this.f37685g, str, this.f37683e, this.f37684f, networkSettings, this.f37693o.n()), baseAdAdapter, c3595m2, this);
    }

    @Override // com.ironsource.AbstractC3596m3
    protected K0 g() {
        return new I9();
    }

    @Override // com.ironsource.AbstractC3596m3
    protected String l() {
        return IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected String o() {
        return IronSourceConstants.OPW_IS_MANAGER_NAME;
    }

    C3824z9(I7 i72, H7 h72, List<NetworkSettings> list, E9 e92, String str, C3603ma c3603ma, C3417ba c3417ba) {
        super(i72, h72, new A9(str, list, e92), c3603ma, c3417ba);
    }

    @Override // com.ironsource.AbstractC3596m3
    protected JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getInterstitialSettings();
    }
}
