package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements g {
    @Override // com.bumptech.glide.request.g
    public abstract /* synthetic */ boolean onLoadFailed(@Nullable GlideException glideException, Object obj, g0.i iVar, boolean z10);

    public void onRequestStarted(Object obj) {
    }

    @Override // com.bumptech.glide.request.g
    public abstract /* synthetic */ boolean onResourceReady(Object obj, Object obj2, g0.i iVar, DataSource dataSource, boolean z10);

    public abstract boolean onResourceReady(Object obj, Object obj2, g0.i iVar, DataSource dataSource, boolean z10, boolean z11);
}
