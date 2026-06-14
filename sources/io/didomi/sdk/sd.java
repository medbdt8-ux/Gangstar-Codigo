package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialFeature;
import io.didomi.sdk.qd;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sd implements qd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("purposes")
    @Nullable
    private final List<g0> f67656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(Didomi.VIEW_VENDORS)
    @Nullable
    private final List<i0> f67657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("specialFeatures")
    @Nullable
    private final List<g0> f67658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("languages")
    @Nullable
    private final qd.a f67659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("gdprCountryCodes")
    @Nullable
    private final List<String> f67660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private Map<String, String> f67661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private Map<String, String> f67662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67667l;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke() {
            List<String> list = sd.this.f67660e;
            return list == null ? kotlin.collections.b0.emptyList() : list;
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final qd.a invoke() {
            qd.a aVar = sd.this.f67659d;
            return aVar == null ? new qd.a(null, null, null, null, null, 31, null) : aVar;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<InternalPurpose> invoke() {
            List<InternalPurpose> listA;
            List list = sd.this.f67656a;
            return (list == null || (listA = h0.a(list)) == null) ? kotlin.collections.b0.emptyList() : listA;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SpecialFeature> invoke() {
            List<SpecialFeature> listB;
            List list = sd.this.f67658c;
            return (list == null || (listB = h0.b(list)) == null) ? kotlin.collections.b0.emptyList() : listB;
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<InternalVendor> invoke() {
            List<InternalVendor> listA;
            List list = sd.this.f67657b;
            return (list == null || (listA = j0.a(list)) == null) ? kotlin.collections.b0.emptyList() : listA;
        }
    }

    public sd() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd)) {
            return false;
        }
        sd sdVar = (sd) obj;
        return Intrinsics.areEqual(this.f67656a, sdVar.f67656a) && Intrinsics.areEqual(this.f67657b, sdVar.f67657b) && Intrinsics.areEqual(this.f67658c, sdVar.f67658c) && Intrinsics.areEqual(this.f67659d, sdVar.f67659d) && Intrinsics.areEqual(this.f67660e, sdVar.f67660e);
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public qd.a f() {
        return (qd.a) this.f67666k.getValue();
    }

    public int hashCode() {
        List<g0> list = this.f67656a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<i0> list2 = this.f67657b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<g0> list3 = this.f67658c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        qd.a aVar = this.f67659d;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<String> list4 = this.f67660e;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDKConfigurationTCFV2(configPurposes=" + this.f67656a + ", configVendors=" + this.f67657b + ", internalSpecialFeatures=" + this.f67658c + ", internalLanguages=" + this.f67659d + ", internalGdprCountryCodes=" + this.f67660e + ")";
    }

    public sd(@Nullable List<g0> list, @Nullable List<i0> list2, @Nullable List<g0> list3, @Nullable qd.a aVar, @Nullable List<String> list4) {
        this.f67656a = list;
        this.f67657b = list2;
        this.f67658c = list3;
        this.f67659d = aVar;
        this.f67660e = list4;
        this.f67661f = new LinkedHashMap();
        this.f67662g = new LinkedHashMap();
        this.f67663h = kotlin.g.lazy(new c());
        this.f67664i = kotlin.g.lazy(new e());
        this.f67665j = kotlin.g.lazy(new d());
        this.f67666k = kotlin.g.lazy(new b());
        this.f67667l = kotlin.g.lazy(new a());
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public List<InternalVendor> a() {
        return (List) this.f67664i.getValue();
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public List<SpecialFeature> b() {
        return (List) this.f67665j.getValue();
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public List<InternalPurpose> c() {
        return (List) this.f67663h.getValue();
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public Map<String, String> d() {
        return this.f67661f;
    }

    @Override // io.didomi.sdk.qd
    @NotNull
    public Map<String, String> e() {
        return this.f67662g;
    }

    public /* synthetic */ sd(List list, List list2, List list3, qd.a aVar, List list4, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? null : list4);
    }
}
