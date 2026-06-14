package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zzie;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ PurchasesResponseListener f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f6044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BillingClientImpl f6045c;

    c(BillingClientImpl billingClientImpl, PurchasesResponseListener purchasesResponseListener, String str, boolean z10) {
        this.f6043a = purchasesResponseListener;
        this.f6044b = str;
        Objects.requireNonNull(billingClientImpl);
        this.f6045c = billingClientImpl;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        BillingClientImpl billingClientImpl = this.f6045c;
        if (!billingClientImpl.J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = r.f6089j;
            billingClientImpl.p0(zzieVar, 9, billingResult);
            this.f6043a.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzbt.zzk());
            return null;
        }
        String str = this.f6044b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Please provide a valid product type.");
            zzie zzieVar2 = zzie.EMPTY_PRODUCT_TYPE;
            BillingResult billingResult2 = r.f6084e;
            billingClientImpl.p0(zzieVar2, 9, billingResult2);
            this.f6043a.onQueryPurchasesResponse(billingResult2, com.google.android.gms.internal.play_billing.zzbt.zzk());
            return null;
        }
        zzcw zzcwVarN0 = billingClientImpl.n0(str, false, 9);
        if (zzcwVarN0.zzb() != null) {
            this.f6043a.onQueryPurchasesResponse(zzcwVarN0.zza(), zzcwVarN0.zzb());
            return null;
        }
        this.f6043a.onQueryPurchasesResponse(zzcwVarN0.zza(), com.google.android.gms.internal.play_billing.zzbt.zzk());
        return null;
    }
}
