package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
final class h extends com.google.android.gms.internal.play_billing.zzac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final BillingConfigResponseListener f6056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final q f6057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f6058c;

    /* synthetic */ h(BillingConfigResponseListener billingConfigResponseListener, q qVar, int i10, zzbp zzbpVar) {
        this.f6056a = billingConfigResponseListener;
        this.f6057b = qVar;
        this.f6058c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.zzad
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            q qVar = this.f6057b;
            zzie zzieVar = zzie.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            BillingResult billingResult = r.f6087h;
            int i10 = zzcg.zza;
            qVar.zzb(zzcg.zzb(zzieVar, 13, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6058c);
            this.f6056a.onBillingConfigResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        String strZzj = com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(iZzb);
        builderNewBuilder.setDebugMessage(strZzj);
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "getBillingConfig() failed. Response code: " + iZzb);
            BillingResult billingResultBuild = builderNewBuilder.build();
            q qVar2 = this.f6057b;
            zzie zzieVar2 = zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            int i11 = zzcg.zza;
            qVar2.zzb(zzcg.zzb(zzieVar2, 13, billingResultBuild, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6058c);
            this.f6056a.onBillingConfigResponse(billingResultBuild, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            builderNewBuilder.setResponseCode(6);
            BillingResult billingResultBuild2 = builderNewBuilder.build();
            q qVar3 = this.f6057b;
            zzie zzieVar3 = zzie.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
            int i12 = zzcg.zza;
            qVar3.zzb(zzcg.zzb(zzieVar3, 13, billingResultBuild2, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6058c);
            this.f6056a.onBillingConfigResponse(billingResultBuild2, null);
            return;
        }
        try {
            this.f6056a.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e10) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e10);
            q qVar4 = this.f6057b;
            zzie zzieVar4 = zzie.ERROR_DECODING_BILLING_CONFIG_DATA;
            BillingResult billingResult2 = r.f6087h;
            int i13 = zzcg.zza;
            qVar4.zzb(zzcg.zzb(zzieVar4, 13, billingResult2, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f6058c);
            this.f6056a.onBillingConfigResponse(billingResult2, null);
        }
    }
}
