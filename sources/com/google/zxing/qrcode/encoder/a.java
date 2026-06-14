package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes7.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f30880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f30881b;

    a(byte[] bArr, byte[] bArr2) {
        this.f30880a = bArr;
        this.f30881b = bArr2;
    }

    public byte[] getDataBytes() {
        return this.f30880a;
    }

    public byte[] getErrorCorrectionBytes() {
        return this.f30881b;
    }
}
