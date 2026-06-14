package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.common.util.concurrent.k0;
import com.singular.sdk.internal.Constants;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeqz implements zzeya {
    private final Context zza;
    private final zzgus zzb;

    zzeqz(zzgus zzgusVar, Context context) {
        this.zzb = zzgusVar;
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final k0 zza() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zznU)).booleanValue()) {
            return zzgui.zza(new zzera(null, false));
        }
        final ContentResolver contentResolver = this.zza.getContentResolver();
        return contentResolver == null ? zzgui.zza(new zzera(null, false)) : this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeqy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                ContentResolver contentResolver2 = contentResolver;
                return new zzera(Settings.Secure.getString(contentResolver2, Constants.AMAZON_ADVERTISING_ID), Settings.Secure.getInt(contentResolver2, Constants.AMAZON_LIMIT_AD_TRACKING, 0) == 1);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 61;
    }
}
