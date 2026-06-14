package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public interface k extends q {
    HashCode hash();

    @Deprecated
    int hashCode();

    @Override // com.google.common.hash.q
    k putBoolean(boolean z10);

    @Override // com.google.common.hash.q
    k putByte(byte b10);

    @Override // com.google.common.hash.q
    k putBytes(ByteBuffer byteBuffer);

    @Override // com.google.common.hash.q
    k putBytes(byte[] bArr);

    @Override // com.google.common.hash.q
    k putBytes(byte[] bArr, int i10, int i11);

    @Override // com.google.common.hash.q
    k putChar(char c10);

    @Override // com.google.common.hash.q
    k putDouble(double d10);

    @Override // com.google.common.hash.q
    k putFloat(float f10);

    @Override // com.google.common.hash.q
    k putInt(int i10);

    @Override // com.google.common.hash.q
    k putLong(long j10);

    <T> k putObject(T t10, Funnel<? super T> funnel);

    @Override // com.google.common.hash.q
    k putShort(short s10);

    @Override // com.google.common.hash.q
    k putString(CharSequence charSequence, Charset charset);

    @Override // com.google.common.hash.q
    k putUnencodedChars(CharSequence charSequence);
}
