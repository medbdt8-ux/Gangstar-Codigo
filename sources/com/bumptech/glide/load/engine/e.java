package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes.dex */
interface e {

    public interface a {
        void onDataFetcherFailed(s.b bVar, Exception exc, com.bumptech.glide.load.data.d dVar, DataSource dataSource);

        void onDataFetcherReady(s.b bVar, @Nullable Object obj, com.bumptech.glide.load.data.d dVar, DataSource dataSource, s.b bVar2);

        void reschedule();
    }

    void cancel();

    boolean startNext();
}
