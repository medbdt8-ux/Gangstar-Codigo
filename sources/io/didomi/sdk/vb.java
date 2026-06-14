package io.didomi.sdk;

import io.didomi.sdk.ob;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class vb implements xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f68215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ob.a f68216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f68217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f68218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f68219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f68220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f68221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f68222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final String f68223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final String f68224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private DidomiToggle.State f68225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final List<String> f68226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final List<String> f68227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f68228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f68229o;

    public vb(long j10, @NotNull ob.a type, @NotNull String dataId, int i10, @NotNull String label, @NotNull String labelEssential, boolean z10, boolean z11, @NotNull String accessibilityLabel, @NotNull String accessibilityActionDescription, @NotNull DidomiToggle.State state, @NotNull List<String> accessibilityStateActionDescription, @NotNull List<String> accessibilityStateDescription, boolean z12) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(labelEssential, "labelEssential");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        Intrinsics.checkNotNullParameter(accessibilityActionDescription, "accessibilityActionDescription");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(accessibilityStateActionDescription, "accessibilityStateActionDescription");
        Intrinsics.checkNotNullParameter(accessibilityStateDescription, "accessibilityStateDescription");
        this.f68215a = j10;
        this.f68216b = type;
        this.f68217c = dataId;
        this.f68218d = i10;
        this.f68219e = label;
        this.f68220f = labelEssential;
        this.f68221g = z10;
        this.f68222h = z11;
        this.f68223i = accessibilityLabel;
        this.f68224j = accessibilityActionDescription;
        this.f68225k = state;
        this.f68226l = accessibilityStateActionDescription;
        this.f68227m = accessibilityStateDescription;
        this.f68228n = z12;
    }

    @Override // io.didomi.sdk.ob
    @NotNull
    public ob.a a() {
        return this.f68216b;
    }

    @NotNull
    public final String b() {
        return this.f68219e;
    }

    @Override // io.didomi.sdk.ob
    public boolean c() {
        return this.f68229o;
    }

    @NotNull
    public final String d() {
        return this.f68224j;
    }

    public boolean e() {
        return this.f68228n;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb)) {
            return false;
        }
        vb vbVar = (vb) obj;
        return this.f68215a == vbVar.f68215a && this.f68216b == vbVar.f68216b && Intrinsics.areEqual(this.f68217c, vbVar.f68217c) && this.f68218d == vbVar.f68218d && Intrinsics.areEqual(this.f68219e, vbVar.f68219e) && Intrinsics.areEqual(this.f68220f, vbVar.f68220f) && this.f68221g == vbVar.f68221g && this.f68222h == vbVar.f68222h && Intrinsics.areEqual(this.f68223i, vbVar.f68223i) && Intrinsics.areEqual(this.f68224j, vbVar.f68224j) && this.f68225k == vbVar.f68225k && Intrinsics.areEqual(this.f68226l, vbVar.f68226l) && Intrinsics.areEqual(this.f68227m, vbVar.f68227m) && this.f68228n == vbVar.f68228n;
    }

    @NotNull
    public final String f() {
        return this.f68223i;
    }

    @NotNull
    public List<String> g() {
        return this.f68226l;
    }

    @Override // io.didomi.sdk.ob
    public long getId() {
        return this.f68215a;
    }

    @NotNull
    public List<String> h() {
        return this.f68227m;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((Long.hashCode(this.f68215a) * 31) + this.f68216b.hashCode()) * 31) + this.f68217c.hashCode()) * 31) + Integer.hashCode(this.f68218d)) * 31) + this.f68219e.hashCode()) * 31) + this.f68220f.hashCode()) * 31) + Boolean.hashCode(this.f68221g)) * 31) + Boolean.hashCode(this.f68222h)) * 31) + this.f68223i.hashCode()) * 31) + this.f68224j.hashCode()) * 31) + this.f68225k.hashCode()) * 31) + this.f68226l.hashCode()) * 31) + this.f68227m.hashCode()) * 31) + Boolean.hashCode(this.f68228n);
    }

    @NotNull
    public final String i() {
        return this.f68217c;
    }

    public final boolean j() {
        return this.f68222h;
    }

    public final int k() {
        return this.f68218d;
    }

    @NotNull
    public final String l() {
        return this.f68220f;
    }

    @NotNull
    public DidomiToggle.State m() {
        return this.f68225k;
    }

    public final boolean n() {
        return this.f68221g;
    }

    @NotNull
    public String toString() {
        return "PurposeDisplayItem(id=" + this.f68215a + ", type=" + this.f68216b + ", dataId=" + this.f68217c + ", iconId=" + this.f68218d + ", label=" + this.f68219e + ", labelEssential=" + this.f68220f + ", isEssential=" + this.f68221g + ", hasTwoStates=" + this.f68222h + ", accessibilityLabel=" + this.f68223i + ", accessibilityActionDescription=" + this.f68224j + ", state=" + this.f68225k + ", accessibilityStateActionDescription=" + this.f68226l + ", accessibilityStateDescription=" + this.f68227m + ", accessibilityAnnounceState=" + this.f68228n + ")";
    }

    public void a(@NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.f68225k = state;
    }

    public void a(boolean z10) {
        this.f68228n = z10;
    }
}
