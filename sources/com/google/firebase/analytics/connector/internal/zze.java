package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class zze implements zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Set f28512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AnalyticsConnector.AnalyticsConnectorListener f28513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppMeasurementSdk f28514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zzd f28515d;

    public zze(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f28513b = analyticsConnectorListener;
        this.f28514c = appMeasurementSdk;
        zzd zzdVar = new zzd(this);
        this.f28515d = zzdVar;
        this.f28514c.registerOnMeasurementEventListener(zzdVar);
        this.f28512a = new HashSet();
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnector.AnalyticsConnectorListener zza() {
        return this.f28513b;
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zzb() {
        this.f28512a.clear();
    }

    @Override // com.google.firebase.analytics.connector.internal.zza
    public final void zza(Set<String> set) {
        this.f28512a.clear();
        Set set2 = this.f28512a;
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (hashSet.size() >= 50) {
                break;
            }
            if (zzb.zzc(str) && zzb.zzd(str)) {
                String strZzb = zzb.zzb(str);
                Preconditions.checkNotNull(strZzb);
                hashSet.add(strZzb);
            }
        }
        set2.addAll(hashSet);
    }
}
