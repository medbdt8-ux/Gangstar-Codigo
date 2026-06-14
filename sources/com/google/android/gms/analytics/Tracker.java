package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzez;
import com.google.android.gms.internal.gtm.zzfr;
import com.google.android.gms.internal.gtm.zzfs;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public class Tracker extends zzbs {
    private boolean zza;
    private final Map<String, String> zzb;
    private final Map<String, String> zzc;
    private final zzez zzd;
    private final zzv zze;
    private ExceptionReporter zzf;
    private zzfr zzg;

    Tracker(zzbv zzbvVar, String str, zzez zzezVar) {
        super(zzbvVar);
        HashMap map = new HashMap();
        this.zzb = map;
        this.zzc = new HashMap();
        if (str != null) {
            map.put("&tid", str);
        }
        map.put("useSecure", "1");
        map.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.zzd = new zzez(60, 2000L, "tracking", zzC());
        this.zze = new zzv(this, zzbvVar);
    }

    private static void zzZ(Map<String, String> map, Map<String, String> map2) {
        Preconditions.checkNotNull(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strZzn = zzn(entry);
            if (strZzn != null) {
                map2.put(strZzn, entry.getValue());
            }
        }
    }

    private static String zzn(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        if (!key.startsWith(C3411b4.j.f36698c) || key.length() < 2) {
            return null;
        }
        return entry.getKey().substring(1);
    }

    public void enableAdvertisingIdCollection(boolean z10) {
        this.zza = z10;
    }

    public void enableAutoActivityTracking(boolean z10) {
        this.zze.zzc(z10);
    }

    public void enableExceptionReporting(boolean z10) {
        synchronized (this) {
            try {
                ExceptionReporter exceptionReporter = this.zzf;
                if ((exceptionReporter != null) == z10) {
                    return;
                }
                if (z10) {
                    ExceptionReporter exceptionReporter2 = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), zzo());
                    this.zzf = exceptionReporter2;
                    Thread.setDefaultUncaughtExceptionHandler(exceptionReporter2);
                    zzO("Uncaught exceptions will be reported to Google Analytics");
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(exceptionReporter.zza());
                    zzO("Uncaught exceptions will not be reported to Google Analytics");
                }
            } finally {
            }
        }
    }

    @RecentlyNonNull
    public String get(@RecentlyNonNull String str) {
        zzW();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.zzb.containsKey(str)) {
            return this.zzb.get(str);
        }
        if (str.equals("&ul")) {
            return zzfs.zzd(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zzv().zzb();
        }
        if (str.equals("&sr")) {
            return zzx().zzb();
        }
        if (str.equals("&aid")) {
            return zzu().zza().zzd();
        }
        if (str.equals("&an")) {
            return zzu().zza().zzf();
        }
        if (str.equals("&av")) {
            return zzu().zza().zzg();
        }
        if (str.equals("&aiid")) {
            return zzu().zza().zze();
        }
        return null;
    }

    public void send(@RecentlyNonNull Map<String, String> map) {
        long jCurrentTimeMillis = zzC().currentTimeMillis();
        if (zzp().getAppOptOut()) {
            zzF("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean zIsDryRunEnabled = zzp().isDryRunEnabled();
        HashMap map2 = new HashMap();
        zzZ(this.zzb, map2);
        zzZ(map, map2);
        String str = this.zzb.get("useSecure");
        int i10 = 1;
        boolean z10 = str == null || str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes") || str.equalsIgnoreCase("1") || !(str.equalsIgnoreCase(TJAdUnitConstants.String.FALSE) || str.equalsIgnoreCase("no") || str.equalsIgnoreCase("0"));
        Map<String, String> map3 = this.zzc;
        Preconditions.checkNotNull(map2);
        for (Map.Entry<String, String> entry : map3.entrySet()) {
            String strZzn = zzn(entry);
            if (strZzn != null && !map2.containsKey(strZzn)) {
                map2.put(strZzn, entry.getValue());
            }
        }
        this.zzc.clear();
        String str2 = map2.get("t");
        if (TextUtils.isEmpty(str2)) {
            zzz().zzc(map2, "Missing hit type parameter");
            return;
        }
        String str3 = map2.get(ScarConstants.TOKEN_ID_KEY);
        if (TextUtils.isEmpty(str3)) {
            zzz().zzc(map2, "Missing tracking id parameter");
            return;
        }
        boolean z11 = this.zza;
        synchronized (this) {
            try {
                if ("screenview".equalsIgnoreCase(str2) || "pageview".equalsIgnoreCase(str2) || "appview".equalsIgnoreCase(str2) || TextUtils.isEmpty(str2)) {
                    String str4 = this.zzb.get("&a");
                    Preconditions.checkNotNull(str4);
                    int i11 = Integer.parseInt(str4) + 1;
                    if (i11 < Integer.MAX_VALUE) {
                        i10 = i11;
                    }
                    this.zzb.put("&a", Integer.toString(i10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzq().zzi(new zzu(this, map2, z11, str2, jCurrentTimeMillis, zIsDryRunEnabled, z10, str3));
    }

    public void set(@RecentlyNonNull String str, @RecentlyNonNull String str2) {
        Preconditions.checkNotNull(str, "Key should be non-null");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zzb.put(str, str2);
    }

    public void setAnonymizeIp(boolean z10) {
        set("&aip", zzfs.zzc(z10));
    }

    public void setAppId(@RecentlyNonNull String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(@RecentlyNonNull String str) {
        set("&aiid", str);
    }

    public void setAppName(@RecentlyNonNull String str) {
        set("&an", str);
    }

    public void setAppVersion(@RecentlyNonNull String str) {
        set("&av", str);
    }

    public void setCampaignParamsOnNextHit(@RecentlyNonNull Uri uri) {
        if (uri == null || uri.isOpaque()) {
            return;
        }
        String queryParameter = uri.getQueryParameter("referrer");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        String strValueOf = String.valueOf(queryParameter);
        Uri uri2 = Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?"));
        String queryParameter2 = uri2.getQueryParameter("utm_id");
        if (queryParameter2 != null) {
            this.zzc.put("&ci", queryParameter2);
        }
        String queryParameter3 = uri2.getQueryParameter("anid");
        if (queryParameter3 != null) {
            this.zzc.put("&anid", queryParameter3);
        }
        String queryParameter4 = uri2.getQueryParameter("utm_campaign");
        if (queryParameter4 != null) {
            this.zzc.put("&cn", queryParameter4);
        }
        String queryParameter5 = uri2.getQueryParameter("utm_content");
        if (queryParameter5 != null) {
            this.zzc.put("&cc", queryParameter5);
        }
        String queryParameter6 = uri2.getQueryParameter("utm_medium");
        if (queryParameter6 != null) {
            this.zzc.put("&cm", queryParameter6);
        }
        String queryParameter7 = uri2.getQueryParameter("utm_source");
        if (queryParameter7 != null) {
            this.zzc.put("&cs", queryParameter7);
        }
        String queryParameter8 = uri2.getQueryParameter("utm_term");
        if (queryParameter8 != null) {
            this.zzc.put("&ck", queryParameter8);
        }
        String queryParameter9 = uri2.getQueryParameter("dclid");
        if (queryParameter9 != null) {
            this.zzc.put("&dclid", queryParameter9);
        }
        String queryParameter10 = uri2.getQueryParameter("gclid");
        if (queryParameter10 != null) {
            this.zzc.put("&gclid", queryParameter10);
        }
        String queryParameter11 = uri2.getQueryParameter("aclid");
        if (queryParameter11 != null) {
            this.zzc.put("&aclid", queryParameter11);
        }
    }

    public void setClientId(@RecentlyNonNull String str) {
        set("&cid", str);
    }

    public void setEncoding(@RecentlyNonNull String str) {
        set("&de", str);
    }

    public void setHostname(@RecentlyNonNull String str) {
        set("&dh", str);
    }

    public void setLanguage(@RecentlyNonNull String str) {
        set("&ul", str);
    }

    public void setLocation(@RecentlyNonNull String str) {
        set("&dl", str);
    }

    public void setPage(@RecentlyNonNull String str) {
        set("&dp", str);
    }

    public void setReferrer(@RecentlyNonNull String str) {
        set("&dr", str);
    }

    public void setSampleRate(double d10) {
        set("&sf", Double.toString(d10));
    }

    public void setScreenColors(@RecentlyNonNull String str) {
        set("&sd", str);
    }

    public void setScreenName(@RecentlyNonNull String str) {
        set("&cd", str);
    }

    public void setScreenResolution(int i10, int i11) {
        if (i10 < 0 && i11 < 0) {
            zzR("Invalid width or height. The values should be non-negative.");
            return;
        }
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        set("&sr", sb2.toString());
    }

    public void setSessionTimeout(long j10) {
        this.zze.zze(j10 * 1000);
    }

    public void setTitle(@RecentlyNonNull String str) {
        set("&dt", str);
    }

    public void setUseSecure(boolean z10) {
        set("useSecure", zzfs.zzc(z10));
    }

    public void setViewportSize(@RecentlyNonNull String str) {
        set("&vp", str);
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
        this.zze.zzX();
        String strZza = zzB().zza();
        if (strZza != null) {
            set("&an", strZza);
        }
        String strZzb = zzB().zzb();
        if (strZzb != null) {
            set("&av", strZzb);
        }
    }

    final void zzm(zzfr zzfrVar) {
        zzO("Loading Tracker config values");
        this.zzg = zzfrVar;
        String str = zzfrVar.zza;
        if (str != null) {
            set("&tid", str);
            zzP("trackingId loaded", str);
        }
        double d10 = zzfrVar.zzb;
        if (d10 >= 0.0d) {
            String string = Double.toString(d10);
            set("&sf", string);
            zzP("Sample frequency loaded", string);
        }
        int i10 = zzfrVar.zzc;
        if (i10 >= 0) {
            setSessionTimeout(i10);
            zzP("Session timeout loaded", Integer.valueOf(i10));
        }
        int i11 = zzfrVar.zzd;
        if (i11 != -1) {
            boolean z10 = 1 == i11;
            enableAutoActivityTracking(z10);
            zzP("Auto activity tracking loaded", Boolean.valueOf(z10));
        }
        int i12 = zzfrVar.zze;
        if (i12 != -1) {
            if (i12 != 0) {
                set("&aip", "1");
            }
            zzP("Anonymize ip loaded", Boolean.valueOf(1 == i12));
        }
        enableExceptionReporting(zzfrVar.zzf == 1);
    }
}
