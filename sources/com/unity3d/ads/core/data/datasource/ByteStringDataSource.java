package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import jc.c;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface ByteStringDataSource {
    @Nullable
    Object get(@NotNull c<? super ByteStringStoreOuterClass.ByteStringStore> cVar);

    @Nullable
    Object set(@NotNull ByteString byteString, @NotNull c<? super m> cVar);
}
