package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zzbi;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzib;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzig;
import com.google.android.gms.internal.play_billing.zzij;
import com.google.android.gms.internal.play_billing.zzjm;
import com.google.android.gms.internal.play_billing.zzjo;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzjt;
import com.google.android.gms.internal.play_billing.zzjv;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzbf implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BillingClientStateListener f6126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzbi f6127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzbi f6128c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ BillingClientImpl f6130f;

    /* synthetic */ zzbf(BillingClientImpl billingClientImpl, BillingClientStateListener billingClientStateListener, int i10, zzbp zzbpVar) {
        Objects.requireNonNull(billingClientImpl);
        this.f6130f = billingClientImpl;
        this.f6127b = zzbi.zzc(billingClientImpl.J);
        this.f6128c = zzbi.zzc(billingClientImpl.J);
        this.f6126a = billingClientStateListener;
        this.f6129e = i10;
    }

    private final Long n(boolean z10) {
        if (z10) {
            zzbi zzbiVar = this.f6127b;
            if (!zzbiVar.zzg()) {
                return null;
            }
            zzbiVar.zzf();
            return Long.valueOf(zzbiVar.zza(TimeUnit.MILLISECONDS));
        }
        zzbi zzbiVar2 = this.f6128c;
        if (!zzbiVar2.zzg()) {
            return null;
        }
        zzbiVar2.zzf();
        return Long.valueOf(zzbiVar2.zza(TimeUnit.MILLISECONDS));
    }

    private final void o(BillingResult billingResult, zzie zzieVar, String str, boolean z10) {
        try {
            zzic zzicVarZzc = zzig.zzc();
            zzicVarZzc.zzo(billingResult.getResponseCode());
            zzicVarZzc.zzl(billingResult.getDebugMessage());
            zzicVarZzc.zzn(zzieVar);
            if (str != null) {
                zzicVarZzc.zza(str);
            }
            Long lN = n(z10);
            if (!z10) {
                zzjm zzjmVarZzc = zzjo.zzc();
                zzjmVarZzc.zza(zzicVarZzc);
                if (lN != null) {
                    zzjmVarZzc.zzl(lN.longValue());
                }
                this.f6130f.f5882h.zzj((zzjo) zzjmVarZzc.zze());
                return;
            }
            zzjt zzjtVarZzc = zzjv.zzc();
            int i10 = this.f6129e;
            zzjtVarZzc.zza(i10 > 0);
            zzjtVarZzc.zzl(i10);
            if (lN != null) {
                zzjtVarZzc.zzm(lN.longValue());
            }
            BillingClientImpl billingClientImpl = this.f6130f;
            zzhv zzhvVarZzc = zzhx.zzc();
            zzhvVarZzc.zzl(zzicVarZzc);
            zzhvVarZzc.zzp(6);
            zzhvVarZzc.zzo(zzjtVarZzc);
            billingClientImpl.A((zzhx) zzhvVarZzc.zze());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    private final void p(BillingResult billingResult) {
        BillingClientImpl billingClientImpl = this.f6130f;
        synchronized (billingClientImpl.f5875a) {
            try {
                if (billingClientImpl.f5876b == 3) {
                    return;
                }
                try {
                    this.f6126a.onBillingSetupFinished(billingResult);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object zza(zzbf zzbfVar) {
        Bundle bundle;
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        BillingClientImpl billingClientImpl = zzbfVar.f6130f;
        synchronized (billingClientImpl.f5875a) {
            try {
                if (billingClientImpl.f5876b != 3) {
                    boolean z10 = billingClientImpl.f5876b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.zzc.zzc(bundle, billingClientImpl.f5877c, billingClientImpl.f5878d, billingClientImpl.I.longValue());
                    }
                    zzie zzieVar = zzie.REASON_UNSPECIFIED;
                    synchronized (billingClientImpl.f5875a) {
                        zzamVar = billingClientImpl.f5883i;
                    }
                    if (zzamVar == null) {
                        BillingClientImpl billingClientImpl2 = zzbfVar.f6130f;
                        billingClientImpl2.E(0);
                        int i10 = zzbfVar.f6129e;
                        zzie zzieVar2 = zzie.SERVICE_RESET_TO_NULL;
                        BillingResult billingResult = r.f6089j;
                        billingClientImpl2.D(zzieVar2, billingResult, i10);
                        zzbfVar.p(billingResult);
                    } else {
                        BillingClientImpl billingClientImpl3 = zzbfVar.f6130f;
                        String packageName = billingClientImpl3.f5881g.getPackageName();
                        int i11 = 25;
                        int iZzw = 3;
                        int i12 = 25;
                        while (true) {
                            if (i12 < 3) {
                                i12 = 0;
                                break;
                            }
                            if (bundle == null) {
                                try {
                                    iZzw = zzamVar.zzw(i12, packageName, "subs");
                                } catch (Exception e10) {
                                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while checking if billing is supported; try to reconnect", e10);
                                    zzie zzieVar3 = e10 instanceof DeadObjectException ? zzie.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION : e10 instanceof RemoteException ? zzie.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION : e10 instanceof SecurityException ? zzie.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : zzie.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                    String strZza = zzieVar3.equals(zzie.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzcg.zza(e10) : null;
                                    zzbfVar.f6130f.E(0);
                                    zzbfVar.o(BillingClientImpl.C0(e10), zzieVar3, strZza, z10);
                                    zzbfVar.p(BillingClientImpl.C0(e10));
                                }
                            } else {
                                iZzw = zzamVar.zzc(i12, packageName, "subs", bundle);
                            }
                            if (iZzw == 0) {
                                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "highestLevelSupportedForSubs: " + i12);
                                break;
                            }
                            i12--;
                        }
                        billingClientImpl3.f5886l = i12 >= 5;
                        billingClientImpl3.f5885k = i12 >= 3;
                        if (i12 < 3) {
                            zzieVar = zzie.SUBSCRIPTIONS_NOT_SUPPORTED;
                            com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "In-app billing API does not support subscription on this device.");
                        }
                        while (true) {
                            if (i11 < 3) {
                                break;
                            }
                            iZzw = bundle == null ? zzamVar.zzw(i11, packageName, "inapp") : zzamVar.zzc(i11, packageName, "inapp", bundle);
                            if (iZzw == 0) {
                                billingClientImpl3.f5887m = i11;
                                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "mHighestLevelSupportedForInApp: " + billingClientImpl3.f5887m);
                                break;
                            }
                            i11--;
                        }
                        BillingClientImpl.O(billingClientImpl3, billingClientImpl3.f5887m);
                        if (billingClientImpl3.f5887m < 3) {
                            zzieVar = zzie.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        }
                        BillingClientImpl.Q(billingClientImpl3, iZzw);
                        if (iZzw != 0) {
                            BillingResult billingResult2 = r.f6081b;
                            zzbfVar.o(billingResult2, zzieVar, null, z10);
                            zzbfVar.p(billingResult2);
                        } else {
                            try {
                                Long lN = zzbfVar.n(z10);
                                if (z10) {
                                    zzhz zzhzVarZzc = zzib.zzc();
                                    zzhzVarZzc.zzo(6);
                                    zzjt zzjtVarZzc = zzjv.zzc();
                                    int i13 = zzbfVar.f6129e;
                                    zzjtVarZzc.zza(i13 > 0);
                                    zzjtVarZzc.zzl(i13);
                                    if (lN != null) {
                                        zzjtVarZzc.zzm(lN.longValue());
                                    }
                                    BillingClientImpl billingClientImpl4 = zzbfVar.f6130f;
                                    zzhzVarZzc.zzn(zzjtVarZzc);
                                    billingClientImpl4.C((zzib) zzhzVarZzc.zze());
                                } else {
                                    zzjm zzjmVarZzc = zzjo.zzc();
                                    zzic zzicVarZzc = zzig.zzc();
                                    zzicVarZzc.zzo(0);
                                    zzjmVarZzc.zza(zzicVarZzc);
                                    if (lN != null) {
                                        zzjmVarZzc.zzl(lN.longValue());
                                    }
                                    zzbfVar.f6130f.f5882h.zzj((zzjo) zzjmVarZzc.zze());
                                }
                            } catch (Throwable th) {
                                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
                            }
                            zzbfVar.p(r.f6088i);
                        }
                    }
                }
            } finally {
            }
        }
        return null;
    }

    public static /* synthetic */ void zzb(zzbf zzbfVar) {
        BillingClientImpl billingClientImpl = zzbfVar.f6130f;
        billingClientImpl.E(0);
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.D(zzieVar, billingResult, zzbfVar.f6129e);
        zzbfVar.p(billingResult);
    }

    final boolean m() {
        return this.f6129e > 0;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service died.");
        try {
            BillingClientImpl billingClientImpl = this.f6130f;
            if (BillingClientImpl.T(billingClientImpl)) {
                q qVar = billingClientImpl.f5882h;
                zzhv zzhvVarZzc = zzhx.zzc();
                zzhvVarZzc.zzp(6);
                zzic zzicVarZzc = zzig.zzc();
                zzicVarZzc.zzn(zzie.BINDING_DIED);
                zzhvVarZzc.zzl(zzicVarZzc);
                zzjt zzjtVarZzc = zzjv.zzc();
                int i10 = this.f6129e;
                zzjtVarZzc.zza(i10 > 0);
                zzjtVarZzc.zzl(i10);
                zzhvVarZzc.zzo(zzjtVarZzc);
                qVar.zza((zzhx) zzhvVarZzc.zze());
            } else {
                billingClientImpl.f5882h.zzi(zzij.zzd());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
        BillingClientImpl billingClientImpl2 = this.f6130f;
        synchronized (billingClientImpl2.f5875a) {
            if (billingClientImpl2.f5876b != 3 && billingClientImpl2.f5876b != 0) {
                billingClientImpl2.E(0);
                billingClientImpl2.H();
                try {
                    this.f6126a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Billing service connected.");
        BillingClientImpl billingClientImpl = this.f6130f;
        synchronized (billingClientImpl.f5875a) {
            try {
                if (billingClientImpl.f5876b == 3) {
                    return;
                }
                billingClientImpl.f5883i = com.google.android.gms.internal.play_billing.zzal.zzs(iBinder);
                if (BillingClientImpl.d(new Callable() { // from class: com.android.billingclient.api.zzbd
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        zzbf.zza(this.zza);
                        return null;
                    }
                }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzbe
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbf.zzb(this.zza);
                    }
                }, billingClientImpl.Y(), billingClientImpl.c()) == null) {
                    int i10 = this.f6129e;
                    BillingResult billingResultB0 = billingClientImpl.b0();
                    billingClientImpl.D(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, billingResultB0, i10);
                    p(billingResultB0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing service disconnected.");
        try {
            BillingClientImpl billingClientImpl = this.f6130f;
            if (BillingClientImpl.T(billingClientImpl)) {
                q qVar = billingClientImpl.f5882h;
                zzhv zzhvVarZzc = zzhx.zzc();
                zzhvVarZzc.zzp(6);
                zzic zzicVarZzc = zzig.zzc();
                zzicVarZzc.zzn(zzie.SERVICE_DISCONNECTED);
                zzhvVarZzc.zzl(zzicVarZzc);
                zzjt zzjtVarZzc = zzjv.zzc();
                int i10 = this.f6129e;
                zzjtVarZzc.zza(i10 > 0);
                zzjtVarZzc.zzl(i10);
                zzhvVarZzc.zzo(zzjtVarZzc);
                qVar.zza((zzhx) zzhvVarZzc.zze());
            } else {
                billingClientImpl.f5882h.zzk(zzjs.zzd());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
        zzbi zzbiVar = this.f6128c;
        zzbiVar.zzd();
        zzbiVar.zze();
        BillingClientImpl billingClientImpl2 = this.f6130f;
        synchronized (billingClientImpl2.f5875a) {
            try {
                if (billingClientImpl2.f5876b == 3) {
                    return;
                }
                billingClientImpl2.E(0);
                try {
                    this.f6126a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void zzc() {
        zzbi zzbiVar = this.f6127b;
        zzbiVar.zzd();
        zzbiVar.zze();
    }
}
