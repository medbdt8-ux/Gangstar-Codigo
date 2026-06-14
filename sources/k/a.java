package k;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import coil.util.Bitmaps;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f77358a;

    public a(@NotNull e eVar) {
        this.f77358a = eVar;
    }

    @Override // k.d
    @Nullable
    public MemoryCache.Value get(@NotNull MemoryCache.Key key) {
        return null;
    }

    @Override // k.d
    @NotNull
    public Set<MemoryCache.Key> getKeys() {
        return s0.emptySet();
    }

    @Override // k.d
    public int getMaxSize() {
        return 0;
    }

    @Override // k.d
    public int getSize() {
        return 0;
    }

    @Override // k.d
    public boolean remove(@NotNull MemoryCache.Key key) {
        return false;
    }

    @Override // k.d
    public void set(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map) {
        this.f77358a.set(key, bitmap, map, Bitmaps.getAllocationByteCountCompat(bitmap));
    }

    @Override // k.d
    public void clearMemory() {
    }

    @Override // k.d
    public void trimMemory(int i10) {
    }
}
