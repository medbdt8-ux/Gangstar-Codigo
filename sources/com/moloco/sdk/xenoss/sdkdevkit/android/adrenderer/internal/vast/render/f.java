package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t f52317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f52318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f52319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f52322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f52323g;

    public f(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t tVar, @NotNull File localMediaResource, @Nullable Integer num, @NotNull String networkMediaResource, @Nullable String str, @NotNull h tracking, @Nullable e eVar) {
        Intrinsics.checkNotNullParameter(localMediaResource, "localMediaResource");
        Intrinsics.checkNotNullParameter(networkMediaResource, "networkMediaResource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.f52317a = tVar;
        this.f52318b = localMediaResource;
        this.f52319c = num;
        this.f52320d = networkMediaResource;
        this.f52321e = str;
        this.f52322f = tracking;
        this.f52323g = eVar;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t a() {
        return this.f52317a;
    }

    @NotNull
    public final File b() {
        return this.f52318b;
    }

    @Nullable
    public final Integer c() {
        return this.f52319c;
    }

    @NotNull
    public final String d() {
        return this.f52320d;
    }

    @Nullable
    public final String e() {
        return this.f52321e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f52317a, fVar.f52317a) && Intrinsics.areEqual(this.f52318b, fVar.f52318b) && Intrinsics.areEqual(this.f52319c, fVar.f52319c) && Intrinsics.areEqual(this.f52320d, fVar.f52320d) && Intrinsics.areEqual(this.f52321e, fVar.f52321e) && Intrinsics.areEqual(this.f52322f, fVar.f52322f) && Intrinsics.areEqual(this.f52323g, fVar.f52323g);
    }

    @NotNull
    public final h f() {
        return this.f52322f;
    }

    @Nullable
    public final e g() {
        return this.f52323g;
    }

    @Nullable
    public final String h() {
        return this.f52321e;
    }

    public int hashCode() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t tVar = this.f52317a;
        int iHashCode = (((tVar == null ? 0 : tVar.hashCode()) * 31) + this.f52318b.hashCode()) * 31;
        Integer num = this.f52319c;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.f52320d.hashCode()) * 31;
        String str = this.f52321e;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.f52322f.hashCode()) * 31;
        e eVar = this.f52323g;
        return iHashCode3 + (eVar != null ? eVar.hashCode() : 0);
    }

    @Nullable
    public final e i() {
        return this.f52323g;
    }

    @NotNull
    public final File j() {
        return this.f52318b;
    }

    @Nullable
    public final Integer k() {
        return this.f52319c;
    }

    @NotNull
    public final String l() {
        return this.f52320d;
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t m() {
        return this.f52317a;
    }

    @NotNull
    public final h n() {
        return this.f52322f;
    }

    @NotNull
    public String toString() {
        return "Linear(skipOffset=" + this.f52317a + ", localMediaResource=" + this.f52318b + ", localMediaResourceBitrate=" + this.f52319c + ", networkMediaResource=" + this.f52320d + ", clickThroughUrl=" + this.f52321e + ", tracking=" + this.f52322f + ", icon=" + this.f52323g + ')';
    }

    @NotNull
    public final f a(@Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t tVar, @NotNull File localMediaResource, @Nullable Integer num, @NotNull String networkMediaResource, @Nullable String str, @NotNull h tracking, @Nullable e eVar) {
        Intrinsics.checkNotNullParameter(localMediaResource, "localMediaResource");
        Intrinsics.checkNotNullParameter(networkMediaResource, "networkMediaResource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        return new f(tVar, localMediaResource, num, networkMediaResource, str, tracking, eVar);
    }

    public static /* synthetic */ f a(f fVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t tVar, File file, Integer num, String str, String str2, h hVar, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tVar = fVar.f52317a;
        }
        if ((i10 & 2) != 0) {
            file = fVar.f52318b;
        }
        File file2 = file;
        if ((i10 & 4) != 0) {
            num = fVar.f52319c;
        }
        Integer num2 = num;
        if ((i10 & 8) != 0) {
            str = fVar.f52320d;
        }
        String str3 = str;
        if ((i10 & 16) != 0) {
            str2 = fVar.f52321e;
        }
        String str4 = str2;
        if ((i10 & 32) != 0) {
            hVar = fVar.f52322f;
        }
        h hVar2 = hVar;
        if ((i10 & 64) != 0) {
            eVar = fVar.f52323g;
        }
        return fVar.a(tVar, file2, num2, str3, str4, hVar2, eVar);
    }
}
