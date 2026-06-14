package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;

/* JADX INFO: loaded from: classes3.dex */
final class k extends com.google.android.gms.internal.play_billing.zzai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExternalOfferAvailabilityListener f6064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f6066c;

    /* synthetic */ k(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, q qVar, int i10, zzbp zzbpVar) {
        this.f6064a = externalOfferAvailabilityListener;
        this.f6065b = qVar;
        this.f6066c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzaj
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            q qVar = this.f6065b;
            zzie zzieVar = zzie.NULL_BUNDLE_FROM_IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL;
            BillingResult billingResult = r.f6087h;
            int i10 = zzcg.zza;
            qVar.zzb(zzcg.zzb(zzieVar, 23, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6066c);
            this.f6064a.onExternalOfferAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = r.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "isExternalOfferAvailableAsync() failed. Response code: " + iZzb);
            q qVar2 = this.f6065b;
            zzie zzieVar2 = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = zzcg.zza;
            qVar2.zzb(zzcg.zzb(zzieVar2, 23, billingResultA, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6066c);
        }
        this.f6064a.onExternalOfferAvailabilityResponse(billingResultA);
    }
}
