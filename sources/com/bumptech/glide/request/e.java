package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    void begin();

    void clear();

    boolean isAnyResourceSet();

    boolean isCleared();

    boolean isComplete();

    boolean isEquivalentTo(e eVar);

    boolean isRunning();

    void pause();
}
