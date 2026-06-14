package com.ironsource;

import com.ironsource.N0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdRewardListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Od extends AbstractC3615n3<Pd> {
    public Od(List<NetworkSettings> list, Rd rd2, String str, boolean z10, C3603ma c3603ma, C3417ba c3417ba) {
        super(new Md(str, list, rd2, z10), c3603ma, c3417ba);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.AbstractC3596m3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Pd a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdRewardListener> baseAdAdapter, int i10, String str, C3595m2 c3595m2) {
        return new Pd(this, new C3576l0(IronSource.a.REWARDED_VIDEO, this.f37693o.o(), i10, this.f37685g, str, this.f37683e, this.f37684f, networkSettings, this.f37693o.n()), baseAdAdapter, c3595m2, this);
    }

    @Override // com.ironsource.AbstractC3596m3
    protected K0 g() {
        return new Ud();
    }

    @Override // com.ironsource.AbstractC3596m3
    protected String l() {
        return IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected String o() {
        return IronSourceConstants.OPW_RV_MANAGER_NAME;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected boolean q() {
        return this.f37693o.h().a() == N0.a.MANUAL;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected boolean t() {
        return this.f37693o.h().a() == N0.a.AUTOMATIC_LOAD_WHILE_SHOW;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    @Override // com.ironsource.AbstractC3596m3
    protected void a(IronSourceError ironSourceError) {
        N0.a aVarA = this.f37693o.h().a();
        if (aVarA != N0.a.AUTOMATIC_LOAD_AFTER_CLOSE && aVarA != N0.a.AUTOMATIC_LOAD_WHILE_SHOW) {
            super.a(ironSourceError);
        } else {
            this.f37698t.a(false, (AdInfo) null);
        }
    }

    @Override // com.ironsource.AbstractC3596m3
    protected JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getRewardedVideoSettings();
    }
}
