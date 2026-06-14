package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"InlinedApi"})
public final class zztq {
    public static final /* synthetic */ int zza = 0;

    @GuardedBy("MediaCodecUtil.class")
    private static final HashMap zzb = new HashMap();

    @Nullable
    public static zzsy zza() throws zzti {
        List listZzb = zzb("audio/raw", false, false);
        if (listZzb.isEmpty()) {
            return null;
        }
        return (zzsy) listZzb.get(0);
    }

    public static synchronized List zzb(String str, boolean z10, boolean z11) throws zzti {
        try {
            zzth zzthVar = new zzth(str, z10, z11);
            HashMap map = zzb;
            List list = (List) map.get(zzthVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListZzh = zzh(zzthVar, new zztl(z10, z11, str.equals("video/mv-hevc")));
            if (z10) {
                arrayListZzh.isEmpty();
            }
            if ("audio/raw".equals(str)) {
                if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayListZzh.size() == 1 && ((zzsy) arrayListZzh.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    arrayListZzh.add(zzsy.zza("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
                }
                zzj(arrayListZzh, zztm.zza);
            }
            if (Build.VERSION.SDK_INT < 32 && arrayListZzh.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzsy) arrayListZzh.get(0)).zza)) {
                arrayListZzh.add((zzsy) arrayListZzh.remove(0));
            }
            zzgpe zzgpeVarZzq = zzgpe.zzq(arrayListZzh);
            map.put(zzthVar, zzgpeVarZzq);
            return zzgpeVarZzq;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static List zzc(zztg zztgVar, zzv zzvVar, boolean z10, boolean z11) throws zzti {
        List listZza = zztgVar.zza(zzvVar.zzo, z10, z11);
        List listZzd = zzd(zztgVar, zzvVar, z10, z11);
        int i10 = zzgpe.zzd;
        zzgpb zzgpbVar = new zzgpb();
        zzgpbVar.zzh(listZza);
        zzgpbVar.zzh(listZzd);
        return zzgpbVar.zzi();
    }

    public static List zzd(zztg zztgVar, zzv zzvVar, boolean z10, boolean z11) throws zzti {
        String strZzg = zzg(zzvVar);
        return strZzg == null ? zzgpe.zzi() : zztgVar.zza(strZzg, z10, z11);
    }

    @CheckResult
    public static List zze(List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        zzj(arrayList, new zztp() { // from class: com.google.android.gms.internal.ads.zzto
            @Override // com.google.android.gms.internal.ads.zztp
            public final /* synthetic */ int zza(Object obj) {
                int i10 = zztq.zza;
                return ((zzsy) obj).zzd(zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public static MediaCodecInfo.CodecProfileLevel zzf(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    @Nullable
    public static String zzg(zzv zzvVar) {
        Pair pairZzd;
        String str = zzvVar.zzo;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (pairZzd = zzdd.zzd(zzvVar)) != null) {
            int iIntValue = ((Integer) pairZzd.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ae, code lost:
    
        r9 = new java.lang.StringBuilder(java.lang.String.valueOf(r1).length() + 7);
        r9.append(r1);
        r9.append(".secure");
        r8.add(com.google.android.gms.internal.ads.zzsy.zza(r9.toString(), r26, r7, r13, r0, r21, r2, false, true));
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0131 A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013a A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014f A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0154 A[Catch: Exception -> 0x0136, TryCatch #3 {Exception -> 0x0136, blocks: (B:61:0x00f5, B:69:0x0117, B:75:0x012b, B:77:0x0131, B:84:0x0145, B:86:0x014f, B:87:0x0154, B:89:0x0164, B:91:0x016c, B:80:0x013a), top: B:124:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.ArrayList zzh(com.google.android.gms.internal.ads.zzth r27, com.google.android.gms.internal.ads.zztj r28) throws com.google.android.gms.internal.ads.zzti {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztq.zzh(com.google.android.gms.internal.ads.zzth, com.google.android.gms.internal.ads.zztj):java.util.ArrayList");
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzas.zza(str)) {
            return true;
        }
        String strZza = zzglm.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }

    private static void zzj(List list, final zztp zztpVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zztn
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                int i10 = zztq.zza;
                zztp zztpVar2 = zztpVar;
                return zztpVar2.zza(obj2) - zztpVar2.zza(obj);
            }
        });
    }
}
