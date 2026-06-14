package io.didomi.sdk;

import io.didomi.sdk.ob;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class tb implements sb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f67813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ob.a f67814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f67815d;

    public tb(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.f67812a = label;
        this.f67813b = -5L;
        this.f67814c = ob.a.f67035g;
        this.f67815d = true;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f67814c;
    }

    @Override // io.didomi.sdk.sb
    @NotNull
    public String b() {
        return this.f67812a;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f67815d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tb) && Intrinsics.areEqual(this.f67812a, ((tb) obj).f67812a);
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f67813b;
    }

    public int hashCode() {
        return this.f67812a.hashCode();
    }

    @NotNull
    public String toString() {
        return "PurposeDisplayFooterVendor(label=" + this.f67812a + ")";
    }
}
