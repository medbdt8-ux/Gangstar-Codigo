package io.bidmachine.media3.exoplayer.upstream;

import android.os.Handler;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.upstream.b;
import java.util.concurrent.CopyOnWriteArrayList;
import p7.i;

/* JADX INFO: loaded from: classes9.dex */
public interface b {

    public interface a {

        /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.upstream.b$a$a, reason: collision with other inner class name */
        public static final class C0849a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList f61058a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: io.bidmachine.media3.exoplayer.upstream.b$a$a$a, reason: collision with other inner class name */
            static final class C0850a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f61059a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f61060b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f61061c;

                public C0850a(Handler handler, a aVar) {
                    this.f61059a = handler;
                    this.f61060b = aVar;
                }

                public void release() {
                    this.f61061c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void b(C0850a c0850a, int i10, long j10, long j11) {
                c0850a.f61060b.onBandwidthSample(i10, j10, j11);
            }

            public void addListener(Handler handler, a aVar) {
                Assertions.checkNotNull(handler);
                Assertions.checkNotNull(aVar);
                removeListener(aVar);
                this.f61058a.add(new C0850a(handler, aVar));
            }

            public void bandwidthSample(final int i10, final long j10, final long j11) {
                for (final C0850a c0850a : this.f61058a) {
                    if (!c0850a.f61061c) {
                        c0850a.f61059a.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.upstream.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.a.C0849a.b(c0850a, i10, j10, j11);
                            }
                        });
                    }
                }
            }

            public void removeListener(a aVar) {
                for (C0850a c0850a : this.f61058a) {
                    if (c0850a.f61060b == aVar) {
                        c0850a.release();
                        this.f61058a.remove(c0850a);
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
    i getTransferListener();

    void removeEventListener(a aVar);
}
