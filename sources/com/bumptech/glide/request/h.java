package com.bumptech.glide.request;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: classes.dex */
public interface h {
    Object getLock();

    void onLoadFailed(GlideException glideException);

    void onResourceReady(s sVar, DataSource dataSource, boolean z10);
}
