package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
final class e extends com.google.android.gms.internal.play_billing.zzw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AlternativeBillingOnlyReportingDetailsListener f6048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f6050c;

    /* synthetic */ e(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, q qVar, int i10, zzbp zzbpVar) {
        this.f6048a = alternativeBillingOnlyReportingDetailsListener;
        this.f6049b = qVar;
        this.f6050c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzx
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            q qVar = this.f6049b;
            zzie zzieVar = zzie.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL;
            BillingResult billingResult = r.f6087h;
            int i10 = zzcg.zza;
            qVar.zzb(zzcg.zzb(zzieVar, 15, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6050c);
            this.f6048a.onAlternativeBillingOnlyTokenResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = r.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iZzb);
            q qVar2 = this.f6049b;
            zzie zzieVar2 = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = zzcg.zza;
            qVar2.zzb(zzcg.zzb(zzieVar2, 15, billingResultA, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6050c);
            this.f6048a.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
            return;
        }
        try {
            this.f6048a.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e10);
            q qVar3 = this.f6049b;
            zzie zzieVar3 = zzie.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS;
            BillingResult billingResult2 = r.f6087h;
            int i12 = zzcg.zza;
            qVar3.zzb(zzcg.zzb(zzieVar3, 15, billingResult2, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6050c);
            this.f6048a.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
        }
    }
}
