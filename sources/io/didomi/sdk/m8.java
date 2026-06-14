package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m8 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f66560e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f66561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f66562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f66563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f66564d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final m8 a(@NotNull al userChoicesInfoProvider) {
            Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
            return new m8(kotlin.collections.b0.toSet(userChoicesInfoProvider.f()), kotlin.collections.b0.toSet(userChoicesInfoProvider.b()), kotlin.collections.b0.toSet(userChoicesInfoProvider.h()), kotlin.collections.b0.toSet(userChoicesInfoProvider.d()));
        }

        private a() {
        }
    }

    public m8(@NotNull Set<InternalPurpose> enabledPurposes, @NotNull Set<InternalPurpose> disabledPurposes, @NotNull Set<InternalPurpose> enabledLegitimatePurposes, @NotNull Set<InternalPurpose> disabledLegitimatePurposes) {
        Intrinsics.checkNotNullParameter(enabledPurposes, "enabledPurposes");
        Intrinsics.checkNotNullParameter(disabledPurposes, "disabledPurposes");
        Intrinsics.checkNotNullParameter(enabledLegitimatePurposes, "enabledLegitimatePurposes");
        Intrinsics.checkNotNullParameter(disabledLegitimatePurposes, "disabledLegitimatePurposes");
        this.f66561a = enabledPurposes;
        this.f66562b = disabledPurposes;
        this.f66563c = enabledLegitimatePurposes;
        this.f66564d = disabledLegitimatePurposes;
    }

    @NotNull
    public final Set<InternalPurpose> a() {
        return this.f66564d;
    }

    @NotNull
    public final Set<InternalPurpose> b() {
        return this.f66562b;
    }

    @NotNull
    public final Set<InternalPurpose> c() {
        return this.f66563c;
    }

    @NotNull
    public final Set<InternalPurpose> d() {
        return this.f66561a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return Intrinsics.areEqual(this.f66561a, m8Var.f66561a) && Intrinsics.areEqual(this.f66562b, m8Var.f66562b) && Intrinsics.areEqual(this.f66563c, m8Var.f66563c) && Intrinsics.areEqual(this.f66564d, m8Var.f66564d);
    }

    public int hashCode() {
        return (((((this.f66561a.hashCode() * 31) + this.f66562b.hashCode()) * 31) + this.f66563c.hashCode()) * 31) + this.f66564d.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitialPurposesHolder(enabledPurposes=" + this.f66561a + ", disabledPurposes=" + this.f66562b + ", enabledLegitimatePurposes=" + this.f66563c + ", disabledLegitimatePurposes=" + this.f66564d + ")";
    }
}
