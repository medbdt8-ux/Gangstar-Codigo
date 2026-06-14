package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class al {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f65229j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final al f65230k = new al();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f65231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private Set<InternalPurpose> f65232b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private Set<InternalPurpose> f65233c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private Set<InternalPurpose> f65234d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private Set<InternalPurpose> f65235e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Set<InternalVendor> f65236f = new LinkedHashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private Set<InternalVendor> f65237g = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private Set<InternalVendor> f65238h = new LinkedHashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private Set<InternalVendor> f65239i = new LinkedHashSet();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final al a() {
            return al.f65230k;
        }

        private a() {
        }
    }

    @NotNull
    public final Set<InternalPurpose> b() {
        return this.f65233c;
    }

    public final void c(@NotNull Set<InternalPurpose> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65233c = set;
    }

    @NotNull
    public final Set<InternalPurpose> d() {
        return this.f65235e;
    }

    public final void e(@NotNull Set<InternalPurpose> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65235e = set;
    }

    @NotNull
    public final Set<InternalPurpose> f() {
        return this.f65232b;
    }

    public final void g(@NotNull Set<InternalPurpose> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65232b = set;
    }

    @NotNull
    public final Set<InternalPurpose> h() {
        return this.f65234d;
    }

    public final void i(@NotNull Set<InternalPurpose> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65234d = set;
    }

    public final void j(@NotNull Set<InternalVendor> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65238h = set;
    }

    public final void a(@NotNull ConsentToken consentToken, @NotNull Collection<InternalPurpose> requiredPurposes, @NotNull Collection<InternalPurpose> requiredLegIntPurposes) {
        Intrinsics.checkNotNullParameter(consentToken, "consentToken");
        Intrinsics.checkNotNullParameter(requiredPurposes, "requiredPurposes");
        Intrinsics.checkNotNullParameter(requiredLegIntPurposes, "requiredLegIntPurposes");
        if (this.f65231a) {
            return;
        }
        this.f65232b = a(consentToken.getEnabledPurposes().values(), requiredPurposes);
        this.f65233c = a(consentToken.getDisabledPurposes().values(), requiredPurposes);
        this.f65236f = kotlin.collections.b0.toMutableSet(consentToken.getEnabledVendors().values());
        this.f65237g = kotlin.collections.b0.toMutableSet(consentToken.getDisabledVendors().values());
        a(consentToken, requiredLegIntPurposes);
        this.f65238h = kotlin.collections.b0.toMutableSet(consentToken.getEnabledLegitimateVendors().values());
        this.f65239i = kotlin.collections.b0.toMutableSet(consentToken.getDisabledLegitimateVendors().values());
        this.f65231a = true;
    }

    public final void b(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        x8.b(this.f65234d, purpose);
        this.f65235e.add(purpose);
    }

    @NotNull
    public final Set<InternalVendor> c() {
        return this.f65237g;
    }

    public final void d(@NotNull Set<InternalVendor> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65237g = set;
    }

    @NotNull
    public final Set<InternalVendor> e() {
        return this.f65239i;
    }

    public final void f(@NotNull Set<InternalVendor> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65239i = set;
    }

    @NotNull
    public final Set<InternalVendor> g() {
        return this.f65236f;
    }

    public final void h(@NotNull Set<InternalVendor> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f65236f = set;
    }

    @NotNull
    public final Set<InternalVendor> i() {
        return this.f65238h;
    }

    public final void j() {
        this.f65231a = false;
        this.f65232b = new LinkedHashSet();
        this.f65233c = new LinkedHashSet();
        this.f65234d = new LinkedHashSet();
        this.f65235e = new LinkedHashSet();
        this.f65236f = new LinkedHashSet();
        this.f65237g = new LinkedHashSet();
        this.f65238h = new LinkedHashSet();
        this.f65239i = new LinkedHashSet();
    }

    public final void c(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        x8.b(this.f65233c, purpose);
        this.f65232b.add(purpose);
    }

    public final void d(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        x8.b(this.f65235e, purpose);
        this.f65234d.add(purpose);
    }

    public final void e(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        x8.b(this.f65232b, purpose);
        x8.b(this.f65233c, purpose);
    }

    public final void b(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f65238h.remove(vendor);
        this.f65239i.add(vendor);
    }

    public final void c(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f65237g.remove(vendor);
        this.f65236f.add(vendor);
    }

    public final void d(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f65239i.remove(vendor);
        this.f65238h.add(vendor);
    }

    public final void e(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f65236f.remove(vendor);
        this.f65237g.remove(vendor);
    }

    public final void b(@NotNull Set<InternalPurpose> requiredLegIntPurposes) {
        Intrinsics.checkNotNullParameter(requiredLegIntPurposes, "requiredLegIntPurposes");
        for (InternalPurpose internalPurpose : requiredLegIntPurposes) {
            if (!x8.a(this.f65235e, internalPurpose)) {
                this.f65234d.add(internalPurpose);
            }
        }
    }

    public final void a(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        x8.b(this.f65232b, purpose);
        this.f65233c.add(purpose);
    }

    public final void a(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f65236f.remove(vendor);
        this.f65237g.add(vendor);
    }

    private final void a(ConsentToken consentToken, Collection<InternalPurpose> collection) {
        if (f1.x(consentToken)) {
            this.f65234d = kotlin.collections.b0.toMutableSet(collection);
            this.f65235e = new LinkedHashSet();
            return;
        }
        Collection<InternalPurpose> collectionValues = consentToken.getDisabledLegitimatePurposes().values();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collection) {
            if (x8.a(collectionValues, (InternalPurpose) obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        this.f65234d = kotlin.collections.b0.toMutableSet((List) pair.component2());
        this.f65235e = kotlin.collections.b0.toMutableSet(list);
    }

    public final void a(@NotNull Set<InternalPurpose> requiredConsentPurposes) {
        Intrinsics.checkNotNullParameter(requiredConsentPurposes, "requiredConsentPurposes");
        for (InternalPurpose internalPurpose : requiredConsentPurposes) {
            if (!x8.a(this.f65232b, internalPurpose)) {
                this.f65233c.add(internalPurpose);
            }
        }
    }

    private final Set<InternalPurpose> a(Collection<InternalPurpose> collection, Collection<InternalPurpose> collection2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            InternalPurpose internalPurpose = (InternalPurpose) obj;
            if (collection2 != null && x8.a(collection2, internalPurpose)) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toMutableSet(arrayList);
    }
}
