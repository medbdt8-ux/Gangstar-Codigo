package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class zzg implements zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AnalyticsConnector.AnalyticsConnectorListener f28517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppMeasurementSdk f28518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zzf f28519c;

    public zzg(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f28517a = analyticsConnectorListener;
        this.f28518b = appMeasurementSdk;
        zzf zzfVar = new zzf(this);
        this.f28519c = zzfVar;
        this.f28518b.registerOnMeasurementEventListener(zzfVar);
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zza(Set<String> set) {
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzb() {
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnector.AnalyticsConnectorListener zza() {
        return this.f28517a;
    }
}
