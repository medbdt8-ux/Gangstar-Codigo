package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzvp implements zzzj, zzuj {
    final /* synthetic */ zzvy zza;
    private final long zzb;
    private final Uri zzc;
    private final zzgy zzd;
    private final zzvn zze;
    private final zzadd zzf;
    private final zzdf zzg;
    private final zzaea zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private long zzk;
    private zzgf zzl;

    @Nullable
    private zzaem zzm;
    private boolean zzn;

    public zzvp(zzvy zzvyVar, Uri uri, zzgb zzgbVar, zzvn zzvnVar, zzadd zzaddVar, zzdf zzdfVar) {
        Objects.requireNonNull(zzvyVar);
        this.zza = zzvyVar;
        this.zzc = uri;
        this.zzd = new zzgy(zzgbVar);
        this.zze = zzvnVar;
        this.zzf = zzaddVar;
        this.zzg = zzdfVar;
        this.zzh = new zzaea();
        this.zzj = true;
        this.zzb = zzul.zza();
        this.zzl = zzi(0L);
    }

    private final zzgf zzi(long j10) {
        zzge zzgeVar = new zzge();
        zzgeVar.zza(this.zzc);
        zzgeVar.zzc(j10);
        zzgeVar.zzd(6);
        zzgeVar.zzb(zzvy.zzb);
        return zzgeVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final void zza(zzeg zzegVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(this.zza.zzI(true), this.zzk);
        int iZzd = zzegVar.zzd();
        zzaem zzaemVar = this.zzm;
        zzaemVar.getClass();
        zzaemVar.zzz(zzegVar, iZzd);
        zzaemVar.zzx(jMax, 1, iZzd, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzzj
    public final void zzb() {
        this.zzi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[LOOP:0: B:3:0x0002->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e4 A[EDGE_INSN: B:124:0x01e4->B:87:0x01e4 BREAK  A[LOOP:1: B:74:0x01ab->B:127:0x01ab], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0159 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0195 A[Catch: all -> 0x0041, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #2 {all -> 0x0041, blocks: (B:6:0x0009, B:16:0x003a, B:20:0x0044, B:23:0x005c, B:24:0x0062, B:32:0x009d, B:34:0x00a8, B:36:0x00b4, B:38:0x00be, B:40:0x00ca, B:42:0x00d4, B:44:0x00e0, B:46:0x00ea, B:48:0x00fc, B:50:0x0106, B:51:0x010c, B:59:0x0145, B:60:0x014c, B:62:0x0159, B:64:0x0162, B:66:0x017d, B:68:0x0195, B:69:0x0198, B:71:0x019c, B:54:0x0116, B:57:0x0136, B:28:0x006e, B:31:0x008f), top: B:110:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e8  */
    @Override // com.google.android.gms.internal.ads.zzzj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvp.zzc():void");
    }

    final /* synthetic */ void zzd(long j10, long j11) {
        this.zzh.zza = j10;
        this.zzk = j11;
        this.zzj = true;
        this.zzn = false;
    }

    final /* synthetic */ long zze() {
        return this.zzb;
    }

    final /* synthetic */ zzgy zzf() {
        return this.zzd;
    }

    final /* synthetic */ long zzg() {
        return this.zzk;
    }

    final /* synthetic */ zzgf zzh() {
        return this.zzl;
    }
}
