package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public interface d extends Future, g0.i {
    @Override // g0.i
    @Nullable
    /* synthetic */ e getRequest();

    @Override // g0.i
    /* synthetic */ void getSize(@NonNull g0.h hVar);

    @Override // g0.i, com.bumptech.glide.manager.m
    /* synthetic */ void onDestroy();

    @Override // g0.i
    /* synthetic */ void onLoadCleared(@Nullable Drawable drawable);

    @Override // g0.i
    /* synthetic */ void onLoadFailed(@Nullable Drawable drawable);

    @Override // g0.i
    /* synthetic */ void onLoadStarted(@Nullable Drawable drawable);

    @Override // g0.i
    /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar);

    @Override // g0.i, com.bumptech.glide.manager.m
    /* synthetic */ void onStart();

    @Override // g0.i, com.bumptech.glide.manager.m
    /* synthetic */ void onStop();

    @Override // g0.i
    /* synthetic */ void removeCallback(@NonNull g0.h hVar);

    @Override // g0.i
    /* synthetic */ void setRequest(@Nullable e eVar);
}
