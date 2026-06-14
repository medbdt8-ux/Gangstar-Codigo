package com.google.zxing.datamatrix.decoder;

import androidx.compose.material.MenuKt;
import com.google.zxing.FormatException;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class Version {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Version[] f30571h = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f30577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30578g;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30580b;

        int a() {
            return this.f30579a;
        }

        int b() {
            return this.f30580b;
        }

        private b(int i10, int i11) {
            this.f30579a = i10;
            this.f30580b = i11;
        }
    }

    private Version(int i10, int i11, int i12, int i13, int i14, c cVar) {
        this.f30572a = i10;
        this.f30573b = i11;
        this.f30574c = i12;
        this.f30575d = i13;
        this.f30576e = i14;
        this.f30577f = cVar;
        int iB = cVar.b();
        int iA = 0;
        for (b bVar : cVar.a()) {
            iA += bVar.a() * (bVar.b() + iB);
        }
        this.f30578g = iA;
    }

    private static Version[] a() {
        int i10 = 1;
        int i11 = 5;
        Version version = new Version(1, 10, 10, 8, 8, new c(i11, new b(i10, 3)));
        Version version2 = new Version(2, 12, 12, 10, 10, new c(7, new b(i10, i11)));
        Version version3 = new Version(3, 14, 14, 12, 12, new c(10, new b(i10, 8)));
        int i12 = 12;
        Version version4 = new Version(4, 16, 16, 14, 14, new c(i12, new b(i10, i12)));
        int i13 = 18;
        Version version5 = new Version(5, 18, 18, 16, 16, new c(14, new b(i10, i13)));
        Version version6 = new Version(6, 20, 20, 18, 18, new c(i13, new b(i10, 22)));
        Version version7 = new Version(7, 22, 22, 20, 20, new c(20, new b(i10, 30)));
        int i14 = 36;
        Version version8 = new Version(8, 24, 24, 22, 22, new c(24, new b(i10, i14)));
        Version version9 = new Version(9, 26, 26, 24, 24, new c(28, new b(i10, 44)));
        Version version10 = new Version(10, 32, 32, 14, 14, new c(i14, new b(i10, 62)));
        int i15 = 42;
        Version version11 = new Version(11, 36, 36, 16, 16, new c(i15, new b(i10, 86)));
        Version version12 = new Version(12, 40, 40, 18, 18, new c(48, new b(i10, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE)));
        int i16 = 56;
        Version version13 = new Version(13, 44, 44, 20, 20, new c(i16, new b(i10, 144)));
        Version version14 = new Version(14, 48, 48, 22, 22, new c(68, new b(i10, 174)));
        int i17 = 2;
        Version version15 = new Version(15, 52, 52, 24, 24, new c(i15, new b(i17, 102)));
        Version version16 = new Version(16, 64, 64, 14, 14, new c(i16, new b(i17, 140)));
        int i18 = 4;
        Version version17 = new Version(17, 72, 72, 16, 16, new c(36, new b(i18, 92)));
        Version version18 = new Version(18, 80, 80, 18, 18, new c(48, new b(i18, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE)));
        Version version19 = new Version(19, 88, 88, 20, 20, new c(i16, new b(i18, 144)));
        Version version20 = new Version(20, 96, 96, 22, 22, new c(68, new b(i18, 174)));
        int i19 = 6;
        Version version21 = new Version(21, 104, 104, 24, 24, new c(i16, new b(i19, Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE)));
        Version version22 = new Version(22, MenuKt.InTransitionDuration, MenuKt.InTransitionDuration, 18, 18, new c(68, new b(i19, 175)));
        int i20 = 32;
        return new Version[]{version, version2, version3, version4, version5, version6, version7, version8, version9, version10, version11, version12, version13, version14, version15, version16, version17, version18, version19, version20, version21, version22, new Version(23, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 20, 20, new c(62, new b(8, 163))), new Version(24, 144, 144, 22, 22, new c(62, new b(8, 156), new b(i17, 155))), new Version(25, 8, 18, 6, 16, new c(7, new b(1, 5))), new Version(26, 8, 32, 6, 14, new c(11, new b(1, 10))), new Version(27, 12, 26, 10, 24, new c(14, new b(1, 16))), new Version(28, 12, 36, 10, 16, new c(18, new b(1, 22))), new Version(29, 16, 36, 14, 16, new c(24, new b(1, i20))), new Version(30, 16, 48, 14, 22, new c(28, new b(1, 49))), new Version(31, 8, 48, 6, 22, new c(15, new b(1, 18))), new Version(32, 8, 64, 6, 14, new c(18, new b(1, 24))), new Version(33, 8, 80, 6, 18, new c(22, new b(1, i20))), new Version(34, 8, 96, 6, 22, new c(28, new b(1, 38))), new Version(35, 8, MenuKt.InTransitionDuration, 6, 18, new c(i20, new b(1, 49))), new Version(36, 8, 144, 6, 22, new c(36, new b(1, 63))), new Version(37, 12, 64, 10, 14, new c(27, new b(1, 43))), new Version(38, 12, 88, 10, 20, new c(36, new b(1, 64))), new Version(39, 16, 64, 14, 14, new c(36, new b(1, 62))), new Version(40, 20, 36, 18, 16, new c(28, new b(1, 44))), new Version(41, 20, 44, 18, 20, new c(34, new b(1, i16))), new Version(42, 20, 64, 18, 14, new c(42, new b(1, 84))), new Version(43, 22, 48, 20, 22, new c(38, new b(1, 72))), new Version(44, 24, 48, 22, 22, new c(41, new b(1, 80))), new Version(45, 24, 64, 22, 14, new c(46, new b(1, 108))), new Version(46, 26, 40, 24, 18, new c(38, new b(1, 70))), new Version(47, 26, 48, 24, 22, new c(42, new b(1, 90))), new Version(48, 26, 64, 24, 14, new c(50, new b(1, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE)))};
    }

    public static Version getVersionForDimensions(int i10, int i11) throws FormatException {
        if ((i10 & 1) != 0 || (i11 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        for (Version version : f30571h) {
            if (version.f30573b == i10 && version.f30574c == i11) {
                return version;
            }
        }
        throw FormatException.getFormatInstance();
    }

    public int getDataRegionSizeColumns() {
        return this.f30576e;
    }

    public int getDataRegionSizeRows() {
        return this.f30575d;
    }

    public int getSymbolSizeColumns() {
        return this.f30574c;
    }

    public int getSymbolSizeRows() {
        return this.f30573b;
    }

    public int getTotalCodewords() {
        return this.f30578g;
    }

    public int getVersionNumber() {
        return this.f30572a;
    }

    public String toString() {
        return String.valueOf(this.f30572a);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f30581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f30582b;

        b[] a() {
            return this.f30582b;
        }

        int b() {
            return this.f30581a;
        }

        private c(int i10, b bVar) {
            this.f30581a = i10;
            this.f30582b = new b[]{bVar};
        }

        private c(int i10, b bVar, b bVar2) {
            this.f30581a = i10;
            this.f30582b = new b[]{bVar, bVar2};
        }
    }
}
