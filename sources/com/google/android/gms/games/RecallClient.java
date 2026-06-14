package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.games_v2.zzad;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
@zzad
public interface RecallClient {
    @NonNull
    @zzad
    Task<RecallAccess> requestRecallAccess();
}
