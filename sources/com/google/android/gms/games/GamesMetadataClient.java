package com.google.android.gms.games;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public interface GamesMetadataClient {
    @NonNull
    Task<Game> getCurrentGame();

    @NonNull
    Task<AnnotatedData<Game>> loadGame();
}
