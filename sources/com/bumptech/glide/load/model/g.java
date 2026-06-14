package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Preconditions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s.b f10909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f10910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d f10911c;

        public a(@NonNull s.b bVar, @NonNull com.bumptech.glide.load.data.d dVar) {
            this(bVar, Collections.emptyList(), dVar);
        }

        public a(@NonNull s.b bVar, @NonNull List<s.b> list, @NonNull com.bumptech.glide.load.data.d dVar) {
            this.f10909a = (s.b) Preconditions.checkNotNull(bVar);
            this.f10910b = (List) Preconditions.checkNotNull(list);
            this.f10911c = (com.bumptech.glide.load.data.d) Preconditions.checkNotNull(dVar);
        }
    }

    @Nullable
    a buildLoadData(@NonNull Object obj, int i10, int i11, @NonNull s.d dVar);

    boolean handles(@NonNull Object obj);
}
