package io.didomi.sdk;

import androidx.core.view.GravityCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.didomi.sdk.config.app.SyncConfiguration;
import io.didomi.sdk.models.GoogleConfig;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final b f66679n = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    @NotNull
    private final a f66680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("languages")
    @NotNull
    private final d f66681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("notice")
    @NotNull
    private final e f66682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("underageNotice")
    @NotNull
    private final i f66683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("preferences")
    @NotNull
    private final f f66684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("sync")
    @NotNull
    private final SyncConfiguration f66685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("texts")
    @NotNull
    private final Map<String, Map<String, String>> f66686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("theme")
    @NotNull
    private final h f66687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("user")
    @NotNull
    private final j f66688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("version")
    @Nullable
    private final String f66689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("regulation")
    @NotNull
    private final g f66690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("integrations")
    @NotNull
    private final q8 f66691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("featureFlags")
    @NotNull
    private final c f66692m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("name")
        @NotNull
        private final String f66693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("privacyPolicyURL")
        @NotNull
        private final String f66694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName(Didomi.VIEW_VENDORS)
        @NotNull
        private final b f66695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("customPurposes")
        @NotNull
        private final List<CustomPurpose> f66696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("essentialPurposes")
        @NotNull
        private final List<String> f66697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("consentDuration")
        @NotNull
        private final Object f66698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("deniedConsentDuration")
        @NotNull
        private final Object f66699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("logoUrl")
        @NotNull
        private final String f66700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @SerializedName("shouldHideDidomiLogo")
        private final boolean f66701i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @SerializedName("country")
        @NotNull
        private String f66702j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @SerializedName("deploymentId")
        @Nullable
        private final String f66703k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @SerializedName("consentString")
        @Nullable
        private final C0905a f66704l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @SerializedName("ouidAsPrimaryIfPresent")
        private final boolean f66705m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @SerializedName("enableMultipleStorage")
        private final boolean f66706n;

        /* JADX INFO: renamed from: io.didomi.sdk.n$a$a, reason: collision with other inner class name */
        public static final class C0905a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("version")
            private final int f66707a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("signatureEnabled")
            private final boolean f66708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("encoder")
            @Nullable
            private final JsonObject f66709c;

            public C0905a() {
                this(0, false, null, 7, null);
            }

            public final int a() {
                return this.f66707a;
            }

            public final boolean b() {
                return this.f66708b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0905a)) {
                    return false;
                }
                C0905a c0905a = (C0905a) obj;
                return this.f66707a == c0905a.f66707a && this.f66708b == c0905a.f66708b && Intrinsics.areEqual(this.f66709c, c0905a.f66709c);
            }

            public int hashCode() {
                int iHashCode = ((Integer.hashCode(this.f66707a) * 31) + Boolean.hashCode(this.f66708b)) * 31;
                JsonObject jsonObject = this.f66709c;
                return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
            }

            @NotNull
            public String toString() {
                return "DCSConfig(schemaVersion=" + this.f66707a + ", signatureEnabled=" + this.f66708b + ", encoder=" + this.f66709c + ")";
            }

            public C0905a(int i10, boolean z10, @Nullable JsonObject jsonObject) {
                this.f66707a = i10;
                this.f66708b = z10;
                this.f66709c = jsonObject;
            }

            public /* synthetic */ C0905a(int i10, boolean z10, JsonObject jsonObject, int i11, kotlin.jvm.internal.l lVar) {
                this((i11 & 1) != 0 ? 2 : i10, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : jsonObject);
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("iab")
            @NotNull
            private final C0906a f66710a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("didomi")
            @NotNull
            private final Set<String> f66711b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)
            @Nullable
            private final GoogleConfig f66712c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @SerializedName("custom")
            @NotNull
            private final Set<i0> f66713d;

            /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a, reason: collision with other inner class name */
            public static final class C0906a {

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                @NotNull
                public static final C0907a f66714n = new C0907a(null);

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @SerializedName(TtmlNode.COMBINE_ALL)
                @Nullable
                private final Boolean f66715a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @SerializedName("requireUpdatedGVL")
                private final boolean f66716b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                @SerializedName("updateGVLTimeout")
                private final int f66717c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                @SerializedName("include")
                @NotNull
                private final Set<String> f66718d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                @SerializedName("exclude")
                @NotNull
                private final Set<String> f66719e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                @SerializedName("enabled")
                private final boolean f66720f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                @SerializedName("restrictions")
                @NotNull
                private final List<C0908b> f66721g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                @SerializedName("version")
                private final int f66722h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                @SerializedName("minorVersion")
                @Nullable
                private final Integer f66723i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                @SerializedName("gvlSpecificationVersion")
                private final int f66724j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                @SerializedName("cmpId")
                @Nullable
                private final Integer f66725k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                private boolean f66726l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                @NotNull
                private final kotlin.f f66727m;

                /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$a, reason: collision with other inner class name */
                public static final class C0907a {
                    public /* synthetic */ C0907a(kotlin.jvm.internal.l lVar) {
                        this();
                    }

                    private C0907a() {
                    }
                }

                /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b, reason: collision with other inner class name */
                public static final class C0908b {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    @SerializedName("id")
                    @Nullable
                    private final String f66728a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    @SerializedName("purposeId")
                    @Nullable
                    private final String f66729b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    @SerializedName(Didomi.VIEW_VENDORS)
                    @Nullable
                    private final C0909a f66730c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    @SerializedName("restrictionType")
                    @Nullable
                    private final String f66731d;

                    /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$a, reason: collision with other inner class name */
                    public static final class C0909a {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        @SerializedName("type")
                        @NotNull
                        private final String f66732a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        @SerializedName("ids")
                        @NotNull
                        private final Set<String> f66733b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        @NotNull
                        private final kotlin.f f66734c;

                        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
                        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
                        /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$a$a, reason: collision with other inner class name */
                        public static final class EnumC0910a {

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            @NotNull
                            public static final C0911a f66735b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public static final EnumC0910a f66736c = new EnumC0910a("ALL", 0, TtmlNode.COMBINE_ALL);

                            /* JADX INFO: renamed from: d, reason: collision with root package name */
                            public static final EnumC0910a f66737d = new EnumC0910a("LIST", 1, "list");

                            /* JADX INFO: renamed from: e, reason: collision with root package name */
                            public static final EnumC0910a f66738e = new EnumC0910a("UNKNOWN", 2, "unknown");

                            /* JADX INFO: renamed from: f, reason: collision with root package name */
                            private static final /* synthetic */ EnumC0910a[] f66739f;

                            /* JADX INFO: renamed from: g, reason: collision with root package name */
                            private static final /* synthetic */ kc.a f66740g;

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            @NotNull
                            private final String f66741a;

                            /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$a$a$a, reason: collision with other inner class name */
                            public static final class C0911a {
                                public /* synthetic */ C0911a(kotlin.jvm.internal.l lVar) {
                                    this();
                                }

                                @NotNull
                                public final EnumC0910a a(@NotNull String value) {
                                    Intrinsics.checkNotNullParameter(value, "value");
                                    Locale ENGLISH = Locale.ENGLISH;
                                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                    String lowerCase = value.toLowerCase(ENGLISH);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    EnumC0910a enumC0910a = EnumC0910a.f66736c;
                                    if (Intrinsics.areEqual(lowerCase, enumC0910a.b())) {
                                        return enumC0910a;
                                    }
                                    EnumC0910a enumC0910a2 = EnumC0910a.f66737d;
                                    return Intrinsics.areEqual(lowerCase, enumC0910a2.b()) ? enumC0910a2 : EnumC0910a.f66738e;
                                }

                                private C0911a() {
                                }
                            }

                            static {
                                EnumC0910a[] enumC0910aArrA = a();
                                f66739f = enumC0910aArrA;
                                f66740g = EnumEntriesKt.enumEntries(enumC0910aArrA);
                                f66735b = new C0911a(null);
                            }

                            private EnumC0910a(String str, int i10, String str2) {
                                this.f66741a = str2;
                            }

                            private static final /* synthetic */ EnumC0910a[] a() {
                                return new EnumC0910a[]{f66736c, f66737d, f66738e};
                            }

                            public static EnumC0910a valueOf(String str) {
                                return (EnumC0910a) Enum.valueOf(EnumC0910a.class, str);
                            }

                            public static EnumC0910a[] values() {
                                return (EnumC0910a[]) f66739f.clone();
                            }

                            @NotNull
                            public final String b() {
                                return this.f66741a;
                            }
                        }

                        /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$a$b, reason: collision with other inner class name */
                        static final class C0912b extends Lambda implements oc.a {
                            C0912b() {
                                super(0);
                            }

                            @Override // oc.a
                            @NotNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final EnumC0910a invoke() {
                                return EnumC0910a.f66735b.a(C0909a.this.f66732a);
                            }
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public C0909a() {
                            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                        }

                        @NotNull
                        public final EnumC0910a b() {
                            return (EnumC0910a) this.f66734c.getValue();
                        }

                        public boolean equals(@Nullable Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0909a)) {
                                return false;
                            }
                            C0909a c0909a = (C0909a) obj;
                            return Intrinsics.areEqual(this.f66732a, c0909a.f66732a) && Intrinsics.areEqual(this.f66733b, c0909a.f66733b);
                        }

                        public int hashCode() {
                            return (this.f66732a.hashCode() * 31) + this.f66733b.hashCode();
                        }

                        @NotNull
                        public String toString() {
                            return "RestrictionVendors(typeAsString=" + this.f66732a + ", ids=" + this.f66733b + ")";
                        }

                        public C0909a(@NotNull String typeAsString, @NotNull Set<String> ids) {
                            Intrinsics.checkNotNullParameter(typeAsString, "typeAsString");
                            Intrinsics.checkNotNullParameter(ids, "ids");
                            this.f66732a = typeAsString;
                            this.f66733b = ids;
                            this.f66734c = kotlin.g.lazy(new C0912b());
                        }

                        @NotNull
                        public final Set<String> a() {
                            return this.f66733b;
                        }

                        public /* synthetic */ C0909a(String str, Set set, int i10, kotlin.jvm.internal.l lVar) {
                            this((i10 & 1) != 0 ? EnumC0910a.f66738e.b() : str, (i10 & 2) != 0 ? kotlin.collections.s0.emptySet() : set);
                        }
                    }

                    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
                    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
                    /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$b, reason: collision with other inner class name */
                    public static final class EnumC0913b {

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        @NotNull
                        public static final C0914a f66743b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public static final EnumC0913b f66744c = new EnumC0913b("ALLOW", 0, "allow");

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public static final EnumC0913b f66745d = new EnumC0913b("DISALLOW", 1, "disallow");

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public static final EnumC0913b f66746e = new EnumC0913b("REQUIRE_CONSENT", 2, "req-consent");

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public static final EnumC0913b f66747f = new EnumC0913b("REQUIRE_LI", 3, "req-li");

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public static final EnumC0913b f66748g = new EnumC0913b("UNKNOWN", 4, "unknown");

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        private static final /* synthetic */ EnumC0913b[] f66749h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        private static final /* synthetic */ kc.a f66750i;

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        @NotNull
                        private final String f66751a;

                        /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$b$b$a, reason: collision with other inner class name */
                        public static final class C0914a {
                            public /* synthetic */ C0914a(kotlin.jvm.internal.l lVar) {
                                this();
                            }

                            @NotNull
                            public final EnumC0913b a(@NotNull String value) {
                                Intrinsics.checkNotNullParameter(value, "value");
                                Locale ENGLISH = Locale.ENGLISH;
                                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                                String lowerCase = value.toLowerCase(ENGLISH);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                EnumC0913b enumC0913b = EnumC0913b.f66744c;
                                if (Intrinsics.areEqual(lowerCase, enumC0913b.b())) {
                                    return enumC0913b;
                                }
                                EnumC0913b enumC0913b2 = EnumC0913b.f66745d;
                                if (Intrinsics.areEqual(lowerCase, enumC0913b2.b())) {
                                    return enumC0913b2;
                                }
                                EnumC0913b enumC0913b3 = EnumC0913b.f66746e;
                                if (Intrinsics.areEqual(lowerCase, enumC0913b3.b())) {
                                    return enumC0913b3;
                                }
                                EnumC0913b enumC0913b4 = EnumC0913b.f66747f;
                                return Intrinsics.areEqual(lowerCase, enumC0913b4.b()) ? enumC0913b4 : EnumC0913b.f66748g;
                            }

                            private C0914a() {
                            }
                        }

                        static {
                            EnumC0913b[] enumC0913bArrA = a();
                            f66749h = enumC0913bArrA;
                            f66750i = EnumEntriesKt.enumEntries(enumC0913bArrA);
                            f66743b = new C0914a(null);
                        }

                        private EnumC0913b(String str, int i10, String str2) {
                            this.f66751a = str2;
                        }

                        private static final /* synthetic */ EnumC0913b[] a() {
                            return new EnumC0913b[]{f66744c, f66745d, f66746e, f66747f, f66748g};
                        }

                        public static EnumC0913b valueOf(String str) {
                            return (EnumC0913b) Enum.valueOf(EnumC0913b.class, str);
                        }

                        public static EnumC0913b[] values() {
                            return (EnumC0913b[]) f66749h.clone();
                        }

                        @NotNull
                        public final String b() {
                            return this.f66751a;
                        }
                    }

                    @Nullable
                    public final String a() {
                        return this.f66728a;
                    }

                    @Nullable
                    public final String b() {
                        return this.f66729b;
                    }

                    @Nullable
                    public final String c() {
                        return this.f66731d;
                    }

                    @Nullable
                    public final C0909a d() {
                        return this.f66730c;
                    }

                    public boolean equals(@Nullable Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0908b)) {
                            return false;
                        }
                        C0908b c0908b = (C0908b) obj;
                        return Intrinsics.areEqual(this.f66728a, c0908b.f66728a) && Intrinsics.areEqual(this.f66729b, c0908b.f66729b) && Intrinsics.areEqual(this.f66730c, c0908b.f66730c) && Intrinsics.areEqual(this.f66731d, c0908b.f66731d);
                    }

                    public int hashCode() {
                        String str = this.f66728a;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.f66729b;
                        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                        C0909a c0909a = this.f66730c;
                        int iHashCode3 = (iHashCode2 + (c0909a == null ? 0 : c0909a.hashCode())) * 31;
                        String str3 = this.f66731d;
                        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
                    }

                    @NotNull
                    public String toString() {
                        return "PublisherRestriction(id=" + this.f66728a + ", purposeId=" + this.f66729b + ", vendors=" + this.f66730c + ", restrictionType=" + this.f66731d + ")";
                    }
                }

                /* JADX INFO: renamed from: io.didomi.sdk.n$a$b$a$c */
                static final class c extends Lambda implements oc.a {
                    c() {
                        super(0);
                    }

                    @Override // oc.a
                    @Nullable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Integer invoke() {
                        Integer num = C0906a.this.f66725k;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (2 > iIntValue || iIntValue >= 4096) {
                                num = null;
                            }
                            if (num != null) {
                                Log.i$default("Using CMP Id " + num.intValue(), null, 2, null);
                                return num;
                            }
                        }
                        return null;
                    }
                }

                public C0906a() {
                    this(null, false, 0, null, null, false, null, 0, null, 0, null, 2047, null);
                }

                public final boolean b() {
                    return this.f66726l;
                }

                public final boolean c() {
                    return this.f66720f;
                }

                @NotNull
                public final Set<String> d() {
                    return this.f66719e;
                }

                @NotNull
                public final Set<String> e() {
                    return this.f66718d;
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0906a)) {
                        return false;
                    }
                    C0906a c0906a = (C0906a) obj;
                    return Intrinsics.areEqual(this.f66715a, c0906a.f66715a) && this.f66716b == c0906a.f66716b && this.f66717c == c0906a.f66717c && Intrinsics.areEqual(this.f66718d, c0906a.f66718d) && Intrinsics.areEqual(this.f66719e, c0906a.f66719e) && this.f66720f == c0906a.f66720f && Intrinsics.areEqual(this.f66721g, c0906a.f66721g) && this.f66722h == c0906a.f66722h && Intrinsics.areEqual(this.f66723i, c0906a.f66723i) && this.f66724j == c0906a.f66724j && Intrinsics.areEqual(this.f66725k, c0906a.f66725k);
                }

                public final int f() {
                    return this.f66722h;
                }

                @Nullable
                public final Integer g() {
                    return this.f66723i;
                }

                public final boolean h() {
                    return this.f66716b;
                }

                public int hashCode() {
                    Boolean bool = this.f66715a;
                    int iHashCode = (((((((((((((((bool == null ? 0 : bool.hashCode()) * 31) + Boolean.hashCode(this.f66716b)) * 31) + Integer.hashCode(this.f66717c)) * 31) + this.f66718d.hashCode()) * 31) + this.f66719e.hashCode()) * 31) + Boolean.hashCode(this.f66720f)) * 31) + this.f66721g.hashCode()) * 31) + Integer.hashCode(this.f66722h)) * 31;
                    Integer num = this.f66723i;
                    int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.f66724j)) * 31;
                    Integer num2 = this.f66725k;
                    return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
                }

                @NotNull
                public final List<C0908b> i() {
                    return this.f66721g;
                }

                public final int j() {
                    return this.f66717c;
                }

                @Nullable
                public final Integer k() {
                    return (Integer) this.f66727m.getValue();
                }

                @NotNull
                public String toString() {
                    return "IABVendors(all=" + this.f66715a + ", requireUpdatedGVL=" + this.f66716b + ", updateGVLTimeout=" + this.f66717c + ", include=" + this.f66718d + ", exclude=" + this.f66719e + ", enabled=" + this.f66720f + ", restrictions=" + this.f66721g + ", majorVersion=" + this.f66722h + ", minorVersion=" + this.f66723i + ", gvlSpecificationVersion=" + this.f66724j + ", internalCmpId=" + this.f66725k + ")";
                }

                public C0906a(@Nullable Boolean bool, boolean z10, int i10, @NotNull Set<String> include, @NotNull Set<String> exclude, boolean z11, @NotNull List<C0908b> restrictions, int i11, @Nullable Integer num, int i12, @Nullable Integer num2) {
                    Intrinsics.checkNotNullParameter(include, "include");
                    Intrinsics.checkNotNullParameter(exclude, "exclude");
                    Intrinsics.checkNotNullParameter(restrictions, "restrictions");
                    this.f66715a = bool;
                    this.f66716b = z10;
                    this.f66717c = i10;
                    this.f66718d = include;
                    this.f66719e = exclude;
                    this.f66720f = z11;
                    this.f66721g = restrictions;
                    this.f66722h = i11;
                    this.f66723i = num;
                    this.f66724j = i12;
                    this.f66725k = num2;
                    this.f66726l = true;
                    this.f66727m = kotlin.g.lazy(new c());
                }

                @Nullable
                public final Boolean a() {
                    return this.f66715a;
                }

                public final void a(boolean z10) {
                    this.f66726l = z10;
                }

                public /* synthetic */ C0906a(Boolean bool, boolean z10, int i10, Set set, Set set2, boolean z11, List list, int i11, Integer num, int i12, Integer num2, int i13, kotlin.jvm.internal.l lVar) {
                    this((i13 & 1) != 0 ? null : bool, (i13 & 2) != 0 ? true : z10, (i13 & 4) != 0 ? 0 : i10, (i13 & 8) != 0 ? kotlin.collections.s0.emptySet() : set, (i13 & 16) != 0 ? kotlin.collections.s0.emptySet() : set2, (i13 & 32) == 0 ? z11 : true, (i13 & 64) != 0 ? kotlin.collections.b0.emptyList() : list, (i13 & 128) != 0 ? 2 : i11, (i13 & 256) != 0 ? null : num, (i13 & 512) != 0 ? 3 : i12, (i13 & 1024) == 0 ? num2 : null);
                }
            }

            public b() {
                this(null, null, null, null, 15, null);
            }

            @NotNull
            public final Set<i0> a() {
                return this.f66713d;
            }

            @NotNull
            public final Set<String> b() {
                return this.f66711b;
            }

            @Nullable
            public final GoogleConfig c() {
                return this.f66712c;
            }

            @NotNull
            public final C0906a d() {
                return this.f66710a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f66710a, bVar.f66710a) && Intrinsics.areEqual(this.f66711b, bVar.f66711b) && Intrinsics.areEqual(this.f66712c, bVar.f66712c) && Intrinsics.areEqual(this.f66713d, bVar.f66713d);
            }

            public int hashCode() {
                int iHashCode = ((this.f66710a.hashCode() * 31) + this.f66711b.hashCode()) * 31;
                GoogleConfig googleConfig = this.f66712c;
                return ((iHashCode + (googleConfig == null ? 0 : googleConfig.hashCode())) * 31) + this.f66713d.hashCode();
            }

            @NotNull
            public String toString() {
                return "Vendors(iab=" + this.f66710a + ", didomi=" + this.f66711b + ", googleConfig=" + this.f66712c + ", custom=" + this.f66713d + ")";
            }

            public b(@NotNull C0906a iab, @NotNull Set<String> didomi, @Nullable GoogleConfig googleConfig, @NotNull Set<i0> custom) {
                Intrinsics.checkNotNullParameter(iab, "iab");
                Intrinsics.checkNotNullParameter(didomi, "didomi");
                Intrinsics.checkNotNullParameter(custom, "custom");
                this.f66710a = iab;
                this.f66711b = didomi;
                this.f66712c = googleConfig;
                this.f66713d = custom;
            }

            public /* synthetic */ b(C0906a c0906a, Set set, GoogleConfig googleConfig, Set set2, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? new C0906a(null, false, 0, null, null, false, null, 0, null, 0, null, 2047, null) : c0906a, (i10 & 2) != 0 ? kotlin.collections.s0.emptySet() : set, (i10 & 4) != 0 ? null : googleConfig, (i10 & 8) != 0 ? kotlin.collections.s0.emptySet() : set2);
            }
        }

        public a() {
            this(null, null, null, null, null, null, null, null, false, null, null, null, false, false, 16383, null);
        }

        @NotNull
        public final Object a() {
            return this.f66698f;
        }

        @NotNull
        public final String b() {
            return this.f66702j;
        }

        @NotNull
        public final List<CustomPurpose> c() {
            return this.f66696d;
        }

        @Nullable
        public final C0905a d() {
            return this.f66704l;
        }

        @NotNull
        public final Object e() {
            return this.f66699g;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66693a, aVar.f66693a) && Intrinsics.areEqual(this.f66694b, aVar.f66694b) && Intrinsics.areEqual(this.f66695c, aVar.f66695c) && Intrinsics.areEqual(this.f66696d, aVar.f66696d) && Intrinsics.areEqual(this.f66697e, aVar.f66697e) && Intrinsics.areEqual(this.f66698f, aVar.f66698f) && Intrinsics.areEqual(this.f66699g, aVar.f66699g) && Intrinsics.areEqual(this.f66700h, aVar.f66700h) && this.f66701i == aVar.f66701i && Intrinsics.areEqual(this.f66702j, aVar.f66702j) && Intrinsics.areEqual(this.f66703k, aVar.f66703k) && Intrinsics.areEqual(this.f66704l, aVar.f66704l) && this.f66705m == aVar.f66705m && this.f66706n == aVar.f66706n;
        }

        @Nullable
        public final String f() {
            return this.f66703k;
        }

        public final boolean g() {
            return this.f66706n;
        }

        @NotNull
        public final List<String> h() {
            return this.f66697e;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.f66693a.hashCode() * 31) + this.f66694b.hashCode()) * 31) + this.f66695c.hashCode()) * 31) + this.f66696d.hashCode()) * 31) + this.f66697e.hashCode()) * 31) + this.f66698f.hashCode()) * 31) + this.f66699g.hashCode()) * 31) + this.f66700h.hashCode()) * 31) + Boolean.hashCode(this.f66701i)) * 31) + this.f66702j.hashCode()) * 31;
            String str = this.f66703k;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            C0905a c0905a = this.f66704l;
            return ((((iHashCode2 + (c0905a != null ? c0905a.hashCode() : 0)) * 31) + Boolean.hashCode(this.f66705m)) * 31) + Boolean.hashCode(this.f66706n);
        }

        @NotNull
        public final String i() {
            return this.f66700h;
        }

        @NotNull
        public final String j() {
            return this.f66693a;
        }

        public final boolean k() {
            return this.f66705m;
        }

        @NotNull
        public final String l() {
            return this.f66694b;
        }

        public final boolean m() {
            return this.f66701i;
        }

        @NotNull
        public final b n() {
            return this.f66695c;
        }

        @NotNull
        public String toString() {
            return "App(name=" + this.f66693a + ", privacyPolicyURL=" + this.f66694b + ", vendors=" + this.f66695c + ", customPurposes=" + this.f66696d + ", essentialPurposes=" + this.f66697e + ", consentDuration=" + this.f66698f + ", deniedConsentDuration=" + this.f66699g + ", logoUrl=" + this.f66700h + ", shouldHideDidomiLogo=" + this.f66701i + ", country=" + this.f66702j + ", deploymentId=" + this.f66703k + ", dcsConfig=" + this.f66704l + ", ouidAsPrimaryIfPresent=" + this.f66705m + ", enableMultipleStorage=" + this.f66706n + ")";
        }

        public a(@NotNull String name, @NotNull String privacyPolicyURL, @NotNull b vendors, @NotNull List<CustomPurpose> customPurposes, @NotNull List<String> essentialPurposes, @NotNull Object consentDuration, @NotNull Object deniedConsentDuration, @NotNull String logoUrl, boolean z10, @NotNull String country, @Nullable String str, @Nullable C0905a c0905a, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(privacyPolicyURL, "privacyPolicyURL");
            Intrinsics.checkNotNullParameter(vendors, "vendors");
            Intrinsics.checkNotNullParameter(customPurposes, "customPurposes");
            Intrinsics.checkNotNullParameter(essentialPurposes, "essentialPurposes");
            Intrinsics.checkNotNullParameter(consentDuration, "consentDuration");
            Intrinsics.checkNotNullParameter(deniedConsentDuration, "deniedConsentDuration");
            Intrinsics.checkNotNullParameter(logoUrl, "logoUrl");
            Intrinsics.checkNotNullParameter(country, "country");
            this.f66693a = name;
            this.f66694b = privacyPolicyURL;
            this.f66695c = vendors;
            this.f66696d = customPurposes;
            this.f66697e = essentialPurposes;
            this.f66698f = consentDuration;
            this.f66699g = deniedConsentDuration;
            this.f66700h = logoUrl;
            this.f66701i = z10;
            this.f66702j = country;
            this.f66703k = str;
            this.f66704l = c0905a;
            this.f66705m = z11;
            this.f66706n = z12;
        }

        public /* synthetic */ a(String str, String str2, b bVar, List list, List list2, Object obj, Object obj2, String str3, boolean z10, String str4, String str5, C0905a c0905a, boolean z11, boolean z12, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? new b(null, null, null, null, 15, null) : bVar, (i10 & 8) != 0 ? kotlin.collections.b0.emptyList() : list, (i10 & 16) != 0 ? kotlin.collections.b0.emptyList() : list2, (i10 & 32) != 0 ? 31622400L : obj, (i10 & 64) != 0 ? -1L : obj2, (i10 & 128) == 0 ? str3 : "", (i10 & 256) != 0 ? false : z10, (i10 & 512) != 0 ? "AA" : str4, (i10 & 1024) != 0 ? null : str5, (i10 & 2048) == 0 ? c0905a : null, (i10 & 4096) != 0 ? false : z11, (i10 & 8192) == 0 ? z12 : false);
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("testMultipleStorage")
        private final boolean f66753a;

        public c() {
            this(false, 1, null);
        }

        public final boolean a() {
            return this.f66753a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f66753a == ((c) obj).f66753a;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f66753a);
        }

        @NotNull
        public String toString() {
            return "FeatureFlags(testMultipleStorage=" + this.f66753a + ")";
        }

        public c(boolean z10) {
            this.f66753a = z10;
        }

        public /* synthetic */ c(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? false : z10);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("enabled")
        @NotNull
        private final Set<String> f66754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(BuildConfig.FLAVOR)
        @NotNull
        private final String f66755b;

        /* JADX WARN: Multi-variable type inference failed */
        public d() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        public final String a() {
            return this.f66755b;
        }

        @NotNull
        public final Set<String> b() {
            return this.f66754a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f66754a, dVar.f66754a) && Intrinsics.areEqual(this.f66755b, dVar.f66755b);
        }

        public int hashCode() {
            return (this.f66754a.hashCode() * 31) + this.f66755b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Languages(enabled=" + this.f66754a + ", defaultLanguage=" + this.f66755b + ")";
        }

        public d(@NotNull Set<String> enabled, @NotNull String defaultLanguage) {
            Intrinsics.checkNotNullParameter(enabled, "enabled");
            Intrinsics.checkNotNullParameter(defaultLanguage, "defaultLanguage");
            this.f66754a = enabled;
            this.f66755b = defaultLanguage;
        }

        public /* synthetic */ d(Set set, String str, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? kotlin.collections.s0.emptySet() : set, (i10 & 2) != 0 ? "en" : str);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @NotNull
        public static final a f66756m = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("daysBeforeShowingAgain")
        private int f66757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(com.ironsource.mediationsdk.metadata.a.f38148j)
        private final boolean f66758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("content")
        @NotNull
        private final b f66759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName(C3411b4.i.L)
        @NotNull
        private final String f66760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("type")
        @Nullable
        private final String f66761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("denyAsPrimary")
        private final boolean f66762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("denyAsLink")
        private final boolean f66763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("denyOptions")
        @Nullable
        private final c f66764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @SerializedName("denyAppliesToLI")
        private final boolean f66765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @SerializedName("ctvFocusOnAgreeAndClose")
        private final boolean f66766j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @SerializedName("enableBulkActionOnPurposes")
        private final boolean f66767k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @SerializedName("enableWebView")
        private final boolean f66768l;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            private a() {
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("title")
            @NotNull
            private final Map<String, String> f66769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("notice")
            @NotNull
            private final Map<String, String> f66770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("dismiss")
            @NotNull
            private final Map<String, String> f66771c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @SerializedName("learnMore")
            @NotNull
            private final Map<String, String> f66772d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @SerializedName("deny")
            @NotNull
            private final Map<String, String> f66773e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @SerializedName("viewOurPartners")
            @NotNull
            private final Map<String, String> f66774f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @SerializedName("privacyPolicy")
            @NotNull
            private final Map<String, String> f66775g;

            public b() {
                this(null, null, null, null, null, null, null, 127, null);
            }

            @NotNull
            public final Map<String, String> a() {
                return this.f66771c;
            }

            @NotNull
            public final Map<String, String> b() {
                return this.f66773e;
            }

            @NotNull
            public final Map<String, String> c() {
                return this.f66772d;
            }

            @NotNull
            public final Map<String, String> d() {
                return this.f66770b;
            }

            @NotNull
            public final Map<String, String> e() {
                return this.f66775g;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f66769a, bVar.f66769a) && Intrinsics.areEqual(this.f66770b, bVar.f66770b) && Intrinsics.areEqual(this.f66771c, bVar.f66771c) && Intrinsics.areEqual(this.f66772d, bVar.f66772d) && Intrinsics.areEqual(this.f66773e, bVar.f66773e) && Intrinsics.areEqual(this.f66774f, bVar.f66774f) && Intrinsics.areEqual(this.f66775g, bVar.f66775g);
            }

            @NotNull
            public final Map<String, String> f() {
                return this.f66769a;
            }

            public int hashCode() {
                return (((((((((((this.f66769a.hashCode() * 31) + this.f66770b.hashCode()) * 31) + this.f66771c.hashCode()) * 31) + this.f66772d.hashCode()) * 31) + this.f66773e.hashCode()) * 31) + this.f66774f.hashCode()) * 31) + this.f66775g.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(title=" + this.f66769a + ", noticeText=" + this.f66770b + ", agreeButtonLabel=" + this.f66771c + ", learnMoreButtonLabel=" + this.f66772d + ", disagreeButtonLabel=" + this.f66773e + ", partnersButtonLabel=" + this.f66774f + ", privacyPolicyLabel=" + this.f66775g + ")";
            }

            public b(@NotNull Map<String, String> title, @NotNull Map<String, String> noticeText, @NotNull Map<String, String> agreeButtonLabel, @NotNull Map<String, String> learnMoreButtonLabel, @NotNull Map<String, String> disagreeButtonLabel, @NotNull Map<String, String> partnersButtonLabel, @NotNull Map<String, String> privacyPolicyLabel) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(noticeText, "noticeText");
                Intrinsics.checkNotNullParameter(agreeButtonLabel, "agreeButtonLabel");
                Intrinsics.checkNotNullParameter(learnMoreButtonLabel, "learnMoreButtonLabel");
                Intrinsics.checkNotNullParameter(disagreeButtonLabel, "disagreeButtonLabel");
                Intrinsics.checkNotNullParameter(partnersButtonLabel, "partnersButtonLabel");
                Intrinsics.checkNotNullParameter(privacyPolicyLabel, "privacyPolicyLabel");
                this.f66769a = title;
                this.f66770b = noticeText;
                this.f66771c = agreeButtonLabel;
                this.f66772d = learnMoreButtonLabel;
                this.f66773e = disagreeButtonLabel;
                this.f66774f = partnersButtonLabel;
                this.f66775g = privacyPolicyLabel;
            }

            public /* synthetic */ b(Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? kotlin.collections.o0.emptyMap() : map, (i10 & 2) != 0 ? kotlin.collections.o0.emptyMap() : map2, (i10 & 4) != 0 ? kotlin.collections.o0.emptyMap() : map3, (i10 & 8) != 0 ? kotlin.collections.o0.emptyMap() : map4, (i10 & 16) != 0 ? kotlin.collections.o0.emptyMap() : map5, (i10 & 32) != 0 ? kotlin.collections.o0.emptyMap() : map6, (i10 & 64) != 0 ? kotlin.collections.o0.emptyMap() : map7);
            }
        }

        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("button")
            @NotNull
            private final String f66776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("cross")
            private final boolean f66777b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("link")
            private final boolean f66778c;

            public c() {
                this(null, false, false, 7, null);
            }

            @NotNull
            public final String a() {
                return this.f66776a;
            }

            public final boolean b() {
                return this.f66777b;
            }

            public final boolean c() {
                return this.f66778c;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f66776a, cVar.f66776a) && this.f66777b == cVar.f66777b && this.f66778c == cVar.f66778c;
            }

            public int hashCode() {
                return (((this.f66776a.hashCode() * 31) + Boolean.hashCode(this.f66777b)) * 31) + Boolean.hashCode(this.f66778c);
            }

            @NotNull
            public String toString() {
                return "DenyOptions(buttonAsString=" + this.f66776a + ", cross=" + this.f66777b + ", link=" + this.f66778c + ")";
            }

            public c(@NotNull String buttonAsString, boolean z10, boolean z11) {
                Intrinsics.checkNotNullParameter(buttonAsString, "buttonAsString");
                this.f66776a = buttonAsString;
                this.f66777b = z10;
                this.f66778c = z11;
            }

            public /* synthetic */ c(String str, boolean z10, boolean z11, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? h.a.f66823e.b() : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class d {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public static final a f66779b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final d f66780c = new d("BOTTOM", 0, "bottom");

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final d f66781d = new d("POPUP", 1, "popup");

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static final /* synthetic */ d[] f66782e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ kc.a f66783f;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            private final String f66784a;

            public static final class a {
                public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                    this();
                }

                @NotNull
                public final d a(@NotNull String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    Locale ENGLISH = Locale.ENGLISH;
                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                    String lowerCase = value.toLowerCase(ENGLISH);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    d dVar = d.f66781d;
                    return Intrinsics.areEqual(lowerCase, dVar.b()) ? dVar : d.f66780c;
                }

                private a() {
                }
            }

            static {
                d[] dVarArrA = a();
                f66782e = dVarArrA;
                f66783f = EnumEntriesKt.enumEntries(dVarArrA);
                f66779b = new a(null);
            }

            private d(String str, int i10, String str2) {
                this.f66784a = str2;
            }

            private static final /* synthetic */ d[] a() {
                return new d[]{f66780c, f66781d};
            }

            public static d valueOf(String str) {
                return (d) Enum.valueOf(d.class, str);
            }

            public static d[] values() {
                return (d[]) f66782e.clone();
            }

            @NotNull
            public final String b() {
                return this.f66784a;
            }
        }

        public e() {
            this(0, false, null, null, null, false, false, null, false, false, false, false, 4095, null);
        }

        @NotNull
        public final b a() {
            return this.f66759c;
        }

        public final boolean b() {
            return this.f66766j;
        }

        public final int c() {
            return this.f66757a;
        }

        public final boolean d() {
            return this.f66765i;
        }

        public final boolean e() {
            return this.f66763g;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f66757a == eVar.f66757a && this.f66758b == eVar.f66758b && Intrinsics.areEqual(this.f66759c, eVar.f66759c) && Intrinsics.areEqual(this.f66760d, eVar.f66760d) && Intrinsics.areEqual(this.f66761e, eVar.f66761e) && this.f66762f == eVar.f66762f && this.f66763g == eVar.f66763g && Intrinsics.areEqual(this.f66764h, eVar.f66764h) && this.f66765i == eVar.f66765i && this.f66766j == eVar.f66766j && this.f66767k == eVar.f66767k && this.f66768l == eVar.f66768l;
        }

        public final boolean f() {
            return this.f66762f;
        }

        @Nullable
        public final c g() {
            return this.f66764h;
        }

        public final boolean h() {
            return this.f66767k;
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.f66757a) * 31) + Boolean.hashCode(this.f66758b)) * 31) + this.f66759c.hashCode()) * 31) + this.f66760d.hashCode()) * 31;
            String str = this.f66761e;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f66762f)) * 31) + Boolean.hashCode(this.f66763g)) * 31;
            c cVar = this.f66764h;
            return ((((((((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f66765i)) * 31) + Boolean.hashCode(this.f66766j)) * 31) + Boolean.hashCode(this.f66767k)) * 31) + Boolean.hashCode(this.f66768l);
        }

        public final boolean i() {
            return this.f66768l;
        }

        public final boolean j() {
            return this.f66758b;
        }

        @NotNull
        public final String k() {
            return this.f66760d;
        }

        @Nullable
        public final String l() {
            return this.f66761e;
        }

        @NotNull
        public String toString() {
            return "Notice(daysBeforeShowingAgain=" + this.f66757a + ", enabled=" + this.f66758b + ", content=" + this.f66759c + ", positionAsString=" + this.f66760d + ", type=" + this.f66761e + ", denyAsPrimary=" + this.f66762f + ", denyAsLink=" + this.f66763g + ", denyOptions=" + this.f66764h + ", denyAppliesToLI=" + this.f66765i + ", ctvFocusOnAgreeAndClose=" + this.f66766j + ", enableBulkActionOnPurposes=" + this.f66767k + ", enableWebView=" + this.f66768l + ")";
        }

        public e(int i10, boolean z10, @NotNull b content, @NotNull String positionAsString, @Nullable String str, boolean z11, boolean z12, @Nullable c cVar, boolean z13, boolean z14, boolean z15, boolean z16) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(positionAsString, "positionAsString");
            this.f66757a = i10;
            this.f66758b = z10;
            this.f66759c = content;
            this.f66760d = positionAsString;
            this.f66761e = str;
            this.f66762f = z11;
            this.f66763g = z12;
            this.f66764h = cVar;
            this.f66765i = z13;
            this.f66766j = z14;
            this.f66767k = z15;
            this.f66768l = z16;
        }

        public /* synthetic */ e(int i10, boolean z10, b bVar, String str, String str2, boolean z11, boolean z12, c cVar, boolean z13, boolean z14, boolean z15, boolean z16, int i11, kotlin.jvm.internal.l lVar) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? true : z10, (i11 & 4) != 0 ? new b(null, null, null, null, null, null, null, 127, null) : bVar, (i11 & 8) != 0 ? d.f66781d.b() : str, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? false : z11, (i11 & 64) != 0 ? false : z12, (i11 & 128) == 0 ? cVar : null, (i11 & 256) != 0 ? false : z13, (i11 & 512) != 0 ? false : z14, (i11 & 1024) == 0 ? z15 : true, (i11 & 2048) == 0 ? z16 : false);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("canCloseWhenConsentIsMissing")
        private final boolean f66785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("content")
        @NotNull
        private a f66786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("disableButtonsUntilScroll")
        private boolean f66787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("denyAppliesToLI")
        private boolean f66788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("showWhenConsentIsMissing")
        private final boolean f66789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("categories")
        @NotNull
        private final List<PurposeCategory> f66790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName("enableAllButtons")
        private final boolean f66791g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @SerializedName("vendorsLayer")
        @NotNull
        private final b f66792h;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("agreeToAll")
            @Nullable
            private final Map<String, String> f66793a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("disagreeToAll")
            @Nullable
            private final Map<String, String> f66794b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("save")
            @Nullable
            private final Map<String, String> f66795c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @SerializedName("saveAndClose")
            @Nullable
            private final Map<String, String> f66796d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @SerializedName("text")
            @Nullable
            private final Map<String, String> f66797e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @SerializedName("title")
            @Nullable
            private final Map<String, String> f66798f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @SerializedName("textVendors")
            @Nullable
            private final Map<String, String> f66799g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @SerializedName("subTextVendors")
            @Nullable
            private final Map<String, String> f66800h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            @SerializedName("viewAllPurposes")
            @Nullable
            private final Map<String, String> f66801i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            @SerializedName("bulkActionOnPurposes")
            @Nullable
            private final Map<String, String> f66802j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            @SerializedName("viewOurPartners")
            @Nullable
            private final Map<String, String> f66803k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            @SerializedName("bulkActionOnVendors")
            @Nullable
            private final Map<String, String> f66804l;

            public a() {
                this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
            }

            @Nullable
            public final Map<String, String> a() {
                return this.f66793a;
            }

            @Nullable
            public final Map<String, String> b() {
                return this.f66802j;
            }

            @Nullable
            public final Map<String, String> c() {
                return this.f66804l;
            }

            @Nullable
            public final Map<String, String> d() {
                return this.f66794b;
            }

            @Nullable
            public final Map<String, String> e() {
                return this.f66803k;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f66793a, aVar.f66793a) && Intrinsics.areEqual(this.f66794b, aVar.f66794b) && Intrinsics.areEqual(this.f66795c, aVar.f66795c) && Intrinsics.areEqual(this.f66796d, aVar.f66796d) && Intrinsics.areEqual(this.f66797e, aVar.f66797e) && Intrinsics.areEqual(this.f66798f, aVar.f66798f) && Intrinsics.areEqual(this.f66799g, aVar.f66799g) && Intrinsics.areEqual(this.f66800h, aVar.f66800h) && Intrinsics.areEqual(this.f66801i, aVar.f66801i) && Intrinsics.areEqual(this.f66802j, aVar.f66802j) && Intrinsics.areEqual(this.f66803k, aVar.f66803k) && Intrinsics.areEqual(this.f66804l, aVar.f66804l);
            }

            @Nullable
            public final Map<String, String> f() {
                return this.f66801i;
            }

            @Nullable
            public final Map<String, String> g() {
                return this.f66795c;
            }

            @Nullable
            public final Map<String, String> h() {
                return this.f66796d;
            }

            public int hashCode() {
                Map<String, String> map = this.f66793a;
                int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
                Map<String, String> map2 = this.f66794b;
                int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
                Map<String, String> map3 = this.f66795c;
                int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
                Map<String, String> map4 = this.f66796d;
                int iHashCode4 = (iHashCode3 + (map4 == null ? 0 : map4.hashCode())) * 31;
                Map<String, String> map5 = this.f66797e;
                int iHashCode5 = (iHashCode4 + (map5 == null ? 0 : map5.hashCode())) * 31;
                Map<String, String> map6 = this.f66798f;
                int iHashCode6 = (iHashCode5 + (map6 == null ? 0 : map6.hashCode())) * 31;
                Map<String, String> map7 = this.f66799g;
                int iHashCode7 = (iHashCode6 + (map7 == null ? 0 : map7.hashCode())) * 31;
                Map<String, String> map8 = this.f66800h;
                int iHashCode8 = (iHashCode7 + (map8 == null ? 0 : map8.hashCode())) * 31;
                Map<String, String> map9 = this.f66801i;
                int iHashCode9 = (iHashCode8 + (map9 == null ? 0 : map9.hashCode())) * 31;
                Map<String, String> map10 = this.f66802j;
                int iHashCode10 = (iHashCode9 + (map10 == null ? 0 : map10.hashCode())) * 31;
                Map<String, String> map11 = this.f66803k;
                int iHashCode11 = (iHashCode10 + (map11 == null ? 0 : map11.hashCode())) * 31;
                Map<String, String> map12 = this.f66804l;
                return iHashCode11 + (map12 != null ? map12.hashCode() : 0);
            }

            @Nullable
            public final Map<String, String> i() {
                return this.f66800h;
            }

            @Nullable
            public final Map<String, String> j() {
                return this.f66797e;
            }

            @Nullable
            public final Map<String, String> k() {
                return this.f66799g;
            }

            @Nullable
            public final Map<String, String> l() {
                return this.f66798f;
            }

            @NotNull
            public String toString() {
                return "Content(agreeToAll=" + this.f66793a + ", disagreeToAll=" + this.f66794b + ", save=" + this.f66795c + ", saveAndClose=" + this.f66796d + ", text=" + this.f66797e + ", title=" + this.f66798f + ", textVendors=" + this.f66799g + ", subTextVendors=" + this.f66800h + ", purposesTitleLabel=" + this.f66801i + ", bulkActionLabel=" + this.f66802j + ", ourPartnersLabel=" + this.f66803k + ", bulkActionOnVendorsLabel=" + this.f66804l + ")";
            }

            public a(@Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable Map<String, String> map4, @Nullable Map<String, String> map5, @Nullable Map<String, String> map6, @Nullable Map<String, String> map7, @Nullable Map<String, String> map8, @Nullable Map<String, String> map9, @Nullable Map<String, String> map10, @Nullable Map<String, String> map11, @Nullable Map<String, String> map12) {
                this.f66793a = map;
                this.f66794b = map2;
                this.f66795c = map3;
                this.f66796d = map4;
                this.f66797e = map5;
                this.f66798f = map6;
                this.f66799g = map7;
                this.f66800h = map8;
                this.f66801i = map9;
                this.f66802j = map10;
                this.f66803k = map11;
                this.f66804l = map12;
            }

            public /* synthetic */ a(Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, Map map10, Map map11, Map map12, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2, (i10 & 4) != 0 ? null : map3, (i10 & 8) != 0 ? null : map4, (i10 & 16) != 0 ? null : map5, (i10 & 32) != 0 ? null : map6, (i10 & 64) != 0 ? null : map7, (i10 & 128) != 0 ? null : map8, (i10 & 256) != 0 ? null : map9, (i10 & 512) != 0 ? null : map10, (i10 & 1024) != 0 ? null : map11, (i10 & 2048) == 0 ? map12 : null);
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("enabled")
            private final boolean f66805a;

            public b() {
                this(false, 1, null);
            }

            public final boolean a() {
                return this.f66805a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && this.f66805a == ((b) obj).f66805a;
            }

            public int hashCode() {
                return Boolean.hashCode(this.f66805a);
            }

            @NotNull
            public String toString() {
                return "VendorLayer(enabled=" + this.f66805a + ")";
            }

            public b(boolean z10) {
                this.f66805a = z10;
            }

            public /* synthetic */ b(boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? true : z10);
            }
        }

        public f() {
            this(false, null, false, false, false, null, false, null, 255, null);
        }

        public final boolean a() {
            return this.f66785a;
        }

        @NotNull
        public final a b() {
            return this.f66786b;
        }

        public final boolean c() {
            return this.f66788d;
        }

        public final boolean d() {
            return this.f66787c;
        }

        public final boolean e() {
            return this.f66791g;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f66785a == fVar.f66785a && Intrinsics.areEqual(this.f66786b, fVar.f66786b) && this.f66787c == fVar.f66787c && this.f66788d == fVar.f66788d && this.f66789e == fVar.f66789e && Intrinsics.areEqual(this.f66790f, fVar.f66790f) && this.f66791g == fVar.f66791g && Intrinsics.areEqual(this.f66792h, fVar.f66792h);
        }

        @NotNull
        public final List<PurposeCategory> f() {
            return this.f66790f;
        }

        public final boolean g() {
            return this.f66789e;
        }

        @NotNull
        public final b h() {
            return this.f66792h;
        }

        public int hashCode() {
            return (((((((((((((Boolean.hashCode(this.f66785a) * 31) + this.f66786b.hashCode()) * 31) + Boolean.hashCode(this.f66787c)) * 31) + Boolean.hashCode(this.f66788d)) * 31) + Boolean.hashCode(this.f66789e)) * 31) + this.f66790f.hashCode()) * 31) + Boolean.hashCode(this.f66791g)) * 31) + this.f66792h.hashCode();
        }

        @NotNull
        public String toString() {
            return "Preferences(canCloseWhenConsentIsMissing=" + this.f66785a + ", content=" + this.f66786b + ", disableButtonsUntilScroll=" + this.f66787c + ", denyAppliesToLI=" + this.f66788d + ", showWhenConsentIsMissing=" + this.f66789e + ", purposeCategories=" + this.f66790f + ", enableAllButtons=" + this.f66791g + ", vendorsLayer=" + this.f66792h + ")";
        }

        public f(boolean z10, @NotNull a content, boolean z11, boolean z12, boolean z13, @NotNull List<PurposeCategory> purposeCategories, boolean z14, @NotNull b vendorsLayer) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(purposeCategories, "purposeCategories");
            Intrinsics.checkNotNullParameter(vendorsLayer, "vendorsLayer");
            this.f66785a = z10;
            this.f66786b = content;
            this.f66787c = z11;
            this.f66788d = z12;
            this.f66789e = z13;
            this.f66790f = purposeCategories;
            this.f66791g = z14;
            this.f66792h = vendorsLayer;
        }

        public /* synthetic */ f(boolean z10, a aVar, boolean z11, boolean z12, boolean z13, List list, boolean z14, b bVar, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? new a(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null) : aVar, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? true : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? new ArrayList() : list, (i10 & 64) != 0 ? false : z14, (i10 & 128) != 0 ? new b(false, 1, null) : bVar);
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("name")
        @Nullable
        private final String f66806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("ccpa")
        @Nullable
        private final a f66807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("group")
        @Nullable
        private final b f66808c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("lspa")
            private final boolean f66809a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("uspString")
            @NotNull
            private final C0915a f66810b;

            /* JADX INFO: renamed from: io.didomi.sdk.n$g$a$a, reason: collision with other inner class name */
            public static final class C0915a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @SerializedName("version")
                private final int f66811a;

                public C0915a() {
                    this(0, 1, null);
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0915a) && this.f66811a == ((C0915a) obj).f66811a;
                }

                public int hashCode() {
                    return Integer.hashCode(this.f66811a);
                }

                @NotNull
                public String toString() {
                    return "UspString(version=" + this.f66811a + ")";
                }

                public C0915a(int i10) {
                    this.f66811a = i10;
                }

                public /* synthetic */ C0915a(int i10, int i11, kotlin.jvm.internal.l lVar) {
                    this((i11 & 1) != 0 ? 1 : i10);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a() {
                this(false, null, 3, 0 == true ? 1 : 0);
            }

            public final boolean a() {
                return this.f66809a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f66809a == aVar.f66809a && Intrinsics.areEqual(this.f66810b, aVar.f66810b);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.f66809a) * 31) + this.f66810b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ccpa(lspa=" + this.f66809a + ", uspString=" + this.f66810b + ")";
            }

            public a(boolean z10, @NotNull C0915a uspString) {
                Intrinsics.checkNotNullParameter(uspString, "uspString");
                this.f66809a = z10;
                this.f66810b = uspString;
            }

            public /* synthetic */ a(boolean z10, C0915a c0915a, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? new C0915a(0, 1, null) : c0915a);
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("name")
            @NotNull
            private final String f66812a;

            /* JADX WARN: Multi-variable type inference failed */
            public b() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f66812a, ((b) obj).f66812a);
            }

            public int hashCode() {
                return this.f66812a.hashCode();
            }

            @NotNull
            public String toString() {
                return "Group(name=" + this.f66812a + ")";
            }

            public b(@NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f66812a = name;
            }

            public /* synthetic */ b(String str, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? "" : str);
            }
        }

        public g() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final a a() {
            return this.f66807b;
        }

        @Nullable
        public final String b() {
            return this.f66806a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Intrinsics.areEqual(this.f66806a, gVar.f66806a) && Intrinsics.areEqual(this.f66807b, gVar.f66807b) && Intrinsics.areEqual(this.f66808c, gVar.f66808c);
        }

        public int hashCode() {
            String str = this.f66806a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            a aVar = this.f66807b;
            int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
            b bVar = this.f66808c;
            return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Regulation(name=" + this.f66806a + ", ccpa=" + this.f66807b + ", group=" + this.f66808c + ")";
        }

        public g(@Nullable String str, @Nullable a aVar, @Nullable b bVar) {
            this.f66806a = str;
            this.f66807b = aVar;
            this.f66808c = bVar;
        }

        public /* synthetic */ g(String str, a aVar, b bVar, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aVar, (i10 & 4) != 0 ? null : bVar);
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("backgroundColor")
        @NotNull
        private final String f66813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("color")
        @NotNull
        private final String f66814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("linkColor")
        @NotNull
        private final String f66815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName(TJAdUnitConstants.String.BUTTONS)
        @NotNull
        private final b f66816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("notice")
        @NotNull
        private final c f66817e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @SerializedName("preferences")
        @NotNull
        private final c f66818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @SerializedName(com.vungle.ads.internal.b.TEMPLATE_TYPE_FULLSCREEN)
        private final boolean f66819g;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @NotNull
            public static final C0916a f66820b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final a f66821c = new a("PRIMARY", 0, "primary");

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final a f66822d = new a("SECONDARY", 1, C3411b4.i.Y);

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final a f66823e = new a("NONE", 2, "none");

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final /* synthetic */ a[] f66824f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private static final /* synthetic */ kc.a f66825g;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            private final String f66826a;

            /* JADX INFO: renamed from: io.didomi.sdk.n$h$a$a, reason: collision with other inner class name */
            public static final class C0916a {
                public /* synthetic */ C0916a(kotlin.jvm.internal.l lVar) {
                    this();
                }

                @NotNull
                public final a a(@NotNull String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    Locale ENGLISH = Locale.ENGLISH;
                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                    String lowerCase = value.toLowerCase(ENGLISH);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    a aVar = a.f66821c;
                    if (Intrinsics.areEqual(lowerCase, aVar.b())) {
                        return aVar;
                    }
                    a aVar2 = a.f66822d;
                    return Intrinsics.areEqual(lowerCase, aVar2.b()) ? aVar2 : a.f66823e;
                }

                private C0916a() {
                }
            }

            static {
                a[] aVarArrA = a();
                f66824f = aVarArrA;
                f66825g = EnumEntriesKt.enumEntries(aVarArrA);
                f66820b = new C0916a(null);
            }

            private a(String str, int i10, String str2) {
                this.f66826a = str2;
            }

            private static final /* synthetic */ a[] a() {
                return new a[]{f66821c, f66822d, f66823e};
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) f66824f.clone();
            }

            @NotNull
            public final String b() {
                return this.f66826a;
            }
        }

        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("regularButtons")
            @NotNull
            private final a f66827a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("highlightButtons")
            @NotNull
            private final a f66828b;

            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @SerializedName("backgroundColor")
                @Nullable
                private final String f66829a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @SerializedName("textColor")
                @Nullable
                private final String f66830b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                @SerializedName("borderColor")
                @Nullable
                private final String f66831c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                @SerializedName("borderWidth")
                @Nullable
                private final String f66832d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                @SerializedName("borderRadius")
                @Nullable
                private final String f66833e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                @SerializedName("sizesInDp")
                private final boolean f66834f;

                public a() {
                    this(null, null, null, null, null, false, 63, null);
                }

                @Nullable
                public final String a() {
                    return this.f66829a;
                }

                @Nullable
                public final String b() {
                    return this.f66830b;
                }

                @Nullable
                public final String c() {
                    return this.f66829a;
                }

                @Nullable
                public final String d() {
                    return this.f66831c;
                }

                @Nullable
                public final String e() {
                    return this.f66833e;
                }

                public boolean equals(@Nullable Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.areEqual(this.f66829a, aVar.f66829a) && Intrinsics.areEqual(this.f66830b, aVar.f66830b) && Intrinsics.areEqual(this.f66831c, aVar.f66831c) && Intrinsics.areEqual(this.f66832d, aVar.f66832d) && Intrinsics.areEqual(this.f66833e, aVar.f66833e) && this.f66834f == aVar.f66834f;
                }

                @Nullable
                public final String f() {
                    return this.f66832d;
                }

                public final boolean g() {
                    return this.f66834f;
                }

                public int hashCode() {
                    String str = this.f66829a;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.f66830b;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.f66831c;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.f66832d;
                    int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    String str5 = this.f66833e;
                    return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.f66834f);
                }

                @NotNull
                public String toString() {
                    return "ButtonTheme(backgroundColor=" + this.f66829a + ", textColor=" + this.f66830b + ", borderColor=" + this.f66831c + ", borderWidth=" + this.f66832d + ", borderRadius=" + this.f66833e + ", sizesInDp=" + this.f66834f + ")";
                }

                public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
                    this.f66829a = str;
                    this.f66830b = str2;
                    this.f66831c = str3;
                    this.f66832d = str4;
                    this.f66833e = str5;
                    this.f66834f = z10;
                }

                public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                    this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) == 0 ? str5 : null, (i10 & 32) != 0 ? false : z10);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            @NotNull
            public final a a() {
                return this.f66828b;
            }

            @NotNull
            public final a b() {
                return this.f66827a;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.areEqual(this.f66827a, bVar.f66827a) && Intrinsics.areEqual(this.f66828b, bVar.f66828b);
            }

            public int hashCode() {
                return (this.f66827a.hashCode() * 31) + this.f66828b.hashCode();
            }

            @NotNull
            public String toString() {
                return "ButtonsThemeConfig(regular=" + this.f66827a + ", highlight=" + this.f66828b + ")";
            }

            public b(@NotNull a regular, @NotNull a highlight) {
                Intrinsics.checkNotNullParameter(regular, "regular");
                Intrinsics.checkNotNullParameter(highlight, "highlight");
                this.f66827a = regular;
                this.f66828b = highlight;
            }

            public /* synthetic */ b(a aVar, a aVar2, int i10, kotlin.jvm.internal.l lVar) {
                if ((i10 & 1) != 0) {
                    aVar = new a(null, null, null, null, null, false, 63, null);
                }
                if ((i10 & 2) != 0) {
                    aVar2 = new a(null, null, null, null, null, false, 63, null);
                }
                this(aVar, aVar2);
            }
        }

        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("alignment")
            @NotNull
            private final String f66835a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("titleAlignment")
            @Nullable
            private final String f66836b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @SerializedName("descriptionAlignment")
            @Nullable
            private final String f66837c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @SerializedName("fontFamily")
            @Nullable
            private final String f66838d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @SerializedName("titleFontFamily")
            @Nullable
            private final String f66839e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @SerializedName("descriptionFontFamily")
            @Nullable
            private final String f66840f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            @SerializedName("textColor")
            @Nullable
            private final String f66841g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @SerializedName("titleTextColor")
            @Nullable
            private final String f66842h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            @SerializedName("descriptionTextColor")
            @Nullable
            private final String f66843i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            @SerializedName("textSize")
            @Nullable
            private final Integer f66844j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            @SerializedName("titleTextSize")
            @Nullable
            private final Integer f66845k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            @SerializedName("descriptionTextSize")
            @Nullable
            private final Integer f66846l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            @SerializedName("stickyButtons")
            private final boolean f66847m;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            public static final class a {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                @NotNull
                public static final C0917a f66848c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static final a f66849d = new a("CENTER", 0, 17, "center", "middle");

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public static final a f66850e = new a("START", 1, GravityCompat.START, "start", "left");

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public static final a f66851f = new a("END", 2, GravityCompat.END, "end", "right");

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public static final a f66852g = new a("JUSTIFY", 3, GravityCompat.START, "justify", "justified");

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                private static final /* synthetic */ a[] f66853h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                private static final /* synthetic */ kc.a f66854i;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final int f66855a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                @NotNull
                private final String[] f66856b;

                /* JADX INFO: renamed from: io.didomi.sdk.n$h$c$a$a, reason: collision with other inner class name */
                public static final class C0917a {
                    public /* synthetic */ C0917a(kotlin.jvm.internal.l lVar) {
                        this();
                    }

                    @NotNull
                    public final a a(@NotNull String value) {
                        Intrinsics.checkNotNullParameter(value, "value");
                        a aVar = a.f66849d;
                        String[] strArrC = aVar.c();
                        Locale locale = Locale.ROOT;
                        String lowerCase = value.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (kotlin.collections.n.contains(strArrC, lowerCase)) {
                            return aVar;
                        }
                        a aVar2 = a.f66850e;
                        String[] strArrC2 = aVar2.c();
                        String lowerCase2 = value.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (!kotlin.collections.n.contains(strArrC2, lowerCase2)) {
                            a aVar3 = a.f66851f;
                            String[] strArrC3 = aVar3.c();
                            String lowerCase3 = value.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            if (kotlin.collections.n.contains(strArrC3, lowerCase3)) {
                                return aVar3;
                            }
                            a aVar4 = a.f66852g;
                            String[] strArrC4 = aVar4.c();
                            String lowerCase4 = value.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                            if (kotlin.collections.n.contains(strArrC4, lowerCase4)) {
                                return aVar4;
                            }
                        }
                        return aVar2;
                    }

                    private C0917a() {
                    }
                }

                static {
                    a[] aVarArrA = a();
                    f66853h = aVarArrA;
                    f66854i = EnumEntriesKt.enumEntries(aVarArrA);
                    f66848c = new C0917a(null);
                }

                private a(String str, int i10, int i11, String... strArr) {
                    this.f66855a = i11;
                    this.f66856b = strArr;
                }

                private static final /* synthetic */ a[] a() {
                    return new a[]{f66849d, f66850e, f66851f, f66852g};
                }

                public static a valueOf(String str) {
                    return (a) Enum.valueOf(a.class, str);
                }

                public static a[] values() {
                    return (a[]) f66853h.clone();
                }

                public final int b() {
                    return this.f66855a;
                }

                @NotNull
                public final String[] c() {
                    return this.f66856b;
                }
            }

            public c() {
                this(null, null, null, null, null, null, null, null, null, null, null, null, false, 8191, null);
            }

            @NotNull
            public final String a() {
                return this.f66835a;
            }

            @Nullable
            public final String b() {
                return this.f66837c;
            }

            @Nullable
            public final String c() {
                return this.f66840f;
            }

            @Nullable
            public final String d() {
                return this.f66843i;
            }

            @Nullable
            public final Integer e() {
                return this.f66846l;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.areEqual(this.f66835a, cVar.f66835a) && Intrinsics.areEqual(this.f66836b, cVar.f66836b) && Intrinsics.areEqual(this.f66837c, cVar.f66837c) && Intrinsics.areEqual(this.f66838d, cVar.f66838d) && Intrinsics.areEqual(this.f66839e, cVar.f66839e) && Intrinsics.areEqual(this.f66840f, cVar.f66840f) && Intrinsics.areEqual(this.f66841g, cVar.f66841g) && Intrinsics.areEqual(this.f66842h, cVar.f66842h) && Intrinsics.areEqual(this.f66843i, cVar.f66843i) && Intrinsics.areEqual(this.f66844j, cVar.f66844j) && Intrinsics.areEqual(this.f66845k, cVar.f66845k) && Intrinsics.areEqual(this.f66846l, cVar.f66846l) && this.f66847m == cVar.f66847m;
            }

            @Nullable
            public final String f() {
                return this.f66838d;
            }

            public final boolean g() {
                return this.f66847m;
            }

            @Nullable
            public final String h() {
                return this.f66841g;
            }

            public int hashCode() {
                int iHashCode = this.f66835a.hashCode() * 31;
                String str = this.f66836b;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.f66837c;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f66838d;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.f66839e;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.f66840f;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.f66841g;
                int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.f66842h;
                int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.f66843i;
                int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
                Integer num = this.f66844j;
                int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.f66845k;
                int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.f66846l;
                return ((iHashCode11 + (num3 != null ? num3.hashCode() : 0)) * 31) + Boolean.hashCode(this.f66847m);
            }

            @Nullable
            public final Integer i() {
                return this.f66844j;
            }

            @Nullable
            public final String j() {
                return this.f66836b;
            }

            @Nullable
            public final String k() {
                return this.f66839e;
            }

            @Nullable
            public final String l() {
                return this.f66842h;
            }

            @Nullable
            public final Integer m() {
                return this.f66845k;
            }

            @NotNull
            public String toString() {
                return "ContentThemeConfig(alignment=" + this.f66835a + ", titleAlignment=" + this.f66836b + ", descriptionAlignment=" + this.f66837c + ", fontFamily=" + this.f66838d + ", titleFontFamily=" + this.f66839e + ", descriptionFontFamily=" + this.f66840f + ", textColor=" + this.f66841g + ", titleTextColor=" + this.f66842h + ", descriptionTextColor=" + this.f66843i + ", textSize=" + this.f66844j + ", titleTextSize=" + this.f66845k + ", descriptionTextSize=" + this.f66846l + ", stickyButtons=" + this.f66847m + ")";
            }

            public c(@NotNull String alignment, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, boolean z10) {
                Intrinsics.checkNotNullParameter(alignment, "alignment");
                this.f66835a = alignment;
                this.f66836b = str;
                this.f66837c = str2;
                this.f66838d = str3;
                this.f66839e = str4;
                this.f66840f = str5;
                this.f66841g = str6;
                this.f66842h = str7;
                this.f66843i = str8;
                this.f66844j = num;
                this.f66845k = num2;
                this.f66846l = num3;
                this.f66847m = z10;
            }

            public /* synthetic */ c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, Integer num2, Integer num3, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? (String) kotlin.collections.n.first(a.f66850e.c()) : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & 512) != 0 ? null : num, (i10 & 1024) != 0 ? null : num2, (i10 & 2048) == 0 ? num3 : null, (i10 & 4096) != 0 ? false : z10);
            }
        }

        public h() {
            this(null, null, null, null, null, null, false, 127, null);
        }

        @NotNull
        public final String a() {
            return this.f66813a;
        }

        @NotNull
        public final b b() {
            return this.f66816d;
        }

        @NotNull
        public final String c() {
            return this.f66814b;
        }

        public final boolean d() {
            return this.f66819g;
        }

        @NotNull
        public final String e() {
            return this.f66815c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.areEqual(this.f66813a, hVar.f66813a) && Intrinsics.areEqual(this.f66814b, hVar.f66814b) && Intrinsics.areEqual(this.f66815c, hVar.f66815c) && Intrinsics.areEqual(this.f66816d, hVar.f66816d) && Intrinsics.areEqual(this.f66817e, hVar.f66817e) && Intrinsics.areEqual(this.f66818f, hVar.f66818f) && this.f66819g == hVar.f66819g;
        }

        @NotNull
        public final c f() {
            return this.f66817e;
        }

        @NotNull
        public final c g() {
            return this.f66818f;
        }

        public int hashCode() {
            return (((((((((((this.f66813a.hashCode() * 31) + this.f66814b.hashCode()) * 31) + this.f66815c.hashCode()) * 31) + this.f66816d.hashCode()) * 31) + this.f66817e.hashCode()) * 31) + this.f66818f.hashCode()) * 31) + Boolean.hashCode(this.f66819g);
        }

        @NotNull
        public String toString() {
            return "Theme(backgroundColor=" + this.f66813a + ", color=" + this.f66814b + ", linkColor=" + this.f66815c + ", buttonsThemeConfig=" + this.f66816d + ", notice=" + this.f66817e + ", preferences=" + this.f66818f + ", fullscreen=" + this.f66819g + ")";
        }

        public h(@NotNull String backgroundColor, @NotNull String color, @NotNull String linkColor, @NotNull b buttonsThemeConfig, @NotNull c notice, @NotNull c preferences, boolean z10) {
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            Intrinsics.checkNotNullParameter(color, "color");
            Intrinsics.checkNotNullParameter(linkColor, "linkColor");
            Intrinsics.checkNotNullParameter(buttonsThemeConfig, "buttonsThemeConfig");
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(preferences, "preferences");
            this.f66813a = backgroundColor;
            this.f66814b = color;
            this.f66815c = linkColor;
            this.f66816d = buttonsThemeConfig;
            this.f66817e = notice;
            this.f66818f = preferences;
            this.f66819g = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ h(String str, String str2, String str3, b bVar, c cVar, c cVar2, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
            b bVar2;
            String str4 = (i10 & 1) != 0 ? "#FFFFFF" : str;
            String str5 = (i10 & 2) != 0 ? "#05687b" : str2;
            String str6 = (i10 & 4) == 0 ? str3 : "#05687b";
            if ((i10 & 8) != 0) {
                bVar2 = new b(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            } else {
                bVar2 = bVar;
            }
            this(str4, str5, str6, bVar2, (i10 & 16) != 0 ? new c(null, null, null, null, null, null, null, null, null, null, null, null, false, 8191, null) : cVar, (i10 & 32) != 0 ? new c(null, null, null, null, null, null, null, null, null, null, null, null, false, 8191, null) : cVar2, (i10 & 64) != 0 ? false : z10);
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("content")
        @NotNull
        private final a f66857a;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @SerializedName("description")
            @NotNull
            private final Map<String, String> f66858a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("disagree")
            @NotNull
            private final Map<String, String> f66859b;

            /* JADX WARN: Multi-variable type inference failed */
            public a() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            @NotNull
            public final Map<String, String> a() {
                return this.f66858a;
            }

            @NotNull
            public final Map<String, String> b() {
                return this.f66859b;
            }

            public boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.areEqual(this.f66858a, aVar.f66858a) && Intrinsics.areEqual(this.f66859b, aVar.f66859b);
            }

            public int hashCode() {
                return (this.f66858a.hashCode() * 31) + this.f66859b.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(description=" + this.f66858a + ", disagree=" + this.f66859b + ")";
            }

            public a(@NotNull Map<String, String> description, @NotNull Map<String, String> disagree) {
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(disagree, "disagree");
                this.f66858a = description;
                this.f66859b = disagree;
            }

            public /* synthetic */ a(Map map, Map map2, int i10, kotlin.jvm.internal.l lVar) {
                this((i10 & 1) != 0 ? kotlin.collections.o0.emptyMap() : map, (i10 & 2) != 0 ? kotlin.collections.o0.emptyMap() : map2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final a a() {
            return this.f66857a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.areEqual(this.f66857a, ((i) obj).f66857a);
        }

        public int hashCode() {
            return this.f66857a.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnderageNotice(content=" + this.f66857a + ")";
        }

        public i(@NotNull a content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.f66857a = content;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ i(a aVar, int i10, kotlin.jvm.internal.l lVar) {
            if ((i10 & 1) != 0) {
                aVar = new a(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }
            this(aVar);
        }
    }

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("ignoreConsentBefore")
        @Nullable
        private final String f66860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("country")
        @Nullable
        private final String f66861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("region")
        @Nullable
        private final String f66862c;

        public j() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final String a() {
            return this.f66861b;
        }

        @Nullable
        public final String b() {
            return this.f66860a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.f66860a, jVar.f66860a) && Intrinsics.areEqual(this.f66861b, jVar.f66861b) && Intrinsics.areEqual(this.f66862c, jVar.f66862c);
        }

        public int hashCode() {
            String str = this.f66860a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f66861b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f66862c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "User(ignoreConsentBeforeAsString=" + this.f66860a + ", country=" + this.f66861b + ", region=" + this.f66862c + ")";
        }

        public j(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f66860a = str;
            this.f66861b = str2;
            this.f66862c = str3;
        }

        public /* synthetic */ j(String str, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }
    }

    public n() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @NotNull
    public final a a() {
        return this.f66680a;
    }

    @NotNull
    public final c b() {
        return this.f66692m;
    }

    @NotNull
    public final q8 c() {
        return this.f66691l;
    }

    @NotNull
    public final d d() {
        return this.f66681b;
    }

    @NotNull
    public final e e() {
        return this.f66682c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f66680a, nVar.f66680a) && Intrinsics.areEqual(this.f66681b, nVar.f66681b) && Intrinsics.areEqual(this.f66682c, nVar.f66682c) && Intrinsics.areEqual(this.f66683d, nVar.f66683d) && Intrinsics.areEqual(this.f66684e, nVar.f66684e) && Intrinsics.areEqual(this.f66685f, nVar.f66685f) && Intrinsics.areEqual(this.f66686g, nVar.f66686g) && Intrinsics.areEqual(this.f66687h, nVar.f66687h) && Intrinsics.areEqual(this.f66688i, nVar.f66688i) && Intrinsics.areEqual(this.f66689j, nVar.f66689j) && Intrinsics.areEqual(this.f66690k, nVar.f66690k) && Intrinsics.areEqual(this.f66691l, nVar.f66691l) && Intrinsics.areEqual(this.f66692m, nVar.f66692m);
    }

    @NotNull
    public final f f() {
        return this.f66684e;
    }

    @NotNull
    public final g g() {
        return this.f66690k;
    }

    @NotNull
    public final SyncConfiguration h() {
        return this.f66685f;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f66680a.hashCode() * 31) + this.f66681b.hashCode()) * 31) + this.f66682c.hashCode()) * 31) + this.f66683d.hashCode()) * 31) + this.f66684e.hashCode()) * 31) + this.f66685f.hashCode()) * 31) + this.f66686g.hashCode()) * 31) + this.f66687h.hashCode()) * 31) + this.f66688i.hashCode()) * 31;
        String str = this.f66689j;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f66690k.hashCode()) * 31) + this.f66691l.hashCode()) * 31) + this.f66692m.hashCode();
    }

    @NotNull
    public final Map<String, Map<String, String>> i() {
        return this.f66686g;
    }

    @NotNull
    public final h j() {
        return this.f66687h;
    }

    @NotNull
    public final i k() {
        return this.f66683d;
    }

    @NotNull
    public final j l() {
        return this.f66688i;
    }

    @NotNull
    public String toString() {
        return "AppConfiguration(app=" + this.f66680a + ", languages=" + this.f66681b + ", notice=" + this.f66682c + ", underageNotice=" + this.f66683d + ", preferences=" + this.f66684e + ", sync=" + this.f66685f + ", textsConfiguration=" + this.f66686g + ", theme=" + this.f66687h + ", user=" + this.f66688i + ", version=" + this.f66689j + ", regulation=" + this.f66690k + ", integrations=" + this.f66691l + ", featureFlags=" + this.f66692m + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(@NotNull a app2, @NotNull d languages, @NotNull e notice, @NotNull i underageNotice, @NotNull f preferences, @NotNull SyncConfiguration sync, @NotNull Map<String, ? extends Map<String, String>> textsConfiguration, @NotNull h theme, @NotNull j user, @Nullable String str, @NotNull g regulation, @NotNull q8 integrations, @NotNull c featureFlags) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(languages, "languages");
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(underageNotice, "underageNotice");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(sync, "sync");
        Intrinsics.checkNotNullParameter(textsConfiguration, "textsConfiguration");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        Intrinsics.checkNotNullParameter(integrations, "integrations");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.f66680a = app2;
        this.f66681b = languages;
        this.f66682c = notice;
        this.f66683d = underageNotice;
        this.f66684e = preferences;
        this.f66685f = sync;
        this.f66686g = textsConfiguration;
        this.f66687h = theme;
        this.f66688i = user;
        this.f66689j = str;
        this.f66690k = regulation;
        this.f66691l = integrations;
        this.f66692m = featureFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n(a aVar, d dVar, e eVar, i iVar, f fVar, SyncConfiguration syncConfiguration, Map map, h hVar, j jVar, String str, g gVar, q8 q8Var, c cVar, int i10, kotlin.jvm.internal.l lVar) {
        d dVar2;
        i iVar2;
        q8 q8Var2;
        c cVar2;
        a aVar2 = (i10 & 1) != 0 ? new a(null, null, null, null, null, null, null, null, false, null, null, null, false, false, 16383, null) : aVar;
        int i11 = 3;
        Set set = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        if ((i10 & 2) != 0) {
            dVar2 = new d(set, objArr8 == true ? 1 : 0, i11, objArr7 == true ? 1 : 0);
        } else {
            dVar2 = dVar;
        }
        e eVar2 = (i10 & 4) != 0 ? new e(0, false, null, null, null, false, false, null, false, false, false, false, 4095, null) : eVar;
        int i12 = 1;
        if ((i10 & 8) != 0) {
            iVar2 = new i(objArr6 == true ? 1 : 0, i12, objArr5 == true ? 1 : 0);
        } else {
            iVar2 = iVar;
        }
        f fVar2 = (i10 & 16) != 0 ? new f(false, null, false, false, false, null, false, null, 255, null) : fVar;
        SyncConfiguration syncConfiguration2 = (i10 & 32) != 0 ? new SyncConfiguration(false, 0, false, 0, 15, null) : syncConfiguration;
        Map mapEmptyMap = (i10 & 64) != 0 ? kotlin.collections.o0.emptyMap() : map;
        h hVar2 = (i10 & 128) != 0 ? new h(null, null, null, null, null, null, false, 127, null) : hVar;
        j jVar2 = (i10 & 256) != 0 ? new j(null, null, null, 7, null) : jVar;
        String str2 = (i10 & 512) != 0 ? null : str;
        g gVar2 = (i10 & 1024) != 0 ? new g(null, null, null, 7, null) : gVar;
        if ((i10 & 2048) != 0) {
            q8Var2 = new q8(objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, i11, objArr2 == true ? 1 : 0);
        } else {
            q8Var2 = q8Var;
        }
        if ((i10 & 4096) != 0) {
            cVar2 = new c(false, i12, objArr == true ? 1 : 0);
        } else {
            cVar2 = cVar;
        }
        this(aVar2, dVar2, eVar2, iVar2, fVar2, syncConfiguration2, mapEmptyMap, hVar2, jVar2, str2, gVar2, q8Var2, cVar2);
    }
}
