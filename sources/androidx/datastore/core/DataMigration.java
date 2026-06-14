package androidx.datastore.core;

import jc.c;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface DataMigration<T> {
    @Nullable
    Object cleanUp(@NotNull c<? super m> cVar);

    @Nullable
    Object migrate(T t10, @NotNull c<? super T> cVar);

    @Nullable
    Object shouldMigrate(T t10, @NotNull c<? super Boolean> cVar);
}
