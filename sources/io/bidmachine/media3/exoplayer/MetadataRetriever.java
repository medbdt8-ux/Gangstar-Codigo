package io.bidmachine.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.common.util.concurrent.SettableFuture;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public final class MetadataRetriever {

    private static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final c f58550e = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z.a f58551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaItem f58552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.l f58553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SettableFuture f58554d = SettableFuture.create();

        private final class a implements Handler.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C0835a f58555a = new C0835a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private io.bidmachine.media3.exoplayer.source.z f58556b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private io.bidmachine.media3.exoplayer.source.y f58557c;

            /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.MetadataRetriever$b$a$a, reason: collision with other inner class name */
            private final class C0835a implements z.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final C0836a f58559a = new C0836a();

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final c8.b f58560b = new c8.e(true, 65536);

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f58561c;

                /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.MetadataRetriever$b$a$a$a, reason: collision with other inner class name */
                private final class C0836a implements y.a {
                    private C0836a() {
                    }

                    @Override // io.bidmachine.media3.exoplayer.source.y.a
                    public void onPrepared(io.bidmachine.media3.exoplayer.source.y yVar) {
                        b.this.f58554d.set(yVar.getTrackGroups());
                        b.this.f58553c.obtainMessage(4).sendToTarget();
                    }

                    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
                    public void onContinueLoadingRequested(io.bidmachine.media3.exoplayer.source.y yVar) {
                        b.this.f58553c.obtainMessage(3).sendToTarget();
                    }
                }

                public C0835a() {
                }

                @Override // io.bidmachine.media3.exoplayer.source.z.c
                public void onSourceInfoRefreshed(io.bidmachine.media3.exoplayer.source.z zVar, Timeline timeline) {
                    if (this.f58561c) {
                        return;
                    }
                    this.f58561c = true;
                    a.this.f58557c = zVar.createPeriod(new z.b(timeline.getUidOfPeriod(0)), this.f58560b, 0L);
                    a.this.f58557c.prepare(this.f58559a, 0L);
                }
            }

            public a() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 1) {
                    io.bidmachine.media3.exoplayer.source.z zVarCreateMediaSource = b.this.f58551a.createMediaSource((MediaItem) message.obj);
                    this.f58556b = zVarCreateMediaSource;
                    zVarCreateMediaSource.prepareSource(this.f58555a, null, r7.b2.f82171d);
                    b.this.f58553c.sendEmptyMessage(2);
                    return true;
                }
                if (i10 == 2) {
                    try {
                        io.bidmachine.media3.exoplayer.source.y yVar = this.f58557c;
                        if (yVar == null) {
                            ((io.bidmachine.media3.exoplayer.source.z) Assertions.checkNotNull(this.f58556b)).maybeThrowSourceInfoRefreshError();
                        } else {
                            yVar.maybeThrowPrepareError();
                        }
                        b.this.f58553c.sendEmptyMessageDelayed(2, 100);
                    } catch (Exception e10) {
                        b.this.f58554d.setException(e10);
                        b.this.f58553c.obtainMessage(4).sendToTarget();
                    }
                    return true;
                }
                if (i10 == 3) {
                    ((io.bidmachine.media3.exoplayer.source.y) Assertions.checkNotNull(this.f58557c)).continueLoading(new l3.b().setPlaybackPositionUs(0L).build());
                    return true;
                }
                if (i10 != 4) {
                    return false;
                }
                if (this.f58557c != null) {
                    ((io.bidmachine.media3.exoplayer.source.z) Assertions.checkNotNull(this.f58556b)).releasePeriod(this.f58557c);
                }
                ((io.bidmachine.media3.exoplayer.source.z) Assertions.checkNotNull(this.f58556b)).releaseSource(this.f58555a);
                b.this.f58553c.removeCallbacksAndMessages(null);
                b.f58550e.removeWorker();
                return true;
            }
        }

        public b(z.a aVar, MediaItem mediaItem, io.bidmachine.media3.common.util.f fVar) {
            this.f58551a = aVar;
            this.f58552b = mediaItem;
            this.f58553c = fVar.createHandler(f58550e.addWorker(), new a());
        }

        public com.google.common.util.concurrent.k0 retrieveMetadata() {
            f58550e.startRetrieval(this);
            return this.f58554d;
        }

        public void start() {
            this.f58553c.obtainMessage(1, this.f58552b).sendToTarget();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f58564d = new AtomicInteger(5);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Deque f58565a = new ArrayDeque();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HandlerThread f58566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58567c;

        private void a() {
            if (!this.f58565a.isEmpty() && this.f58567c - this.f58565a.size() < f58564d.get()) {
                ((b) this.f58565a.removeFirst()).start();
            }
        }

        public synchronized Looper addWorker() {
            try {
                if (this.f58566b == null) {
                    Assertions.checkState(this.f58567c == 0);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
                    this.f58566b = handlerThread;
                    handlerThread.start();
                }
                this.f58567c++;
            } catch (Throwable th) {
                throw th;
            }
            return this.f58566b.getLooper();
        }

        public synchronized void removeWorker() {
            try {
                int i10 = this.f58567c - 1;
                this.f58567c = i10;
                if (i10 == 0) {
                    ((HandlerThread) Assertions.checkNotNull(this.f58566b)).quit();
                    this.f58566b = null;
                } else {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void startRetrieval(b bVar) {
            this.f58565a.addLast(bVar);
            a();
        }
    }

    static com.google.common.util.concurrent.k0 a(Context context, MediaItem mediaItem, io.bidmachine.media3.common.util.f fVar) {
        return b(new io.bidmachine.media3.exoplayer.source.p(context, new e8.d().setMp4ExtractorFlags(6)), mediaItem, fVar);
    }

    private static com.google.common.util.concurrent.k0 b(z.a aVar, MediaItem mediaItem, io.bidmachine.media3.common.util.f fVar) {
        return new b(aVar, mediaItem, fVar).retrieveMetadata();
    }

    public static com.google.common.util.concurrent.k0 retrieveMetadata(Context context, MediaItem mediaItem) {
        return a(context, mediaItem, io.bidmachine.media3.common.util.f.f58065a);
    }

    public static void setMaximumParallelRetrievals(int i10) {
        Assertions.checkArgument(i10 >= 1);
        c.f58564d.set(i10);
    }

    public static com.google.common.util.concurrent.k0 retrieveMetadata(z.a aVar, MediaItem mediaItem) {
        return b(aVar, mediaItem, io.bidmachine.media3.common.util.f.f58065a);
    }
}
