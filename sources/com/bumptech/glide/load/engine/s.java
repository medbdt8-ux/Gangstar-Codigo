package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface s {
    @NonNull
    Object get();

    @NonNull
    Class<Object> getResourceClass();

    int getSize();

    void recycle();
}
