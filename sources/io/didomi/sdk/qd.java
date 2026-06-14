package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import com.unity3d.ads.BuildConfig;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialFeature;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface qd {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("available")
        @NotNull
        private Set<String> f67379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(BuildConfig.FLAVOR)
        @NotNull
        private String f67380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("defaultCountries")
        @NotNull
        private Map<String, String> f67381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("supportedScripts")
        @NotNull
        private Map<String, ? extends Set<String>> f67382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("fallbackCodes")
        @NotNull
        private Map<String, String> f67383e;

        public a() {
            this(null, null, null, null, null, 31, null);
        }

        @NotNull
        public Set<String> a() {
            return this.f67379a;
        }

        @NotNull
        public Map<String, String> b() {
            return this.f67381c;
        }

        @NotNull
        public String c() {
            return this.f67380b;
        }

        @NotNull
        public Map<String, String> d() {
            return this.f67383e;
        }

        @NotNull
        public Map<String, Set<String>> e() {
            return this.f67382d;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(a(), aVar.a()) && Intrinsics.areEqual(c(), aVar.c()) && Intrinsics.areEqual(b(), aVar.b()) && Intrinsics.areEqual(e(), aVar.e()) && Intrinsics.areEqual(d(), aVar.d());
        }

        public int hashCode() {
            return (((((((a().hashCode() * 31) + c().hashCode()) * 31) + b().hashCode()) * 31) + e().hashCode()) * 31) + d().hashCode();
        }

        @NotNull
        public String toString() {
            return "Languages(available=" + a() + ", defaultLanguage=" + c() + ", defaultCountries=" + b() + ", supportedScripts=" + e() + ", fallbackCodes=" + d() + ")";
        }

        public a(@NotNull Set<String> available, @NotNull String defaultLanguage, @NotNull Map<String, String> defaultCountries, @NotNull Map<String, ? extends Set<String>> supportedScripts, @NotNull Map<String, String> fallbackCodes) {
            Intrinsics.checkNotNullParameter(available, "available");
            Intrinsics.checkNotNullParameter(defaultLanguage, "defaultLanguage");
            Intrinsics.checkNotNullParameter(defaultCountries, "defaultCountries");
            Intrinsics.checkNotNullParameter(supportedScripts, "supportedScripts");
            Intrinsics.checkNotNullParameter(fallbackCodes, "fallbackCodes");
            this.f67379a = available;
            this.f67380b = defaultLanguage;
            this.f67381c = defaultCountries;
            this.f67382d = supportedScripts;
            this.f67383e = fallbackCodes;
        }

        public /* synthetic */ a(Set set, String str, Map map, Map map2, Map map3, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? kotlin.collections.s0.emptySet() : set, (i10 & 2) != 0 ? "en" : str, (i10 & 4) != 0 ? kotlin.collections.o0.emptyMap() : map, (i10 & 8) != 0 ? kotlin.collections.o0.emptyMap() : map2, (i10 & 16) != 0 ? kotlin.collections.o0.emptyMap() : map3);
        }
    }

    @NotNull
    List<InternalVendor> a();

    @NotNull
    List<SpecialFeature> b();

    @NotNull
    List<InternalPurpose> c();

    @NotNull
    Map<String, String> d();

    @NotNull
    Map<String, String> e();

    @NotNull
    a f();
}
