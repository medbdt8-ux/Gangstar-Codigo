package com.google.android.gms.games;

import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes5.dex */
public class zzo extends DataBufferRef {
    public zzo(DataHolder dataHolder, int i10) {
        super(dataHolder, i10);
    }

    protected final String zzj(String str, String str2) {
        if (!hasColumn(str) || hasNull(str)) {
            return null;
        }
        return getString(str);
    }

    protected final int zzq(String str, int i10) {
        return (!hasColumn(str) || hasNull(str)) ? i10 : getInteger(str);
    }
}
