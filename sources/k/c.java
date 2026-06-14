package k;

import coil.memory.MemoryCache;
import coil.util.Collections;
import java.util.Set;
import kotlin.collections.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements MemoryCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f77359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f77360b;

    public c(@NotNull d dVar, @NotNull e eVar) {
        this.f77359a = dVar;
        this.f77360b = eVar;
    }

    @Override // coil.memory.MemoryCache
    public void clear() {
        this.f77359a.clearMemory();
        this.f77360b.clearMemory();
    }

    @Override // coil.memory.MemoryCache
    @Nullable
    public MemoryCache.Value get(@NotNull MemoryCache.Key key) {
        MemoryCache.Value value = this.f77359a.get(key);
        return value == null ? this.f77360b.get(key) : value;
    }

    @Override // coil.memory.MemoryCache
    @NotNull
    public Set<MemoryCache.Key> getKeys() {
        return s0.plus((Set) this.f77359a.getKeys(), (Iterable) this.f77360b.getKeys());
    }

    @Override // coil.memory.MemoryCache
    public int getMaxSize() {
        return this.f77359a.getMaxSize();
    }

    @Override // coil.memory.MemoryCache
    public int getSize() {
        return this.f77359a.getSize();
    }

    @Override // coil.memory.MemoryCache
    public boolean remove(@NotNull MemoryCache.Key key) {
        return this.f77359a.remove(key) || this.f77360b.remove(key);
    }

    @Override // coil.memory.MemoryCache
    public void set(@NotNull MemoryCache.Key key, @NotNull MemoryCache.Value value) {
        this.f77359a.set(MemoryCache.Key.copy$default(key, null, Collections.toImmutableMap(key.getExtras()), 1, null), value.getBitmap(), Collections.toImmutableMap(value.getExtras()));
    }

    @Override // coil.memory.MemoryCache
    public void trimMemory(int i10) {
        this.f77359a.trimMemory(i10);
        this.f77360b.trimMemory(i10);
    }
}
