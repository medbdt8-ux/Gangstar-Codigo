package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;
import jc.c;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface Serializer<T> {
    T getDefaultValue();

    @Nullable
    Object readFrom(@NotNull InputStream inputStream, @NotNull c<? super T> cVar);

    @Nullable
    Object writeTo(T t10, @NotNull OutputStream outputStream, @NotNull c<? super m> cVar);
}
