package t;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f82562k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f82563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f82564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f82565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f82566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f82567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f82568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f82570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f82571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f82572j;

    private interface a {
        void add(Bitmap bitmap);

        void remove(Bitmap bitmap);
    }

    j(long j10, k kVar, Set set) {
        this.f82565c = j10;
        this.f82567e = j10;
        this.f82563a = kVar;
        this.f82564b = set;
        this.f82566d = new b();
    }

    private static void a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    private static Bitmap b(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f82562k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void c() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            d();
        }
    }

    private void d() {
        Log.v("LruBitmapPool", "Hits=" + this.f82569g + ", misses=" + this.f82570h + ", puts=" + this.f82571i + ", evictions=" + this.f82572j + ", currentSize=" + this.f82568f + ", maxSize=" + this.f82567e + "\nStrategy=" + this.f82563a);
    }

    private void e() {
        k(this.f82567e);
    }

    private static Set f() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static k g() {
        return new m();
    }

    private synchronized Bitmap h(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmap;
        try {
            a(config);
            bitmap = this.f82563a.get(i10, i11, config != null ? config : f82562k);
            if (bitmap == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f82563a.logBitmap(i10, i11, config));
                }
                this.f82570h++;
            } else {
                this.f82569g++;
                this.f82568f -= (long) this.f82563a.getSize(bitmap);
                this.f82566d.remove(bitmap);
                j(bitmap);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f82563a.logBitmap(i10, i11, config));
            }
            c();
        } catch (Throwable th) {
            throw th;
        }
        return bitmap;
    }

    private static void i(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void j(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        i(bitmap);
    }

    private synchronized void k(long j10) {
        while (this.f82568f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f82563a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        d();
                    }
                    this.f82568f = 0L;
                    return;
                }
                this.f82566d.remove(bitmapRemoveLast);
                this.f82568f -= (long) this.f82563a.getSize(bitmapRemoveLast);
                this.f82572j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f82563a.logBitmap(bitmapRemoveLast));
                }
                c();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // t.d
    public void clearMemory() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        k(0L);
    }

    public long evictionCount() {
        return this.f82572j;
    }

    @Override // t.d
    @NonNull
    public Bitmap get(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapH = h(i10, i11, config);
        if (bitmapH == null) {
            return b(i10, i11, config);
        }
        bitmapH.eraseColor(0);
        return bitmapH;
    }

    public long getCurrentSize() {
        return this.f82568f;
    }

    @Override // t.d
    @NonNull
    public Bitmap getDirty(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapH = h(i10, i11, config);
        return bitmapH == null ? b(i10, i11, config) : bitmapH;
    }

    @Override // t.d
    public long getMaxSize() {
        return this.f82567e;
    }

    public long hitCount() {
        return this.f82569g;
    }

    public long missCount() {
        return this.f82570h;
    }

    @Override // t.d
    public synchronized void put(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f82563a.getSize(bitmap) <= this.f82567e && this.f82564b.contains(bitmap.getConfig())) {
                int size = this.f82563a.getSize(bitmap);
                this.f82563a.put(bitmap);
                this.f82566d.add(bitmap);
                this.f82571i++;
                this.f82568f += (long) size;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f82563a.logBitmap(bitmap));
                }
                c();
                e();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f82563a.logBitmap(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f82564b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t.d
    public synchronized void setSizeMultiplier(float f10) {
        this.f82567e = Math.round(this.f82565c * f10);
        e();
    }

    @Override // t.d
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || i10 >= 20) {
            clearMemory();
        } else if (i10 >= 20 || i10 == 15) {
            k(getMaxSize() / 2);
        }
    }

    public j(long j10) {
        this(j10, g(), f());
    }

    public j(long j10, Set<Bitmap.Config> set) {
        this(j10, g(), set);
    }

    private static final class b implements a {
        b() {
        }

        @Override // t.j.a
        public void add(Bitmap bitmap) {
        }

        @Override // t.j.a
        public void remove(Bitmap bitmap) {
        }
    }
}
