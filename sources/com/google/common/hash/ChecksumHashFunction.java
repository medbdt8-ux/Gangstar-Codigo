package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes6.dex */
final class ChecksumHashFunction extends c implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final l checksumSupplier;
    private final String toString;

    private final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Checksum f27628b;

        @Override // com.google.common.hash.a
        protected void b(byte b10) {
            this.f27628b.update(b10);
        }

        @Override // com.google.common.hash.a
        protected void e(byte[] bArr, int i10, int i11) {
            this.f27628b.update(bArr, i10, i11);
        }

        @Override // com.google.common.hash.a, com.google.common.hash.d, com.google.common.hash.k
        public HashCode hash() {
            long value = this.f27628b.getValue();
            return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
        }

        private b(Checksum checksum) {
            this.f27628b = (Checksum) Preconditions.checkNotNull(checksum);
        }
    }

    ChecksumHashFunction(l lVar, int i10, String str) {
        this.checksumSupplier = (l) Preconditions.checkNotNull(lVar);
        Preconditions.checkArgument(i10 == 32 || i10 == 64, "bits (%s) must be either 32 or 64", i10);
        this.bits = i10;
        this.toString = (String) Preconditions.checkNotNull(str);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        return new b((Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
