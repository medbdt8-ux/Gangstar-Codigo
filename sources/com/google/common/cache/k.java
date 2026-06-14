package com.google.common.cache;

import com.google.common.cache.LocalCache;

/* JADX INFO: loaded from: classes6.dex */
interface k {
    long getAccessTime();

    int getHash();

    Object getKey();

    k getNext();

    k getNextInAccessQueue();

    k getNextInWriteQueue();

    k getPreviousInAccessQueue();

    k getPreviousInWriteQueue();

    LocalCache.s getValueReference();

    long getWriteTime();

    void setAccessTime(long j10);

    void setNextInAccessQueue(k kVar);

    void setNextInWriteQueue(k kVar);

    void setPreviousInAccessQueue(k kVar);

    void setPreviousInWriteQueue(k kVar);

    void setValueReference(LocalCache.s sVar);

    void setWriteTime(long j10);
}
