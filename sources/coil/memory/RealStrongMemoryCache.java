package coil.memory;

import android.graphics.Bitmap;
import androidx.collection.LruCache;
import coil.memory.MemoryCache;
import coil.util.Bitmaps;
import java.util.Map;
import java.util.Set;
import k.d;
import k.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RealStrongMemoryCache implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f5601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5602b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f5603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f5604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5605c;

        public a(@NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map, int i10) {
            this.f5603a = bitmap;
            this.f5604b = map;
            this.f5605c = i10;
        }

        @NotNull
        public final Bitmap getBitmap() {
            return this.f5603a;
        }

        @NotNull
        public final Map<String, Object> getExtras() {
            return this.f5604b;
        }

        public final int getSize() {
            return this.f5605c;
        }
    }

    public static final class b extends LruCache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RealStrongMemoryCache f5606a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, RealStrongMemoryCache realStrongMemoryCache) {
            super(i10);
            this.f5606a = realStrongMemoryCache;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.collection.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, MemoryCache.Key key, a aVar, a aVar2) {
            this.f5606a.f5601a.set(key, aVar.getBitmap(), aVar.getExtras(), aVar.getSize());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.collection.LruCache
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(MemoryCache.Key key, a aVar) {
            return aVar.getSize();
        }
    }

    public RealStrongMemoryCache(int i10, @NotNull e eVar) {
        this.f5601a = eVar;
        this.f5602b = new b(i10, this);
    }

    @Override // k.d
    public void clearMemory() {
        this.f5602b.evictAll();
    }

    @Override // k.d
    @Nullable
    public MemoryCache.Value get(@NotNull MemoryCache.Key key) {
        a aVar = (a) this.f5602b.get(key);
        if (aVar != null) {
            return new MemoryCache.Value(aVar.getBitmap(), aVar.getExtras());
        }
        return null;
    }

    @Override // k.d
    @NotNull
    public Set<MemoryCache.Key> getKeys() {
        return this.f5602b.snapshot().keySet();
    }

    @Override // k.d
    public int getMaxSize() {
        return this.f5602b.maxSize();
    }

    @Override // k.d
    public int getSize() {
        return this.f5602b.size();
    }

    @Override // k.d
    public boolean remove(@NotNull MemoryCache.Key key) {
        return this.f5602b.remove(key) != null;
    }

    @Override // k.d
    public void set(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map) {
        int allocationByteCountCompat = Bitmaps.getAllocationByteCountCompat(bitmap);
        if (allocationByteCountCompat <= getMaxSize()) {
            this.f5602b.put(key, new a(bitmap, map, allocationByteCountCompat));
        } else {
            this.f5602b.remove(key);
            this.f5601a.set(key, bitmap, map, allocationByteCountCompat);
        }
    }

    @Override // k.d
    public void trimMemory(int i10) {
        if (i10 >= 40) {
            clearMemory();
        } else {
            if (10 > i10 || i10 >= 20) {
                return;
            }
            this.f5602b.trimToSize(getSize() / 2);
        }
    }
}
