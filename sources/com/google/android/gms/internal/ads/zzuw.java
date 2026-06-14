package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface zzuw {
    default void zzA(zzak zzakVar) {
    }

    void zzD(zzus zzusVar);

    zzus zzG(zzuu zzuuVar, zzyv zzyvVar, long j10);

    @Nullable
    default zzbf zzH() {
        return null;
    }

    default boolean zzI() {
        return true;
    }

    zzak zzJ();

    void zzl(Handler handler, zzvf zzvfVar);

    void zzm(zzvf zzvfVar);

    void zzn(Handler handler, zzrv zzrvVar);

    void zzo(zzrv zzrvVar);

    void zzp(zzuv zzuvVar, @Nullable zzgz zzgzVar, zzpc zzpcVar);

    void zzq(zzuv zzuvVar);

    void zzr(zzuv zzuvVar);

    void zzs(zzuv zzuvVar);

    void zzt() throws IOException;
}
