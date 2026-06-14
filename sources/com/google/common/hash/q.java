package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public interface q {
    q putBoolean(boolean z10);

    q putByte(byte b10);

    q putBytes(ByteBuffer byteBuffer);

    q putBytes(byte[] bArr);

    q putBytes(byte[] bArr, int i10, int i11);

    q putChar(char c10);

    q putDouble(double d10);

    q putFloat(float f10);

    q putInt(int i10);

    q putLong(long j10);

    q putShort(short s10);

    q putString(CharSequence charSequence, Charset charset);

    q putUnencodedChars(CharSequence charSequence);
}
