package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface zzgb extends zzj {
    long zzb(zzgf zzgfVar) throws IOException;

    @Nullable
    Uri zzc();

    void zzd() throws IOException;

    void zze(zzgz zzgzVar);

    default Map zzj() {
        return Collections.emptyMap();
    }
}
