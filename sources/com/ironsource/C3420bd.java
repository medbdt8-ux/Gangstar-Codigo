package com.ironsource;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3420bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f36793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private String f36794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private int[] f36797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private int[] f36798f;

    public C3420bd() {
        this(false, null, false, 0, null, null, 63, null);
    }

    public final boolean a() {
        return this.f36793a;
    }

    @NotNull
    public final String b() {
        return this.f36794b;
    }

    public final boolean c() {
        return this.f36795c;
    }

    public final int d() {
        return this.f36796d;
    }

    @Nullable
    public final int[] e() {
        return this.f36797e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3420bd)) {
            return false;
        }
        C3420bd c3420bd = (C3420bd) obj;
        return this.f36793a == c3420bd.f36793a && Intrinsics.areEqual(this.f36794b, c3420bd.f36794b) && this.f36795c == c3420bd.f36795c && this.f36796d == c3420bd.f36796d && Intrinsics.areEqual(this.f36797e, c3420bd.f36797e) && Intrinsics.areEqual(this.f36798f, c3420bd.f36798f);
    }

    @Nullable
    public final int[] f() {
        return this.f36798f;
    }

    public final boolean g() {
        return this.f36795c;
    }

    public final int h() {
        return this.f36796d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        boolean z10 = this.f36793a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int iHashCode = ((r02 * 31) + this.f36794b.hashCode()) * 31;
        boolean z11 = this.f36795c;
        int iHashCode2 = (((iHashCode + (z11 ? 1 : z11)) * 31) + Integer.hashCode(this.f36796d)) * 31;
        int[] iArr = this.f36797e;
        int iHashCode3 = (iHashCode2 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.f36798f;
        return iHashCode3 + (iArr2 != null ? Arrays.hashCode(iArr2) : 0);
    }

    public final boolean i() {
        return this.f36793a;
    }

    @NotNull
    public final String j() {
        return this.f36794b;
    }

    @Nullable
    public final int[] k() {
        return this.f36798f;
    }

    @Nullable
    public final int[] l() {
        return this.f36797e;
    }

    @NotNull
    public String toString() {
        return "PixelSettings(pixelEventsEnabled=" + this.f36793a + ", pixelEventsUrl=" + this.f36794b + ", pixelEventsCompression=" + this.f36795c + ", pixelEventsCompressionLevel=" + this.f36796d + ", pixelOptOut=" + Arrays.toString(this.f36797e) + ", pixelOptIn=" + Arrays.toString(this.f36798f) + ")";
    }

    public C3420bd(boolean z10, @NotNull String pixelEventsUrl, boolean z11, int i10, @Nullable int[] iArr, @Nullable int[] iArr2) {
        Intrinsics.checkNotNullParameter(pixelEventsUrl, "pixelEventsUrl");
        this.f36793a = z10;
        this.f36794b = pixelEventsUrl;
        this.f36795c = z11;
        this.f36796d = i10;
        this.f36797e = iArr;
        this.f36798f = iArr2;
    }

    @NotNull
    public final C3420bd a(boolean z10, @NotNull String pixelEventsUrl, boolean z11, int i10, @Nullable int[] iArr, @Nullable int[] iArr2) {
        Intrinsics.checkNotNullParameter(pixelEventsUrl, "pixelEventsUrl");
        return new C3420bd(z10, pixelEventsUrl, z11, i10, iArr, iArr2);
    }

    public final void b(boolean z10) {
        this.f36793a = z10;
    }

    public static /* synthetic */ C3420bd a(C3420bd c3420bd, boolean z10, String str, boolean z11, int i10, int[] iArr, int[] iArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = c3420bd.f36793a;
        }
        if ((i11 & 2) != 0) {
            str = c3420bd.f36794b;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            z11 = c3420bd.f36795c;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            i10 = c3420bd.f36796d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            iArr = c3420bd.f36797e;
        }
        int[] iArr3 = iArr;
        if ((i11 & 32) != 0) {
            iArr2 = c3420bd.f36798f;
        }
        return c3420bd.a(z10, str2, z12, i12, iArr3, iArr2);
    }

    public final void b(@Nullable int[] iArr) {
        this.f36797e = iArr;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f36794b = str;
    }

    public final void a(boolean z10) {
        this.f36795c = z10;
    }

    public final void a(int i10) {
        this.f36796d = i10;
    }

    public final void a(@Nullable int[] iArr) {
        this.f36798f = iArr;
    }

    public /* synthetic */ C3420bd(boolean z10, String str, boolean z11, int i10, int[] iArr, int[] iArr2, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? C3437cd.f36865a : str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? -1 : i10, (i11 & 16) != 0 ? null : iArr, (i11 & 32) != 0 ? null : iArr2);
    }
}
