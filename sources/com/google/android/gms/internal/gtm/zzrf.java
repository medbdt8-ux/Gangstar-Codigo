package com.google.android.gms.internal.gtm;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzrf extends zzqw<String> {
    private final String zzb;
    private final List<zzqw<?>> zzc;

    public zzrf(String str, List<zzqw<?>> list) {
        Preconditions.checkNotNull(str, "Instruction name must be a string.");
        Preconditions.checkNotNull(list);
        this.zzb = str;
        this.zzc = list;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    /* JADX INFO: renamed from: toString, reason: merged with bridge method [inline-methods] */
    public final String zzc() {
        String str = this.zzb;
        String string = this.zzc.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(string).length());
        sb2.append(ProxyConfig.MATCH_ALL_SCHEMES);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(string);
        return sb2.toString();
    }

    public final String zzi() {
        return this.zzb;
    }

    public final List<zzqw<?>> zzj() {
        return this.zzc;
    }
}
