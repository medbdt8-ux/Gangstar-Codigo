package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public interface h {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f22101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f22103d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f22100a = i10;
            this.f22101b = bArr;
            this.f22102c = i11;
            this.f22103d = i12;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22100a == aVar.f22100a && this.f22102c == aVar.f22102c && this.f22103d == aVar.f22103d && Arrays.equals(this.f22101b, aVar.f22101b);
        }

        public int hashCode() {
            return (((((this.f22100a * 31) + Arrays.hashCode(this.f22101b)) * 31) + this.f22102c) * 31) + this.f22103d;
        }
    }

    void format(Format format);

    default int sampleData(f3.d dVar, int i10, boolean z10) throws IOException {
        return sampleData(dVar, i10, z10, 0);
    }

    int sampleData(f3.d dVar, int i10, boolean z10, int i11) throws IOException;

    void sampleData(q qVar, int i10, int i11);

    void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable a aVar);

    default void sampleData(q qVar, int i10) {
        sampleData(qVar, i10, 0);
    }
}
