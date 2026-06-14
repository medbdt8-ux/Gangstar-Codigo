package com.google.android.gms.internal.gtm;

import com.ironsource.C3411b4;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes6.dex */
public final class zzpy {
    private final String zza = "https://www.google-analytics.com";

    private static final String zzb(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
        } catch (UnsupportedEncodingException unused) {
            String strValueOf = String.valueOf(str);
            zzhl.zza(strValueOf.length() != 0 ? "Cannot encode the string: ".concat(strValueOf) : new String("Cannot encode the string: "));
            return "";
        }
    }

    public final String zza(zzpe zzpeVar) {
        String string;
        String str = this.zza;
        if (zzpeVar.zzg()) {
            string = zzpeVar.zza();
        } else {
            String strTrim = !zzpeVar.zze().trim().equals("") ? zzpeVar.zze().trim() : "-1";
            StringBuilder sb2 = new StringBuilder();
            if (zzpeVar.zzf() != null) {
                sb2.append(zzpeVar.zzf());
            } else {
                sb2.append("id");
            }
            sb2.append(C3411b4.j.f36696b);
            sb2.append(zzb(zzpeVar.zzb()));
            sb2.append("&pv=");
            sb2.append(zzb(strTrim));
            sb2.append("&rv=5.0");
            if (zzpeVar.zzg()) {
                sb2.append("&gtm_debug=x");
            }
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
        sb3.append(str);
        sb3.append("/gtm/android?");
        sb3.append(string);
        return sb3.toString();
    }
}
