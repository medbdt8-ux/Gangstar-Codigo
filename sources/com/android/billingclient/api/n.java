package com.android.billingclient.api;

import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzie;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class n implements com.google.android.gms.internal.play_billing.zzcs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Consumer f6073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f6074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzce f6075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f6076d;

    n(zzce zzceVar, int i10, Consumer consumer, Runnable runnable) {
        this.f6076d = i10;
        this.f6073a = consumer;
        this.f6074b = runnable;
        Objects.requireNonNull(zzceVar);
        this.f6075c = zzceVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzcs
    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f6075c.P0(zzie.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, r.F);
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f6075c.P0(zzie.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, r.F);
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f6074b.run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzcs
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        zzce zzceVar = this.f6075c;
        if (!zzce.M0(iIntValue)) {
            this.f6074b.run();
        } else {
            this.f6073a.accept(zzceVar.N0(this.f6076d, num.intValue()));
        }
    }
}
