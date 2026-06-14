package io.didomi.sdk;

import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("id")
    @Nullable
    private final String f66016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("iabId")
    @Nullable
    private final String f66017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("name")
    @Nullable
    private final String f66018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("policyUrl")
    @Nullable
    private final String f66019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("namespace")
    @Nullable
    private final String f66020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("namespaces")
    @Nullable
    private final b f66021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName(alternate = {"purposeIds"}, value = "purposes")
    @Nullable
    private final List<String> f66022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("flexiblePurposes")
    @Nullable
    private final List<String> f66023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("specialPurposes")
    @Nullable
    private final List<String> f66024i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName(alternate = {"legIntPurposeIds"}, value = "legIntPurposes")
    @Nullable
    private final List<String> f66025j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("features")
    @Nullable
    private final List<String> f66026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("specialFeatures")
    @Nullable
    private final List<String> f66027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("cookieMaxAgeSeconds")
    @Nullable
    private final Long f66028m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("usesNonCookieAccess")
    @Nullable
    private final Boolean f66029n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SerializedName("deviceStorageDisclosureUrl")
    @Nullable
    private final String f66030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SerializedName("dataDeclaration")
    @Nullable
    private final Set<String> f66031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SerializedName("dataRetention")
    @Nullable
    private final a f66032q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @SerializedName("urls")
    @Nullable
    private final List<d> f66033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SerializedName("didomiId")
    @Nullable
    private final String f66034s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @SerializedName("deletedDate")
    @Nullable
    private final String f66035t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @SerializedName("type")
    @NotNull
    private final String f66036u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final transient List<String> f66037v;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("stdRetention")
        @Nullable
        private final Integer f66038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("purposes")
        @Nullable
        private final Map<String, Integer> f66039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("specialPurposes")
        @Nullable
        private final Map<String, Integer> f66040c;

        public a() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final Map<String, Integer> a() {
            return this.f66039b;
        }

        @Nullable
        public final Map<String, Integer> b() {
            return this.f66040c;
        }

        @Nullable
        public final Integer c() {
            return this.f66038a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66038a, aVar.f66038a) && Intrinsics.areEqual(this.f66039b, aVar.f66039b) && Intrinsics.areEqual(this.f66040c, aVar.f66040c);
        }

        public int hashCode() {
            Integer num = this.f66038a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Map<String, Integer> map = this.f66039b;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, Integer> map2 = this.f66040c;
            return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DataRetention(stdRetention=" + this.f66038a + ", purposes=" + this.f66039b + ", specialPurposes=" + this.f66040c + ")";
        }

        public a(@Nullable Integer num, @Nullable Map<String, Integer> map, @Nullable Map<String, Integer> map2) {
            this.f66038a = num;
            this.f66039b = map;
            this.f66040c = map2;
        }

        public /* synthetic */ a(Integer num, Map map, Map map2, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : map2);
        }
    }

    public static final class b implements ha {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("iab2")
        @Nullable
        private String f66041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("num")
        @Nullable
        private Integer f66042b;

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Nullable
        public final String a() {
            return this.f66041a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f66041a, bVar.f66041a) && Intrinsics.areEqual(this.f66042b, bVar.f66042b);
        }

        @Override // io.didomi.sdk.ha
        @Nullable
        public Integer getNum() {
            return this.f66042b;
        }

        public int hashCode() {
            String str = this.f66041a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.f66042b;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Namespaces(iab2=" + this.f66041a + ", num=" + this.f66042b + ")";
        }

        public b(@Nullable String str, @Nullable Integer num) {
            this.f66041a = str;
            this.f66042b = num;
        }

        public /* synthetic */ b(String str, Integer num, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f66043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f66044c = new c("FIRST_PARTY", 0, "1st_party");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f66045d = new c("THIRD_PARTY", 1, "3rd_party");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ c[] f66046e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ kc.a f66047f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f66048a;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final c a(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = value.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                c cVar = c.f66044c;
                return Intrinsics.areEqual(lowerCase, cVar.b()) ? cVar : c.f66045d;
            }

            private a() {
            }
        }

        static {
            c[] cVarArrA = a();
            f66046e = cVarArrA;
            f66047f = EnumEntriesKt.enumEntries(cVarArrA);
            f66043b = new a(null);
        }

        private c(String str, int i10, String str2) {
            this.f66048a = str2;
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f66044c, f66045d};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f66046e.clone();
        }

        @NotNull
        public final String b() {
            return this.f66048a;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("langId")
        @Nullable
        private final String f66049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(ShareConstants.WEB_DIALOG_PARAM_PRIVACY)
        @Nullable
        private final String f66050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("legIntClaim")
        @Nullable
        private final String f66051c;

        public d() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final String a() {
            return this.f66049a;
        }

        @Nullable
        public final String b() {
            return this.f66051c;
        }

        @Nullable
        public final String c() {
            return this.f66050b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f66049a, dVar.f66049a) && Intrinsics.areEqual(this.f66050b, dVar.f66050b) && Intrinsics.areEqual(this.f66051c, dVar.f66051c);
        }

        public int hashCode() {
            String str = this.f66049a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f66050b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f66051c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Url(langId=" + this.f66049a + ", privacy=" + this.f66050b + ", legIntClaim=" + this.f66051c + ")";
        }

        public d(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f66049a = str;
            this.f66050b = str2;
            this.f66051c = str3;
        }

        public /* synthetic */ d(String str, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }
    }

    public i0() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    @NotNull
    public final i0 a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable b bVar, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable List<String> list5, @Nullable List<String> list6, @Nullable Long l10, @Nullable Boolean bool, @Nullable String str6, @Nullable Set<String> set, @Nullable a aVar, @Nullable List<d> list7, @Nullable String str7, @Nullable String str8, @NotNull String typeAsString, @Nullable List<String> list8) {
        Intrinsics.checkNotNullParameter(typeAsString, "typeAsString");
        return new i0(str, str2, str3, str4, str5, bVar, list, list2, list3, list4, list5, list6, l10, bool, str6, set, aVar, list7, str7, str8, typeAsString, list8);
    }

    @Nullable
    public final Set<String> b() {
        return this.f66031p;
    }

    @Nullable
    public final a c() {
        return this.f66032q;
    }

    @Nullable
    public final String d() {
        return this.f66035t;
    }

    @Nullable
    public final String e() {
        return this.f66030o;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.areEqual(this.f66016a, i0Var.f66016a) && Intrinsics.areEqual(this.f66017b, i0Var.f66017b) && Intrinsics.areEqual(this.f66018c, i0Var.f66018c) && Intrinsics.areEqual(this.f66019d, i0Var.f66019d) && Intrinsics.areEqual(this.f66020e, i0Var.f66020e) && Intrinsics.areEqual(this.f66021f, i0Var.f66021f) && Intrinsics.areEqual(this.f66022g, i0Var.f66022g) && Intrinsics.areEqual(this.f66023h, i0Var.f66023h) && Intrinsics.areEqual(this.f66024i, i0Var.f66024i) && Intrinsics.areEqual(this.f66025j, i0Var.f66025j) && Intrinsics.areEqual(this.f66026k, i0Var.f66026k) && Intrinsics.areEqual(this.f66027l, i0Var.f66027l) && Intrinsics.areEqual(this.f66028m, i0Var.f66028m) && Intrinsics.areEqual(this.f66029n, i0Var.f66029n) && Intrinsics.areEqual(this.f66030o, i0Var.f66030o) && Intrinsics.areEqual(this.f66031p, i0Var.f66031p) && Intrinsics.areEqual(this.f66032q, i0Var.f66032q) && Intrinsics.areEqual(this.f66033r, i0Var.f66033r) && Intrinsics.areEqual(this.f66034s, i0Var.f66034s) && Intrinsics.areEqual(this.f66035t, i0Var.f66035t) && Intrinsics.areEqual(this.f66036u, i0Var.f66036u) && Intrinsics.areEqual(this.f66037v, i0Var.f66037v);
    }

    @Nullable
    public final String f() {
        return this.f66034s;
    }

    @Nullable
    public final List<String> g() {
        return this.f66037v;
    }

    @Nullable
    public final List<String> h() {
        return this.f66026k;
    }

    public int hashCode() {
        String str = this.f66016a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f66017b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66018c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66019d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f66020e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        b bVar = this.f66021f;
        int iHashCode6 = (iHashCode5 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        List<String> list = this.f66022g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.f66023h;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.f66024i;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.f66025j;
        int iHashCode10 = (iHashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.f66026k;
        int iHashCode11 = (iHashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.f66027l;
        int iHashCode12 = (iHashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Long l10 = this.f66028m;
        int iHashCode13 = (iHashCode12 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Boolean bool = this.f66029n;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.f66030o;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set<String> set = this.f66031p;
        int iHashCode16 = (iHashCode15 + (set == null ? 0 : set.hashCode())) * 31;
        a aVar = this.f66032q;
        int iHashCode17 = (iHashCode16 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<d> list7 = this.f66033r;
        int iHashCode18 = (iHashCode17 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str7 = this.f66034s;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f66035t;
        int iHashCode20 = (((iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.f66036u.hashCode()) * 31;
        List<String> list8 = this.f66037v;
        return iHashCode20 + (list8 != null ? list8.hashCode() : 0);
    }

    @Nullable
    public final List<String> i() {
        return this.f66023h;
    }

    @Nullable
    public final String j() {
        return this.f66017b;
    }

    @Nullable
    public final String k() {
        return this.f66016a;
    }

    @Nullable
    public final List<String> l() {
        return this.f66025j;
    }

    @Nullable
    public final String m() {
        return this.f66018c;
    }

    @Nullable
    public final String n() {
        return this.f66020e;
    }

    @Nullable
    public final b o() {
        return this.f66021f;
    }

    @Nullable
    public final String p() {
        return this.f66019d;
    }

    @Nullable
    public final List<String> q() {
        return this.f66022g;
    }

    @Nullable
    public final List<String> r() {
        return this.f66027l;
    }

    @Nullable
    public final List<String> s() {
        return this.f66024i;
    }

    @NotNull
    public final String t() {
        return this.f66036u;
    }

    @NotNull
    public String toString() {
        return "ConfigVendor(id=" + this.f66016a + ", iabId=" + this.f66017b + ", name=" + this.f66018c + ", privacyPolicyUrl=" + this.f66019d + ", namespace=" + this.f66020e + ", namespaces=" + this.f66021f + ", purposeIds=" + this.f66022g + ", flexiblePurposeIds=" + this.f66023h + ", specialPurposeIds=" + this.f66024i + ", legIntPurposeIds=" + this.f66025j + ", featureIds=" + this.f66026k + ", specialFeatureIds=" + this.f66027l + ", cookieMaxAgeSeconds=" + this.f66028m + ", usesNonCookieAccess=" + this.f66029n + ", deviceStorageDisclosureUrl=" + this.f66030o + ", dataDeclaration=" + this.f66031p + ", dataRetention=" + this.f66032q + ", urls=" + this.f66033r + ", didomiId=" + this.f66034s + ", deletedDate=" + this.f66035t + ", typeAsString=" + this.f66036u + ", essentialPurposeIds=" + this.f66037v + ")";
    }

    @Nullable
    public final List<d> u() {
        return this.f66033r;
    }

    @Nullable
    public final Boolean v() {
        return this.f66029n;
    }

    public i0(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable b bVar, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable List<String> list5, @Nullable List<String> list6, @Nullable Long l10, @Nullable Boolean bool, @Nullable String str6, @Nullable Set<String> set, @Nullable a aVar, @Nullable List<d> list7, @Nullable String str7, @Nullable String str8, @NotNull String typeAsString, @Nullable List<String> list8) {
        Intrinsics.checkNotNullParameter(typeAsString, "typeAsString");
        this.f66016a = str;
        this.f66017b = str2;
        this.f66018c = str3;
        this.f66019d = str4;
        this.f66020e = str5;
        this.f66021f = bVar;
        this.f66022g = list;
        this.f66023h = list2;
        this.f66024i = list3;
        this.f66025j = list4;
        this.f66026k = list5;
        this.f66027l = list6;
        this.f66028m = l10;
        this.f66029n = bool;
        this.f66030o = str6;
        this.f66031p = set;
        this.f66032q = aVar;
        this.f66033r = list7;
        this.f66034s = str7;
        this.f66035t = str8;
        this.f66036u = typeAsString;
        this.f66037v = list8;
    }

    @Nullable
    public final Long a() {
        return this.f66028m;
    }

    public /* synthetic */ i0(String str, String str2, String str3, String str4, String str5, b bVar, List list, List list2, List list3, List list4, List list5, List list6, Long l10, Boolean bool, String str6, Set set, a aVar, List list7, String str7, String str8, String str9, List list8, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : bVar, (i10 & 64) != 0 ? null : list, (i10 & 128) != 0 ? null : list2, (i10 & 256) != 0 ? null : list3, (i10 & 512) != 0 ? null : list4, (i10 & 1024) != 0 ? null : list5, (i10 & 2048) != 0 ? null : list6, (i10 & 4096) != 0 ? null : l10, (i10 & 8192) != 0 ? null : bool, (i10 & 16384) != 0 ? null : str6, (i10 & 32768) != 0 ? null : set, (i10 & 65536) != 0 ? null : aVar, (i10 & 131072) != 0 ? null : list7, (i10 & 262144) != 0 ? null : str7, (i10 & 524288) != 0 ? null : str8, (i10 & 1048576) != 0 ? c.f66045d.b() : str9, (i10 & 2097152) != 0 ? null : list8);
    }
}
