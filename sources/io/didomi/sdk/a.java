package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f65137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f65138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f65139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f65140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f65141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f65142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final Integer f65143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final b f65144h;

    public a() {
        this(null, null, null, false, null, 0, null, null, 255, null);
    }

    @NotNull
    public final a a(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, int i10, @Nullable Integer num, @Nullable b bVar) {
        return new a(str, str2, str3, z10, str4, i10, num, bVar);
    }

    public final int b() {
        return this.f65142f;
    }

    public final boolean c() {
        return this.f65140d;
    }

    @Nullable
    public final String d() {
        return this.f65141e;
    }

    @Nullable
    public final Integer e() {
        return this.f65143g;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f65137a, aVar.f65137a) && Intrinsics.areEqual(this.f65138b, aVar.f65138b) && Intrinsics.areEqual(this.f65139c, aVar.f65139c) && this.f65140d == aVar.f65140d && Intrinsics.areEqual(this.f65141e, aVar.f65141e) && this.f65142f == aVar.f65142f && Intrinsics.areEqual(this.f65143g, aVar.f65143g) && this.f65144h == aVar.f65144h;
    }

    @Nullable
    public final b f() {
        return this.f65144h;
    }

    @Nullable
    public final String g() {
        return this.f65137a;
    }

    @Nullable
    public final String h() {
        return this.f65139c;
    }

    public int hashCode() {
        String str = this.f65137a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65138b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65139c;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.f65140d)) * 31;
        String str4 = this.f65141e;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.f65142f)) * 31;
        Integer num = this.f65143g;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        b bVar = this.f65144h;
        return iHashCode5 + (bVar != null ? bVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Accessibility(label=" + this.f65137a + ", actionDescription=" + this.f65138b + ", stateDescription=" + this.f65139c + ", announceState=" + this.f65140d + ", announceStateLabel=" + this.f65141e + ", actionId=" + this.f65142f + ", collectionItemPosition=" + this.f65143g + ", customClassName=" + this.f65144h + ")";
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z10, @Nullable String str4, int i10, @Nullable Integer num, @Nullable b bVar) {
        this.f65137a = str;
        this.f65138b = str2;
        this.f65139c = str3;
        this.f65140d = z10;
        this.f65141e = str4;
        this.f65142f = i10;
        this.f65143g = num;
        this.f65144h = bVar;
    }

    @Nullable
    public final String a() {
        return this.f65138b;
    }

    public /* synthetic */ a(String str, String str2, String str3, boolean z10, String str4, int i10, Integer num, b bVar, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? 16 : i10, (i11 & 64) != 0 ? null : num, (i11 & 128) == 0 ? bVar : null);
    }
}
