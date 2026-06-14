package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public final class zzyi extends zzyo implements zzlo {
    public static final /* synthetic */ int zzb = 0;
    private static final zzgqy zzc = zzgqy.zzc(zzxo.zza);

    @Nullable
    public final Context zza;
    private final Object zzd;

    @GuardedBy("lock")
    private zzxt zze;

    @Nullable
    @GuardedBy("lock")
    private Thread zzf;

    @Nullable
    private zzxx zzg;
    private zzd zzh;
    private Boolean zzi;
    private final zzxb zzj;

    public zzyi(Context context) {
        zzxb zzxbVar = new zzxb();
        zzxt zzxtVar = zzxt.zzJ;
        this.zzd = new Object();
        byte[] bArr = null;
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzj = zzxbVar;
        if (zzxtVar != null) {
            this.zze = zzxtVar;
        } else {
            zzxs zzxsVar = new zzxs(zzxtVar, bArr);
            zzxsVar.zzx((zzbl) zzxtVar);
            this.zze = new zzxt(zzxsVar, bArr);
        }
        this.zzh = zzd.zza;
        if (this.zze.zzU && context == null) {
            zzdt.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Nullable
    protected static String zzi(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    protected static int zzj(zzv zzvVar, @Nullable String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(zzvVar.zzd)) {
            return 4;
        }
        String strZzi = zzi(str);
        String strZzi2 = zzi(zzvVar.zzd);
        if (strZzi2 == null || strZzi == null) {
            return (z10 && strZzi2 == null) ? 1 : 0;
        }
        if (strZzi2.startsWith(strZzi) || strZzi.startsWith(strZzi2)) {
            return 3;
        }
        String str2 = zzep.zza;
        return strZzi2.split("-", 2)[0].equals(strZzi.split("-", 2)[0]) ? 2 : 0;
    }

    static /* synthetic */ int zzm(int i10, int i11) {
        if (i10 == 0 || i10 != i11) {
            return Integer.bitCount(i10 & i11);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ int zzn(com.google.android.gms.internal.ads.zzv r5, com.google.android.gms.internal.ads.zzgpe r6) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.size()
            if (r1 >= r2) goto L2a
            r2 = r0
        L9:
            java.util.List r3 = r5.zzc
            int r4 = r3.size()
            if (r2 >= r4) goto L27
            java.lang.Object r3 = r3.get(r2)
            com.google.android.gms.internal.ads.zzx r3 = (com.google.android.gms.internal.ads.zzx) r3
            java.lang.String r3 = r3.zzb
            java.lang.Object r4 = r6.get(r1)
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            goto L2d
        L24:
            int r2 = r2 + 1
            goto L9
        L27:
            int r1 = r1 + 1
            goto L2
        L2a:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzyi.zzn(com.google.android.gms.internal.ads.zzv, com.google.android.gms.internal.ads.zzgpe):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public final void zzl() {
        boolean z10;
        zzxx zzxxVar;
        synchronized (this.zzd) {
            try {
                z10 = false;
                if (this.zze.zzU && Build.VERSION.SDK_INT >= 32 && (zzxxVar = this.zzg) != null && zzxxVar.zza()) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            zzs();
        }
    }

    private static void zzv(zzwv zzwvVar, zzbl zzblVar, Map map) {
        for (int i10 = 0; i10 < zzwvVar.zzb; i10++) {
            if (((zzbh) zzblVar.zzH.get(zzwvVar.zza(i10))) != null) {
                throw null;
            }
        }
    }

    @Nullable
    private static final Pair zzw(int i10, zzyn zzynVar, int[][][] iArr, zzxz zzxzVar, Comparator comparator) {
        RandomAccess randomAccessZzj;
        boolean z10;
        zzyn zzynVar2 = zzynVar;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < 2) {
            if (i10 == zzynVar2.zza(i11)) {
                zzwv zzwvVarZzb = zzynVar2.zzb(i11);
                for (int i12 = 0; i12 < zzwvVarZzb.zzb; i12++) {
                    zzbg zzbgVarZza = zzwvVarZzb.zza(i12);
                    List listZza = zzxzVar.zza(i11, zzbgVarZza, iArr[i11][i12]);
                    int i13 = zzbgVarZza.zza;
                    boolean[] zArr = new boolean[i13];
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = i14 + 1;
                        zzya zzyaVar = (zzya) listZza.get(i14);
                        int iZza = zzyaVar.zza();
                        if (!zArr[i14] && iZza != 0) {
                            if (iZza == 1) {
                                randomAccessZzj = zzgpe.zzj(zzyaVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzyaVar);
                                for (int i16 = i15; i16 < i13; i16++) {
                                    zzya zzyaVar2 = (zzya) listZza.get(i16);
                                    if (zzyaVar2.zza() == 2 && zzyaVar.zzc(zzyaVar2)) {
                                        arrayList2.add(zzyaVar2);
                                        z10 = true;
                                        zArr[i16] = true;
                                    } else {
                                        z10 = true;
                                    }
                                }
                                randomAccessZzj = arrayList2;
                            }
                            arrayList.add(randomAccessZzj);
                        }
                        i14 = i15;
                    }
                }
            }
            i11++;
            zzynVar2 = zzynVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((zzya) list.get(i17)).zzc;
        }
        zzya zzyaVar3 = (zzya) list.get(0);
        return Pair.create(new zzyj(zzyaVar3.zzb, iArr2, 0), Integer.valueOf(zzyaVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzlo
    public final void zza(zzln zzlnVar) {
        synchronized (this.zzd) {
            boolean z10 = this.zze.zzY;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final void zzb() {
        zzxx zzxxVar;
        synchronized (this.zzd) {
            try {
                Thread thread = this.zzf;
                if (thread != null) {
                    zzgmd.zzi(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzxxVar = this.zzg) != null) {
            zzxxVar.zze();
            this.zzg = null;
        }
        super.zzb();
    }

    public final zzxt zzc() {
        zzxt zzxtVar;
        synchronized (this.zzd) {
            zzxtVar = this.zze;
        }
        return zzxtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final boolean zzd() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final void zze(zzd zzdVar) {
        if (this.zzh.equals(zzdVar)) {
            return;
        }
        this.zzh = zzdVar;
        zzl();
    }

    public final void zzf(zzxs zzxsVar) {
        boolean zEquals;
        zzxt zzxtVar = new zzxt(zzxsVar, null);
        synchronized (this.zzd) {
            zEquals = this.zze.equals(zzxtVar);
            this.zze = zzxtVar;
        }
        if (zEquals) {
            return;
        }
        if (zzxtVar.zzU && this.zza == null) {
            zzdt.zzc("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    @Nullable
    public final zzlo zzg() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzyo
    protected final Pair zzh(zzyn zzynVar, int[][][] iArr, final int[] iArr2, zzuu zzuuVar, zzbf zzbfVar) throws zzib {
        final zzxt zzxtVar;
        final boolean z10;
        final String str;
        final String languageTag;
        int i10;
        zzyk zzykVarZza;
        int i11;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Context context2;
        Context context3;
        int i12 = 1;
        synchronized (this.zzd) {
            this.zzf = Thread.currentThread();
            zzxtVar = this.zze;
        }
        if (this.zzi == null && (context3 = this.zza) != null) {
            this.zzi = Boolean.valueOf(zzep.zzN(context3));
        }
        if (zzxtVar.zzU && Build.VERSION.SDK_INT >= 32 && this.zzg == null) {
            this.zzg = new zzxx(this.zza, this, this.zzi);
        }
        int i13 = 2;
        zzyj[] zzyjVarArr = new zzyj[2];
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i15 >= 2) {
                z10 = false;
                break;
            }
            if (zzynVar.zza(i15) == 2 && zzynVar.zzb(i15).zzb > 0) {
                z10 = true;
                break;
            }
            i15++;
        }
        Pair pairZzw = zzw(1, zzynVar, iArr, new zzxz() { // from class: com.google.android.gms.internal.ads.zzxk
            @Override // com.google.android.gms.internal.ads.zzxz
            public final /* synthetic */ List zza(int i16, zzbg zzbgVar, int[] iArr3) {
                zzxk zzxkVar = this;
                final zzyi zzyiVar = zzxkVar.zza;
                final zzxt zzxtVar2 = zzxtVar;
                zzgme zzgmeVar = new zzgme() { // from class: com.google.android.gms.internal.ads.zzxn
                    @Override // com.google.android.gms.internal.ads.zzgme
                    public final /* synthetic */ boolean zza(Object obj) {
                        return zzyiVar.zzk(zzxtVar2, (zzv) obj);
                    }
                };
                int i17 = iArr2[i16];
                int i18 = zzgpe.zzd;
                zzgpb zzgpbVar = new zzgpb();
                int i19 = 0;
                while (i19 < zzbgVar.zza) {
                    zzgpbVar.zzf(new zzxf(i16, zzbgVar, i19, zzxtVar2, iArr3[i19], z10, zzgmeVar, i17));
                    i19++;
                    zzxkVar = this;
                }
                return zzgpbVar.zzi();
            }
        }, zzxg.zza);
        if (pairZzw != null) {
            zzyjVarArr[((Integer) pairZzw.second).intValue()] = (zzyj) pairZzw.first;
        }
        if (pairZzw == null) {
            str = null;
        } else {
            Object obj = pairZzw.first;
            str = ((zzyj) obj).zza.zza(((zzyj) obj).zzb[0]).zzd;
        }
        int i16 = zzxtVar.zzw.zzb;
        final Point pointZzP = (!zzxtVar.zzk || (context2 = this.zza) == null) ? null : zzep.zzP(context2);
        Pair pairZzw2 = zzw(2, zzynVar, iArr, new zzxz() { // from class: com.google.android.gms.internal.ads.zzxp
            /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
            @Override // com.google.android.gms.internal.ads.zzxz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final /* synthetic */ java.util.List zza(int r20, com.google.android.gms.internal.ads.zzbg r21, int[] r22) {
                /*
                    Method dump skipped, instruction units count: 212
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxp.zza(int, com.google.android.gms.internal.ads.zzbg, int[]):java.util.List");
            }
        }, zzxj.zza);
        int i17 = 4;
        Pair pairZzw3 = pairZzw2 == null ? zzw(4, zzynVar, iArr, new zzxz() { // from class: com.google.android.gms.internal.ads.zzxm
            @Override // com.google.android.gms.internal.ads.zzxz
            public final /* synthetic */ List zza(int i18, zzbg zzbgVar, int[] iArr3) {
                int i19 = zzyi.zzb;
                int i20 = zzgpe.zzd;
                zzgpb zzgpbVar = new zzgpb();
                for (int i21 = 0; i21 < zzbgVar.zza; i21++) {
                    zzgpbVar.zzf(new zzxq(i18, zzbgVar, i21, zzxtVar, iArr3[i21]));
                }
                return zzgpbVar.zzi();
            }
        }, zzxh.zza) : null;
        if (pairZzw3 != null) {
            zzyjVarArr[((Integer) pairZzw3.second).intValue()] = (zzyj) pairZzw3.first;
        } else if (pairZzw2 != null) {
            zzyjVarArr[((Integer) pairZzw2.second).intValue()] = (zzyj) pairZzw2.first;
        }
        if (!zzxtVar.zzB || (context = this.zza) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = null;
        } else {
            String str2 = zzep.zza;
            languageTag = locale.toLanguageTag();
        }
        int i18 = 3;
        Pair pairZzw4 = zzw(3, zzynVar, iArr, new zzxz() { // from class: com.google.android.gms.internal.ads.zzxl
            @Override // com.google.android.gms.internal.ads.zzxz
            public final /* synthetic */ List zza(int i19, zzbg zzbgVar, int[] iArr3) {
                int i20 = zzyi.zzb;
                int i21 = zzgpe.zzd;
                zzgpb zzgpbVar = new zzgpb();
                for (int i22 = 0; i22 < zzbgVar.zza; i22++) {
                    String str3 = languageTag;
                    int i23 = i22;
                    zzgpbVar.zzf(new zzxy(i19, zzbgVar, i23, zzxtVar, iArr3[i22], str, str3));
                }
                return zzgpbVar.zzi();
            }
        }, zzxi.zza);
        if (pairZzw4 != null) {
            zzyjVarArr[((Integer) pairZzw4.second).intValue()] = (zzyj) pairZzw4.first;
        }
        int i19 = 0;
        while (i19 < i13) {
            int iZza = zzynVar.zza(i19);
            if (iZza != i13 && iZza != i12 && iZza != i18 && iZza != i17) {
                zzwv zzwvVarZzb = zzynVar.zzb(i19);
                int[][] iArr3 = iArr[i19];
                int i20 = i14;
                int i21 = i20;
                zzbg zzbgVar = null;
                zzxr zzxrVar = null;
                while (i20 < zzwvVarZzb.zzb) {
                    zzbg zzbgVarZza = zzwvVarZzb.zza(i20);
                    int[] iArr4 = iArr3[i20];
                    zzxr zzxrVar2 = zzxrVar;
                    for (int i22 = i14; i22 < zzbgVarZza.zza; i22++) {
                        if (zzlp.zzaa(iArr4[i22], zzxtVar.zzV)) {
                            zzxr zzxrVar3 = new zzxr(zzbgVarZza.zza(i22), iArr4[i22]);
                            if (zzxrVar2 == null || zzxrVar3.compareTo(zzxrVar2) > 0) {
                                zzxrVar2 = zzxrVar3;
                                zzbgVar = zzbgVarZza;
                                i21 = i22;
                            }
                        }
                        i12 = 1;
                    }
                    i20 += i12;
                    zzxrVar = zzxrVar2;
                    i14 = 0;
                }
                zzyjVarArr[i19] = zzbgVar == null ? null : new zzyj(zzbgVar, new int[]{i21}, 0);
                i12 = 1;
            }
            i19 += i12;
            i13 = 2;
            i14 = 0;
            i18 = 3;
            i17 = 4;
        }
        HashMap map = new HashMap();
        int i23 = 2;
        for (int i24 = 0; i24 < 2; i24 += i12) {
            zzv(zzynVar.zzb(i24), zzxtVar, map);
        }
        zzv(zzynVar.zze(), zzxtVar, map);
        for (int i25 = 0; i25 < 2; i25 += i12) {
            if (((zzbh) map.get(Integer.valueOf(zzynVar.zza(i25)))) != null) {
                throw null;
            }
        }
        int i26 = 0;
        while (i26 < i23) {
            zzwv zzwvVarZzb2 = zzynVar.zzb(i26);
            if (zzxtVar.zzb(i26, zzwvVarZzb2)) {
                if (zzxtVar.zzc(i26, zzwvVarZzb2) != null) {
                    throw null;
                }
                zzyjVarArr[i26] = null;
            }
            i26++;
            i23 = 2;
        }
        int i27 = 0;
        for (int i28 = i23; i27 < i28; i28 = 2) {
            int iZza2 = zzynVar.zza(i27);
            if (zzxtVar.zza(i27) || zzxtVar.zzI.contains(Integer.valueOf(iZza2))) {
                zzyjVarArr[i27] = null;
                i11 = 1;
            } else {
                i11 = 1;
            }
            i27 += i11;
        }
        zzxb zzxbVar = this.zzj;
        zzza zzzaVarZzt = zzt();
        zzgpe zzgpeVarZzd = zzxc.zzd(zzyjVarArr);
        int i29 = 2;
        zzyk[] zzykVarArr = new zzyk[2];
        int i30 = 0;
        while (i30 < i29) {
            zzyj zzyjVar = zzyjVarArr[i30];
            if (zzyjVar != null) {
                int[] iArr5 = zzyjVar.zzb;
                int length = iArr5.length;
                if (length == 0) {
                    i10 = i30;
                    i30 = i10 + 1;
                    i29 = 2;
                } else {
                    if (length == 1) {
                        zzykVarZza = new zzyl(zzyjVar.zza, iArr5[0], 0, 0, null);
                        i10 = i30;
                    } else {
                        i10 = i30;
                        zzykVarZza = zzxbVar.zza(zzyjVar.zza, iArr5, 0, zzzaVarZzt, (zzgpe) zzgpeVarZzd.get(i30));
                    }
                    zzykVarArr[i10] = zzykVarZza;
                }
            } else {
                i10 = i30;
            }
            i30 = i10 + 1;
            i29 = 2;
        }
        zzlq[] zzlqVarArr = new zzlq[i29];
        for (int i31 = 0; i31 < i29; i31++) {
            zzlqVarArr[i31] = (zzxtVar.zza(i31) || zzxtVar.zzI.contains(Integer.valueOf(zzynVar.zza(i31))) || (zzynVar.zza(i31) != -2 && zzykVarArr[i31] == null)) ? null : zzlq.zza;
        }
        return Pair.create(zzlqVarArr, zzykVarArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    final /* synthetic */ boolean zzk(zzxt zzxtVar, zzv zzvVar) {
        zzxx zzxxVar;
        zzxx zzxxVar2;
        if (!zzxtVar.zzU) {
            return true;
        }
        Boolean bool = this.zzi;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        int i10 = zzvVar.zzG;
        byte b10 = -1;
        if (i10 == -1 || i10 <= 2) {
            return true;
        }
        String str = zzvVar.zzo;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        b10 = 2;
                    }
                    break;
                case 187078296:
                    if (str.equals("audio/ac3")) {
                        b10 = 0;
                    }
                    break;
                case 187078297:
                    if (str.equals(MimeTypes.AUDIO_AC4)) {
                        b10 = 3;
                    }
                    break;
                case 1504578661:
                    if (str.equals("audio/eac3")) {
                        b10 = 1;
                    }
                    break;
            }
            if ((b10 == 0 || b10 == 1 || b10 == 2 || b10 == 3) && (Build.VERSION.SDK_INT < 32 || (zzxxVar2 = this.zzg) == null || !zzxxVar2.zza())) {
                return true;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzxxVar = this.zzg) != null && zzxxVar.zza() && zzxxVar.zzb() && this.zzg.zzc()) {
            return this.zzg.zzd(this.zzh, zzvVar);
        }
        return false;
    }
}
