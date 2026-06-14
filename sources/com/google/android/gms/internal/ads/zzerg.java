package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzerg implements zzglu {
    static final /* synthetic */ zzerg zza = new zzerg();

    private /* synthetic */ zzerg() {
    }

    @Override // com.google.android.gms.internal.ads.zzglu
    public final /* synthetic */ Object apply(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        if (true == arrayList.isEmpty()) {
            arrayList = null;
        }
        return new zzeri(arrayList);
    }
}
