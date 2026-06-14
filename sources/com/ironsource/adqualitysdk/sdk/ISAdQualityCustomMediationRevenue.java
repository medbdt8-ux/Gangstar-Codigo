package com.ironsource.adqualitysdk.sdk;

/* JADX INFO: loaded from: classes7.dex */
public class ISAdQualityCustomMediationRevenue {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final double f49;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private final String f50;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final ISAdQualityMediationNetwork f51;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final ISAdQualityAdType f52;

    public static class Builder {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private String f54;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private double f56;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ISAdQualityMediationNetwork f55 = ISAdQualityMediationNetwork.UNKNOWN;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private ISAdQualityAdType f53 = ISAdQualityAdType.UNKNOWN;

        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f55, this.f53, this.f56, this.f54, (byte) 0);
        }

        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f53 = iSAdQualityAdType;
            return this;
        }

        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f55 = iSAdQualityMediationNetwork;
            return this;
        }

        public Builder setPlacement(String str) {
            this.f54 = str;
            return this;
        }

        public Builder setRevenue(double d10) {
            this.f56 = d10;
            return this;
        }
    }

    /* synthetic */ ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d10, String str, byte b10) {
        this(iSAdQualityMediationNetwork, iSAdQualityAdType, d10, str);
    }

    public ISAdQualityAdType getAdType() {
        return this.f52;
    }

    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f51;
    }

    public String getPlacement() {
        return this.f50;
    }

    public double getRevenue() {
        return this.f49;
    }

    private ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d10, String str) {
        this.f51 = iSAdQualityMediationNetwork;
        this.f52 = iSAdQualityAdType;
        this.f49 = d10;
        this.f50 = str;
    }
}
