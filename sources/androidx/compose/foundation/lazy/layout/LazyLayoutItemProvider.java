package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Stable;
import java.util.Map;
import kotlin.collections.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalFoundationApi
public interface LazyLayoutItemProvider {
    @Composable
    void Item(int i10, @Nullable Composer composer, int i11);

    @Nullable
    default Object getContentType(int i10) {
        return null;
    }

    int getItemCount();

    @NotNull
    default Object getKey(int i10) {
        return Lazy_androidKt.getDefaultLazyLayoutKey(i10);
    }

    @NotNull
    default Map<Object, Integer> getKeyToIndexMap() {
        return o0.emptyMap();
    }
}
