package com.google.android.gms.internal.gtm;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzph {
    protected final zzpq zza;
    protected final zzpm zzb;
    protected final Clock zzc;

    @Nullable
    protected final zzgs zzd;
    private final int zze;

    @VisibleForTesting
    public zzph(int i10, zzpq zzpqVar, zzpm zzpmVar, @Nullable zzgs zzgsVar, Clock clock) {
        this.zza = (zzpq) Preconditions.checkNotNull(zzpqVar);
        Preconditions.checkNotNull(zzpqVar.zza());
        this.zze = i10;
        this.zzb = (zzpm) Preconditions.checkNotNull(zzpmVar);
        this.zzc = (Clock) Preconditions.checkNotNull(clock);
        this.zzd = zzgsVar;
    }

    protected abstract void zza(zzps zzpsVar);

    public final void zzb(int i10, int i11) {
        zzgs zzgsVar = this.zzd;
        if (zzgsVar != null && i11 == 0 && i10 == 3) {
            zzgsVar.zzd();
        }
        String strZzb = this.zza.zza().zzb();
        String str = i10 != 0 ? i10 != 1 ? i10 != 2 ? "Unknown reason" : "Server error" : "IOError" : "Resource not available";
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb).length() + 61 + str.length());
        sb2.append("Failed to fetch the container resource for the container \"");
        sb2.append(strZzb);
        sb2.append("\": ");
        sb2.append(str);
        zzhl.zzd(sb2.toString());
        zza(new zzps(Status.RESULT_INTERNAL_ERROR, i11, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(byte[] r11) {
        /*
            r10 = this;
            r0 = 0
            com.google.android.gms.internal.gtm.zzpm r1 = r10.zzb     // Catch: com.google.android.gms.internal.gtm.zzpf -> L8
            com.google.android.gms.internal.gtm.zzps r1 = r1.zza(r11)     // Catch: com.google.android.gms.internal.gtm.zzpf -> L8
            goto Le
        L8:
            java.lang.String r1 = "Resource data is corrupted"
            com.google.android.gms.internal.gtm.zzhl.zzc(r1)
            r1 = r0
        Le:
            com.google.android.gms.internal.gtm.zzgs r2 = r10.zzd
            if (r2 == 0) goto L19
            int r3 = r10.zze
            if (r3 != 0) goto L19
            r2.zze()
        L19:
            if (r1 == 0) goto L4a
            com.google.android.gms.common.api.Status r2 = r1.getStatus()
            com.google.android.gms.common.api.Status r3 = com.google.android.gms.common.api.Status.RESULT_SUCCESS
            if (r2 != r3) goto L4a
            com.google.android.gms.internal.gtm.zzpr r0 = r1.zzb()
            com.google.android.gms.internal.gtm.zzqg r7 = r0.zzc()
            com.google.android.gms.internal.gtm.zzpr r0 = new com.google.android.gms.internal.gtm.zzpr
            com.google.android.gms.internal.gtm.zzpq r2 = r10.zza
            com.google.android.gms.internal.gtm.zzpe r5 = r2.zza()
            com.google.android.gms.common.util.Clock r2 = r10.zzc
            long r8 = r2.currentTimeMillis()
            r4 = r0
            r6 = r11
            r4.<init>(r5, r6, r7, r8)
            com.google.android.gms.internal.gtm.zzqp r11 = r1.zzc()
            com.google.android.gms.internal.gtm.zzps r1 = new com.google.android.gms.internal.gtm.zzps
            int r2 = r10.zze
            r1.<init>(r3, r2, r0, r11)
            goto L53
        L4a:
            com.google.android.gms.internal.gtm.zzps r1 = new com.google.android.gms.internal.gtm.zzps
            com.google.android.gms.common.api.Status r11 = com.google.android.gms.common.api.Status.RESULT_INTERNAL_ERROR
            int r2 = r10.zze
            r1.<init>(r11, r2, r0, r0)
        L53:
            r10.zza(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzph.zzc(byte[]):void");
    }
}
