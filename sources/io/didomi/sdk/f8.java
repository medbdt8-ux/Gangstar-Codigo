package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.models.InternalVendor;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f8 implements d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("vendorListVersion")
    @Nullable
    private final Integer f65694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("lastUpdated")
    @Nullable
    private final String f65695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("features")
    @Nullable
    private final Map<String, g0> f65696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("purposes")
    @Nullable
    private final Map<String, g0> f65697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("specialFeatures")
    @Nullable
    private final Map<String, g0> f65698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName(Didomi.VIEW_VENDORS)
    @Nullable
    private final Map<String, i0> f65699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("specialPurposes")
    @Nullable
    private final Map<String, g0> f65700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("dataCategories")
    @Nullable
    private final Map<String, g0> f65701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("tcfPolicyVersion")
    @Nullable
    private final Integer f65702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f65712s;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = f8.this.f65701h;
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
            Map<String, g0> map = f8.this.f65696c;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Date invoke() {
            return e8.a(f8.this);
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
            Map<String, g0> mapH = f8.this.h();
            return mapH == null ? kotlin.collections.o0.emptyMap() : mapH;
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
            Map<String, g0> mapI = f8.this.i();
            return mapI == null ? kotlin.collections.o0.emptyMap() : mapI;
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, g0> invoke() {
            Map<String, g0> map = f8.this.f65700g;
            return map == null ? kotlin.collections.o0.emptyMap() : map;
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Integer num = f8.this.f65702i;
            return Integer.valueOf(num != null ? num.intValue() : 2);
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, InternalVendor> invoke() {
            Map map = f8.this.f65699f;
            if (map == null) {
                return kotlin.collections.o0.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), j0.a((i0) entry.getValue()));
            }
            return linkedHashMap;
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Integer num = f8.this.f65694a;
            return Integer.valueOf(num != null ? num.intValue() : 0);
        }
    }

    public f8() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    @NotNull
    public final f8 a(@Nullable Integer num, @Nullable String str, @Nullable Map<String, g0> map, @Nullable Map<String, g0> map2, @Nullable Map<String, g0> map3, @Nullable Map<String, i0> map4, @Nullable Map<String, g0> map5, @Nullable Map<String, g0> map6, @Nullable Integer num2) {
        return new f8(num, str, map, map2, map3, map4, map5, map6, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return Intrinsics.areEqual(this.f65694a, f8Var.f65694a) && Intrinsics.areEqual(this.f65695b, f8Var.f65695b) && Intrinsics.areEqual(this.f65696c, f8Var.f65696c) && Intrinsics.areEqual(this.f65697d, f8Var.f65697d) && Intrinsics.areEqual(this.f65698e, f8Var.f65698e) && Intrinsics.areEqual(this.f65699f, f8Var.f65699f) && Intrinsics.areEqual(this.f65700g, f8Var.f65700g) && Intrinsics.areEqual(this.f65701h, f8Var.f65701h) && Intrinsics.areEqual(this.f65702i, f8Var.f65702i);
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, g0> g() {
        return (Map) this.f65704k.getValue();
    }

    @Override // io.didomi.sdk.d8
    @Nullable
    public String getLastUpdated() {
        return this.f65695b;
    }

    @Override // io.didomi.sdk.d8
    public int getTcfPolicyVersion() {
        return ((Number) this.f65710q.getValue()).intValue();
    }

    @Override // io.didomi.sdk.d8
    public int getVersion() {
        return ((Number) this.f65703j.getValue()).intValue();
    }

    @Nullable
    public final Map<String, g0> h() {
        return this.f65697d;
    }

    public int hashCode() {
        Integer num = this.f65694a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f65695b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, g0> map = this.f65696c;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, g0> map2 = this.f65697d;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, g0> map3 = this.f65698e;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, i0> map4 = this.f65699f;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, g0> map5 = this.f65700g;
        int iHashCode7 = (iHashCode6 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, g0> map6 = this.f65701h;
        int iHashCode8 = (iHashCode7 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Integer num2 = this.f65702i;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    @Nullable
    public final Map<String, g0> i() {
        return this.f65698e;
    }

    @NotNull
    public String toString() {
        return "IABConfigurationTCFV2(internalVersion=" + this.f65694a + ", lastUpdated=" + this.f65695b + ", internalFeatures=" + this.f65696c + ", configPurposes=" + this.f65697d + ", internalSpecialFeatures=" + this.f65698e + ", configVendors=" + this.f65699f + ", internalSpecialPurposes=" + this.f65700g + ", internalDataCategories=" + this.f65701h + ", internalTcfPolicyVersion=" + this.f65702i + ")";
    }

    public f8(@Nullable Integer num, @Nullable String str, @Nullable Map<String, g0> map, @Nullable Map<String, g0> map2, @Nullable Map<String, g0> map3, @Nullable Map<String, i0> map4, @Nullable Map<String, g0> map5, @Nullable Map<String, g0> map6, @Nullable Integer num2) {
        this.f65694a = num;
        this.f65695b = str;
        this.f65696c = map;
        this.f65697d = map2;
        this.f65698e = map3;
        this.f65699f = map4;
        this.f65700g = map5;
        this.f65701h = map6;
        this.f65702i = num2;
        this.f65703j = kotlin.g.lazy(new i());
        this.f65704k = kotlin.g.lazy(new b());
        this.f65705l = kotlin.g.lazy(new h());
        this.f65706m = kotlin.g.lazy(new d());
        this.f65707n = kotlin.g.lazy(new e());
        this.f65708o = kotlin.g.lazy(new f());
        this.f65709p = kotlin.g.lazy(new a());
        this.f65710q = kotlin.g.lazy(new g());
        this.f65711r = kotlin.g.lazy(new c());
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, g0> b() {
        return (Map) this.f65707n.getValue();
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, g0> c() {
        return (Map) this.f65706m.getValue();
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, g0> d() {
        return (Map) this.f65708o.getValue();
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, g0> e() {
        return (Map) this.f65709p.getValue();
    }

    @Override // io.didomi.sdk.d8
    public int f() {
        return this.f65712s;
    }

    @Override // io.didomi.sdk.d8
    @NotNull
    public Map<String, InternalVendor> a() {
        return (Map) this.f65705l.getValue();
    }

    @Override // io.didomi.sdk.d8
    public void a(int i10) {
        this.f65712s = i10;
    }

    public /* synthetic */ f8(Integer num, String str, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Integer num2, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : map2, (i10 & 16) != 0 ? null : map3, (i10 & 32) != 0 ? null : map4, (i10 & 64) != 0 ? null : map5, (i10 & 128) != 0 ? null : map6, (i10 & 256) == 0 ? num2 : null);
    }
}
