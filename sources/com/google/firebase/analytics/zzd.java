package com.google.firebase.analytics;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.measurement.zzdy;
import com.google.android.gms.measurement.internal.zzjl;
import com.google.android.gms.measurement.internal.zzjm;
import com.google.android.gms.measurement.internal.zzlb;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzd implements zzlb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzdy f28527a;

    zzd(zzdy zzdyVar) {
        this.f28527a = zzdyVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final int zza(String str) {
        return this.f28527a.zza(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zzb(String str) {
        this.f28527a.zzb(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zzc(String str) {
        this.f28527a.zzc(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final long zzf() {
        return this.f28527a.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    @Nullable
    public final String zzg() {
        return this.f28527a.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    @Nullable
    public final String zzh() {
        return this.f28527a.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    @Nullable
    public final String zzi() {
        return this.f28527a.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    @Nullable
    public final String zzj() {
        return this.f28527a.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    @Nullable
    public final Object zza(int i10) {
        return this.f28527a.zza(i10);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zzb(String str, String str2, Bundle bundle) {
        this.f28527a.zzb(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final List<Bundle> zza(@Nullable String str, @Nullable String str2) {
        return this.f28527a.zza(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zzb(zzjl zzjlVar) {
        this.f28527a.zzb(zzjlVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final Map<String, Object> zza(@Nullable String str, @Nullable String str2, boolean z10) {
        return this.f28527a.zza(str, str2, z10);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zza(String str, @Nullable String str2, @Nullable Bundle bundle) {
        this.f28527a.zza(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zza(String str, String str2, Bundle bundle, long j10) {
        this.f28527a.zza(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zza(zzjl zzjlVar) {
        this.f28527a.zza(zzjlVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zza(Bundle bundle) {
        this.f28527a.zza(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlb
    public final void zza(zzjm zzjmVar) {
        this.f28527a.zza(zzjmVar);
    }
}
