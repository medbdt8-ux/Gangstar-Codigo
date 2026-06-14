package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
abstract class c implements j {
    c() {
    }

    @Override // com.google.common.hash.j
    public abstract /* synthetic */ int bits();

    @Override // com.google.common.hash.j
    public HashCode hashBytes(byte[] bArr) {
        return hashBytes(bArr, 0, bArr.length);
    }

    @Override // com.google.common.hash.j
    public HashCode hashInt(int i10) {
        return newHasher(4).putInt(i10).hash();
    }

    @Override // com.google.common.hash.j
    public HashCode hashLong(long j10) {
        return newHasher(8).putLong(j10).hash();
    }

    @Override // com.google.common.hash.j
    public <T> HashCode hashObject(T t10, Funnel<? super T> funnel) {
        return newHasher().putObject(t10, funnel).hash();
    }

    @Override // com.google.common.hash.j
    public HashCode hashString(CharSequence charSequence, Charset charset) {
        return newHasher().putString(charSequence, charset).hash();
    }

    @Override // com.google.common.hash.j
    public HashCode hashUnencodedChars(CharSequence charSequence) {
        return newHasher(charSequence.length() * 2).putUnencodedChars(charSequence).hash();
    }

    @Override // com.google.common.hash.j
    public abstract /* synthetic */ k newHasher();

    @Override // com.google.common.hash.j
    public k newHasher(int i10) {
        Preconditions.checkArgument(i10 >= 0, "expectedInputSize must be >= 0 but was %s", i10);
        return newHasher();
    }

    @Override // com.google.common.hash.j
    public HashCode hashBytes(byte[] bArr, int i10, int i11) {
        Preconditions.checkPositionIndexes(i10, i10 + i11, bArr.length);
        return newHasher(i11).putBytes(bArr, i10, i11).hash();
    }

    @Override // com.google.common.hash.j
    public HashCode hashBytes(ByteBuffer byteBuffer) {
        return newHasher(byteBuffer.remaining()).putBytes(byteBuffer).hash();
    }
}
