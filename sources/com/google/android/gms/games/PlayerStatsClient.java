package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.games.stats.PlayerStats;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public interface PlayerStatsClient {
    @NonNull
    Task<AnnotatedData<PlayerStats>> loadPlayerStats(boolean z10);
}
