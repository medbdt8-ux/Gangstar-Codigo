package io.odeeo.internal.r0;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: io.odeeo.internal.r0.d$a$a, reason: collision with other inner class name */
        public static final class C1007a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final CopyOnWriteArrayList<C1008a> f74615a = new CopyOnWriteArrayList<>();

            /* JADX INFO: renamed from: io.odeeo.internal.r0.d$a$a$a, reason: collision with other inner class name */
            public static final class C1008a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Handler f74616a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final a f74617b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f74618c;

                public C1008a(Handler handler, a aVar) {
                    this.f74616a = handler;
                    this.f74617b = aVar;
                }

                public void release() {
                    this.f74618c = true;
                }
            }

            public void addListener(Handler handler, a aVar) {
                io.odeeo.internal.s0.a.checkNotNull(handler);
                io.odeeo.internal.s0.a.checkNotNull(aVar);
                removeListener(aVar);
                this.f74615a.add(new C1008a(handler, aVar));
            }

            public void bandwidthSample(final int i10, final long j10, final long j11) {
                for (final C1008a c1008a : this.f74615a) {
                    if (!c1008a.f74618c) {
                        c1008a.f74616a.post(new Runnable() { // from class: xb.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                c1008a.f74617b.onBandwidthSample(i10, j10, j11);
                            }
                        });
                    }
                }
            }

            public void removeListener(a aVar) {
                for (C1008a c1008a : this.f74615a) {
                    if (c1008a.f74617b == aVar) {
                        c1008a.release();
                        this.f74615a.remove(c1008a);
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
    b0 getTransferListener();

    void removeEventListener(a aVar);
}
