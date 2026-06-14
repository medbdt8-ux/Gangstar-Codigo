package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f30635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f30636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ResultPoint[] f30638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BarcodeFormat f30639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f30640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f30641g;

    public f(String str, byte[] bArr, ResultPoint[] resultPointArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, resultPointArr, barcodeFormat, System.currentTimeMillis());
    }

    public void addResultPoints(ResultPoint[] resultPointArr) {
        ResultPoint[] resultPointArr2 = this.f30638d;
        if (resultPointArr2 == null) {
            this.f30638d = resultPointArr;
            return;
        }
        if (resultPointArr == null || resultPointArr.length <= 0) {
            return;
        }
        ResultPoint[] resultPointArr3 = new ResultPoint[resultPointArr2.length + resultPointArr.length];
        System.arraycopy(resultPointArr2, 0, resultPointArr3, 0, resultPointArr2.length);
        System.arraycopy(resultPointArr, 0, resultPointArr3, resultPointArr2.length, resultPointArr.length);
        this.f30638d = resultPointArr3;
    }

    public BarcodeFormat getBarcodeFormat() {
        return this.f30639e;
    }

    public int getNumBits() {
        return this.f30637c;
    }

    public byte[] getRawBytes() {
        return this.f30636b;
    }

    public Map<ResultMetadataType, Object> getResultMetadata() {
        return this.f30640f;
    }

    public ResultPoint[] getResultPoints() {
        return this.f30638d;
    }

    public String getText() {
        return this.f30635a;
    }

    public long getTimestamp() {
        return this.f30641g;
    }

    public void putAllMetadata(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map map2 = this.f30640f;
            if (map2 == null) {
                this.f30640f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void putMetadata(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f30640f == null) {
            this.f30640f = new EnumMap(ResultMetadataType.class);
        }
        this.f30640f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f30635a;
    }

    public f(String str, byte[] bArr, ResultPoint[] resultPointArr, BarcodeFormat barcodeFormat, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, resultPointArr, barcodeFormat, j10);
    }

    public f(String str, byte[] bArr, int i10, ResultPoint[] resultPointArr, BarcodeFormat barcodeFormat, long j10) {
        this.f30635a = str;
        this.f30636b = bArr;
        this.f30637c = i10;
        this.f30638d = resultPointArr;
        this.f30639e = barcodeFormat;
        this.f30640f = null;
        this.f30641g = j10;
    }
}
