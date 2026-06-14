package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.widget.MediaController;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.collection.ScatterMapKt;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import io.odeeo.internal.o2.e;
import io.odeeo.internal.o2.f;
import io.odeeo.internal.o2.g;
import io.odeeo.internal.o2.i;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f81625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f81626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f81627c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f81628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f81629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap f81630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GifInfoHandle f81631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentLinkedQueue f81632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f81633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuffColorFilter f81634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f81635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f81636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f81637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final pl.droidsonroids.gif.c f81638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f81639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ScheduledFuture f81640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f81641r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f81642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public io.odeeo.internal.p2.b f81643t;

    /* JADX INFO: renamed from: pl.droidsonroids.gif.a$a, reason: collision with other inner class name */
    public class C1109a extends i {
        public C1109a(a aVar) {
            super(aVar);
        }

        @Override // io.odeeo.internal.o2.i
        public void doWork() {
            if (a.this.f81631h.s()) {
                a.this.start();
            }
        }
    }

    public class b extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f81645b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, int i10) {
            super(aVar);
            this.f81645b = i10;
        }

        @Override // io.odeeo.internal.o2.i
        public void doWork() {
            a aVar = a.this;
            aVar.f81631h.b(this.f81645b, aVar.f81630g);
            this.f73628a.f81637n.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public class c extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f81647b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar, int i10) {
            super(aVar);
            this.f81647b = i10;
        }

        @Override // io.odeeo.internal.o2.i
        public void doWork() {
            a aVar = a.this;
            aVar.f81631h.a(this.f81647b, aVar.f81630g);
            a.this.f81637n.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public a(@NonNull Resources resources, @DrawableRes @RawRes int i10) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i10));
        float fA = f.a(resources, i10);
        this.f81642s = (int) (this.f81631h.g() * fA);
        this.f81641r = (int) (this.f81631h.n() * fA);
    }

    @Nullable
    public static a createFromResource(@NonNull Resources resources, @DrawableRes @RawRes int i10) {
        try {
            return new a(resources, i10);
        } catch (IOException unused) {
            return null;
        }
    }

    public void a(long j10) {
        if (this.f81636m) {
            this.f81627c = 0L;
            this.f81637n.sendEmptyMessageAtTime(-1, 0L);
        } else {
            a();
            this.f81640q = this.f81625a.schedule(this.f81638o, Math.max(j10, 0L), TimeUnit.MILLISECONDS);
        }
    }

    public void addAnimationListener(@NonNull io.odeeo.internal.o2.a aVar) {
        this.f81632i.add(aVar);
    }

    public final void b() {
        if (this.f81636m && this.f81626b) {
            long j10 = this.f81627c;
            if (j10 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j10 - SystemClock.uptimeMillis());
                this.f81627c = Long.MIN_VALUE;
                this.f81625a.remove(this.f81638o);
                this.f81640q = this.f81625a.schedule(this.f81638o, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void c() {
        this.f81626b = false;
        this.f81637n.removeMessages(-1);
        this.f81631h.r();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return getNumberOfFrames() > 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        boolean z10;
        if (this.f81634k == null || this.f81629f.getColorFilter() != null) {
            z10 = false;
        } else {
            this.f81629f.setColorFilter(this.f81634k);
            z10 = true;
        }
        io.odeeo.internal.p2.b bVar = this.f81643t;
        if (bVar == null) {
            canvas.drawBitmap(this.f81630g, this.f81639p, this.f81628e, this.f81629f);
        } else {
            bVar.onDraw(canvas, this.f81629f, this.f81630g);
        }
        if (z10) {
            this.f81629f.setColorFilter(null);
        }
    }

    public long getAllocationByteCount() {
        return this.f81631h.a() + ((long) this.f81630g.getAllocationByteCount());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f81629f.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f81629f.getColorFilter();
    }

    @Nullable
    public String getComment() {
        return this.f81631h.b();
    }

    @FloatRange(from = 0.0d)
    public float getCornerRadius() {
        io.odeeo.internal.p2.b bVar = this.f81643t;
        if (bVar instanceof io.odeeo.internal.p2.a) {
            return ((io.odeeo.internal.p2.a) bVar).getCornerRadius();
        }
        return 0.0f;
    }

    public Bitmap getCurrentFrame() {
        Bitmap bitmap = this.f81630g;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), this.f81630g.isMutable());
        bitmapCopy.setHasAlpha(this.f81630g.hasAlpha());
        return bitmapCopy;
    }

    public int getCurrentFrameIndex() {
        return this.f81631h.c();
    }

    public int getCurrentLoop() {
        int iD = this.f81631h.d();
        return (iD == 0 || iD < this.f81631h.h()) ? iD : iD - 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f81631h.e();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f81631h.f();
    }

    @NonNull
    public io.odeeo.internal.o2.b getError() {
        return io.odeeo.internal.o2.b.a(this.f81631h.j());
    }

    public int getFrameByteCount() {
        return this.f81630g.getRowBytes() * this.f81630g.getHeight();
    }

    public int getFrameDuration(@IntRange(from = 0) int i10) {
        return this.f81631h.a(i10);
    }

    public long getInputSourceByteCount() {
        return this.f81631h.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f81642s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f81641r;
    }

    public int getLoopCount() {
        return this.f81631h.h();
    }

    public long getMetadataAllocationByteCount() {
        return this.f81631h.i();
    }

    public int getNumberOfFrames() {
        return this.f81631h.k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f81631h.p() || this.f81629f.getAlpha() < 255) ? -2 : -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.f81629f;
    }

    public int getPixel(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        if (i10 >= this.f81631h.n()) {
            throw new IllegalArgumentException("x must be < width");
        }
        if (i11 < this.f81631h.g()) {
            return this.f81630g.getPixel(i10, i11);
        }
        throw new IllegalArgumentException("y must be < height");
    }

    public void getPixels(@NonNull int[] iArr) {
        this.f81630g.getPixels(iArr, 0, this.f81631h.n(), 0, 0, this.f81631h.n(), this.f81631h.g());
    }

    @Nullable
    public io.odeeo.internal.p2.b getTransform() {
        return this.f81643t;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        b();
    }

    public boolean isAnimationCompleted() {
        return this.f81631h.o();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f81626b;
    }

    public boolean isRecycled() {
        return this.f81631h.q();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f81626b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.f81633j) != null && colorStateList.isStateful());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        this.f81628e.set(rect);
        io.odeeo.internal.p2.b bVar = this.f81643t;
        if (bVar != null) {
            bVar.onBoundsChange(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f81633j;
        if (colorStateList == null || (mode = this.f81635l) == null) {
            return false;
        }
        this.f81634k = a(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    public void recycle() {
        c();
        this.f81630g.recycle();
    }

    public boolean removeAnimationListener(io.odeeo.internal.o2.a aVar) {
        return this.f81632i.remove(aVar);
    }

    public void reset() {
        this.f81625a.execute(new C1109a(this));
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@IntRange(from = 0, to = 2147483647L) int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f81625a.execute(new b(this, i10));
    }

    public void seekToBlocking(@IntRange(from = 0, to = 2147483647L) int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f81631h) {
            this.f81631h.b(i10, this.f81630g);
        }
        this.f81637n.sendEmptyMessageAtTime(-1, 0L);
    }

    public void seekToFrame(@IntRange(from = 0, to = 2147483647L) int i10) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        this.f81625a.execute(new c(this, i10));
    }

    public Bitmap seekToFrameAndGet(@IntRange(from = 0, to = 2147483647L) int i10) {
        Bitmap currentFrame;
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.f81631h) {
            this.f81631h.a(i10, this.f81630g);
            currentFrame = getCurrentFrame();
        }
        this.f81637n.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    public Bitmap seekToPositionAndGet(@IntRange(from = 0, to = 2147483647L) int i10) {
        Bitmap currentFrame;
        if (i10 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        synchronized (this.f81631h) {
            this.f81631h.b(i10, this.f81630g);
            currentFrame = getCurrentFrame();
        }
        this.f81637n.sendEmptyMessageAtTime(-1, 0L);
        return currentFrame;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = ScatterMapKt.Sentinel) int i10) {
        this.f81629f.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f81629f.setColorFilter(colorFilter);
    }

    public void setCornerRadius(@FloatRange(from = 0.0d) float f10) {
        io.odeeo.internal.p2.a aVar = new io.odeeo.internal.p2.a(f10);
        this.f81643t = aVar;
        aVar.onBoundsChange(this.f81628e);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f81629f.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f81629f.setFilterBitmap(z10);
        invalidateSelf();
    }

    public void setLoopCount(@IntRange(from = 0, to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i10) {
        this.f81631h.b(i10);
    }

    public void setSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f81631h.a(f10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f81633j = colorStateList;
        this.f81634k = a(colorStateList, this.f81635l);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        this.f81635l = mode;
        this.f81634k = a(this.f81633j, mode);
        invalidateSelf();
    }

    public void setTransform(@Nullable io.odeeo.internal.p2.b bVar) {
        this.f81643t = bVar;
        if (bVar != null) {
            bVar.onBoundsChange(this.f81628e);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (!this.f81636m) {
            if (z10) {
                if (z11) {
                    reset();
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            try {
                if (this.f81626b) {
                    return;
                }
                this.f81626b = true;
                a(this.f81631h.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            try {
                if (this.f81626b) {
                    this.f81626b = false;
                    a();
                    this.f81631h.u();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f81631h.n()), Integer.valueOf(this.f81631h.g()), Integer.valueOf(this.f81631h.k()), Integer.valueOf(this.f81631h.j()));
    }

    public a(@NonNull AssetManager assetManager, @NonNull String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public a(@NonNull String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    public final void a() {
        ScheduledFuture scheduledFuture = this.f81640q;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f81637n.removeMessages(-1);
    }

    public a(@NonNull File file) throws IOException {
        this(file.getPath());
    }

    public a(@NonNull InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public a(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public a(@NonNull FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public a(@NonNull byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public a(@NonNull ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public a(@Nullable ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        this(GifInfoHandle.a(contentResolver, uri), null, null, true);
    }

    public a(GifInfoHandle gifInfoHandle, a aVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z10) {
        this.f81626b = true;
        this.f81627c = Long.MIN_VALUE;
        this.f81628e = new Rect();
        this.f81629f = new Paint(6);
        this.f81632i = new ConcurrentLinkedQueue();
        pl.droidsonroids.gif.c cVar = new pl.droidsonroids.gif.c(this);
        this.f81638o = cVar;
        this.f81636m = z10;
        this.f81625a = scheduledThreadPoolExecutor == null ? e.a() : scheduledThreadPoolExecutor;
        this.f81631h = gifInfoHandle;
        Bitmap bitmap = null;
        if (aVar != null) {
            synchronized (aVar.f81631h) {
                try {
                    if (!aVar.f81631h.q() && aVar.f81631h.g() >= gifInfoHandle.g() && aVar.f81631h.n() >= gifInfoHandle.n()) {
                        aVar.c();
                        bitmap = aVar.f81630g;
                        bitmap.eraseColor(0);
                    }
                } finally {
                }
            }
        }
        if (bitmap == null) {
            this.f81630g = Bitmap.createBitmap(gifInfoHandle.n(), gifInfoHandle.g(), Bitmap.Config.ARGB_8888);
        } else {
            this.f81630g = bitmap;
        }
        this.f81630g.setHasAlpha(!gifInfoHandle.p());
        this.f81639p = new Rect(0, 0, gifInfoHandle.n(), gifInfoHandle.g());
        this.f81637n = new g(this);
        cVar.doWork();
        this.f81641r = gifInfoHandle.n();
        this.f81642s = gifInfoHandle.g();
    }
}
