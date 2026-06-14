package io.bidmachine.media3.extractor.jpeg;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f61736b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f61738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f61739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f61740d;

        public a(String str, String str2, long j10, long j11) {
            this.f61737a = str;
            this.f61738b = str2;
            this.f61739c = j10;
            this.f61740d = j11;
        }
    }

    public c(long j10, List<a> list) {
        this.f61735a = j10;
        this.f61736b = list;
    }

    @Nullable
    public r8.a getMotionPhotoMetadata(long j10) {
        long j11;
        if (this.f61736b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f61736b.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f61736b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f61737a) | z10;
            if (size == 0) {
                j12 -= aVar.f61740d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f61739c;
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
        return new r8.a(j13, j14, this.f61735a, j15, j16);
    }
}
