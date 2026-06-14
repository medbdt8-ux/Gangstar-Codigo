package com.google.common.cache;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void recordEviction();

    void recordHits(int i10);

    void recordLoadException(long j10);

    void recordLoadSuccess(long j10);

    void recordMisses(int i10);

    e snapshot();
}
