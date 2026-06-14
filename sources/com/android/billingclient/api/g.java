package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzbj;
import com.google.android.gms.internal.play_billing.zzie;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class g extends com.google.android.gms.internal.play_billing.zzaa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f6054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ResultReceiver f6055b;

    /* synthetic */ g(WeakReference weakReference, ResultReceiver resultReceiver, zzbp zzbpVar) {
        this.f6054a = weakReference;
        this.f6055b = resultReceiver;
    }

    @Override // com.google.android.gms.internal.play_billing.zzab
    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            this.f6055b.send(6, null);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Response bundle doesn't contain a response code");
            this.f6055b.send(6, bundle);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Unable to launch intent for alternative billing only dialog" + iZzb);
            this.f6055b.send(iZzb, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        if (pendingIntent == null) {
            com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "User has acknowledged the alternative billing only dialog before.");
            this.f6055b.send(0, bundle);
            return;
        }
        try {
            Activity activity = (Activity) this.f6054a.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("alternative_billing_only_dialog_result_receiver", this.f6055b);
            intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
            activity.startActivity(intent);
        } catch (RuntimeException e10) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e10);
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle2.putInt("INTERNAL_LOG_ERROR_REASON", zzie.RUNTIME_EXCEPTION_ON_LAUNCHING_ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT.zza());
            bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("%s: %s", e10.getClass().getName(), zzbj.zzb(e10.getMessage())));
            this.f6055b.send(6, bundle2);
        }
    }
}
