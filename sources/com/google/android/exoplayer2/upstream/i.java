package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface i {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f25188d;

        public a(int i10, int i11, int i12, int i13) {
            this.f25185a = i10;
            this.f25186b = i11;
            this.f25187c = i12;
            this.f25188d = i13;
        }

        public boolean isFallbackAvailable(int i10) {
            if (i10 == 1) {
                if (this.f25185a - this.f25186b <= 1) {
                    return false;
                }
            } else if (this.f25187c - this.f25188d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f25190b;

        public b(int i10, long j10) {
            Assertions.checkArgument(j10 >= 0);
            this.f25189a = i10;
            this.f25190b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LoadEventInfo f25191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t f25192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f25193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f25194d;

        public c(LoadEventInfo loadEventInfo, t tVar, IOException iOException, int i10) {
            this.f25191a = loadEventInfo;
            this.f25192b = tVar;
            this.f25193c = iOException;
            this.f25194d = i10;
        }
    }

    @Nullable
    b getFallbackSelectionFor(a aVar, c cVar);

    int getMinimumLoadableRetryCount(int i10);

    long getRetryDelayMsFor(c cVar);

    default void onLoadTaskConcluded(long j10) {
    }
}
