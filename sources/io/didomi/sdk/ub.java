package io.didomi.sdk;

import android.text.Spanned;
import io.didomi.sdk.ob;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ub implements ob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Spanned f68045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Spanned f68046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f68047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f68048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f68049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final ob.a f68050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f68051g;

    public ub(@NotNull Spanned label, @Nullable Spanned spanned, @Nullable String str, @NotNull String privacyPolicyURL) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(privacyPolicyURL, "privacyPolicyURL");
        this.f68045a = label;
        this.f68046b = spanned;
        this.f68047c = str;
        this.f68048d = privacyPolicyURL;
        this.f68049e = -2L;
        this.f68050f = ob.a.f67033e;
        this.f68051g = true;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f68050f;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f68051g;
    }

    @NotNull
    public final Spanned d() {
        return this.f68045a;
    }

    @Nullable
    public final String e() {
        return this.f68047c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        return Intrinsics.areEqual(this.f68045a, ubVar.f68045a) && Intrinsics.areEqual(this.f68046b, ubVar.f68046b) && Intrinsics.areEqual(this.f68047c, ubVar.f68047c) && Intrinsics.areEqual(this.f68048d, ubVar.f68048d);
    }

    @Nullable
    public final Spanned f() {
        return this.f68046b;
    }

    @NotNull
    public final String g() {
        return this.f68048d;
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f68049e;
    }

    public int hashCode() {
        int iHashCode = this.f68045a.hashCode() * 31;
        Spanned spanned = this.f68046b;
        int iHashCode2 = (iHashCode + (spanned == null ? 0 : spanned.hashCode())) * 31;
        String str = this.f68047c;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.f68048d.hashCode();
    }

    @NotNull
    public String toString() {
        Spanned spanned = this.f68045a;
        Spanned spanned2 = this.f68046b;
        return "PurposeDisplayHeader(label=" + ((Object) spanned) + ", privacyPolicyLabel=" + ((Object) spanned2) + ", privacyPolicyAccessibilityAction=" + this.f68047c + ", privacyPolicyURL=" + this.f68048d + ")";
    }
}
