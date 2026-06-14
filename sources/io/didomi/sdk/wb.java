package io.didomi.sdk;

import io.didomi.sdk.ob;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class wb implements ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f68329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f68330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f68331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final ob.a f68332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f68333e;

    public wb(@NotNull String label, @Nullable String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.f68329a = label;
        this.f68330b = str;
        this.f68331c = -7L;
        this.f68332d = ob.a.f67036h;
        this.f68333e = true;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f68332d;
    }

    @NotNull
    public final String b() {
        return this.f68329a;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f68333e;
    }

    @Nullable
    public final String d() {
        return this.f68330b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return Intrinsics.areEqual(this.f68329a, wbVar.f68329a) && Intrinsics.areEqual(this.f68330b, wbVar.f68330b);
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f68331c;
    }

    public int hashCode() {
        int iHashCode = this.f68329a.hashCode() * 31;
        String str = this.f68330b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PurposeDisplaySdkStorageDisclosure(label=" + this.f68329a + ", accessibilityLabel=" + this.f68330b + ")";
    }
}
