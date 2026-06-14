package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class rc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("purposes")
    @Nullable
    private final Map<String, g0> f67518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("specialPurposes")
    @Nullable
    private final Map<String, g0> f67519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("features")
    @Nullable
    private final Map<String, g0> f67520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("specialFeatures")
    @Nullable
    private final Map<String, g0> f67521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("dataCategories")
    @Nullable
    private final Map<String, g0> f67522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67527j;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = rc.this.f67522e;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = rc.this.f67520c;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = rc.this.f67518a;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = rc.this.f67521d;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = rc.this.f67519b;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    public rc() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rc)) {
            return false;
        }
        rc rcVar = (rc) obj;
        return Intrinsics.areEqual(this.f67518a, rcVar.f67518a) && Intrinsics.areEqual(this.f67519b, rcVar.f67519b) && Intrinsics.areEqual(this.f67520c, rcVar.f67520c) && Intrinsics.areEqual(this.f67521d, rcVar.f67521d) && Intrinsics.areEqual(this.f67522e, rcVar.f67522e);
    }

    public int hashCode() {
        Map<String, g0> map = this.f67518a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, g0> map2 = this.f67519b;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, g0> map3 = this.f67520c;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, g0> map4 = this.f67521d;
        int iHashCode4 = (iHashCode3 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, g0> map5 = this.f67522e;
        return iHashCode4 + (map5 != null ? map5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PurposesTranslations(configPurposes=" + this.f67518a + ", internalSpecialPurposes=" + this.f67519b + ", internalFeatures=" + this.f67520c + ", internalSpecialFeatures=" + this.f67521d + ", internalDataCategories=" + this.f67522e + ")";
    }

    public rc(@Nullable Map<String, g0> map, @Nullable Map<String, g0> map2, @Nullable Map<String, g0> map3, @Nullable Map<String, g0> map4, @Nullable Map<String, g0> map5) {
        this.f67518a = map;
        this.f67519b = map2;
        this.f67520c = map3;
        this.f67521d = map4;
        this.f67522e = map5;
        this.f67523f = kotlin.g.lazy(new c());
        this.f67524g = kotlin.g.lazy(new e());
        this.f67525h = kotlin.g.lazy(new b());
        this.f67526i = kotlin.g.lazy(new d());
        this.f67527j = kotlin.g.lazy(new a());
    }

    @NotNull
    public final Map<String, g0> a() {
        return (Map) this.f67527j.getValue();
    }

    @NotNull
    public final Map<String, g0> b() {
        return (Map) this.f67525h.getValue();
    }

    @NotNull
    public final Map<String, g0> c() {
        return (Map) this.f67523f.getValue();
    }

    @NotNull
    public final Map<String, g0> d() {
        return (Map) this.f67526i.getValue();
    }

    @NotNull
    public final Map<String, g0> e() {
        return (Map) this.f67524g.getValue();
    }

    public /* synthetic */ rc(Map map, Map map2, Map map3, Map map4, Map map5, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2, (i10 & 4) != 0 ? null : map3, (i10 & 8) != 0 ? null : map4, (i10 & 16) != 0 ? null : map5);
    }
}
