package com.android.billingclient.api;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzji;

/* JADX INFO: loaded from: classes3.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y1.b f6109b;

    t(Context context) {
        try {
            TransportRuntime.initialize(context);
            this.f6109b = TransportRuntime.getInstance().newFactory(CCTDestination.f20516g).getTransport("PLAY_BILLING_LIBRARY", zzji.class, Encoding.of("proto"), new y1.a() { // from class: com.android.billingclient.api.zzcm
                @Override // y1.a
                public final Object apply(Object obj) {
                    return ((zzji) obj).zzM();
                }
            });
        } catch (Throwable unused) {
            this.f6108a = true;
        }
    }

    public final void zza(zzji zzjiVar) {
        if (this.f6108a) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f6109b.send(Event.ofData(zzjiVar));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingLogger", "logging failed.");
        }
    }
}
