package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzany implements zzanq {
    final /* synthetic */ zzaoa zza;
    private final zzef zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzany(zzaoa zzaoaVar, int i10) {
        Objects.requireNonNull(zzaoaVar);
        this.zza = zzaoaVar;
        this.zzb = new zzef(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzanq
    public final void zza(zzem zzemVar, zzadd zzaddVar, zzaoe zzaoeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzanq
    public final void zzb(zzeg zzegVar) {
        zzem zzemVar;
        int i10;
        zzem zzemVar2;
        int i11;
        zzef zzefVar;
        int i12;
        if (zzegVar.zzs() == 2) {
            zzaoa zzaoaVar = this.zza;
            zzem zzemVar3 = (zzem) zzaoaVar.zzg().get(0);
            if ((zzegVar.zzs() & 128) != 0) {
                zzegVar.zzk(1);
                int iZzt = zzegVar.zzt();
                int i13 = 3;
                zzegVar.zzk(3);
                zzef zzefVar2 = this.zzb;
                zzegVar.zzl(zzefVar2, 2);
                zzefVar2.zzh(3);
                int i14 = 13;
                zzaoaVar.zzp(zzefVar2.zzj(13));
                zzegVar.zzl(zzefVar2, 2);
                int i15 = 4;
                zzefVar2.zzh(4);
                int i16 = 12;
                zzegVar.zzk(zzefVar2.zzj(12));
                SparseArray sparseArray = this.zzc;
                sparseArray.clear();
                SparseIntArray sparseIntArray = this.zzd;
                sparseIntArray.clear();
                int iZzd = zzegVar.zzd();
                while (iZzd > 0) {
                    int i17 = 5;
                    zzegVar.zzl(zzefVar2, 5);
                    int iZzj = zzefVar2.zzj(8);
                    zzefVar2.zzh(i13);
                    int iZzj2 = zzefVar2.zzj(i14);
                    zzefVar2.zzh(i15);
                    int iZzj3 = zzefVar2.zzj(i16);
                    int iZzg = zzegVar.zzg();
                    int i18 = iZzg + iZzj3;
                    String str = null;
                    ArrayList arrayList = null;
                    int i19 = -1;
                    int iZzs = 0;
                    while (zzegVar.zzg() < i18) {
                        int iZzs2 = zzegVar.zzs();
                        int iZzg2 = zzegVar.zzg() + zzegVar.zzs();
                        if (iZzg2 > i18) {
                            break;
                        }
                        if (iZzs2 == i17) {
                            long jZzz = zzegVar.zzz();
                            if (jZzz != 1094921523) {
                                if (jZzz != 1161904947) {
                                    if (jZzz != 1094921524) {
                                        if (jZzz == 1212503619) {
                                            i12 = 36;
                                            i19 = i12;
                                        }
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                    }
                                    zzemVar2 = zzemVar3;
                                    i11 = iZzt;
                                    zzefVar = zzefVar2;
                                    i19 = 172;
                                }
                                zzemVar2 = zzemVar3;
                                i11 = iZzt;
                                zzefVar = zzefVar2;
                                i19 = 135;
                            }
                            zzemVar2 = zzemVar3;
                            i11 = iZzt;
                            zzefVar = zzefVar2;
                            i19 = 129;
                        } else {
                            if (iZzs2 != 106) {
                                if (iZzs2 != 122) {
                                    if (iZzs2 == 127) {
                                        int iZzs3 = zzegVar.zzs();
                                        if (iZzs3 != 21) {
                                            if (iZzs3 == 14) {
                                                i12 = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
                                            } else {
                                                if (iZzs3 == 33) {
                                                    i12 = 139;
                                                }
                                                zzemVar2 = zzemVar3;
                                                i11 = iZzt;
                                                zzefVar = zzefVar2;
                                            }
                                            i19 = i12;
                                            zzemVar2 = zzemVar3;
                                            i11 = iZzt;
                                            zzefVar = zzefVar2;
                                        }
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                        i19 = 172;
                                    } else if (iZzs2 == 123) {
                                        i12 = 138;
                                        i19 = i12;
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                    } else if (iZzs2 == 10) {
                                        String strTrim = zzegVar.zzK(3, StandardCharsets.UTF_8).trim();
                                        iZzs = zzegVar.zzs();
                                        str = strTrim;
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                    } else if (iZzs2 == 89) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (zzegVar.zzg() < iZzg2) {
                                            zzef zzefVar3 = zzefVar2;
                                            String strTrim2 = zzegVar.zzK(3, StandardCharsets.UTF_8).trim();
                                            int iZzs4 = zzegVar.zzs();
                                            zzem zzemVar4 = zzemVar3;
                                            byte[] bArr = new byte[4];
                                            zzegVar.zzm(bArr, 0, 4);
                                            arrayList2.add(new zzaob(strTrim2, iZzs4, bArr));
                                            zzemVar3 = zzemVar4;
                                            zzefVar2 = zzefVar3;
                                            iZzt = iZzt;
                                        }
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                        arrayList = arrayList2;
                                        i19 = 89;
                                    } else {
                                        zzemVar2 = zzemVar3;
                                        i11 = iZzt;
                                        zzefVar = zzefVar2;
                                        if (iZzs2 == 111) {
                                            i19 = 257;
                                        }
                                    }
                                }
                                zzemVar2 = zzemVar3;
                                i11 = iZzt;
                                zzefVar = zzefVar2;
                                i19 = 135;
                            }
                            zzemVar2 = zzemVar3;
                            i11 = iZzt;
                            zzefVar = zzefVar2;
                            i19 = 129;
                        }
                        zzegVar.zzk(iZzg2 - zzegVar.zzg());
                        zzemVar3 = zzemVar2;
                        zzefVar2 = zzefVar;
                        iZzt = i11;
                        i17 = 5;
                    }
                    zzem zzemVar5 = zzemVar3;
                    int i20 = iZzt;
                    zzef zzefVar4 = zzefVar2;
                    zzegVar.zzh(i18);
                    zzaoc zzaocVar = new zzaoc(i19, str, iZzs, arrayList, Arrays.copyOfRange(zzegVar.zzi(), iZzg, i18));
                    if (iZzj == 6 || iZzj == 5) {
                        iZzj = zzaocVar.zza;
                    }
                    iZzd -= iZzj3 + 5;
                    if (!zzaoaVar.zzj().get(iZzj2)) {
                        zzaof zzaofVarZzb = zzaoaVar.zzh().zzb(iZzj, zzaocVar);
                        sparseIntArray.put(iZzj2, iZzj2);
                        sparseArray.put(iZzj2, zzaofVarZzb);
                    }
                    i15 = 4;
                    zzemVar3 = zzemVar5;
                    zzefVar2 = zzefVar4;
                    iZzt = i20;
                    i13 = 3;
                    i14 = 13;
                    i16 = 12;
                }
                zzem zzemVar6 = zzemVar3;
                int i21 = iZzt;
                int size = sparseIntArray.size();
                int i22 = 0;
                while (i22 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i22);
                    int iValueAt = sparseIntArray.valueAt(i22);
                    zzaoaVar.zzj().put(iKeyAt, true);
                    zzaoaVar.zzk().put(iValueAt, true);
                    zzaof zzaofVar = (zzaof) sparseArray.valueAt(i22);
                    if (zzaofVar != null) {
                        i10 = i21;
                        zzemVar = zzemVar6;
                        zzaofVar.zza(zzemVar, zzaoaVar.zzl(), new zzaoe(i10, iKeyAt, 8192));
                        zzaoaVar.zzi().put(iValueAt, zzaofVar);
                    } else {
                        zzemVar = zzemVar6;
                        i10 = i21;
                    }
                    i22++;
                    zzemVar6 = zzemVar;
                    i21 = i10;
                }
                zzaoaVar.zzi().remove(this.zze);
                zzaoaVar.zzn(0);
                if (zzaoaVar.zzm() == 0) {
                    zzaoaVar.zzl().zzv();
                    zzaoaVar.zzo(true);
                }
            }
        }
    }
}
