package io.odeeo.internal.i;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public interface x {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f72573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f72574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f72575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f72576d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f72573a = i10;
            this.f72574b = bArr;
            this.f72575c = i11;
            this.f72576d = i12;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f72573a == aVar.f72573a && this.f72575c == aVar.f72575c && this.f72576d == aVar.f72576d && Arrays.equals(this.f72574b, aVar.f72574b);
        }

        public int hashCode() {
            return (((((this.f72573a * 31) + Arrays.hashCode(this.f72574b)) * 31) + this.f72575c) * 31) + this.f72576d;
        }
    }

    void format(io.odeeo.internal.d.t tVar);

    default int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10) throws IOException {
        return sampleData(gVar, i10, z10, 0);
    }

    int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10, int i11) throws IOException;

    void sampleData(io.odeeo.internal.s0.x xVar, int i10, int i11);

    void sampleMetadata(long j10, int i10, int i11, int i12, @Nullable a aVar);

    default void sampleData(io.odeeo.internal.s0.x xVar, int i10) {
        sampleData(xVar, i10, 0);
    }
}
