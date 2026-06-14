package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes5.dex */
public final class MetadataRetriever {

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w.a f21240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f21241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.i f21242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SettableFuture f21243d;

        private final class a implements Handler.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C0299a f21244a = new C0299a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private com.google.android.exoplayer2.source.w f21245b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private com.google.android.exoplayer2.source.u f21246c;

            /* JADX INFO: renamed from: com.google.android.exoplayer2.MetadataRetriever$b$a$a, reason: collision with other inner class name */
            private final class C0299a implements w.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final C0300a f21248a = new C0300a();

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final f3.b f21249b = new f3.h(true, 65536);

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f21250c;

                /* JADX INFO: renamed from: com.google.android.exoplayer2.MetadataRetriever$b$a$a$a, reason: collision with other inner class name */
                private final class C0300a implements u.a {
                    private C0300a() {
                    }

                    @Override // com.google.android.exoplayer2.source.u.a
                    public void onPrepared(com.google.android.exoplayer2.source.u uVar) {
                        b.this.f21243d.set(uVar.getTrackGroups());
                        b.this.f21242c.obtainMessage(3).sendToTarget();
                    }

                    @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
                    public void onContinueLoadingRequested(com.google.android.exoplayer2.source.u uVar) {
                        b.this.f21242c.obtainMessage(2).sendToTarget();
                    }
                }

                public C0299a() {
                }

                @Override // com.google.android.exoplayer2.source.w.c
                public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.w wVar, s3 s3Var) {
                    if (this.f21250c) {
                        return;
                    }
                    this.f21250c = true;
                    a.this.f21246c = wVar.createPeriod(new w.b(s3Var.getUidOfPeriod(0)), this.f21249b, 0L);
                    a.this.f21246c.prepare(this.f21248a, 0L);
                }
            }

            public a() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 0) {
                    com.google.android.exoplayer2.source.w wVarCreateMediaSource = b.this.f21240a.createMediaSource((MediaItem) message.obj);
                    this.f21245b = wVarCreateMediaSource;
                    wVarCreateMediaSource.prepareSource(this.f21244a, null, i2.u1.f55202b);
                    b.this.f21242c.sendEmptyMessage(1);
                    return true;
                }
                if (i10 == 1) {
                    try {
                        com.google.android.exoplayer2.source.u uVar = this.f21246c;
                        if (uVar == null) {
                            ((com.google.android.exoplayer2.source.w) Assertions.checkNotNull(this.f21245b)).maybeThrowSourceInfoRefreshError();
                        } else {
                            uVar.maybeThrowPrepareError();
                        }
                        b.this.f21242c.sendEmptyMessageDelayed(1, 100);
                    } catch (Exception e10) {
                        b.this.f21243d.setException(e10);
                        b.this.f21242c.obtainMessage(3).sendToTarget();
                    }
                    return true;
                }
                if (i10 == 2) {
                    ((com.google.android.exoplayer2.source.u) Assertions.checkNotNull(this.f21246c)).continueLoading(0L);
                    return true;
                }
                if (i10 != 3) {
                    return false;
                }
                if (this.f21246c != null) {
                    ((com.google.android.exoplayer2.source.w) Assertions.checkNotNull(this.f21245b)).releasePeriod(this.f21246c);
                }
                ((com.google.android.exoplayer2.source.w) Assertions.checkNotNull(this.f21245b)).releaseSource(this.f21244a);
                b.this.f21242c.removeCallbacksAndMessages(null);
                b.this.f21241b.quit();
                return true;
            }
        }

        public b(w.a aVar, com.google.android.exoplayer2.util.b bVar) {
            this.f21240a = aVar;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
            this.f21241b = handlerThread;
            handlerThread.start();
            this.f21242c = bVar.createHandler(handlerThread.getLooper(), new a());
            this.f21243d = SettableFuture.create();
        }

        public com.google.common.util.concurrent.k0 retrieveMetadata(MediaItem mediaItem) {
            this.f21242c.obtainMessage(0, mediaItem).sendToTarget();
            return this.f21243d;
        }
    }

    static com.google.common.util.concurrent.k0 a(Context context, MediaItem mediaItem, com.google.android.exoplayer2.util.b bVar) {
        return b(new com.google.android.exoplayer2.source.o(context, new l2.d().setMp4ExtractorFlags(6)), mediaItem, bVar);
    }

    private static com.google.common.util.concurrent.k0 b(w.a aVar, MediaItem mediaItem, com.google.android.exoplayer2.util.b bVar) {
        return new b(aVar, bVar).retrieveMetadata(mediaItem);
    }

    public static com.google.common.util.concurrent.k0 retrieveMetadata(Context context, MediaItem mediaItem) {
        return a(context, mediaItem, com.google.android.exoplayer2.util.b.f25307a);
    }

    public static com.google.common.util.concurrent.k0 retrieveMetadata(w.a aVar, MediaItem mediaItem) {
        return b(aVar, mediaItem, com.google.android.exoplayer2.util.b.f25307a);
    }
}
