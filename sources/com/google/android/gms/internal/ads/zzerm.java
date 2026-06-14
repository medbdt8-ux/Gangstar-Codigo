package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzerm implements zzglu {
    static final /* synthetic */ zzerm zza = new zzerm();

    private /* synthetic */ zzerm() {
    }

    @Override // com.google.android.gms.internal.ads.zzglu
    public final /* synthetic */ Object apply(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return new zzero(appSetIdInfo.getId(), appSetIdInfo.getScope());
    }
}
