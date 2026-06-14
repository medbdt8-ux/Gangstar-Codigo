package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f65897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f65898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f65899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f65900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f65901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f65902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f65903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f65904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private String f65905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final String f65906j;

    public gd(@Nullable String str, boolean z10, @Nullable String str2, int i10, @Nullable String str3, boolean z11, long j10, boolean z12) {
        this.f65897a = str;
        this.f65898b = z10;
        this.f65899c = str2;
        this.f65900d = i10;
        this.f65901e = str3;
        this.f65902f = z11;
        this.f65903g = j10;
        this.f65904h = z12;
        this.f65906j = "Didomi_CacheDate_" + str2;
    }

    public final void a(boolean z10) {
        this.f65904h = z10;
    }

    public final int b() {
        return this.f65900d;
    }

    @Nullable
    public final String c() {
        return this.f65899c;
    }

    @Nullable
    public final String d() {
        return this.f65901e;
    }

    @Nullable
    public final String e() {
        return this.f65905i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        return Intrinsics.areEqual(this.f65897a, gdVar.f65897a) && this.f65898b == gdVar.f65898b && Intrinsics.areEqual(this.f65899c, gdVar.f65899c) && this.f65900d == gdVar.f65900d && Intrinsics.areEqual(this.f65901e, gdVar.f65901e) && this.f65902f == gdVar.f65902f && this.f65903g == gdVar.f65903g && this.f65904h == gdVar.f65904h;
    }

    @Nullable
    public final String f() {
        return this.f65897a;
    }

    public final long g() {
        return this.f65903g;
    }

    public final boolean h() {
        return this.f65898b;
    }

    public int hashCode() {
        String str = this.f65897a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.f65898b)) * 31;
        String str2 = this.f65899c;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f65900d)) * 31;
        String str3 = this.f65901e;
        return ((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.f65902f)) * 31) + Long.hashCode(this.f65903g)) * 31) + Boolean.hashCode(this.f65904h);
    }

    public final boolean i() {
        return this.f65904h;
    }

    public final boolean j() {
        String str = this.f65899c;
        return !(str == null || kotlin.text.j.isBlank(str));
    }

    public final boolean k() {
        String str = this.f65897a;
        return !(str == null || kotlin.text.j.isBlank(str));
    }

    public final boolean l() {
        return this.f65902f;
    }

    public final boolean m() {
        return this.f65904h || this.f65903g > 0;
    }

    @NotNull
    public String toString() {
        return "RemoteFile(remoteFileURL=" + this.f65897a + ", validateRemoteFileAsJSON=" + this.f65898b + ", cacheFileName=" + this.f65899c + ", cacheFileExpirationInSeconds=" + this.f65900d + ", fallbackFilePathInAssets=" + this.f65901e + ", isUpdateCacheImmediately=" + this.f65902f + ", updateTimeout=" + this.f65903g + ", isBlockUntilUpdated=" + this.f65904h + ")";
    }

    public final void a(@Nullable String str) {
        this.f65905i = str;
    }

    @NotNull
    public final String a() {
        return this.f65906j;
    }

    public /* synthetic */ gd(String str, boolean z10, String str2, int i10, String str3, boolean z11, long j10, boolean z12, int i11, kotlin.jvm.internal.l lVar) {
        this(str, z10, str2, i10, str3, (i11 & 32) != 0 ? true : z11, (i11 & 64) != 0 ? 0L : j10, (i11 & 128) != 0 ? false : z12);
    }
}
