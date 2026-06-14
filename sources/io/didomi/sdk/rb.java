package io.didomi.sdk;

import io.didomi.sdk.ob;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class rb implements ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f67514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f67515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final ob.a f67516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f67517e;

    public rb(@NotNull String titleLabel, @NotNull String descriptionLabel) {
        Intrinsics.checkNotNullParameter(titleLabel, "titleLabel");
        Intrinsics.checkNotNullParameter(descriptionLabel, "descriptionLabel");
        this.f67513a = titleLabel;
        this.f67514b = descriptionLabel;
        this.f67515c = -1L;
        this.f67516d = ob.a.f67032d;
        this.f67517e = true;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f67516d;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f67517e;
    }

    @NotNull
    public final String d() {
        return this.f67514b;
    }

    @NotNull
    public final String e() {
        return this.f67513a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        return Intrinsics.areEqual(this.f67513a, rbVar.f67513a) && Intrinsics.areEqual(this.f67514b, rbVar.f67514b);
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f67515c;
    }

    public int hashCode() {
        return (this.f67513a.hashCode() * 31) + this.f67514b.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurposeDisplayCategoryHeader(titleLabel=" + this.f67513a + ", descriptionLabel=" + this.f67514b + ")";
    }
}
