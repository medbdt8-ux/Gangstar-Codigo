package io.odeeo.internal.b1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f70406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f70407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f70408c;

    public a(@NotNull String mediationName, @NotNull String mediationVersion, @NotNull String adapterVersion) {
        Intrinsics.checkNotNullParameter(mediationName, "mediationName");
        Intrinsics.checkNotNullParameter(mediationVersion, "mediationVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        this.f70406a = mediationName;
        this.f70407b = mediationVersion;
        this.f70408c = adapterVersion;
    }

    public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f70406a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f70407b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f70408c;
        }
        return aVar.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f70406a;
    }

    @NotNull
    public final String component2() {
        return this.f70407b;
    }

    @NotNull
    public final String component3() {
        return this.f70408c;
    }

    @NotNull
    public final a copy(@NotNull String mediationName, @NotNull String mediationVersion, @NotNull String adapterVersion) {
        Intrinsics.checkNotNullParameter(mediationName, "mediationName");
        Intrinsics.checkNotNullParameter(mediationVersion, "mediationVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        return new a(mediationName, mediationVersion, adapterVersion);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f70406a, aVar.f70406a) && Intrinsics.areEqual(this.f70407b, aVar.f70407b) && Intrinsics.areEqual(this.f70408c, aVar.f70408c);
    }

    @NotNull
    public final String getAdapterVersion() {
        return this.f70408c;
    }

    @NotNull
    public final String getMediationName() {
        return this.f70406a;
    }

    @NotNull
    public final String getMediationVersion() {
        return this.f70407b;
    }

    public int hashCode() {
        return (((this.f70406a.hashCode() * 31) + this.f70407b.hashCode()) * 31) + this.f70408c.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdapterInformation(mediationName=" + this.f70406a + ", mediationVersion=" + this.f70407b + ", adapterVersion=" + this.f70408c + ')';
    }
}
