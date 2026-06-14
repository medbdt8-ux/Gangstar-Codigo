package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
class zzta extends zzsz {
    protected final byte[] zza;

    zzta(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zztd) || zzd() != ((zztd) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzta)) {
            return obj.equals(this);
        }
        zzta zztaVar = (zzta) obj;
        int iZzl = zzl();
        int iZzl2 = zztaVar.zzl();
        if (iZzl != 0 && iZzl2 != 0 && iZzl != iZzl2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zztaVar.zzd()) {
            int iZzd2 = zzd();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(iZzd);
            sb2.append(iZzd2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (iZzd > zztaVar.zzd()) {
            int iZzd3 = zztaVar.zzd();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: 0, ");
            sb3.append(iZzd);
            sb3.append(", ");
            sb3.append(iZzd3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zztaVar.zza;
        int iZzc = zzc() + iZzd;
        int iZzc2 = zzc();
        int iZzc3 = zztaVar.zzc();
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public byte zza(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    byte zzb(int i10) {
        return this.zza[i10];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    protected void zze(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.zza, 0, bArr, 0, i12);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    protected final int zzf(int i10, int i11, int i12) {
        return zzvi.zzd(i10, this.zza, zzc(), i12);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final zztd zzg(int i10, int i11) {
        int iZzk = zztd.zzk(0, i11, zzd());
        return iZzk == 0 ? zztd.zzb : new zzsx(this.zza, zzc(), iZzk);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    protected final String zzh(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    final void zzi(zzss zzssVar) throws IOException {
        ((zztl) zzssVar).zzc(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zztd
    public final boolean zzj() {
        int iZzc = zzc();
        return zzyd.zzf(this.zza, iZzc, zzd() + iZzc);
    }
}
