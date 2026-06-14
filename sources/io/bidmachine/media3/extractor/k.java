package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.v;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public interface k {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f61747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61749d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f61746a = i10;
            this.f61747b = bArr;
            this.f61748c = i11;
            this.f61749d = i12;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f61746a == aVar.f61746a && this.f61748c == aVar.f61748c && this.f61749d == aVar.f61749d && Arrays.equals(this.f61747b, aVar.f61747b);
        }

        public int hashCode() {
            return (((((this.f61746a * 31) + Arrays.hashCode(this.f61747b)) * 31) + this.f61748c) * 31) + this.f61749d;
        }
    }

    default void durationUs(long j10) {
    }

    void format(Format format);

    default int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10) throws IOException {
        return sampleData(fVar, i10, z10, 0);
    }

    int sampleData(io.bidmachine.media3.common.f fVar, int i10, boolean z10, int i11) throws IOException;

    void sampleData(v vVar, int i10, int i11);

    void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable a aVar);

    default void sampleData(v vVar, int i10) {
        sampleData(vVar, i10, 0);
    }
}
