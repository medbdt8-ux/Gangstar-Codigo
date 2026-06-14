package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;

/* JADX INFO: loaded from: classes.dex */
public interface g {
    boolean onLoadFailed(@Nullable GlideException glideException, Object obj, g0.i iVar, boolean z10);

    boolean onResourceReady(Object obj, Object obj2, g0.i iVar, DataSource dataSource, boolean z10);
}
