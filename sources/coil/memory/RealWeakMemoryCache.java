package coil.memory;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import coil.memory.MemoryCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k.e;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RealWeakMemoryCache implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5607c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f5608a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5609b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference f5611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map f5612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5613d;

        public b(int i10, @NotNull WeakReference<Bitmap> weakReference, @NotNull Map<String, ? extends Object> map, int i11) {
            this.f5610a = i10;
            this.f5611b = weakReference;
            this.f5612c = map;
            this.f5613d = i11;
        }

        @NotNull
        public final WeakReference<Bitmap> getBitmap() {
            return this.f5611b;
        }

        @NotNull
        public final Map<String, Object> getExtras() {
            return this.f5612c;
        }

        public final int getIdentityHashCode() {
            return this.f5610a;
        }

        public final int getSize() {
            return this.f5613d;
        }
    }

    private final void a() {
        int i10 = this.f5609b;
        this.f5609b = i10 + 1;
        if (i10 >= 10) {
            cleanUp$coil_base_release();
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getCache$coil_base_release$annotations() {
    }

    @VisibleForTesting
    public final void cleanUp$coil_base_release() {
        WeakReference<Bitmap> bitmap;
        this.f5609b = 0;
        Iterator it = this.f5608a.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                b bVar = (b) b0.firstOrNull((List) arrayList);
                if (((bVar == null || (bitmap = bVar.getBitmap()) == null) ? null : bitmap.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (((b) arrayList.get(i12)).getBitmap().get() == null) {
                        arrayList.remove(i12);
                        i10++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // k.e
    public synchronized void clearMemory() {
        this.f5609b = 0;
        this.f5608a.clear();
    }

    @Override // k.e
    @Nullable
    public synchronized MemoryCache.Value get(@NotNull MemoryCache.Key key) {
        try {
            ArrayList arrayList = (ArrayList) this.f5608a.get(key);
            MemoryCache.Value value = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                b bVar = (b) arrayList.get(i10);
                Bitmap bitmap = bVar.getBitmap().get();
                MemoryCache.Value value2 = bitmap != null ? new MemoryCache.Value(bitmap, bVar.getExtras()) : null;
                if (value2 != null) {
                    value = value2;
                    break;
                }
                i10++;
            }
            a();
            return value;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final LinkedHashMap<MemoryCache.Key, ArrayList<b>> getCache$coil_base_release() {
        return this.f5608a;
    }

    @Override // k.e
    @NotNull
    public synchronized Set<MemoryCache.Key> getKeys() {
        return b0.toSet(this.f5608a.keySet());
    }

    @Override // k.e
    public synchronized boolean remove(@NotNull MemoryCache.Key key) {
        return this.f5608a.remove(key) != null;
    }

    @Override // k.e
    public synchronized void set(@NotNull MemoryCache.Key key, @NotNull Bitmap bitmap, @NotNull Map<String, ? extends Object> map, int i10) {
        try {
            LinkedHashMap linkedHashMap = this.f5608a;
            Object arrayList = linkedHashMap.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            b bVar = new b(iIdentityHashCode, new WeakReference(bitmap), map, i10);
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    arrayList2.add(bVar);
                    break;
                }
                b bVar2 = (b) arrayList2.get(i11);
                if (i10 < bVar2.getSize()) {
                    i11++;
                } else if (bVar2.getIdentityHashCode() == iIdentityHashCode && bVar2.getBitmap().get() == bitmap) {
                    arrayList2.set(i11, bVar);
                } else {
                    arrayList2.add(i11, bVar);
                }
            }
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // k.e
    public synchronized void trimMemory(int i10) {
        if (i10 >= 10 && i10 != 20) {
            cleanUp$coil_base_release();
        }
    }
}
