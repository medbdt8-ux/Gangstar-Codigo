package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.a$a, reason: collision with other inner class name */
    public interface InterfaceC0156a {
        @Nullable
        a build();
    }

    public interface b {
        boolean write(@NonNull File file);
    }

    void clear();

    void delete(s.b bVar);

    @Nullable
    File get(s.b bVar);

    void put(s.b bVar, b bVar2);
}
