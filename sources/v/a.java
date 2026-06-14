package v;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C1122a f82763j = new C1122a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final long f82764k = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f82765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u.b f82766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f82767c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1122a f82768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f82769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f82770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f82771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f82772i;

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    static class C1122a {
        C1122a() {
        }

        long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    private static final class b implements s.b {
        b() {
        }

        @Override // s.b
        public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(t.d dVar, u.b bVar, c cVar) {
        this(dVar, bVar, cVar, f82763j, new Handler(Looper.getMainLooper()));
    }

    private long b() {
        return this.f82766b.getMaxSize() - this.f82766b.getCurrentSize();
    }

    private long c() {
        long j10 = this.f82771h;
        this.f82771h = Math.min(4 * j10, f82764k);
        return j10;
    }

    private boolean d(long j10) {
        return this.f82768e.a() - j10 >= 32;
    }

    boolean a() {
        Bitmap bitmapCreateBitmap;
        long jA = this.f82768e.a();
        while (!this.f82767c.isEmpty() && !d(jA)) {
            d dVarRemove = this.f82767c.remove();
            if (this.f82769f.contains(dVarRemove)) {
                bitmapCreateBitmap = Bitmap.createBitmap(dVarRemove.d(), dVarRemove.b(), dVarRemove.a());
            } else {
                this.f82769f.add(dVarRemove);
                bitmapCreateBitmap = this.f82765a.getDirty(dVarRemove.d(), dVarRemove.b(), dVarRemove.a());
            }
            int bitmapByteSize = Util.getBitmapByteSize(bitmapCreateBitmap);
            if (b() >= bitmapByteSize) {
                this.f82766b.put(new b(), BitmapResource.obtain(bitmapCreateBitmap, this.f82765a));
            } else {
                this.f82765a.put(bitmapCreateBitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                Log.d("PreFillRunner", "allocated [" + dVarRemove.d() + "x" + dVarRemove.b() + "] " + dVarRemove.a() + " size: " + bitmapByteSize);
            }
        }
        return (this.f82772i || this.f82767c.isEmpty()) ? false : true;
    }

    public void cancel() {
        this.f82772i = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f82770g.postDelayed(this, c());
        }
    }

    a(t.d dVar, u.b bVar, c cVar, C1122a c1122a, Handler handler) {
        this.f82769f = new HashSet();
        this.f82771h = 40L;
        this.f82765a = dVar;
        this.f82766b = bVar;
        this.f82767c = cVar;
        this.f82768e = c1122a;
        this.f82770g = handler;
    }
}
