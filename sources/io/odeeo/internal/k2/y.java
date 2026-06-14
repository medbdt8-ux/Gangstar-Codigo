package io.odeeo.internal.k2;

import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class y {
    @NotNull
    public static final <T> LiveData<T> throttle(@NotNull LiveData<T> liveData, long j10) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return new x(liveData, j10, null, 4, null);
    }

    public static /* synthetic */ LiveData throttle$default(LiveData liveData, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 2000;
        }
        return throttle(liveData, j10);
    }
}
