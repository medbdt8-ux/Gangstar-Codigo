package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.common.internal.Preconditions;
import com.singular.sdk.internal.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class zzju {
    public static double zza(zzqw<?> zzqwVar) {
        double dZzb = zzb(zzqwVar);
        if (Double.isNaN(dZzb)) {
            return 0.0d;
        }
        return (dZzb == 0.0d || dZzb == 0.0d || Double.isInfinite(dZzb)) ? dZzb : Math.signum(dZzb) * Math.floor(Math.abs(dZzb));
    }

    public static double zzb(zzqw<?> zzqwVar) {
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze) {
            return Double.NaN;
        }
        if (zzqwVar == zzra.zzd) {
            return 0.0d;
        }
        if (zzqwVar instanceof zzqx) {
            return ((zzqx) zzqwVar).zzi().booleanValue() ? 1.0d : 0.0d;
        }
        if (zzqwVar instanceof zzqy) {
            return ((zzqy) zzqwVar).zzi().doubleValue();
        }
        if (zzqwVar instanceof zzrd) {
            zzrd zzrdVar = (zzrd) zzqwVar;
            if (zzrdVar.zzk().isEmpty()) {
                return 0.0d;
            }
            if (zzrdVar.zzk().size() == 1) {
                return zzb(new zzrh(zzd(zzrdVar.zzi(0))));
            }
        } else if (zzqwVar instanceof zzrh) {
            zzrh zzrhVar = (zzrh) zzqwVar;
            if (zzrhVar.zzk().isEmpty()) {
                return 0.0d;
            }
            try {
                return Double.parseDouble(zzrhVar.zzk());
            } catch (NumberFormatException unused) {
                return Double.NaN;
            }
        }
        if (!zzj(zzqwVar)) {
            return Double.NaN;
        }
        String string = zzqwVar.zzc();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 41);
        sb2.append("Illegal type given to numberEquivalent: ");
        sb2.append(string);
        sb2.append(".");
        throw new IllegalArgumentException(sb2.toString());
    }

    public static double zzc(zzqw<?> zzqwVar, zzqw<?> zzqwVar2) {
        Preconditions.checkArgument(zzqwVar != null);
        Preconditions.checkArgument(zzqwVar2 != null);
        double dZzb = zzb(zzqwVar);
        double dZzb2 = zzb(zzqwVar2);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) {
            return Double.NaN;
        }
        if ((dZzb == Double.POSITIVE_INFINITY && dZzb2 == Double.NEGATIVE_INFINITY) || (dZzb == Double.NEGATIVE_INFINITY && dZzb2 == Double.POSITIVE_INFINITY)) {
            return Double.NaN;
        }
        return (!Double.isInfinite(dZzb) || Double.isInfinite(dZzb2)) ? (Double.isInfinite(dZzb) || !Double.isInfinite(dZzb2)) ? dZzb + dZzb2 : dZzb2 : dZzb;
    }

    public static String zzd(zzqw<?> zzqwVar) {
        String string;
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze) {
            return AdError.UNDEFINED_DOMAIN;
        }
        if (zzqwVar == zzra.zzd) {
            return "null";
        }
        if (zzqwVar instanceof zzqx) {
            return true != ((zzqx) zzqwVar).zzi().booleanValue() ? TJAdUnitConstants.String.FALSE : "true";
        }
        if (!(zzqwVar instanceof zzqy)) {
            if (zzqwVar instanceof zzqz) {
                zzjt zzjtVarZzi = ((zzqz) zzqwVar).zzi();
                if (zzjtVarZzi instanceof zzjs) {
                    return ((zzjs) zzjtVarZzi).zzb();
                }
            } else {
                if (zzqwVar instanceof zzrd) {
                    ArrayList arrayList = new ArrayList();
                    for (zzqw<?> zzqwVar2 : ((zzrd) zzqwVar).zzk()) {
                        if (zzqwVar2 == zzra.zzd || zzqwVar2 == zzra.zze) {
                            arrayList.add("");
                        } else {
                            arrayList.add(zzd(zzqwVar2));
                        }
                    }
                    return TextUtils.join(",", arrayList);
                }
                if (zzqwVar instanceof zzre) {
                    return "[object Object]";
                }
                if (zzqwVar instanceof zzrh) {
                    return ((zzrh) zzqwVar).zzk();
                }
            }
            if (zzj(zzqwVar)) {
                String string2 = zzqwVar.zzc();
                StringBuilder sb2 = new StringBuilder(String.valueOf(string2).length() + 41);
                sb2.append("Illegal type given to stringEquivalent: ");
                sb2.append(string2);
                sb2.append(".");
                string = sb2.toString();
            } else {
                string = "Unknown type in stringEquivalent.";
            }
            throw new IllegalArgumentException(string);
        }
        String string3 = Double.toString(((zzqy) zzqwVar).zzi().doubleValue());
        int iIndexOf = string3.indexOf(ExifInterface.LONGITUDE_EAST);
        if (iIndexOf <= 0) {
            if (!string3.endsWith(".0")) {
                return string3;
            }
            String strSubstring = string3.substring(0, string3.length() - 2);
            return strSubstring.equals("-0") ? "0" : strSubstring;
        }
        int i10 = Integer.parseInt(string3.substring(iIndexOf + 1, string3.length()));
        if (i10 >= 0) {
            if (i10 >= 21) {
                return string3.replace(ExifInterface.LONGITUDE_EAST, "e+");
            }
            String strReplace = string3.substring(0, iIndexOf).replace(".", "");
            int length = (i10 + 1) - (strReplace.length() - (strReplace.startsWith("-") ? 1 : 0));
            StringBuilder sb3 = new StringBuilder();
            if (length < 0) {
                int length2 = strReplace.length() + length;
                sb3.append(strReplace.substring(0, length2));
                sb3.append(".");
                sb3.append(strReplace.substring(length2, strReplace.length()));
            } else {
                sb3.append(strReplace);
                while (length > 0) {
                    sb3.append("0");
                    length--;
                }
            }
            return sb3.toString();
        }
        if (i10 <= -7) {
            return string3.replace(ExifInterface.LONGITUDE_EAST, Constants.RequestBody.EXTRA_ATTRIBUTES_KEY);
        }
        String strReplace2 = string3.substring(0, iIndexOf).replace(".", "");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("0.");
        while (true) {
            i10++;
            if (i10 >= 0) {
                sb4.append(strReplace2);
                return sb4.toString();
            }
            sb4.append("0");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zze(com.google.android.gms.internal.gtm.zzqw<?> r12, com.google.android.gms.internal.gtm.zzqw<?> r13) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzju.zze(com.google.android.gms.internal.gtm.zzqw, com.google.android.gms.internal.gtm.zzqw):boolean");
    }

    public static boolean zzf(zzqw<?> zzqwVar, zzqw<?> zzqwVar2) {
        Preconditions.checkArgument(zzqwVar != null);
        Preconditions.checkArgument(zzqwVar2 != null);
        if (zzj(zzqwVar)) {
            String string = zzqwVar.zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 50);
            sb2.append("Illegal type given to abstractRelationalCompare: ");
            sb2.append(string);
            sb2.append(".");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (zzj(zzqwVar2)) {
            String string2 = zzqwVar2.zzc();
            StringBuilder sb3 = new StringBuilder(String.valueOf(string2).length() + 50);
            sb3.append("Illegal type given to abstractRelationalCompare: ");
            sb3.append(string2);
            sb3.append(".");
            throw new IllegalArgumentException(sb3.toString());
        }
        if ((zzqwVar instanceof zzre) || (zzqwVar instanceof zzrd) || (zzqwVar instanceof zzqz)) {
            zzqwVar = new zzrh(zzd(zzqwVar));
        }
        if ((zzqwVar2 instanceof zzre) || (zzqwVar2 instanceof zzrd) || (zzqwVar2 instanceof zzqz)) {
            zzqwVar2 = new zzrh(zzd(zzqwVar2));
        }
        if ((zzqwVar instanceof zzrh) && (zzqwVar2 instanceof zzrh)) {
            return ((zzrh) zzqwVar).zzk().compareTo(((zzrh) zzqwVar2).zzk()) < 0;
        }
        double dZzb = zzb(zzqwVar);
        double dZzb2 = zzb(zzqwVar2);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2) || ((dZzb == 0.0d && dZzb2 == 0.0d) || ((dZzb == 0.0d && dZzb2 == 0.0d) || dZzb == Double.POSITIVE_INFINITY))) {
            return false;
        }
        if (dZzb2 == Double.POSITIVE_INFINITY) {
            return true;
        }
        if (dZzb2 == Double.NEGATIVE_INFINITY) {
            return false;
        }
        return dZzb == Double.NEGATIVE_INFINITY || Double.compare(dZzb, dZzb2) < 0;
    }

    public static boolean zzg(zzqw<?> zzqwVar) {
        Preconditions.checkArgument(zzqwVar != null);
        if (zzqwVar == zzra.zze || zzqwVar == zzra.zzd) {
            return false;
        }
        if (zzqwVar instanceof zzqx) {
            return ((zzqx) zzqwVar).zzi().booleanValue();
        }
        if (zzqwVar instanceof zzqy) {
            zzqy zzqyVar = (zzqy) zzqwVar;
            if (zzqyVar.zzi().doubleValue() == 0.0d || zzqyVar.zzi().doubleValue() == 0.0d || Double.isNaN(zzqyVar.zzi().doubleValue())) {
                return false;
            }
        } else if (zzqwVar instanceof zzrh) {
            if (((zzrh) zzqwVar).zzk().isEmpty()) {
                return false;
            }
        } else if (zzj(zzqwVar)) {
            String string = zzqwVar.zzc();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 33);
            sb2.append("Illegal type given to isTruthy: ");
            sb2.append(string);
            sb2.append(".");
            throw new IllegalArgumentException(sb2.toString());
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zzh(com.google.android.gms.internal.gtm.zzqw<?> r7, com.google.android.gms.internal.gtm.zzqw<?> r8) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzju.zzh(com.google.android.gms.internal.gtm.zzqw, com.google.android.gms.internal.gtm.zzqw):boolean");
    }

    private static String zzi(zzqw<?> zzqwVar) {
        return zzqwVar == zzra.zze ? "Undefined" : zzqwVar == zzra.zzd ? "Null" : zzqwVar instanceof zzqx ? "Boolean" : zzqwVar instanceof zzqy ? "Number" : zzqwVar instanceof zzrh ? "String" : "Object";
    }

    private static boolean zzj(zzqw<?> zzqwVar) {
        if (zzqwVar instanceof zzrf) {
            return true;
        }
        if (!(zzqwVar instanceof zzra) || zzqwVar == zzra.zze) {
            return false;
        }
        return zzqwVar != zzra.zzd;
    }
}
