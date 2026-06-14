package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzul extends zzuk<zzuw> {
    zzul() {
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final int zza(Map.Entry<?, ?> entry) {
        return ((zzuw) entry.getKey()).zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final zzuo<zzuw> zzb(Object obj) {
        return ((zzuv) obj).zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final zzuo<zzuw> zzc(Object obj) {
        return ((zzuv) obj).zzU();
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final Object zzd(zzuj zzujVar, zzwk zzwkVar, int i10) {
        return zzujVar.zzc(zzwkVar, i10);
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final <UT, UB> UB zze(zzww zzwwVar, Object obj, zzuj zzujVar, zzuo<zzuw> zzuoVar, UB ub2, zzxo<UT, UB> zzxoVar) throws IOException {
        Object objValueOf;
        Object objZze;
        zzux zzuxVar = (zzux) obj;
        zzuw zzuwVar = zzuxVar.zzd;
        int i10 = zzuwVar.zzb;
        zzye zzyeVar = zzuwVar.zzc;
        if (zzyeVar != zzye.zzn) {
            switch (zzyeVar.ordinal()) {
                case 0:
                    objValueOf = Double.valueOf(zzwwVar.zza());
                    break;
                case 1:
                    objValueOf = Float.valueOf(zzwwVar.zzb());
                    break;
                case 2:
                    objValueOf = Long.valueOf(zzwwVar.zzl());
                    break;
                case 3:
                    objValueOf = Long.valueOf(zzwwVar.zzo());
                    break;
                case 4:
                    objValueOf = Integer.valueOf(zzwwVar.zzg());
                    break;
                case 5:
                    objValueOf = Long.valueOf(zzwwVar.zzk());
                    break;
                case 6:
                    objValueOf = Integer.valueOf(zzwwVar.zzf());
                    break;
                case 7:
                    objValueOf = Boolean.valueOf(zzwwVar.zzS());
                    break;
                case 8:
                    objValueOf = zzwwVar.zzv();
                    break;
                case 9:
                    objValueOf = zzwwVar.zzr(zzuxVar.zzc.getClass(), zzujVar);
                    break;
                case 10:
                    objValueOf = zzwwVar.zzt(zzuxVar.zzc.getClass(), zzujVar);
                    break;
                case 11:
                    objValueOf = zzwwVar.zzq();
                    break;
                case 12:
                    objValueOf = Integer.valueOf(zzwwVar.zzj());
                    break;
                case 13:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 14:
                    objValueOf = Integer.valueOf(zzwwVar.zzh());
                    break;
                case 15:
                    objValueOf = Long.valueOf(zzwwVar.zzm());
                    break;
                case 16:
                    objValueOf = Integer.valueOf(zzwwVar.zzi());
                    break;
                case 17:
                    objValueOf = Long.valueOf(zzwwVar.zzn());
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iZzg = zzwwVar.zzg();
            zzvc<?> zzvcVar = zzuxVar.zzd.zza;
            if (zzyl.zzc(iZzg) == null) {
                return (UB) zzwz.zzD(i10, iZzg, ub2, zzxoVar);
            }
            objValueOf = Integer.valueOf(iZzg);
        }
        zzuxVar.zza();
        int iOrdinal = zzuxVar.zzd.zzc.ordinal();
        if ((iOrdinal == 9 || iOrdinal == 10) && (objZze = zzuoVar.zze(zzuxVar.zzd)) != null) {
            objValueOf = zzvi.zzg(objZze, objValueOf);
        }
        zzuoVar.zzi(zzuxVar.zzd, objValueOf);
        return ub2;
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final void zzf(Object obj) {
        ((zzuv) obj).zza.zzg();
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final void zzg(zzww zzwwVar, Object obj, zzuj zzujVar, zzuo<zzuw> zzuoVar) throws IOException {
        zzux zzuxVar = (zzux) obj;
        zzuoVar.zzi(zzuxVar.zzd, zzwwVar.zzt(zzuxVar.zzc.getClass(), zzujVar));
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final void zzh(zztd zztdVar, Object obj, zzuj zzujVar, zzuo<zzuw> zzuoVar) throws IOException {
        byte[] bArr;
        zzux zzuxVar = (zzux) obj;
        zzwk zzwkVarZzD = zzuxVar.zzc.zzao().zzD();
        int iZzd = zztdVar.zzd();
        if (iZzd == 0) {
            bArr = zzvi.zzc;
        } else {
            byte[] bArr2 = new byte[iZzd];
            zztdVar.zze(bArr2, 0, 0, iZzd);
            bArr = bArr2;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray()) {
            throw new IllegalArgumentException("Direct buffers not yet supported");
        }
        zzsn zzsnVar = new zzsn(byteBufferWrap, true);
        zzwt.zza().zzb(zzwkVarZzD.getClass()).zzh(zzwkVarZzD, zzsnVar, zzujVar);
        zzuoVar.zzi(zzuxVar.zzd, zzwkVarZzD);
        if (zzsnVar.zzc() != Integer.MAX_VALUE) {
            throw zzvk.zzb();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final boolean zzi(zzwk zzwkVar) {
        return zzwkVar instanceof zzuv;
    }

    @Override // com.google.android.gms.internal.gtm.zzuk
    final void zzj(zztp zztpVar, Map.Entry<?, ?> entry) throws IOException {
        zzuw zzuwVar = (zzuw) entry.getKey();
        zzye zzyeVar = zzye.zza;
        switch (zzuwVar.zzc.ordinal()) {
            case 0:
                zztpVar.zzf(zzuwVar.zzb, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                zztpVar.zzo(zzuwVar.zzb, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                zztpVar.zzt(zzuwVar.zzb, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                zztpVar.zzK(zzuwVar.zzb, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                zztpVar.zzr(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                zztpVar.zzm(zzuwVar.zzb, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                zztpVar.zzk(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                zztpVar.zzb(zzuwVar.zzb, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                zztpVar.zzG(zzuwVar.zzb, (String) entry.getValue());
                break;
            case 9:
                zztpVar.zzq(zzuwVar.zzb, entry.getValue(), zzwt.zza().zzb(entry.getValue().getClass()));
                break;
            case 10:
                zztpVar.zzv(zzuwVar.zzb, entry.getValue(), zzwt.zza().zzb(entry.getValue().getClass()));
                break;
            case 11:
                zztpVar.zzd(zzuwVar.zzb, (zztd) entry.getValue());
                break;
            case 12:
                zztpVar.zzI(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                zztpVar.zzr(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                zztpVar.zzx(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                zztpVar.zzz(zzuwVar.zzb, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                zztpVar.zzB(zzuwVar.zzb, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                zztpVar.zzD(zzuwVar.zzb, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
