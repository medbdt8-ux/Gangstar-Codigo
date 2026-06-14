package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public interface a {
        @NonNull
        e build(@NonNull Object obj);

        @NonNull
        Class<Object> getDataClass();
    }

    void cleanup();

    @NonNull
    Object rewindAndGet() throws IOException;
}
