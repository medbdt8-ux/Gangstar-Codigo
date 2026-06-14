package io.odeeo.internal.r0;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f74752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74753d;

        public a(int i10, int i11, int i12, int i13) {
            this.f74750a = i10;
            this.f74751b = i11;
            this.f74752c = i12;
            this.f74753d = i13;
        }

        public boolean isFallbackAvailable(int i10) {
            if (i10 == 1) {
                if (this.f74750a - this.f74751b > 1) {
                    return true;
                }
            } else if (this.f74752c - this.f74753d > 1) {
                return true;
            }
            return false;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74755b;

        public b(int i10, long j10) {
            io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
            this.f74754a = i10;
            this.f74755b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.c0.n f74756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.c0.q f74757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f74758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74759d;

        public c(io.odeeo.internal.c0.n nVar, io.odeeo.internal.c0.q qVar, IOException iOException, int i10) {
            this.f74756a = nVar;
            this.f74757b = qVar;
            this.f74758c = iOException;
            this.f74759d = i10;
        }
    }

    @Nullable
    b getFallbackSelectionFor(a aVar, c cVar);

    int getMinimumLoadableRetryCount(int i10);

    long getRetryDelayMsFor(c cVar);

    default void onLoadTaskConcluded(long j10) {
    }
}
