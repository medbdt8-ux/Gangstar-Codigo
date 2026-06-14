package com.applovin.impl.mediation;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.impl.d5;
import com.applovin.impl.k3;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MaxAdapterParametersImpl implements MaxAdapterResponseParameters, MaxAdapterSignalCollectionParameters, MaxAdapterInitializationParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f7907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f7908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f7909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f7910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f7911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f7914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f7915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f7916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MaxAdFormat f7917l;

    private MaxAdapterParametersImpl() {
    }

    static MaxAdapterParametersImpl a(y2 y2Var) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a((k3) y2Var);
        maxAdapterParametersImplA.f7914i = y2Var.R();
        maxAdapterParametersImplA.f7915j = y2Var.D();
        maxAdapterParametersImplA.f7916k = y2Var.C();
        return maxAdapterParametersImplA;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
    public MaxAdFormat getAdFormat() {
        return this.f7917l;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public String getAdUnitId() {
        return this.f7906a;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public long getBidExpirationMillis() {
        return this.f7916k;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getBidResponse() {
        return this.f7915j;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public String getConsentString() {
        return this.f7912g;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getCustomParameters() {
        return this.f7909d;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Map<String, Object> getLocalExtraParameters() {
        return this.f7907b;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public Bundle getServerParameters() {
        return this.f7908c;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
    public String getThirdPartyAdPlacementId() {
        return this.f7914i;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean hasUserConsent() {
        return this.f7910e;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean isAgeRestrictedUser() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    @Nullable
    public Boolean isDoNotSell() {
        return this.f7911f;
    }

    @Override // com.applovin.mediation.adapter.parameters.MaxAdapterParameters
    public boolean isTesting() {
        return this.f7913h;
    }

    static MaxAdapterParametersImpl a(d5 d5Var, String str, MaxAdFormat maxAdFormat) {
        MaxAdapterParametersImpl maxAdapterParametersImplA = a(d5Var);
        maxAdapterParametersImplA.f7906a = str;
        maxAdapterParametersImplA.f7917l = maxAdFormat;
        return maxAdapterParametersImplA;
    }

    static MaxAdapterParametersImpl a(k3 k3Var) {
        MaxAdapterParametersImpl maxAdapterParametersImpl = new MaxAdapterParametersImpl();
        maxAdapterParametersImpl.f7906a = k3Var.getAdUnitId();
        maxAdapterParametersImpl.f7910e = k3Var.n();
        maxAdapterParametersImpl.f7911f = k3Var.o();
        maxAdapterParametersImpl.f7912g = k3Var.d();
        maxAdapterParametersImpl.f7907b = k3Var.i();
        maxAdapterParametersImpl.f7908c = k3Var.l();
        maxAdapterParametersImpl.f7909d = k3Var.f();
        maxAdapterParametersImpl.f7913h = k3Var.p();
        return maxAdapterParametersImpl;
    }
}
