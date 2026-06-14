package c8;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b {

    public interface a {
        c8.a getAllocation();

        @Nullable
        a next();
    }

    c8.a allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(c8.a aVar);

    void release(a aVar);

    void trim();
}
