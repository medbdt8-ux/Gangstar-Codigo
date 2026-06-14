package com.google.zxing.datamatrix.encoder;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public class SymbolInfo {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final SymbolInfo[] f30608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static SymbolInfo[] f30609j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f30610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f30615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30617h;

    static {
        SymbolInfo[] symbolInfoArr = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 48, 18, 18, 4), new SymbolInfo(false, 144, 56, 20, 20, 4), new SymbolInfo(false, 174, 68, 22, 22, 4), new SymbolInfo(false, 204, 84, 24, 24, 4, 102, 42), new SymbolInfo(false, 280, 112, 14, 14, 16, 140, 56), new SymbolInfo(false, 368, 144, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, 192, 18, 18, 16, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 48), new SymbolInfo(false, 576, 224, 20, 20, 16, 144, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, 174, 68), new SymbolInfo(false, 816, 336, 24, 24, 16, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 56), new SymbolInfo(false, 1050, 408, 18, 18, 36, 175, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f30608i = symbolInfoArr;
        f30609j = symbolInfoArr;
    }

    public SymbolInfo(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    private int a() {
        int i10 = this.f30615f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    private int b() {
        int i10 = this.f30615f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    private static SymbolInfo c(int i10, SymbolShapeHint symbolShapeHint, boolean z10) {
        return lookup(i10, symbolShapeHint, null, null, z10);
    }

    public static SymbolInfo lookup(int i10) {
        return c(i10, SymbolShapeHint.FORCE_NONE, true);
    }

    public static void overrideSymbolSet(SymbolInfo[] symbolInfoArr) {
        f30609j = symbolInfoArr;
    }

    public int getCodewordCount() {
        return this.f30611b + this.f30612c;
    }

    public final int getDataCapacity() {
        return this.f30611b;
    }

    public int getDataLengthForInterleavedBlock(int i10) {
        return this.f30616g;
    }

    public final int getErrorCodewords() {
        return this.f30612c;
    }

    public final int getErrorLengthForInterleavedBlock(int i10) {
        return this.f30617h;
    }

    public int getInterleavedBlockCount() {
        return this.f30611b / this.f30616g;
    }

    public final int getSymbolDataHeight() {
        return b() * this.f30614e;
    }

    public final int getSymbolDataWidth() {
        return a() * this.f30613d;
    }

    public final int getSymbolHeight() {
        return getSymbolDataHeight() + (b() * 2);
    }

    public final int getSymbolWidth() {
        return getSymbolDataWidth() + (a() * 2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f30610a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f30613d);
        sb2.append('x');
        sb2.append(this.f30614e);
        sb2.append(", symbol size ");
        sb2.append(getSymbolWidth());
        sb2.append('x');
        sb2.append(getSymbolHeight());
        sb2.append(", symbol data size ");
        sb2.append(getSymbolDataWidth());
        sb2.append('x');
        sb2.append(getSymbolDataHeight());
        sb2.append(", codewords ");
        sb2.append(this.f30611b);
        sb2.append('+');
        sb2.append(this.f30612c);
        return sb2.toString();
    }

    SymbolInfo(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f30610a = z10;
        this.f30611b = i10;
        this.f30612c = i11;
        this.f30613d = i12;
        this.f30614e = i13;
        this.f30615f = i14;
        this.f30616g = i15;
        this.f30617h = i16;
    }

    public static SymbolInfo lookup(int i10, SymbolShapeHint symbolShapeHint) {
        return c(i10, symbolShapeHint, true);
    }

    public static SymbolInfo lookup(int i10, boolean z10, boolean z11) {
        return c(i10, z10 ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z11);
    }

    public static SymbolInfo lookup(int i10, SymbolShapeHint symbolShapeHint, com.google.zxing.c cVar, com.google.zxing.c cVar2, boolean z10) {
        for (SymbolInfo symbolInfo : f30609j) {
            if (!(symbolShapeHint == SymbolShapeHint.FORCE_SQUARE && symbolInfo.f30610a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || symbolInfo.f30610a) && ((cVar == null || (symbolInfo.getSymbolWidth() >= cVar.getWidth() && symbolInfo.getSymbolHeight() >= cVar.getHeight())) && ((cVar2 == null || (symbolInfo.getSymbolWidth() <= cVar2.getWidth() && symbolInfo.getSymbolHeight() <= cVar2.getHeight())) && i10 <= symbolInfo.f30611b)))) {
                return symbolInfo;
            }
        }
        if (!z10) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i10);
    }
}
