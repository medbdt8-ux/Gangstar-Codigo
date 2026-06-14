package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.services.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f49155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f49156b;

    /* JADX WARN: Multi-variable type inference failed */
    public f() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final z a() {
        return this.f49155a;
    }

    @Nullable
    public final Integer b() {
        return this.f49156b;
    }

    @Nullable
    public final Integer c() {
        return this.f49156b;
    }

    @Nullable
    public final z d() {
        return this.f49155a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f49155a == fVar.f49155a && Intrinsics.areEqual(this.f49156b, fVar.f49156b);
    }

    public int hashCode() {
        z zVar = this.f49155a;
        int iHashCode = (zVar == null ? 0 : zVar.hashCode()) * 31;
        Integer num = this.f49156b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AudioSignal(muteSwitchState=" + this.f49155a + ", mediaVolume=" + this.f49156b + ')';
    }

    public f(@Nullable z zVar, @Nullable Integer num) {
        this.f49155a = zVar;
        this.f49156b = num;
    }

    @NotNull
    public final f a(@Nullable z zVar, @Nullable Integer num) {
        return new f(zVar, num);
    }

    public static /* synthetic */ f a(f fVar, z zVar, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            zVar = fVar.f49155a;
        }
        if ((i10 & 2) != 0) {
            num = fVar.f49156b;
        }
        return fVar.a(zVar, num);
    }

    public /* synthetic */ f(z zVar, Integer num, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : zVar, (i10 & 2) != 0 ? null : num);
    }
}
