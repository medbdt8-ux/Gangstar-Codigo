package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;

/* JADX INFO: loaded from: classes3.dex */
final class j extends com.google.android.gms.internal.play_billing.zzag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AlternativeBillingOnlyAvailabilityListener f6061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f6063c;

    /* synthetic */ j(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, q qVar, int i10, zzbp zzbpVar) {
        this.f6061a = alternativeBillingOnlyAvailabilityListener;
        this.f6062b = qVar;
        this.f6063c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzah
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            q qVar = this.f6062b;
            zzie zzieVar = zzie.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = r.f6087h;
            int i10 = zzcg.zza;
            qVar.zzb(zzcg.zzb(zzieVar, 14, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6063c);
            this.f6061a.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = r.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iZzb);
            q qVar2 = this.f6062b;
            zzie zzieVar2 = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = zzcg.zza;
            qVar2.zzb(zzcg.zzb(zzieVar2, 14, billingResultA, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6063c);
        }
        this.f6061a.onAlternativeBillingOnlyAvailabilityResponse(billingResultA);
    }
}
