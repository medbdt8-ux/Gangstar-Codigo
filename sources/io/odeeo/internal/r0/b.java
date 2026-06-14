package io.odeeo.internal.r0;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    a allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(a aVar);

    void release(a[] aVarArr);

    void trim();
}
