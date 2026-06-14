package com.applovin.impl;

import com.facebook.internal.AnalyticsEvents;

/* JADX INFO: loaded from: classes3.dex */
public class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private y2 f8751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.applovin.impl.sdk.ad.b f8752d;

    public q1(Object obj, long j10) {
        this.f8749a = j10;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) obj;
            this.f8752d = bVar;
            this.f8750b = bVar.getAdZone().d() != null ? this.f8752d.getAdZone().d().getLabel() : null;
        } else if (obj instanceof y2) {
            y2 y2Var = (y2) obj;
            this.f8751c = y2Var;
            this.f8750b = y2Var.getFormat().getLabel();
        }
    }

    public void a(Object obj) {
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            this.f8752d = (com.applovin.impl.sdk.ad.b) obj;
        } else if (obj instanceof y2) {
            this.f8751c = (y2) obj;
        }
    }

    public long b() {
        return this.f8749a;
    }

    public com.applovin.impl.sdk.ad.b c() {
        return this.f8752d;
    }

    public String d() {
        String str = this.f8750b;
        return str != null ? str : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public y2 e() {
        return this.f8751c;
    }

    public String f() {
        if (this.f8752d != null) {
            return "AppLovin";
        }
        y2 y2Var = this.f8751c;
        return y2Var != null ? y2Var.getNetworkName() : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public Object a() {
        com.applovin.impl.sdk.ad.b bVar = this.f8752d;
        return bVar != null ? bVar : this.f8751c;
    }
}
