package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
final class f extends com.google.android.gms.internal.play_billing.zzy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ExternalOfferReportingDetailsListener f6051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f6053c;

    /* synthetic */ f(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, q qVar, int i10, zzbp zzbpVar) {
        this.f6051a = externalOfferReportingDetailsListener;
        this.f6052b = qVar;
        this.f6053c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzz
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            q qVar = this.f6052b;
            zzie zzieVar = zzie.NULL_BUNDLE_FROM_CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL;
            BillingResult billingResult = r.f6087h;
            int i10 = zzcg.zza;
            qVar.zzb(zzcg.zzb(zzieVar, 24, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6053c);
            this.f6051a.onExternalOfferReportingDetailsResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = r.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "createExternalOfferReportingDetailsAsync() failed. Response code: " + iZzb);
            q qVar2 = this.f6052b;
            zzie zzieVar2 = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = zzcg.zza;
            qVar2.zzb(zzcg.zzb(zzieVar2, 24, billingResultA, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6053c);
            this.f6051a.onExternalOfferReportingDetailsResponse(billingResultA, null);
            return;
        }
        try {
            this.f6051a.onExternalOfferReportingDetailsResponse(billingResultA, new ExternalOfferReportingDetails(bundle.getString("CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error when parsing invalid external offer reporting details. \n Exception: ", e10);
            q qVar3 = this.f6052b;
            zzie zzieVar3 = zzie.ERROR_DECODING_EXTERNAL_OFFER_REPORTING_DETAILS;
            BillingResult billingResult2 = r.f6087h;
            int i12 = zzcg.zza;
            qVar3.zzb(zzcg.zzb(zzieVar3, 24, billingResult2, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6053c);
            this.f6051a.onExternalOfferReportingDetailsResponse(billingResult2, null);
        }
    }
}
