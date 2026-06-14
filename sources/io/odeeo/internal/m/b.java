package io.odeeo.internal.m;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f73318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f73319b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f73320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f73321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f73322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f73323d;

        public a(String str, String str2, long j10, long j11) {
            this.f73320a = str;
            this.f73321b = str2;
            this.f73322c = j10;
            this.f73323d = j11;
        }
    }

    public b(long j10, List<a> list) {
        this.f73318a = j10;
        this.f73319b = list;
    }

    @Nullable
    public io.odeeo.internal.a0.b getMotionPhotoMetadata(long j10) {
        long j11;
        if (this.f73319b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f73319b.size() - 1; size >= 0; size--) {
            a aVar = this.f73319b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f73320a) | z10;
            if (size == 0) {
                j12 -= aVar.f73323d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f73322c;
            }
            long j17 = j12;
            j12 = j11;
            if (!zEquals || j12 == j17) {
                z10 = zEquals;
            } else {
                j16 = j17 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j17;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new io.odeeo.internal.a0.b(j13, j14, this.f73318a, j15, j16);
    }
}
