package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalFoundationApi
public final class LazyLayoutPrefetchState {

    @NotNull
    private final MutableState prefetcher$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    public interface PrefetchHandle {
        void cancel();
    }

    public interface Prefetcher {
        @NotNull
        /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
        PrefetchHandle mo672schedulePrefetch0kLqBqw(int i10, long j10);
    }

    @Nullable
    public final Prefetcher getPrefetcher$foundation_release() {
        return (Prefetcher) this.prefetcher$delegate.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
    public final PrefetchHandle m671schedulePrefetch0kLqBqw(int i10, long j10) {
        PrefetchHandle prefetchHandleMo672schedulePrefetch0kLqBqw;
        Prefetcher prefetcher$foundation_release = getPrefetcher$foundation_release();
        return (prefetcher$foundation_release == null || (prefetchHandleMo672schedulePrefetch0kLqBqw = prefetcher$foundation_release.mo672schedulePrefetch0kLqBqw(i10, j10)) == null) ? DummyHandle.INSTANCE : prefetchHandleMo672schedulePrefetch0kLqBqw;
    }

    public final void setPrefetcher$foundation_release(@Nullable Prefetcher prefetcher) {
        this.prefetcher$delegate.setValue(prefetcher);
    }
}
