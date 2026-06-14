package io.bidmachine;

import androidx.annotation.NonNull;
import io.bidmachine.AdRequestParameters;

/* JADX INFO: loaded from: classes9.dex */
public class UnifiedAdRequestParamsImpl<AdRequestParametersType extends AdRequestParameters> implements aa.d {

    @NonNull
    private final AdRequestParametersType adRequestParameters;

    @NonNull
    private final b9.d dataRestrictions;

    @NonNull
    private final b9.e deviceInfo;

    @NonNull
    private final b9.o targetingInfo;

    protected UnifiedAdRequestParamsImpl(@NonNull AdRequestParametersType adrequestparameterstype, @NonNull TargetingParams targetingParams, @NonNull b9.d dVar) {
        this.adRequestParameters = adrequestparameterstype;
        this.targetingInfo = new t5(dVar, targetingParams);
        this.deviceInfo = new v2(dVar);
        this.dataRestrictions = dVar;
    }

    @Override // aa.d, aa.g
    @NonNull
    public AdRequestParametersType getAdRequestParameters() {
        return this.adRequestParameters;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public b9.d getDataRestrictions() {
        return this.dataRestrictions;
    }

    @Override // aa.d
    @NonNull
    public b9.e getDeviceInfo() {
        return this.deviceInfo;
    }

    @Override // io.bidmachine.GeneralParams
    @NonNull
    public b9.o getTargetingInfo() {
        return this.targetingInfo;
    }

    @Override // io.bidmachine.GeneralParams
    public boolean isTestMode() {
        return g2.e().D();
    }
}
