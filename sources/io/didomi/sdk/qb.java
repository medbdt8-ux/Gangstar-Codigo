package io.didomi.sdk;

import io.didomi.sdk.ob;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class qb implements xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f67368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f67369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f67370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private DidomiToggle.State f67371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final List<String> f67372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final List<String> f67373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f67374g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final String f67375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f67376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final ob.a f67377j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f67378k;

    public qb(@NotNull String label, @Nullable String str, boolean z10, @NotNull DidomiToggle.State state, @NotNull List<String> accessibilityStateActionDescription, @NotNull List<String> accessibilityStateDescription, boolean z11, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(accessibilityStateActionDescription, "accessibilityStateActionDescription");
        Intrinsics.checkNotNullParameter(accessibilityStateDescription, "accessibilityStateDescription");
        this.f67368a = label;
        this.f67369b = str;
        this.f67370c = z10;
        this.f67371d = state;
        this.f67372e = accessibilityStateActionDescription;
        this.f67373f = accessibilityStateDescription;
        this.f67374g = z11;
        this.f67375h = str2;
        this.f67376i = -3L;
        this.f67377j = ob.a.f67030b;
        this.f67378k = true;
    }

    public void a(@NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.f67371d = state;
    }

    @NotNull
    public final String b() {
        return this.f67368a;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f67378k;
    }

    public boolean d() {
        return this.f67374g;
    }

    @Nullable
    public final String e() {
        return this.f67375h;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qb)) {
            return false;
        }
        qb qbVar = (qb) obj;
        return Intrinsics.areEqual(this.f67368a, qbVar.f67368a) && Intrinsics.areEqual(this.f67369b, qbVar.f67369b) && this.f67370c == qbVar.f67370c && this.f67371d == qbVar.f67371d && Intrinsics.areEqual(this.f67372e, qbVar.f67372e) && Intrinsics.areEqual(this.f67373f, qbVar.f67373f) && this.f67374g == qbVar.f67374g && Intrinsics.areEqual(this.f67375h, qbVar.f67375h);
    }

    @Nullable
    public final String f() {
        return this.f67369b;
    }

    @NotNull
    public List<String> g() {
        return this.f67372e;
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f67376i;
    }

    @NotNull
    public List<String> h() {
        return this.f67373f;
    }

    public int hashCode() {
        int iHashCode = this.f67368a.hashCode() * 31;
        String str = this.f67369b;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f67370c)) * 31) + this.f67371d.hashCode()) * 31) + this.f67372e.hashCode()) * 31) + this.f67373f.hashCode()) * 31) + Boolean.hashCode(this.f67374g)) * 31;
        String str2 = this.f67375h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean i() {
        return this.f67370c;
    }

    @NotNull
    public DidomiToggle.State j() {
        return this.f67371d;
    }

    @NotNull
    public String toString() {
        return "PurposeDisplayBulkAction(label=" + this.f67368a + ", accessibilityLabel=" + this.f67369b + ", shouldHideToggle=" + this.f67370c + ", state=" + this.f67371d + ", accessibilityStateActionDescription=" + this.f67372e + ", accessibilityStateDescription=" + this.f67373f + ", accessibilityAnnounceState=" + this.f67374g + ", accessibilityAnnounceStateLabel=" + this.f67375h + ")";
    }

    public void a(boolean z10) {
        this.f67374g = z10;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f67377j;
    }

    public /* synthetic */ qb(String str, String str2, boolean z10, DidomiToggle.State state, List list, List list2, boolean z11, String str3, int i10, kotlin.jvm.internal.l lVar) {
        this(str, str2, (i10 & 4) != 0 ? false : z10, state, list, list2, z11, str3);
    }
}
