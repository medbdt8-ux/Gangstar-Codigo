package k;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {
    @Override // k.e
    @Nullable
    public MemoryCache.Value get(@NotNull MemoryCache.Key key) {
        return null;
    }

    @Override // k.e
    @NotNull
    public Set<MemoryCache.Key> getKeys() {
        return s0.emptySet();
    }

    @Override // k.e
    public boolean remove(@NotNull MemoryCache.Key key) {
        return false;
    }

    @Override // k.e
    public void clearMemory() {
    }

    @Override // k.e
    public void trimMemory(int i10) {
    }

    @Override // k.e
    public void set(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map, int i10) {
    }
}
