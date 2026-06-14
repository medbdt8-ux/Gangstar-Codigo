package com.google.android.exoplayer2.extractor.jpeg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f22125b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f22128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f22129d;

        public a(String str, String str2, long j10, long j11) {
            this.f22126a = str;
            this.f22127b = str2;
            this.f22128c = j10;
            this.f22129d = j11;
        }
    }

    public b(long j10, List<a> list) {
        this.f22124a = j10;
        this.f22125b = list;
    }

    @Nullable
    public MotionPhotoMetadata getMotionPhotoMetadata(long j10) {
        long j11;
        if (this.f22125b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f22125b.size() - 1; size >= 0; size--) {
            a aVar = (a) this.f22125b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f22126a) | z10;
            if (size == 0) {
                j12 -= aVar.f22129d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f22128c;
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
        return new MotionPhotoMetadata(j13, j14, this.f22124a, j15, j16);
    }
}
