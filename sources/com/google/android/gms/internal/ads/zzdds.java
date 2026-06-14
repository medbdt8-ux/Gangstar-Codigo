package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class zzdds extends zzdem implements zzbkp {
    public zzdds(Set set) {
        super(set);
    }

    @Override // com.google.android.gms.internal.ads.zzbkp
    public final synchronized void zzb(final String str, final String str2) {
        zzs(new zzdel() { // from class: com.google.android.gms.internal.ads.zzddr
            @Override // com.google.android.gms.internal.ads.zzdel
            public final /* synthetic */ void zza(Object obj) {
                ((AppEventListener) obj).onAppEvent(str, str2);
            }
        });
    }
}
