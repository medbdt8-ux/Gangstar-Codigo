package com.google.android.gms.games;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.gms.internal.games_v2.zzad;
import com.google.android.gms.internal.games_v2.zzbr;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(19)
@zzad
public final class PlayGamesSdk {
    private PlayGamesSdk() {
    }

    @zzad
    public static void initialize(@NonNull Context context) {
        zzbr.zzc(context);
    }
}
