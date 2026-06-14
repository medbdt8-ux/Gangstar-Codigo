package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzil;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzaz extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ExternalOfferInformationDialogListener f6124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ BillingClientImpl f6125b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaz(BillingClientImpl billingClientImpl, Handler handler, ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        super(handler);
        this.f6124a = externalOfferInformationDialogListener;
        Objects.requireNonNull(billingClientImpl);
        this.f6125b = billingClientImpl;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, @Nullable Bundle bundle) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i10);
        if (i10 != 0) {
            if (bundle == null) {
                this.f6125b.w(this.f6124a, r.f6087h, zzie.NULL_BUNDLE_IN_EXTERNAL_PAYMENT_INFORMATION_DIALOG_RECEIVER, null);
                return;
            }
            builderNewBuilder.setDebugMessage(com.google.android.gms.internal.play_billing.zzc.zzj(bundle, "BillingClient"));
            int i11 = bundle.getInt("INTERNAL_LOG_ERROR_REASON");
            BillingClientImpl billingClientImpl = this.f6125b;
            zzie zzieVarZzb = i11 != 0 ? zzie.zzb(i11) : zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            BillingResult billingResultBuild = builderNewBuilder.build();
            String string = bundle.getString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS");
            int i12 = zzcg.zza;
            billingClientImpl.A(zzcg.zzb(zzieVarZzb, 25, billingResultBuild, string, zzil.BROADCAST_ACTION_UNSPECIFIED));
        }
        this.f6124a.onExternalOfferInformationDialogResponse(builderNewBuilder.build());
    }
}
