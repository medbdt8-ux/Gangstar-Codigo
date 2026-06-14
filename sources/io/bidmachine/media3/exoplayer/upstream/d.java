package io.bidmachine.media3.exoplayer.upstream;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.source.LoadEventInfo;
import io.bidmachine.media3.exoplayer.source.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61066d;

        public a(int i10, int i11, int i12, int i13) {
            this.f61063a = i10;
            this.f61064b = i11;
            this.f61065c = i12;
            this.f61066d = i13;
        }

        public boolean isFallbackAvailable(int i10) {
            if (i10 == 1) {
                if (this.f61063a - this.f61064b <= 1) {
                    return false;
                }
            } else if (this.f61065c - this.f61066d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f61068b;

        public b(int i10, long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f61067a = i10;
            this.f61068b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LoadEventInfo f61069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f61070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f61071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61072d;

        public c(LoadEventInfo loadEventInfo, x xVar, IOException iOException, int i10) {
            this.f61069a = loadEventInfo;
            this.f61070b = xVar;
            this.f61071c = iOException;
            this.f61072d = i10;
        }
    }

    @Nullable
    b getFallbackSelectionFor(a aVar, c cVar);

    int getMinimumLoadableRetryCount(int i10);

    long getRetryDelayMsFor(c cVar);

    default void onLoadTaskConcluded(long j10) {
    }
}
