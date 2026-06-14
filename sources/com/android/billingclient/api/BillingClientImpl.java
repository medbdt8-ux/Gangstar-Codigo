package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.BundleCompat;
import androidx.media3.common.C;
import androidx.work.WorkRequest;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.google.android.gms.internal.play_billing.zzbi;
import com.google.android.gms.internal.play_billing.zzbl;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzib;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzig;
import com.google.android.gms.internal.play_billing.zzil;
import com.google.android.gms.internal.play_billing.zziq;
import com.google.android.gms.internal.play_billing.zzis;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziz;
import com.google.android.gms.internal.play_billing.zzjt;
import com.google.android.gms.internal.play_billing.zzjv;
import com.google.android.gms.internal.play_billing.zzr;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class BillingClientImpl extends BillingClient {
    private boolean A;
    private boolean B;
    private boolean C;
    private PendingPurchasesParams D;
    private boolean E;
    private boolean F;
    private volatile BillingClientStateListener G;
    private ExecutorService H;
    private final Long I;
    private zzbl J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f5876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f5879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile w f5880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f5881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q f5882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile com.google.android.gms.internal.play_billing.zzam f5883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile zzbf f5884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f5886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5887m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5888n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5893s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5894t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5895u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f5896v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f5897w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5898x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f5899y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f5900z;

    private BillingClientImpl(Context context, PendingPurchasesParams pendingPurchasesParams, PurchasesUpdatedListener purchasesUpdatedListener, String str, String str2, UserChoiceBillingListener userChoiceBillingListener, q qVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.f5875a = new Object();
        this.f5876b = 0;
        this.f5879e = new Handler(Looper.getMainLooper());
        this.f5887m = 0;
        this.I = Long.valueOf(new Random().nextLong());
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.f5877c = str;
        this.f5878d = h0();
        a(context, purchasesUpdatedListener, pendingPurchasesParams, userChoiceBillingListener, str, null, builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(zzhx zzhxVar) {
        try {
            this.f5882h.zzb(zzhxVar, this.f5887m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    private final void B(zzhx zzhxVar, long j10, boolean z10) {
        try {
            this.f5882h.zze(zzhxVar, this.f5887m, j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(zzib zzibVar) {
        try {
            this.f5882h.zzg(zzibVar, this.f5887m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    static /* bridge */ /* synthetic */ BillingResult C0(Exception exc) {
        return exc instanceof DeadObjectException ? r.f6089j : r.f6087h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(zzie zzieVar, BillingResult billingResult, int i10) {
        try {
            int i11 = zzcg.zza;
            zzhv zzhvVar = (zzhv) zzcg.zzb(zzieVar, 6, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED).zzm();
            zzjt zzjtVarZzc = zzjv.zzc();
            zzjtVarZzc.zza(i10 > 0);
            zzjtVarZzc.zzl(i10);
            zzhvVar.zzo(zzjtVarZzc);
            A((zzhx) zzhvVar.zze());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(int i10) {
        synchronized (this.f5875a) {
            try {
                if (this.f5876b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Setting clientState from " + L(this.f5876b) + " to " + L(i10));
                this.f5876b = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final synchronized void F() {
        ExecutorService executorService = this.H;
        if (executorService != null) {
            executorService.shutdownNow();
            this.H = null;
        }
    }

    private final void G(BillingClientStateListener billingClientStateListener, int i10) {
        zzie zzieVar;
        BillingResult billingResultA0;
        BillingResult billingResult;
        synchronized (this.f5875a) {
            try {
                if (K()) {
                    billingResultA0 = a0(i10);
                } else {
                    if (this.f5876b == 1) {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Client is already in the process of connecting to billing service.");
                        zzie zzieVar2 = zzie.BILLING_CLIENT_CONNECTING;
                        billingResult = r.f6083d;
                        D(zzieVar2, billingResult, i10);
                    } else if (this.f5876b == 3) {
                        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        zzie zzieVar3 = zzie.BILLING_CLIENT_CLOSED;
                        billingResult = r.f6089j;
                        D(zzieVar3, billingResult, i10);
                    } else {
                        E(1);
                        if (i10 == 0) {
                            this.G = billingClientStateListener;
                            i10 = 0;
                        }
                        H();
                        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Starting in-app billing setup.");
                        this.f5884j = new zzbf(this, billingClientStateListener, i10, null);
                        this.f5884j.zzc();
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f5881g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            zzieVar = zzie.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    zzieVar = zzie.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f5877c);
                                    synchronized (this.f5875a) {
                                        try {
                                            if (this.f5876b == 2) {
                                                billingResultA0 = a0(i10);
                                            } else if (this.f5876b != 1) {
                                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                zzie zzieVar4 = zzie.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                billingResult = r.f6089j;
                                                D(zzieVar4, billingResult, i10);
                                            } else {
                                                zzbf zzbfVar = this.f5884j;
                                                if ((i10 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f5881g.bindService(intent2, zzbfVar, 1) : this.f5881g.bindService(intent2, 1, c(), zzbfVar)) {
                                                    com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Service was bonded successfully.");
                                                    billingResultA0 = null;
                                                } else {
                                                    zzieVar = zzie.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                zzieVar = zzie.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        E(0);
                        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Billing service unavailable on device.");
                        BillingResult billingResult2 = r.f6081b;
                        D(zzieVar, billingResult2, i10);
                        billingResultA0 = billingResult2;
                    }
                    billingResultA0 = billingResult;
                }
            } finally {
            }
        }
        if (billingResultA0 != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultA0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void H() {
        synchronized (this.f5875a) {
            if (this.f5884j != null) {
                try {
                    this.f5881g.unbindService(this.f5884j);
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "There was an exception while unbinding service!", th);
                        this.f5883i = null;
                        this.f5884j = null;
                    } finally {
                        this.f5883i = null;
                        this.f5884j = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean I(long j10) {
        try {
            BillingResult billingResult = (BillingResult) c0(1).get(Build.VERSION.SDK_INT < 29 ? 0L : C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean J(long j10) {
        long jMax;
        zzbi zzbiVarZzb = zzbi.zzb(this.J);
        long jZza = 30000;
        for (int i10 = 1; i10 <= 3; i10++) {
            try {
                jMax = Math.max(0L, jZza);
            } catch (Exception e10) {
                if (e10 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error during reconnection attempt: ", e10);
            }
            if (jMax <= 0) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "No time remaining for reconnection attempt.");
                return K();
            }
            BillingResult billingResult = (BillingResult) c0(i10).get(jMax, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                return K();
            }
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzbiVarZzb.zza(timeUnit);
            long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
            if (jZza < jPow) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection failed due to timeout limit reached.");
                return K();
            }
            if (i10 < 3 && jPow > 0) {
                try {
                    Thread.sleep(jPow);
                    jZza = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS - zzbiVarZzb.zza(timeUnit);
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error sleeping during reconnection attempt: ", e11);
                }
            }
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Max retries reached.");
        return K();
    }

    private final boolean K() {
        boolean z10;
        synchronized (this.f5875a) {
            try {
                z10 = false;
                if (this.f5876b == 2 && this.f5883i != null && this.f5884j != null) {
                    z10 = true;
                }
            } finally {
            }
        }
        return z10;
    }

    private static final String L(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED";
    }

    static /* bridge */ /* synthetic */ void O(BillingClientImpl billingClientImpl, int i10) {
        billingClientImpl.f5887m = i10;
        billingClientImpl.C = i10 >= 26;
        billingClientImpl.B = i10 >= 24;
        billingClientImpl.A = i10 >= 23;
        billingClientImpl.f5900z = i10 >= 22;
        billingClientImpl.f5899y = i10 >= 21;
        billingClientImpl.f5898x = i10 >= 20;
        billingClientImpl.f5897w = i10 >= 19;
        billingClientImpl.f5896v = i10 >= 18;
        billingClientImpl.f5895u = i10 >= 17;
        billingClientImpl.f5894t = i10 >= 16;
        billingClientImpl.f5893s = i10 >= 15;
        billingClientImpl.f5892r = i10 >= 14;
        billingClientImpl.f5891q = i10 >= 12;
        billingClientImpl.f5890p = i10 >= 9;
        billingClientImpl.f5889o = i10 >= 8;
        billingClientImpl.f5888n = i10 >= 6;
    }

    static /* bridge */ /* synthetic */ void Q(BillingClientImpl billingClientImpl, int i10) {
        if (i10 != 0) {
            billingClientImpl.E(0);
            return;
        }
        synchronized (billingClientImpl.f5875a) {
            try {
                if (billingClientImpl.f5876b == 3) {
                    return;
                }
                billingClientImpl.E(2);
                w wVar = billingClientImpl.f5880f != null ? billingClientImpl.f5880f : null;
                if (wVar != null) {
                    wVar.g(billingClientImpl.f5899y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean T(BillingClientImpl billingClientImpl) {
        boolean z10;
        synchronized (billingClientImpl.f5875a) {
            z10 = true;
            if (billingClientImpl.f5876b != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle W(int i10, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(r.f6089j, zzie.SERVICE_RESET_TO_NULL) : zzamVar.zzg(i10, this.f5881g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.zzc.zze(r.f6089j, zzie.LAUNCH_BILLING_FLOW_EXCEPTION, zzcg.zza(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.zzc.zze(r.f6087h, zzie.LAUNCH_BILLING_FLOW_EXCEPTION, zzcg.zza(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle X(String str, String str2) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            return zzamVar == null ? com.google.android.gms.internal.play_billing.zzc.zzd(r.f6089j, zzie.SERVICE_RESET_TO_NULL) : zzamVar.zzf(3, this.f5881g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.zzc.zze(r.f6089j, zzie.LAUNCH_BILLING_FLOW_EXCEPTION, zzcg.zza(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.zzc.zze(r.f6087h, zzie.LAUNCH_BILLING_FLOW_EXCEPTION, zzcg.zza(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler Y() {
        return Looper.myLooper() == null ? this.f5879e : new Handler(Looper.myLooper());
    }

    private final m Z(BillingResult billingResult, zzie zzieVar, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", str, exc);
        r0(zzieVar, 7, billingResult, zzcg.zza(exc));
        return new m(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    private void a(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, UserChoiceBillingListener userChoiceBillingListener, String str, q qVar, BillingClient.Builder builder) {
        this.f5881g = context.getApplicationContext();
        zziq zziqVarZzc = zzis.zzc();
        zziqVarZzc.zzs(str);
        String str2 = this.f5878d;
        if (str2 != null) {
            zziqVarZzc.zzt(str2);
        }
        zziqVarZzc.zzq(this.f5881g.getPackageName());
        zziqVarZzc.zzn(this.I.longValue());
        zziqVarZzc.zzr(builder.f5874g);
        zziqVarZzc.zza(Build.VERSION.SDK_INT);
        zziqVarZzc.zzp(772604006L);
        try {
            zziqVarZzc.zzl(this.f5881g.getPackageManager().getPackageInfo(this.f5881g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error getting app version code.", th);
        }
        if (qVar != null) {
            this.f5882h = qVar;
        } else {
            this.f5882h = new s(this.f5881g, (zzis) zziqVarZzc.zze());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f5880f = new w(this.f5881g, purchasesUpdatedListener, null, null, userChoiceBillingListener, this.f5882h);
        this.D = pendingPurchasesParams;
        this.F = userChoiceBillingListener != null;
        this.E = builder.f5874g;
    }

    private final BillingResult a0(int i10) {
        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Service connection is valid. No need to re-initialize.");
        zzhz zzhzVarZzc = zzib.zzc();
        zzhzVarZzc.zzo(6);
        zzjt zzjtVarZzc = zzjv.zzc();
        zzjtVarZzc.zzn(true);
        zzjtVarZzc.zza(i10 > 0);
        zzjtVarZzc.zzl(i10);
        zzhzVarZzc.zzn(zzjtVarZzc);
        C((zzib) zzhzVarZzc.zze());
        return r.f6088i;
    }

    private void b(Context context, PurchasesUpdatedListener purchasesUpdatedListener, PendingPurchasesParams pendingPurchasesParams, zzb zzbVar, String str, q qVar, BillingClient.Builder builder) {
        this.f5881g = context.getApplicationContext();
        zziq zziqVarZzc = zzis.zzc();
        zziqVarZzc.zzs(str);
        String str2 = this.f5878d;
        if (str2 != null) {
            zziqVarZzc.zzt(str2);
        }
        zziqVarZzc.zzq(this.f5881g.getPackageName());
        zziqVarZzc.zzn(this.I.longValue());
        zziqVarZzc.zzr(builder.f5874g);
        zziqVarZzc.zza(Build.VERSION.SDK_INT);
        zziqVarZzc.zzp(772604006L);
        try {
            zziqVarZzc.zzl(this.f5881g.getPackageManager().getPackageInfo(this.f5881g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error getting app version code.", th);
        }
        if (qVar != null) {
            this.f5882h = qVar;
        } else {
            this.f5882h = new s(this.f5881g, (zzis) zziqVarZzc.zze());
        }
        if (purchasesUpdatedListener == null) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f5880f = new w(this.f5881g, purchasesUpdatedListener, null, zzbVar, null, this.f5882h);
        this.D = pendingPurchasesParams;
        this.F = zzbVar != null;
        this.f5881g.getPackageName();
        this.E = builder.f5874g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingResult b0() {
        BillingResult billingResult;
        int i10 = 0;
        int[] iArr = {0, 3};
        synchronized (this.f5875a) {
            while (true) {
                if (i10 >= 2) {
                    billingResult = r.f6087h;
                    break;
                }
                if (this.f5876b == iArr[i10]) {
                    billingResult = r.f6089j;
                    break;
                }
                i10++;
            }
        }
        return billingResult;
    }

    private final com.google.android.gms.internal.play_billing.zzcz c0(final int i10) {
        if (this.E && !K()) {
            return com.google.android.gms.internal.play_billing.zzu.zza(new zzr() { // from class: com.android.billingclient.api.zzu
                @Override // com.google.android.gms.internal.play_billing.zzr
                public final Object zza(com.google.android.gms.internal.play_billing.zzp zzpVar) {
                    return BillingClientImpl.zzq(this.zza, i10, zzpVar);
                }
            });
        }
        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Already connected or not opted into auto reconnection.");
        return com.google.android.gms.internal.play_billing.zzcu.zza(r.f6088i);
    }

    static Future d(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzaj
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private final /* synthetic */ Object d0(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = r.f6089j;
                p0(zzieVar, 3, billingResult);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
            } else if (TextUtils.isEmpty(acknowledgePurchaseParams.getPurchaseToken())) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Please provide a valid purchase token.");
                zzie zzieVar2 = zzie.EMPTY_PURCHASE_TOKEN;
                BillingResult billingResult2 = r.f6086g;
                p0(zzieVar2, 3, billingResult2);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult2);
            } else if (this.f5890p) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar != null) {
                    String packageName = this.f5881g.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams.getPurchaseToken();
                    String str = this.f5877c;
                    String str2 = this.f5878d;
                    long jLongValue = this.I.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    Bundle bundleZzd = zzamVar.zzd(9, packageName, purchaseToken, bundle);
                    acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(r.a(com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzd, "BillingClient"), com.google.android.gms.internal.play_billing.zzc.zzj(bundleZzd, "BillingClient")));
                    return null;
                }
                q(acknowledgePurchaseResponseListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
            } else {
                zzie zzieVar3 = zzie.API_VERSION_NOT_V9;
                BillingResult billingResult3 = r.f6080a;
                p0(zzieVar3, 3, billingResult3);
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult3);
            }
            return null;
        } catch (DeadObjectException e10) {
            q(acknowledgePurchaseResponseListener, r.f6089j, zzie.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
            return null;
        } catch (Exception e11) {
            q(acknowledgePurchaseResponseListener, r.f6087h, zzie.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
            return null;
        }
    }

    private final /* synthetic */ Object e0(BillingConfigResponseListener billingConfigResponseListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbp zzbpVar = null;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service disconnected.");
                zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
                BillingResult billingResult = r.f6089j;
                p0(zzieVar, 13, billingResult);
                billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
            } else if (this.f5896v) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    x(billingConfigResponseListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.f5881g.getPackageName();
                    String str = this.f5877c;
                    String str2 = this.f5878d;
                    long jLongValue = this.I.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                    zzamVar.zzn(18, packageName, bundle, new h(billingConfigResponseListener, this.f5882h, this.f5887m, zzbpVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support get billing config.");
                zzie zzieVar2 = zzie.GET_BILLING_CONFIG_NOT_SUPPORTED;
                BillingResult billingResult2 = r.f6104y;
                p0(zzieVar2, 13, billingResult2);
                billingConfigResponseListener.onBillingConfigResponse(billingResult2, null);
            }
        } catch (DeadObjectException e10) {
            x(billingConfigResponseListener, r.f6089j, zzie.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            x(billingConfigResponseListener, r.f6087h, zzie.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final /* synthetic */ Object f0(Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            if (zzamVar == null) {
                z(-1, zzie.SERVICE_RESET_TO_NULL, null);
            } else {
                zzamVar.zzr(12, this.f5881g.getPackageName(), bundle, new l(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e10) {
            z(-1, zzie.SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            z(6, zzie.SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final String g0(QueryProductDetailsParams queryProductDetailsParams) {
        if (TextUtils.isEmpty(null)) {
            return this.f5881g.getPackageName();
        }
        return null;
    }

    private static String h0() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    private final /* synthetic */ Void i0(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbp zzbpVar = null;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                t(alternativeBillingOnlyReportingDetailsListener, r.f6089j, zzie.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.f5899y) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    t(alternativeBillingOnlyReportingDetailsListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzamVar.zzk(21, this.f5881g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzg(this.f5877c, this.f5878d, this.I.longValue()), new e(alternativeBillingOnlyReportingDetailsListener, this.f5882h, this.f5887m, zzbpVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support alternative billing only.");
                t(alternativeBillingOnlyReportingDetailsListener, r.D, zzie.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e10) {
            t(alternativeBillingOnlyReportingDetailsListener, r.f6089j, zzie.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            t(alternativeBillingOnlyReportingDetailsListener, r.f6087h, zzie.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final /* synthetic */ Void j0(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, String str) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbp zzbpVar = null;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                u(externalOfferReportingDetailsListener, r.f6089j, zzie.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.f5900z) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    u(externalOfferReportingDetailsListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.f5881g.getPackageName();
                    long j10 = this.f5881g.getPackageManager().getPackageInfo(this.f5881g.getPackageName(), 0).firstInstallTime;
                    String str2 = this.f5877c;
                    String str3 = this.f5878d;
                    long jLongValue = this.I.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.zzc.zza;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str2, str3, jLongValue);
                    bundle.putLong("appInstallTimeMillis", j10);
                    zzamVar.zzl(22, packageName, bundle, new f(externalOfferReportingDetailsListener, this.f5882h, this.f5887m, zzbpVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support external offer.");
                u(externalOfferReportingDetailsListener, r.f6099t, zzie.EXTERNAL_OFFER_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e10) {
            u(externalOfferReportingDetailsListener, r.f6089j, zzie.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            u(externalOfferReportingDetailsListener, r.f6087h, zzie.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final /* synthetic */ Void k0(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbp zzbpVar = null;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                r(alternativeBillingOnlyAvailabilityListener, r.f6089j, zzie.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.f5899y) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    r(alternativeBillingOnlyAvailabilityListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzamVar.zzp(21, this.f5881g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzg(this.f5877c, this.f5878d, this.I.longValue()), new j(alternativeBillingOnlyAvailabilityListener, this.f5882h, this.f5887m, zzbpVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support alternative billing only.");
                r(alternativeBillingOnlyAvailabilityListener, r.D, zzie.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e10) {
            r(alternativeBillingOnlyAvailabilityListener, r.f6089j, zzie.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            r(alternativeBillingOnlyAvailabilityListener, r.f6087h, zzie.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final /* synthetic */ Void m(ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        zzbp zzbpVar = null;
        try {
            if (!J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                v(externalOfferAvailabilityListener, r.f6089j, zzie.SERVICE_CONNECTION_NOT_READY, null);
            } else if (this.B) {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    v(externalOfferAvailabilityListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
                } else {
                    zzamVar.zzq(24, this.f5881g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzg(this.f5877c, this.f5878d, this.I.longValue()), new k(externalOfferAvailabilityListener, this.f5882h, this.f5887m, zzbpVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support launching external offer flow.");
                v(externalOfferAvailabilityListener, r.A, zzie.LAUNCH_EXTERNAL_OFFER_FLOW_NOT_SUPPORTED, null);
            }
        } catch (DeadObjectException e10) {
            v(externalOfferAvailabilityListener, r.f6089j, zzie.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            v(externalOfferAvailabilityListener, r.f6087h, zzie.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final zzcw m0(int i10, BillingResult billingResult, zzie zzieVar, String str, Exception exc) {
        r0(zzieVar, 9, billingResult, zzcg.zza(exc));
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", str, exc);
        return new zzcw(billingResult, null);
    }

    private final /* synthetic */ Void n(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            if (zzamVar == null) {
                y(alternativeBillingOnlyInformationDialogListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
            } else {
                zzamVar.zzm(21, this.f5881g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzg(this.f5877c, this.f5878d, this.I.longValue()), new g(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e10) {
            y(alternativeBillingOnlyInformationDialogListener, r.f6089j, zzie.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            y(alternativeBillingOnlyInformationDialogListener, r.f6087h, zzie.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.zzcw n0(java.lang.String r17, boolean r18, int r19) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.BillingClientImpl.n0(java.lang.String, boolean, int):com.android.billingclient.api.zzcw");
    }

    private final /* synthetic */ Void o(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        try {
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            if (zzamVar == null) {
                w(externalOfferInformationDialogListener, r.f6089j, zzie.SERVICE_RESET_TO_NULL, null);
            } else {
                zzamVar.zzo(22, this.f5881g.getPackageName(), com.google.android.gms.internal.play_billing.zzc.zzg(this.f5877c, this.f5878d, this.I.longValue()), new i(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e10) {
            w(externalOfferInformationDialogListener, r.f6089j, zzie.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            w(externalOfferInformationDialogListener, r.f6087h, zzie.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final void o0(BillingResult billingResult, zzie zzieVar, int i10) {
        zzib zzibVar = null;
        zzhx zzhxVar = null;
        if (billingResult.getResponseCode() == 0) {
            int i11 = zzcg.zza;
            try {
                zzhz zzhzVarZzc = zzib.zzc();
                zzhzVarZzc.zzo(5);
                zziw zziwVarZzc = zziz.zzc();
                zziwVarZzc.zza(i10);
                zzhzVarZzc.zzl((zziz) zziwVarZzc.zze());
                zzibVar = (zzib) zzhzVarZzc.zze();
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingLogger", "Unable to create logging payload", e10);
            }
            C(zzibVar);
            return;
        }
        int i12 = zzcg.zza;
        try {
            zzhv zzhvVarZzc = zzhx.zzc();
            zzic zzicVarZzc = zzig.zzc();
            zzicVarZzc.zzo(billingResult.getResponseCode());
            zzicVarZzc.zzl(billingResult.getDebugMessage());
            zzicVarZzc.zzn(zzieVar);
            zzhvVarZzc.zzl(zzicVarZzc);
            zzhvVarZzc.zzp(5);
            zziw zziwVarZzc2 = zziz.zzc();
            zziwVarZzc2.zza(i10);
            zzhvVarZzc.zzm((zziz) zziwVarZzc2.zze());
            zzhxVar = (zzhx) zzhvVarZzc.zze();
        } catch (Exception e11) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingLogger", "Unable to create logging payload", e11);
        }
        A(zzhxVar);
    }

    private final void p(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        int iZza;
        String strZzj;
        String purchaseToken = consumeParams.getPurchaseToken();
        try {
            com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Consuming purchase with token: " + purchaseToken);
            synchronized (this.f5875a) {
                zzamVar = this.f5883i;
            }
            if (zzamVar == null) {
                s(consumeResponseListener, purchaseToken, r.f6089j, zzie.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                return;
            }
            if (this.f5890p) {
                String packageName = this.f5881g.getPackageName();
                boolean z10 = this.f5890p;
                String str = this.f5877c;
                String str2 = this.f5878d;
                long jLongValue = this.I.longValue();
                Bundle bundle = new Bundle();
                if (z10) {
                    com.google.android.gms.internal.play_billing.zzc.zzc(bundle, str, str2, jLongValue);
                }
                Bundle bundleZze = zzamVar.zze(9, packageName, purchaseToken, bundle);
                iZza = bundleZze.getInt("RESPONSE_CODE");
                strZzj = com.google.android.gms.internal.play_billing.zzc.zzj(bundleZze, "BillingClient");
            } else {
                iZza = zzamVar.zza(3, this.f5881g.getPackageName(), purchaseToken);
                strZzj = "";
            }
            BillingResult billingResultA = r.a(iZza, strZzj);
            if (iZza == 0) {
                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Successfully consumed purchase.");
                consumeResponseListener.onConsumeResponse(billingResultA, purchaseToken);
                return;
            }
            s(consumeResponseListener, purchaseToken, billingResultA, zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "Error consuming purchase with token. Response code: " + iZza, null);
        } catch (DeadObjectException e10) {
            s(consumeResponseListener, purchaseToken, r.f6089j, zzie.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e10);
        } catch (Exception e11) {
            s(consumeResponseListener, purchaseToken, r.f6087h, zzie.CONSUME_PURCHASE_SERVICE_CALL_EXCEPTION, "Error consuming purchase!", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(zzie zzieVar, int i10, BillingResult billingResult) {
        try {
            int i11 = zzcg.zza;
            A(zzcg.zzb(zzieVar, i10, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    private final void q(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error in acknowledge purchase!", exc);
        r0(zzieVar, 3, billingResult, zzcg.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    private final void q0(zzie zzieVar, int i10, BillingResult billingResult, long j10) {
        try {
            int i11 = zzcg.zza;
            try {
                this.f5882h.zzc(zzcg.zzb(zzieVar, 2, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), this.f5887m, j10);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 14, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    private final void r0(zzie zzieVar, int i10, BillingResult billingResult, String str) {
        try {
            int i11 = zzcg.zza;
            A(zzcg.zzb(zzieVar, i10, billingResult, str, zzil.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    private final void s(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, zzie zzieVar, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", str2, exc);
        r0(zzieVar, 4, billingResult, zzcg.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    private final void s0(zzie zzieVar, int i10, BillingResult billingResult, long j10, boolean z10) {
        try {
            int i11 = zzcg.zza;
            B(zzcg.zzb(zzieVar, 2, billingResult, null, zzil.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 15, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    private final void t0(zzie zzieVar, int i10, BillingResult billingResult, String str, long j10, boolean z10) {
        try {
            int i11 = zzcg.zza;
            B(zzcg.zzb(zzieVar, 2, billingResult, str, zzil.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 24, billingResult, zzcg.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    private void u0(int i10) {
        try {
            int i11 = zzcg.zza;
            C(zzcg.zzc(i10, zzil.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 23, billingResult, zzcg.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 25, billingResult, zzcg.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    private final void x(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "getBillingConfig got an exception.", exc);
        r0(zzieVar, 13, billingResult, zzcg.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, zzie zzieVar, Exception exc) {
        r0(zzieVar, 16, billingResult, zzcg.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    private final void z(int i10, zzie zzieVar, Exception exc) {
        zzhx zzhxVar;
        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "showInAppMessages error.", exc);
        q qVar = this.f5882h;
        String strZza = zzcg.zza(exc);
        try {
            zzic zzicVarZzc = zzig.zzc();
            zzicVarZzc.zzo(i10);
            if (zzieVar != null) {
                zzicVarZzc.zzn(zzieVar);
            }
            if (strZza != null) {
                zzicVarZzc.zza(strZza);
            }
            zzhv zzhvVarZzc = zzhx.zzc();
            zzhvVarZzc.zzl(zzicVarZzc);
            zzhvVarZzc.zzp(30);
            zzhxVar = (zzhx) zzhvVarZzc.zze();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingLogger", "Unable to create logging payload", th);
            zzhxVar = null;
        }
        qVar.zza(zzhxVar);
    }

    public static /* synthetic */ Void zzA(BillingClientImpl billingClientImpl, ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        billingClientImpl.m(externalOfferAvailabilityListener);
        return null;
    }

    public static /* synthetic */ Void zzB(BillingClientImpl billingClientImpl, ExternalOfferInformationDialogListener externalOfferInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.o(externalOfferInformationDialogListener, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Void zzC(BillingClientImpl billingClientImpl, ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, String str) {
        billingClientImpl.j0(externalOfferReportingDetailsListener, null);
        return null;
    }

    public static /* synthetic */ Void zzD(BillingClientImpl billingClientImpl, AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        billingClientImpl.i0(alternativeBillingOnlyReportingDetailsListener);
        return null;
    }

    public static /* synthetic */ Void zzE(BillingClientImpl billingClientImpl, AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        billingClientImpl.k0(alternativeBillingOnlyAvailabilityListener);
        return null;
    }

    public static /* synthetic */ void zzH(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.p0(zzieVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
    }

    public static /* synthetic */ void zzI(BillingClientImpl billingClientImpl, PurchasesResponseListener purchasesResponseListener) {
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.p0(zzieVar, 9, billingResult);
        purchasesResponseListener.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzbt.zzk());
    }

    public static /* synthetic */ void zzJ(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) {
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.p0(zzieVar, 13, billingResult);
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public static /* synthetic */ void zzL(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.p0(zzieVar, 3, billingResult);
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public static /* synthetic */ void zzN(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener) {
        zzie zzieVar = zzie.EXECUTE_ASYNC_TIMEOUT;
        BillingResult billingResult = r.f6090k;
        billingClientImpl.p0(zzieVar, 7, billingResult);
        productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbt.zzk(), com.google.android.gms.internal.play_billing.zzbt.zzk()));
    }

    public static /* synthetic */ void zzP(BillingClientImpl billingClientImpl, BillingResult billingResult) {
        if (billingClientImpl.f5880f.d() != null) {
            billingClientImpl.f5880f.d().onPurchasesUpdated(billingResult, null);
        } else {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    public static /* synthetic */ Object zzq(BillingClientImpl billingClientImpl, int i10, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        billingClientImpl.G(new d(billingClientImpl, zzpVar), i10);
        return "reconnectIfNeeded";
    }

    public static /* synthetic */ Object zzr(BillingClientImpl billingClientImpl, ConsumeResponseListener consumeResponseListener, ConsumeParams consumeParams) {
        if (billingClientImpl.J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            billingClientImpl.p(consumeParams, consumeResponseListener);
            return null;
        }
        zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
        BillingResult billingResult = r.f6089j;
        billingClientImpl.p0(zzieVar, 4, billingResult);
        consumeResponseListener.onConsumeResponse(billingResult, consumeParams.getPurchaseToken());
        return null;
    }

    public static /* synthetic */ Object zzs(BillingClientImpl billingClientImpl, ProductDetailsResponseListener productDetailsResponseListener, QueryProductDetailsParams queryProductDetailsParams) {
        if (!billingClientImpl.J(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = r.f6089j;
            billingClientImpl.p0(zzieVar, 7, billingResult);
            productDetailsResponseListener.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbt.zzk(), com.google.android.gms.internal.play_billing.zzbt.zzk()));
            return null;
        }
        if (billingClientImpl.f5895u) {
            m mVarX0 = billingClientImpl.x0(queryProductDetailsParams);
            productDetailsResponseListener.onProductDetailsResponse(r.a(mVarX0.a(), mVarX0.b()), new QueryProductDetailsResult(mVarX0.c(), mVarX0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Querying product details is not supported.");
        zzie zzieVar2 = zzie.PRODUCT_DETAILS_NOT_SUPPORTED;
        BillingResult billingResult2 = r.f6097r;
        billingClientImpl.p0(zzieVar2, 7, billingResult2);
        productDetailsResponseListener.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbt.zzk(), com.google.android.gms.internal.play_billing.zzbt.zzk()));
        return null;
    }

    public static /* synthetic */ Object zzt(BillingClientImpl billingClientImpl, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, AcknowledgePurchaseParams acknowledgePurchaseParams) {
        billingClientImpl.d0(acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
        return null;
    }

    public static /* synthetic */ Object zzu(BillingClientImpl billingClientImpl, Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.f0(bundle, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Object zzv(BillingClientImpl billingClientImpl, BillingConfigResponseListener billingConfigResponseListener) {
        billingClientImpl.e0(billingConfigResponseListener);
        return null;
    }

    public static /* synthetic */ Void zzz(BillingClientImpl billingClientImpl, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, Activity activity, ResultReceiver resultReceiver) {
        billingClientImpl.n(alternativeBillingOnlyInformationDialogListener, activity, resultReceiver);
        return null;
    }

    final q A0() {
        return this.f5882h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final BillingResult D0(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return billingResult;
        }
        this.f5879e.post(new Runnable() { // from class: com.android.billingclient.api.zzac
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzP(this.zza, billingResult);
            }
        });
        return billingResult;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzaa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzt(this.zza, acknowledgePurchaseResponseListener, acknowledgePurchaseParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzab
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzL(this.zza, acknowledgePurchaseResponseListener);
            }
        }, Y(), c()) == null) {
            BillingResult billingResultB0 = b0();
            p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, billingResultB0);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultB0);
        }
    }

    final synchronized ExecutorService c() {
        try {
            if (this.H == null) {
                this.H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.zzc.zza, new b(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.H;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzak
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzr(this.zza, consumeResponseListener, consumeParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzam
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzH(this.zza, consumeResponseListener, consumeParams);
            }
        }, Y(), c()) == null) {
            BillingResult billingResultB0 = b0();
            p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, billingResultB0);
            consumeResponseListener.onConsumeResponse(billingResultB0, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzaf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzD(this.zza, alternativeBillingOnlyReportingDetailsListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzag
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.t(alternativeBillingOnlyReportingDetailsListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, Y(), c()) == null) {
            t(alternativeBillingOnlyReportingDetailsListener, b0(), zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        final String str = null;
        if (d(new Callable(externalOfferReportingDetailsListener, str) { // from class: com.android.billingclient.api.zzaq
            public final /* synthetic */ ExternalOfferReportingDetailsListener zzb;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzC(this.zza, this.zzb, null);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzar
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.u(externalOfferReportingDetailsListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, Y(), c()) == null) {
            u(externalOfferReportingDetailsListener, b0(), zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        u0(12);
        synchronized (this.f5875a) {
            try {
            } finally {
            }
            if (this.f5880f != null) {
                this.f5880f.f();
                try {
                    com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Unbinding from service.");
                    H();
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                }
                try {
                    F();
                    E(3);
                } catch (Throwable th2) {
                    try {
                        com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                        E(3);
                    } catch (Throwable th3) {
                        E(3);
                        this.G = null;
                        throw th3;
                    }
                }
                this.G = null;
            } else {
                com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Unbinding from service.");
                H();
                F();
                E(3);
                this.G = null;
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzi
    public void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzad
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzv(this.zza, billingConfigResponseListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzJ(this.zza, billingConfigResponseListener);
            }
        }, Y(), c()) == null) {
            BillingResult billingResultB0 = b0();
            p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, billingResultB0);
            billingConfigResponseListener.onBillingConfigResponse(billingResultB0, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i10;
        synchronized (this.f5875a) {
            i10 = this.f5876b;
        }
        return i10;
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzah
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzE(this.zza, alternativeBillingOnlyAvailabilityListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzai
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.r(alternativeBillingOnlyAvailabilityListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, Y(), c()) == null) {
            r(alternativeBillingOnlyAvailabilityListener, b0(), zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzau
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzA(this.zza, externalOfferAvailabilityListener);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzv
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.v(externalOfferAvailabilityListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, Y(), c()) == null) {
            v(externalOfferAvailabilityListener, b0(), zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    @Override // com.android.billingclient.api.BillingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.BillingResult isFeatureSupported(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.BillingClientImpl.isFeatureSupported(java.lang.String):com.android.billingclient.api.BillingResult");
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.E) {
            return true;
        }
        return K();
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0511  */
    @Override // com.android.billingclient.api.BillingClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.billingclient.api.BillingResult launchBillingFlow(android.app.Activity r29, final com.android.billingclient.api.BillingFlowParams r30) {
        /*
            Method dump skipped, instruction units count: 1709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.BillingClientImpl.launchBillingFlow(android.app.Activity, com.android.billingclient.api.BillingFlowParams):com.android.billingclient.api.BillingResult");
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (d(new Callable() { // from class: com.android.billingclient.api.zzal
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzs(this.zza, productDetailsResponseListener, queryProductDetailsParams);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzap
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzN(this.zza, productDetailsResponseListener);
            }
        }, Y(), c()) == null) {
            BillingResult billingResultB0 = b0();
            p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, billingResultB0);
            productDetailsResponseListener.onProductDetailsResponse(billingResultB0, new QueryProductDetailsResult(com.google.android.gms.internal.play_billing.zzbt.zzk(), com.google.android.gms.internal.play_billing.zzbt.zzk()));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (d(new c(this, purchasesResponseListener, queryPurchasesParams.zza(), false), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzat
            @Override // java.lang.Runnable
            public final void run() {
                BillingClientImpl.zzI(this.zza, purchasesResponseListener);
            }
        }, Y(), c()) == null) {
            BillingResult billingResultB0 = b0();
            p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, billingResultB0);
            purchasesResponseListener.onQueryPurchasesResponse(billingResultB0, com.google.android.gms.internal.play_billing.zzbt.zzk());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzf
    public BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!I(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
            zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = r.f6089j;
            p0(zzieVar, 16, billingResult);
            return billingResult;
        }
        if (!this.f5899y) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            zzie zzieVar2 = zzie.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED;
            BillingResult billingResult2 = r.D;
            p0(zzieVar2, 16, billingResult2);
            return billingResult2;
        }
        Handler handler = this.f5879e;
        final zzay zzayVar = new zzay(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (d(new Callable() { // from class: com.android.billingclient.api.zzy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzz(this.zza, alternativeBillingOnlyInformationDialogListener, activity, zzayVar);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzz
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.y(alternativeBillingOnlyInformationDialogListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, c()) != null) {
            return r.f6088i;
        }
        BillingResult billingResultB0 = b0();
        p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 16, billingResultB0);
        return billingResultB0;
    }

    @Override // com.android.billingclient.api.BillingClient
    @zzh
    public BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!I(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
            zzie zzieVar = zzie.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult = r.f6089j;
            p0(zzieVar, 25, billingResult);
            return billingResult;
        }
        if (!this.f5900z) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current Play Store version doesn't support external offer.");
            zzie zzieVar2 = zzie.EXTERNAL_OFFER_NOT_SUPPORTED;
            BillingResult billingResult2 = r.f6099t;
            p0(zzieVar2, 25, billingResult2);
            return billingResult2;
        }
        Handler handler = this.f5879e;
        final zzaz zzazVar = new zzaz(this, handler, externalOfferInformationDialogListener);
        if (d(new Callable() { // from class: com.android.billingclient.api.zzan
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzB(this.zza, externalOfferInformationDialogListener, activity, zzazVar);
                return null;
            }
        }, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new Runnable() { // from class: com.android.billingclient.api.zzao
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.w(externalOfferInformationDialogListener, r.f6090k, zzie.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, c()) != null) {
            return r.f6088i;
        }
        BillingResult billingResultB0 = b0();
        p0(zzie.MISSING_RESULT_FROM_EXECUTE_ASYNC, 25, billingResultB0);
        return billingResultB0;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!I(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Service disconnected.");
            return r.f6089j;
        }
        if (!this.f5891q) {
            com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Current client doesn't support showing in-app messages.");
            return r.f6098s;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        BundleCompat.putBinder(bundle, "KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.f5877c);
        String str = this.f5878d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.a());
        Handler handler = this.f5879e;
        final zzax zzaxVar = new zzax(this, handler, inAppMessageResponseListener);
        d(new Callable() { // from class: com.android.billingclient.api.zzas
            @Override // java.util.concurrent.Callable
            public final Object call() {
                BillingClientImpl.zzu(this.zza, bundle, activity, zzaxVar);
                return null;
            }
        }, 5000L, null, handler, c());
        return r.f6088i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        G(billingClientStateListener, 0);
    }

    final m x0(QueryProductDetailsParams queryProductDetailsParams) {
        com.google.android.gms.internal.play_billing.zzam zzamVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strZzb = queryProductDetailsParams.zzb();
        com.google.android.gms.internal.play_billing.zzbt zzbtVarZza = queryProductDetailsParams.zza();
        int size = zzbtVarZza.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 20;
            ArrayList<QueryProductDetailsParams.Product> arrayList3 = new ArrayList(zzbtVarZza.subList(i10, i11 > size ? size : i11));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(((QueryProductDetailsParams.Product) arrayList3.get(i12)).zza());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f5877c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f5875a) {
                    zzamVar = this.f5883i;
                }
                if (zzamVar == null) {
                    return Z(r.f6089j, zzie.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z10 = this.f5897w && this.D.b();
                g0(queryProductDetailsParams);
                g0(queryProductDetailsParams);
                g0(queryProductDetailsParams);
                g0(queryProductDetailsParams);
                Bundle bundleZzj = zzamVar.zzj(true != this.f5898x ? 17 : 20, this.f5881g.getPackageName(), strZzb, bundle, com.google.android.gms.internal.play_billing.zzc.zzf(str, this.f5878d, arrayList3, null, null, com.google.android.gms.internal.play_billing.zza.zza(z10, true, false, true, false, true), this.I.longValue()));
                if (bundleZzj == null) {
                    return Z(r.B, zzie.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleZzj.containsKey("DETAILS_LIST")) {
                    int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundleZzj, "BillingClient");
                    String strZzj = com.google.android.gms.internal.play_billing.zzc.zzj(bundleZzj, "BillingClient");
                    if (iZzb == 0) {
                        return Z(r.a(6, strZzj), zzie.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return Z(r.a(iZzb, strZzj), zzie.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iZzb, null);
                }
                ArrayList<String> stringArrayList = bundleZzj.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return Z(r.B, zzie.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    try {
                        ProductDetails productDetails = new ProductDetails(stringArrayList.get(i13));
                        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Got product details: ".concat(productDetails.toString()));
                        arrayList5.add(productDetails);
                    } catch (JSONException e10) {
                        return Z(r.a(6, "Error trying to decode SkuDetails."), zzie.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleZzj.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (QueryProductDetailsParams.Product product : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new UnfetchedProduct(new JSONObject().put(InAppPurchaseMetaData.KEY_PRODUCT_ID, product.zza()).put("type", product.zzb()).put("statusCode", 0).toString()));
                                    break;
                                }
                                ProductDetails productDetails2 = (ProductDetails) it.next();
                                if (!product.zza().equals(productDetails2.getProductId()) || !product.zzb().equals(productDetails2.getProductType())) {
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            UnfetchedProduct unfetchedProduct = new UnfetchedProduct(it2.next());
                            com.google.android.gms.internal.play_billing.zzc.zzm("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                            arrayList6.add(unfetchedProduct);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i10 = i11;
                } catch (JSONException e11) {
                    return Z(r.a(6, "Error trying to decode SkuDetails."), zzie.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                }
            } catch (DeadObjectException e12) {
                return Z(r.f6089j, zzie.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
            } catch (Exception e13) {
                return Z(r.f6087h, zzie.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
            }
        }
        return new m(0, "", arrayList, arrayList2);
    }

    public final void zzag(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f5879e.post(runnable);
        }
    }

    BillingClientImpl(String str, Context context, q qVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.f5875a = new Object();
        this.f5876b = 0;
        this.f5879e = new Handler(Looper.getMainLooper());
        this.f5887m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.I = lValueOf;
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.f5877c = "8.0.0";
        String strH0 = h0();
        this.f5878d = strH0;
        this.f5881g = context.getApplicationContext();
        zziq zziqVarZzc = zzis.zzc();
        zziqVarZzc.zzs("8.0.0");
        if (strH0 != null) {
            zziqVarZzc.zzt(strH0);
        }
        zziqVarZzc.zzq(this.f5881g.getPackageName());
        zziqVarZzc.zzn(lValueOf.longValue());
        zziqVarZzc.zzr(builder.f5874g);
        zziqVarZzc.zza(Build.VERSION.SDK_INT);
        zziqVarZzc.zzp(772604006L);
        try {
            zziqVarZzc.zzl(this.f5881g.getPackageManager().getPackageInfo(this.f5881g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error getting app version code.", th);
        }
        this.f5882h = new s(this.f5881g, (zzis) zziqVarZzc.zze());
        this.f5881g.getPackageName();
        this.E = builder.f5874g;
    }

    BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, zzco zzcoVar, q qVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.f5875a = new Object();
        this.f5876b = 0;
        this.f5879e = new Handler(Looper.getMainLooper());
        this.f5887m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.I = lValueOf;
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.f5877c = "8.0.0";
        String strH0 = h0();
        this.f5878d = strH0;
        this.f5881g = context.getApplicationContext();
        zziq zziqVarZzc = zzis.zzc();
        zziqVarZzc.zzs("8.0.0");
        if (strH0 != null) {
            zziqVarZzc.zzt(strH0);
        }
        zziqVarZzc.zzq(this.f5881g.getPackageName());
        zziqVarZzc.zzn(lValueOf.longValue());
        zziqVarZzc.zzr(builder.f5874g);
        zziqVarZzc.zza(Build.VERSION.SDK_INT);
        zziqVarZzc.zzp(772604006L);
        try {
            zziqVarZzc.zzl(this.f5881g.getPackageManager().getPackageInfo(this.f5881g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Error getting app version code.", th);
        }
        this.f5882h = new s(this.f5881g, (zzis) zziqVarZzc.zze());
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f5880f = new w(this.f5881g, null, null, null, null, this.f5882h);
        this.D = pendingPurchasesParams;
        this.f5881g.getPackageName();
        this.E = builder.f5874g;
    }

    BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, zzb zzbVar, q qVar, ExecutorService executorService, BillingClient.Builder builder) {
        this.f5875a = new Object();
        this.f5876b = 0;
        this.f5879e = new Handler(Looper.getMainLooper());
        this.f5887m = 0;
        this.I = Long.valueOf(new Random().nextLong());
        this.J = com.google.android.gms.internal.play_billing.zzaz.zza();
        this.f5877c = "8.0.0";
        this.f5878d = h0();
        b(context, purchasesUpdatedListener, pendingPurchasesParams, null, "8.0.0", null, builder);
    }

    BillingClientImpl(String str, PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, q qVar, ExecutorService executorService, BillingClient.Builder builder) {
        this(context, pendingPurchasesParams, purchasesUpdatedListener, "8.0.0", null, userChoiceBillingListener, null, null, builder);
    }
}
