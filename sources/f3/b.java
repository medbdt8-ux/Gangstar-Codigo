package f3;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface b {

    public interface a {
        f3.a getAllocation();

        @Nullable
        a next();
    }

    f3.a allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(f3.a aVar);

    void release(a aVar);

    void trim();
}
