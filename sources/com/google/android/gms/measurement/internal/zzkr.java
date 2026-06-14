package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes6.dex */
final class zzkr implements zzor {
    private final /* synthetic */ zzjq zza;

    zzkr(zzjq zzjqVar) {
        this.zza = zzjqVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    public final void zza(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.zza.zzb(TtmlNode.TEXT_EMPHASIS_AUTO, str2, bundle);
        } else {
            this.zza.zza(TtmlNode.TEXT_EMPHASIS_AUTO, str2, bundle, str);
        }
    }
}
