package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.FloatRange;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.VideoFrameProcessingException;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.e0;
import io.bidmachine.media3.common.t;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.video.VideoSink;
import io.bidmachine.media3.exoplayer.video.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements g0, io.bidmachine.media3.common.f0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Executor f61249y = new Executor() { // from class: io.bidmachine.media3.exoplayer.video.j
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            l.D(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f61250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.a0 f61251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.a f61252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f61253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f61254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final io.bidmachine.media3.common.d0 f61255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final VideoSink f61256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final VideoSink.b f61257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f61258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArraySet f61259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f61260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Format f61261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private io.bidmachine.media3.common.util.l f61262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f61263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Pair f61264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f61265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private j4.a f61267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f61268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f61269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f61270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f61271v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f61272w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f61273x;

    class a implements VideoSink.b {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.b
        public void render(long j10) {
            l.w(l.this);
            coil.intercept.a.a(Assertions.checkStateNotNull(null));
            throw null;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.b
        public void skip() {
            l.w(l.this);
            coil.intercept.a.a(Assertions.checkStateNotNull(null));
            throw null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f61275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f61276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e0.a f61277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private t.a f61278d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f61279e = ImmutableList.of();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private io.bidmachine.media3.common.d0 f61280f = io.bidmachine.media3.common.d0.f57897a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private io.bidmachine.media3.common.util.f f61281g = io.bidmachine.media3.common.util.f.f58065a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f61282h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f61283i;

        public b(Context context, t tVar) {
            this.f61275a = context.getApplicationContext();
            this.f61276b = tVar;
        }

        public l build() {
            Assertions.checkState(!this.f61283i);
            a aVar = null;
            if (this.f61278d == null) {
                if (this.f61277c == null) {
                    this.f61277c = new e(aVar);
                }
                this.f61278d = new f(this.f61277c);
            }
            l lVar = new l(this, aVar);
            this.f61283i = true;
            return lVar;
        }

        public b setClock(io.bidmachine.media3.common.util.f fVar) {
            this.f61281g = fVar;
            return this;
        }

        public b setCompositionEffects(List<Object> list) {
            this.f61279e = list;
            return this;
        }

        public b setCompositorSettings(io.bidmachine.media3.common.d0 d0Var) {
            this.f61280f = d0Var;
            return this;
        }

        public b setPreviewingVideoGraphFactory(t.a aVar) {
            this.f61278d = aVar;
            return this;
        }

        public b setRequestOpenGlToneMapping(boolean z10) {
            this.f61282h = z10;
            return this;
        }

        public b setVideoFrameProcessorFactory(e0.a aVar) {
            this.f61277c = aVar;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements VideoSink, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f61284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f61285b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Format f61287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f61288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f61289f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f61293j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImmutableList f61286c = ImmutableList.of();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f61290g = -9223372036854775807L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private VideoSink.a f61291h = VideoSink.a.f61199a;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Executor f61292i = l.f61249y;

        public c(Context context, int i10) {
            this.f61285b = i10;
            this.f61284a = Util.getMaxPendingFramesCountForMediaCodecDecoders(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(VideoSink.a aVar, VideoFrameProcessingException videoFrameProcessingException) {
            aVar.onError(this, new VideoSink.VideoSinkException(videoFrameProcessingException, (Format) Assertions.checkStateNotNull(this.f61287d)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(VideoSink.a aVar) {
            aVar.onFirstFrameRendered(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(VideoSink.a aVar) {
            aVar.onFrameDropped((VideoSink) Assertions.checkStateNotNull(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h(VideoSink.a aVar, VideoSize videoSize) {
            aVar.onVideoSizeChanged(this, videoSize);
        }

        private void i(Format format) {
            format.buildUpon().setColorInfo(l.y(format.C)).build();
            coil.intercept.a.a(Assertions.checkStateNotNull(null));
            throw null;
        }

        private void j(List list) {
            if (l.this.f61252c.supportsMultipleInputs()) {
                this.f61286c = ImmutableList.copyOf((Collection) list);
            } else {
                this.f61286c = new ImmutableList.a().addAll((Iterable<Object>) list).addAll((Iterable<Object>) l.this.f61254e).build();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void clearOutputSurfaceInfo() {
            l.this.clearOutputSurfaceInfo();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void enableMayRenderStartOfStream() {
            l.this.f61256g.enableMayRenderStartOfStream();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void flush(boolean z10) {
            if (isInitialized()) {
                throw null;
            }
            this.f61290g = -9223372036854775807L;
            l.this.x(z10);
            this.f61293j = false;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public Surface getInputSurface() {
            Assertions.checkState(isInitialized());
            coil.intercept.a.a(Assertions.checkStateNotNull(null));
            throw null;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean handleInputBitmap(Bitmap bitmap, io.bidmachine.media3.common.util.c0 c0Var) {
            Assertions.checkState(isInitialized());
            if (!l.this.K()) {
                return false;
            }
            coil.intercept.a.a(Assertions.checkNotNull(null));
            throw null;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean handleInputFrame(long j10, boolean z10, VideoSink.b bVar) {
            Assertions.checkState(isInitialized());
            if (!l.this.K()) {
                return false;
            }
            coil.intercept.a.a(Assertions.checkStateNotNull(null));
            throw null;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean initialize(Format format) throws VideoSink.VideoSinkException {
            Assertions.checkState(!isInitialized());
            l.e(l.this, format, this.f61285b);
            return false;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean isEnded() {
            return isInitialized() && l.this.z();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean isInitialized() {
            return false;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public boolean isReady(boolean z10) {
            return l.this.B(z10 && isInitialized());
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void join(boolean z10) {
            l.this.f61256g.join(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.l.d
        public void onError(l lVar, final VideoFrameProcessingException videoFrameProcessingException) {
            final VideoSink.a aVar = this.f61291h;
            this.f61292i.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61304a.e(aVar, videoFrameProcessingException);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.l.d
        public void onFirstFrameRendered(l lVar) {
            final VideoSink.a aVar = this.f61291h;
            this.f61292i.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61297a.f(aVar);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.l.d
        public void onFrameDropped(l lVar) {
            final VideoSink.a aVar = this.f61291h;
            this.f61292i.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61302a.g(aVar);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void onInputStreamChanged(int i10, Format format, List<Object> list) {
            Assertions.checkState(isInitialized());
            if (i10 != 1 && i10 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i10);
            }
            j(list);
            this.f61288e = i10;
            this.f61287d = format;
            l.this.f61269t = -9223372036854775807L;
            l.this.f61270u = false;
            i(format);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void onRendererDisabled() {
            l.this.f61256g.onRendererDisabled();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void onRendererEnabled(boolean z10) {
            l.this.f61256g.onRendererEnabled(z10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void onRendererStarted() {
            l.this.f61256g.onRendererStarted();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void onRendererStopped() {
            l.this.f61256g.onRendererStopped();
        }

        @Override // io.bidmachine.media3.exoplayer.video.l.d
        public void onVideoSizeChanged(l lVar, final VideoSize videoSize) {
            final VideoSink.a aVar = this.f61291h;
            this.f61292i.execute(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61299a.h(aVar, videoSize);
                }
            });
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void release() {
            l.this.release();
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void render(long j10, long j11) throws VideoSink.VideoSinkException {
            l.this.G(j10, j11);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setChangeFrameRateStrategy(int i10) {
            l.this.f61256g.setChangeFrameRateStrategy(i10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setListener(VideoSink.a aVar, Executor executor) {
            this.f61291h = aVar;
            this.f61292i = executor;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setOutputSurfaceInfo(Surface surface, io.bidmachine.media3.common.util.x xVar) {
            l.this.setOutputSurfaceInfo(surface, xVar);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setPlaybackSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
            l.this.I(f10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setStreamTimestampInfo(long j10, long j11) {
            io.bidmachine.media3.common.util.a0 a0Var = l.this.f61251b;
            long j12 = this.f61290g;
            a0Var.add(j12 == -9223372036854775807L ? 0L : j12 + 1, Long.valueOf(j10));
            this.f61289f = j11;
            l.this.H(j11);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setVideoEffects(List<Object> list) {
            if (this.f61286c.equals(list)) {
                return;
            }
            j(list);
            Format format = this.f61287d;
            if (format != null) {
                i(format);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setVideoFrameMetadataListener(s sVar) {
            l.this.J(sVar);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void setWakeupListener(j4.a aVar) {
            l.this.f61267r = aVar;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void signalEndOfCurrentInputStream() {
            l.this.f61269t = this.f61290g;
            if (l.this.f61268s >= l.this.f61269t) {
                l.this.f61256g.signalEndOfCurrentInputStream();
                l.this.f61270u = true;
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink
        public void signalEndOfInput() {
            if (!this.f61293j && isInitialized()) {
                throw null;
            }
        }
    }

    public interface d {
        void onError(l lVar, VideoFrameProcessingException videoFrameProcessingException);

        void onFirstFrameRendered(l lVar);

        void onFrameDropped(l lVar);

        void onVideoSizeChanged(l lVar, VideoSize videoSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.common.base.k f61295a = Suppliers.memoize(new com.google.common.base.k() { // from class: io.bidmachine.media3.exoplayer.video.q
            @Override // com.google.common.base.k
            public final Object get() {
                return l.e.b();
            }
        });

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e0.a b() {
            try {
                Class<?> cls = Class.forName("io.bidmachine.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (e0.a) Assertions.checkNotNull(cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null));
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }

        @Override // io.bidmachine.media3.common.e0.a
        public io.bidmachine.media3.common.e0 create(Context context, io.bidmachine.media3.common.h hVar, ColorInfo colorInfo, boolean z10, Executor executor, e0.b bVar) throws VideoFrameProcessingException {
            ((e0.a) f61295a.get()).create(context, hVar, colorInfo, z10, executor, bVar);
            return null;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    private static final class f implements t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e0.a f61296a;

        public f(e0.a aVar) {
            this.f61296a = aVar;
        }

        @Override // io.bidmachine.media3.common.t.a
        public io.bidmachine.media3.common.t create(Context context, ColorInfo colorInfo, io.bidmachine.media3.common.h hVar, io.bidmachine.media3.common.f0 f0Var, Executor executor, io.bidmachine.media3.common.d0 d0Var, List<Object> list, long j10) throws VideoFrameProcessingException {
            try {
                try {
                    ((t.a) Class.forName("io.bidmachine.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(e0.a.class).newInstance(this.f61296a)).create(context, colorInfo, hVar, f0Var, executor, d0Var, list, j10);
                    return null;
                } catch (Exception e10) {
                    e = e10;
                    throw VideoFrameProcessingException.from(e);
                }
            } catch (Exception e11) {
                e = e11;
            }
        }

        @Override // io.bidmachine.media3.common.t.a
        public boolean supportsMultipleInputs() {
            return false;
        }
    }

    /* synthetic */ l(b bVar, a aVar) {
        this(bVar);
    }

    private boolean A() {
        return this.f61266q == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean B(boolean z10) {
        return this.f61256g.isReady(z10 && this.f61265p == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        this.f61265p--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(Runnable runnable) {
    }

    private void E(Surface surface, int i10, int i11) {
    }

    private io.bidmachine.media3.common.e0 F(Format format, int i10) throws VideoSink.VideoSinkException {
        if (i10 != 0) {
            if (!A()) {
                return null;
            }
            try {
                coil.intercept.a.a(Assertions.checkNotNull(null));
                throw null;
            } catch (VideoFrameProcessingException e10) {
                throw new VideoSink.VideoSinkException(e10, format);
            }
        }
        Assertions.checkState(this.f61266q == 0);
        ColorInfo colorInfoY = y(format.C);
        if (this.f61260k) {
            colorInfoY = ColorInfo.f57227h;
        } else if (colorInfoY.f57237c == 7 && Util.f58026a < 34) {
            colorInfoY = colorInfoY.buildUpon().setColorTransfer(6).build();
        }
        ColorInfo colorInfo = colorInfoY;
        final io.bidmachine.media3.common.util.l lVarCreateHandler = this.f61258i.createHandler((Looper) Assertions.checkStateNotNull(Looper.myLooper()), null);
        this.f61262m = lVarCreateHandler;
        try {
            t.a aVar = this.f61252c;
            Context context = this.f61250a;
            io.bidmachine.media3.common.h hVar = io.bidmachine.media3.common.h.f57900a;
            Objects.requireNonNull(lVarCreateHandler);
            aVar.create(context, colorInfo, hVar, this, new Executor() { // from class: io.bidmachine.media3.exoplayer.video.i
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    lVarCreateHandler.post(runnable);
                }
            }, this.f61255f, this.f61254e, 0L);
            throw null;
        } catch (VideoFrameProcessingException e11) {
            throw new VideoSink.VideoSinkException(e11, format);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(long j10, long j11) throws VideoSink.VideoSinkException {
        this.f61256g.render(j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(long j10) {
        this.f61271v = j10;
        this.f61256g.setStreamTimestampInfo(this.f61263n, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(float f10) {
        this.f61256g.setPlaybackSpeed(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(s sVar) {
        this.f61256g.setVideoFrameMetadataListener(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K() {
        int i10 = this.f61272w;
        return i10 != -1 && i10 == this.f61273x;
    }

    static /* synthetic */ io.bidmachine.media3.common.e0 e(l lVar, Format format, int i10) throws VideoSink.VideoSinkException {
        lVar.F(format, i10);
        return null;
    }

    static /* synthetic */ io.bidmachine.media3.common.t w(l lVar) {
        lVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(boolean z10) {
        if (A()) {
            this.f61265p++;
            this.f61256g.flush(z10);
            while (this.f61251b.size() > 1) {
                this.f61251b.pollFirst();
            }
            if (this.f61251b.size() == 1) {
                this.f61256g.setStreamTimestampInfo(((Long) Assertions.checkNotNull((Long) this.f61251b.pollFirst())).longValue(), this.f61271v);
            }
            this.f61268s = -9223372036854775807L;
            this.f61269t = -9223372036854775807L;
            this.f61270u = false;
            ((io.bidmachine.media3.common.util.l) Assertions.checkStateNotNull(this.f61262m)).post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.video.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f61248a.C();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ColorInfo y(ColorInfo colorInfo) {
        return (colorInfo == null || !colorInfo.isDataSpaceValid()) ? ColorInfo.f57227h : colorInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        return this.f61265p == 0 && this.f61270u && this.f61256g.isEnded();
    }

    public void addListener(d dVar) {
        this.f61259j.add(dVar);
    }

    @Override // io.bidmachine.media3.exoplayer.video.g0
    public void clearOutputSurfaceInfo() {
        io.bidmachine.media3.common.util.x xVar = io.bidmachine.media3.common.util.x.f58137c;
        E(null, xVar.getWidth(), xVar.getHeight());
        this.f61264o = null;
    }

    @Override // io.bidmachine.media3.exoplayer.video.g0
    public VideoSink getSink(int i10) {
        Assertions.checkState(!Util.contains(this.f61253d, i10));
        c cVar = new c(this.f61250a, i10);
        addListener(cVar);
        this.f61253d.put(i10, cVar);
        return cVar;
    }

    @Override // io.bidmachine.media3.common.f0
    public void onEnded(long j10) {
    }

    @Override // io.bidmachine.media3.common.f0
    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
        Iterator it = this.f61259j.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onError(this, videoFrameProcessingException);
        }
    }

    @Override // io.bidmachine.media3.common.f0
    public void onOutputFrameAvailableForRendering(long j10) {
        if (this.f61265p > 0) {
            return;
        }
        j4.a aVar = this.f61267r;
        if (aVar != null) {
            aVar.onWakeup();
        }
        long j11 = j10 - this.f61271v;
        this.f61268s = j11;
        Long l10 = (Long) this.f61251b.pollFloor(j11);
        if (l10 != null && l10.longValue() != this.f61263n) {
            this.f61256g.setStreamTimestampInfo(l10.longValue(), this.f61271v);
            this.f61263n = l10.longValue();
        }
        long j12 = this.f61269t;
        boolean z10 = j12 != -9223372036854775807L && j11 >= j12;
        this.f61256g.handleInputFrame(j10, z10, this.f61257h);
        if (z10) {
            this.f61256g.signalEndOfCurrentInputStream();
            this.f61270u = true;
        }
    }

    @Override // io.bidmachine.media3.common.f0
    public void onOutputFrameRateChanged(float f10) {
        Format formatBuild = this.f61261l.buildUpon().setFrameRate(f10).build();
        this.f61261l = formatBuild;
        this.f61256g.onInputStreamChanged(1, formatBuild, ImmutableList.of());
    }

    @Override // io.bidmachine.media3.common.f0
    public void onOutputSizeChanged(int i10, int i11) {
        Format formatBuild = this.f61261l.buildUpon().setWidth(i10).setHeight(i11).build();
        this.f61261l = formatBuild;
        this.f61256g.onInputStreamChanged(1, formatBuild, ImmutableList.of());
    }

    @Override // io.bidmachine.media3.exoplayer.video.g0
    public void release() {
        if (this.f61266q == 2) {
            return;
        }
        io.bidmachine.media3.common.util.l lVar = this.f61262m;
        if (lVar != null) {
            lVar.removeCallbacksAndMessages(null);
        }
        this.f61264o = null;
        this.f61266q = 2;
    }

    public void removeListener(d dVar) {
        this.f61259j.remove(dVar);
    }

    @Override // io.bidmachine.media3.exoplayer.video.g0
    public void setOutputSurfaceInfo(Surface surface, io.bidmachine.media3.common.util.x xVar) {
        Pair pair = this.f61264o;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((io.bidmachine.media3.common.util.x) this.f61264o.second).equals(xVar)) {
            return;
        }
        this.f61264o = Pair.create(surface, xVar);
        E(surface, xVar.getWidth(), xVar.getHeight());
    }

    public void setTotalVideoInputCount(int i10) {
        this.f61272w = i10;
    }

    private l(b bVar) {
        this.f61250a = bVar.f61275a;
        this.f61251b = new io.bidmachine.media3.common.util.a0();
        this.f61252c = (t.a) Assertions.checkStateNotNull(bVar.f61278d);
        this.f61253d = new SparseArray();
        this.f61254e = bVar.f61279e;
        this.f61255f = bVar.f61280f;
        io.bidmachine.media3.common.util.f fVar = bVar.f61281g;
        this.f61258i = fVar;
        this.f61256g = new io.bidmachine.media3.exoplayer.video.d(bVar.f61276b, fVar);
        this.f61257h = new a();
        this.f61259j = new CopyOnWriteArraySet();
        this.f61260k = bVar.f61282h;
        this.f61261l = new Format.b().build();
        this.f61268s = -9223372036854775807L;
        this.f61269t = -9223372036854775807L;
        this.f61272w = -1;
        this.f61266q = 0;
    }
}
