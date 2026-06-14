package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.k0;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdxt {
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdsy zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzdvt zzl;
    private final VersionInfoParcel zzm;
    private final zzdfu zzo;
    private final zzflp zzp;
    private boolean zza = false;
    private boolean zzb = false;

    @GuardedBy("this")
    private boolean zzc = false;
    private final zzcca zze = new zzcca();
    private final Map zzn = new ConcurrentHashMap();
    private boolean zzq = true;
    private final long zzd = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();

    public zzdxt(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdsy zzdsyVar, ScheduledExecutorService scheduledExecutorService, zzdvt zzdvtVar, VersionInfoParcel versionInfoParcel, zzdfu zzdfuVar, zzflp zzflpVar) {
        this.zzh = zzdsyVar;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzdvtVar;
        this.zzm = versionInfoParcel;
        this.zzo = zzdfuVar;
        this.zzp = zzflpVar;
        zzm("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    private final synchronized k0 zzu() {
        String strZzd = com.google.android.gms.ads.internal.zzt.zzh().zzo().zzi().zzd();
        if (!TextUtils.isEmpty(strZzd)) {
            return zzgui.zza(strZzd);
        }
        final zzcca zzccaVar = new zzcca();
        com.google.android.gms.ads.internal.zzt.zzh().zzo().zzk(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(zzccaVar);
            }
        });
        return zzccaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public final void zzm(String str, boolean z10, String str2, int i10) {
        this.zzn.put(str, new zzbnw(str, z10, i10, str2));
    }

    public final void zza() {
        this.zzq = false;
    }

    public final void zzb(final zzbod zzbodVar) {
        this.zze.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxs
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    zzbodVar.zzb(this.zza.zzd());
                } catch (RemoteException e10) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("", e10);
                }
            }
        }, this.zzj);
    }

    public final void zzc() {
        if (!((Boolean) zzbha.zza.zze()).booleanValue()) {
            if (this.zzm.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzce)).intValue() && this.zzq) {
                if (this.zza) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.zza) {
                            return;
                        }
                        this.zzl.zze();
                        this.zzo.zze();
                        zzcca zzccaVar = this.zze;
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxl
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzf();
                            }
                        };
                        Executor executor = this.zzi;
                        zzccaVar.addListener(runnable, executor);
                        this.zza = true;
                        k0 k0VarZzu = zzu();
                        this.zzk.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxn
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzh();
                            }
                        }, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzcg)).longValue(), TimeUnit.SECONDS);
                        zzgui.zzr(k0VarZzu, new zzdxj(this), executor);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.zza) {
            return;
        }
        zzm("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.zze.zzc(Boolean.FALSE);
        this.zza = true;
        this.zzb = true;
    }

    public final List zzd() {
        ArrayList arrayList = new ArrayList();
        Map map = this.zzn;
        for (String str : map.keySet()) {
            zzbnw zzbnwVar = (zzbnw) map.get(str);
            arrayList.add(new zzbnw(str, zzbnwVar.zzb, zzbnwVar.zzc, zzbnwVar.zzd));
        }
        return arrayList;
    }

    public final boolean zze() {
        return this.zzb;
    }

    final /* synthetic */ void zzf() {
        this.zzl.zzf();
        this.zzo.zzf();
        this.zzb = true;
    }

    final /* synthetic */ void zzg(final zzcca zzccaVar) {
        this.zzi.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzdxr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                String strZzd = com.google.android.gms.ads.internal.zzt.zzh().zzo().zzi().zzd();
                boolean zIsEmpty = TextUtils.isEmpty(strZzd);
                zzcca zzccaVar2 = zzccaVar;
                if (zIsEmpty) {
                    zzccaVar2.zzd(new Exception());
                } else {
                    zzccaVar2.zzc(strZzd);
                }
            }
        });
    }

    final /* synthetic */ void zzh() {
        synchronized (this) {
            try {
                if (this.zzc) {
                    return;
                }
                zzm("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - this.zzd));
                this.zzl.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                this.zzo.zzc("com.google.android.gms.ads.MobileAds", "timeout");
                this.zze.zzd(new Exception());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void zzi(Object obj, zzcca zzccaVar, String str, long j10, zzflc zzflcVar) {
        synchronized (obj) {
            try {
                if (!zzccaVar.isDone()) {
                    zzm(str, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - j10));
                    this.zzl.zzc(str, "timeout");
                    this.zzo.zzc(str, "timeout");
                    zzflp zzflpVar = this.zzp;
                    zzflcVar.zzk(AndroidInitializeBoldSDK.MSG_TIMEOUT);
                    zzflcVar.zzd(false);
                    zzflpVar.zzb(zzflcVar.zzm());
                    zzccaVar.zzc(Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ Object zzj(zzflc zzflcVar) {
        this.zze.zzc(Boolean.TRUE);
        zzflcVar.zzd(true);
        this.zzp.zzb(zzflcVar.zzm());
        return null;
    }

    final /* synthetic */ void zzk(String str, zzboa zzboaVar, zzfhl zzfhlVar, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    zzboaVar.zze();
                    return;
                }
                Context context = (Context) this.zzg.get();
                if (context == null) {
                    context = this.zzf;
                }
                zzfhlVar.zzA(context, zzboaVar, list);
            } catch (RemoteException e10) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("", e10);
            }
        } catch (RemoteException e11) {
            throw new zzgnb(e11);
        } catch (zzfgu unused) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 74);
            sb2.append("Failed to initialize adapter. ");
            sb2.append(str);
            sb2.append(" does not implement the initialize() method.");
            zzboaVar.zzf(sb2.toString());
        }
    }

    final /* synthetic */ void zzl(String str) {
        Context context = this.zzf;
        int i10 = 5;
        final zzflc zzflcVarZzn = zzflc.zzn(context, 5);
        zzflcVarZzn.zza();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final zzflc zzflcVarZzn2 = zzflc.zzn(context, i10);
                zzflcVarZzn2.zza();
                zzflcVarZzn2.zzi(next);
                final Object obj = new Object();
                final zzcca zzccaVar = new zzcca();
                k0 k0VarZzi = zzgui.zzi(zzccaVar, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzcf)).longValue(), TimeUnit.SECONDS, this.zzk);
                this.zzl.zza(next);
                this.zzo.zza(next);
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
                Context context2 = context;
                JSONObject jSONObject2 = jSONObject;
                k0VarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxo
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzi(obj, zzccaVar, next, jElapsedRealtime, zzflcVarZzn2);
                    }
                }, this.zzi);
                arrayList.add(k0VarZzi);
                final zzdxk zzdxkVar = new zzdxk(this, obj, next, jElapsedRealtime, zzflcVarZzn2, zzccaVar);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                final ArrayList arrayList2 = new ArrayList();
                if (jSONObjectOptJSONObject != null) {
                    try {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                        int i11 = 0;
                        while (i11 < jSONArray.length()) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                            String strOptString = jSONObject3.optString("format", "");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new zzbog(strOptString, bundle));
                            i11++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                zzm(next, false, "", 0);
                try {
                    final zzfhl zzfhlVarZza = this.zzh.zza(next, new JSONObject());
                    this.zzj.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdxq
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzk(next, zzdxkVar, zzfhlVarZza, arrayList2);
                        }
                    });
                } catch (zzfgu e10) {
                    try {
                        String string = "Failed to create Adapter.";
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzoa)).booleanValue()) {
                            String message = e10.getMessage();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 26);
                            sb2.append("Failed to create Adapter.");
                            sb2.append(" ");
                            sb2.append(message);
                            string = sb2.toString();
                        }
                        zzdxkVar.zzf(string);
                    } catch (RemoteException e11) {
                        int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("", e11);
                    }
                }
                jSONObject = jSONObject2;
                context = context2;
                i10 = 5;
            }
            zzgui.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxp
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    this.zza.zzj(zzflcVarZzn);
                    return null;
                }
            }, this.zzi);
        } catch (JSONException e12) {
            com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e12);
            this.zzo.zzd("MalformedJson");
            this.zzl.zzd("MalformedJson");
            this.zze.zzd(e12);
            com.google.android.gms.ads.internal.zzt.zzh().zzg(e12, "AdapterInitializer.updateAdapterStatus");
            zzflp zzflpVar = this.zzp;
            zzflcVarZzn.zzj(e12);
            zzflcVarZzn.zzd(false);
            zzflpVar.zzb(zzflcVarZzn.zzm());
        }
    }

    final /* synthetic */ void zzn(boolean z10) {
        this.zzc = true;
    }

    final /* synthetic */ long zzo() {
        return this.zzd;
    }

    final /* synthetic */ zzcca zzp() {
        return this.zze;
    }

    final /* synthetic */ Executor zzq() {
        return this.zzi;
    }

    final /* synthetic */ zzdvt zzr() {
        return this.zzl;
    }

    final /* synthetic */ zzdfu zzs() {
        return this.zzo;
    }

    final /* synthetic */ zzflp zzt() {
        return this.zzp;
    }
}
