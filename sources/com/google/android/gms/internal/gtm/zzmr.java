package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class zzmr extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z10 = true;
        } else if (length == 2) {
            length = 2;
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        ArrayList arrayList = new ArrayList();
        if (length == 1) {
            arrayList.add(zzqwVarArr[0]);
        } else {
            String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
            String strZzd = zzju.zzd(zzqwVarArr[1]);
            boolean zEquals = strZzd.equals("");
            String[] strArrSplit = strZzk.split(strZzd, true != zEquals ? -1 : 0);
            for (int i10 = (zEquals && strArrSplit.length > 0 && strArrSplit[0].equals("")) ? 1 : 0; i10 < strArrSplit.length; i10++) {
                arrayList.add(new zzrh(strArrSplit[i10]));
            }
        }
        return new zzrd(arrayList);
    }
}
