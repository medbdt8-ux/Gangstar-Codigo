package c0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.a f5013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f5014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.bumptech.glide.g f5016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t.d f5017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.f f5021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f5022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f5024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f5025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private s.g f5026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f5027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5030r;

    static class a extends g0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f5031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f5032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5033c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f5034e;

        a(Handler handler, int i10, long j10) {
            this.f5031a = handler;
            this.f5032b = i10;
            this.f5033c = j10;
        }

        Bitmap a() {
            return this.f5034e;
        }

        @Override // g0.c, g0.i
        public void onLoadCleared(@Nullable Drawable drawable) {
            this.f5034e = null;
        }

        @Override // g0.c, g0.i
        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable com.bumptech.glide.request.transition.c cVar) {
            this.f5034e = bitmap;
            this.f5031a.sendMessageAtTime(this.f5031a.obtainMessage(1, this), this.f5033c);
        }
    }

    public interface b {
        void onFrameReady();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.o((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f5016d.clear((a) message.obj);
            return false;
        }
    }

    g(Glide glide, r.a aVar, int i10, int i11, s.g gVar, Bitmap bitmap) {
        this(glide.getBitmapPool(), Glide.with(glide.getContext()), aVar, null, k(Glide.with(glide.getContext()), i10, i11), gVar, bitmap);
    }

    private static s.b g() {
        return new i0.a(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.f k(com.bumptech.glide.g gVar, int i10, int i11) {
        return gVar.asBitmap().apply(((RequestOptions) ((RequestOptions) RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.h.f10746b).useAnimationPool(true)).skipMemoryCache(true)).override(i10, i11));
    }

    private void n() {
        if (!this.f5018f || this.f5019g) {
            return;
        }
        if (this.f5020h) {
            Preconditions.checkArgument(this.f5027o == null, "Pending target must be null when starting from the first frame");
            this.f5013a.resetFrameIndex();
            this.f5020h = false;
        }
        a aVar = this.f5027o;
        if (aVar != null) {
            this.f5027o = null;
            o(aVar);
            return;
        }
        this.f5019g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f5013a.getNextDelay());
        this.f5013a.advance();
        this.f5024l = new a(this.f5014b, this.f5013a.getCurrentFrameIndex(), jUptimeMillis);
        this.f5021i.apply((com.bumptech.glide.request.a) RequestOptions.signatureOf(g())).load((Object) this.f5013a).into(this.f5024l);
    }

    private void p() {
        Bitmap bitmap = this.f5025m;
        if (bitmap != null) {
            this.f5017e.put(bitmap);
            this.f5025m = null;
        }
    }

    private void s() {
        if (this.f5018f) {
            return;
        }
        this.f5018f = true;
        this.f5023k = false;
        n();
    }

    private void t() {
        this.f5018f = false;
    }

    void a() {
        this.f5015c.clear();
        p();
        t();
        a aVar = this.f5022j;
        if (aVar != null) {
            this.f5016d.clear(aVar);
            this.f5022j = null;
        }
        a aVar2 = this.f5024l;
        if (aVar2 != null) {
            this.f5016d.clear(aVar2);
            this.f5024l = null;
        }
        a aVar3 = this.f5027o;
        if (aVar3 != null) {
            this.f5016d.clear(aVar3);
            this.f5027o = null;
        }
        this.f5013a.clear();
        this.f5023k = true;
    }

    ByteBuffer b() {
        return this.f5013a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f5022j;
        return aVar != null ? aVar.a() : this.f5025m;
    }

    int d() {
        a aVar = this.f5022j;
        if (aVar != null) {
            return aVar.f5032b;
        }
        return -1;
    }

    Bitmap e() {
        return this.f5025m;
    }

    int f() {
        return this.f5013a.getFrameCount();
    }

    s.g h() {
        return this.f5026n;
    }

    int i() {
        return this.f5030r;
    }

    int j() {
        return this.f5013a.getTotalIterationCount();
    }

    int l() {
        return this.f5013a.getByteSize() + this.f5028p;
    }

    int m() {
        return this.f5029q;
    }

    void o(a aVar) {
        this.f5019g = false;
        if (this.f5023k) {
            this.f5014b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f5018f) {
            if (this.f5020h) {
                this.f5014b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f5027o = aVar;
                return;
            }
        }
        if (aVar.a() != null) {
            p();
            a aVar2 = this.f5022j;
            this.f5022j = aVar;
            for (int size = this.f5015c.size() - 1; size >= 0; size--) {
                ((b) this.f5015c.get(size)).onFrameReady();
            }
            if (aVar2 != null) {
                this.f5014b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        n();
    }

    void q(s.g gVar, Bitmap bitmap) {
        this.f5026n = (s.g) Preconditions.checkNotNull(gVar);
        this.f5025m = (Bitmap) Preconditions.checkNotNull(bitmap);
        this.f5021i = this.f5021i.apply(new RequestOptions().transform(gVar));
        this.f5028p = Util.getBitmapByteSize(bitmap);
        this.f5029q = bitmap.getWidth();
        this.f5030r = bitmap.getHeight();
    }

    void r() {
        Preconditions.checkArgument(!this.f5018f, "Can't restart a running animation");
        this.f5020h = true;
        a aVar = this.f5027o;
        if (aVar != null) {
            this.f5016d.clear(aVar);
            this.f5027o = null;
        }
    }

    void u(b bVar) {
        if (this.f5023k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f5015c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f5015c.isEmpty();
        this.f5015c.add(bVar);
        if (zIsEmpty) {
            s();
        }
    }

    void v(b bVar) {
        this.f5015c.remove(bVar);
        if (this.f5015c.isEmpty()) {
            t();
        }
    }

    g(t.d dVar, com.bumptech.glide.g gVar, r.a aVar, Handler handler, com.bumptech.glide.f fVar, s.g gVar2, Bitmap bitmap) {
        this.f5015c = new ArrayList();
        this.f5016d = gVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f5017e = dVar;
        this.f5014b = handler;
        this.f5021i = fVar;
        this.f5013a = aVar;
        q(gVar2, bitmap);
    }
}
