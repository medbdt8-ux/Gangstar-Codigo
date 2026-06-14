package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.Assertions;
import f3.r;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface b {

    public interface a {

        /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.b$a$a, reason: collision with other inner class name */
        public static final class C0316a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList f25033a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.b$a$a$a, reason: collision with other inner class name */
            static final class C0317a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f25034a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f25035b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f25036c;

                public C0317a(Handler handler, a aVar) {
                    this.f25034a = handler;
                    this.f25035b = aVar;
                }

                public void release() {
                    this.f25036c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void b(C0317a c0317a, int i10, long j10, long j11) {
                c0317a.f25035b.onBandwidthSample(i10, j10, j11);
            }

            public void addListener(Handler handler, a aVar) {
                Assertions.checkNotNull(handler);
                Assertions.checkNotNull(aVar);
                removeListener(aVar);
                this.f25033a.add(new C0317a(handler, aVar));
            }

            public void bandwidthSample(final int i10, final long j10, final long j11) {
                for (final C0317a c0317a : this.f25033a) {
                    if (!c0317a.f25036c) {
                        c0317a.f25034a.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.a.C0316a.b(c0317a, i10, j10, j11);
                            }
                        });
                    }
                }
            }

            public void removeListener(a aVar) {
                for (C0317a c0317a : this.f25033a) {
                    if (c0317a.f25035b == aVar) {
                        c0317a.release();
                        this.f25033a.remove(c0317a);
                    }
                }
            }
        }

        void onBandwidthSample(int i10, long j10, long j11);
    }

    void addEventListener(Handler handler, a aVar);

    long getBitrateEstimate();

    default long getTimeToFirstByteEstimateUs() {
        return -9223372036854775807L;
    }

    @Nullable
    r getTransferListener();

    void removeEventListener(a aVar);
}
