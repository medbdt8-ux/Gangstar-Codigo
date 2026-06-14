package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.Vendor;
import io.didomi.sdk.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class InternalVendor implements aa {

    @SerializedName("cookieMaxAgeSeconds")
    @Nullable
    private final Long cookieMaxAgeSeconds;

    @SerializedName("dataDeclaration")
    @Nullable
    private final Set<String> dataDeclaration;

    @SerializedName("dataRetention")
    @Nullable
    private final a dataRetention;

    @SerializedName("deletedDate")
    @Nullable
    private final String deletedDate;

    @SerializedName("deviceStorageDisclosureUrl")
    @Nullable
    private final String deviceStorageDisclosureUrl;

    @Nullable
    private transient DeviceStorageDisclosures deviceStorageDisclosures;

    @SerializedName("didomiId")
    @Nullable
    private final String didomiId;

    @NotNull
    private transient List<String> essentialPurposeIds;

    @SerializedName(alternate = {"features"}, value = "featureIds")
    @NotNull
    private final List<String> featureIds;

    @SerializedName(alternate = {"flexiblePurposes"}, value = "flexiblePurposeIds")
    @NotNull
    private List<String> flexiblePurposeIds;

    @SerializedName("iabId")
    @Nullable
    private String iabId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private String f66659id;
    private transient boolean isDeviceStorageDisclosureComplete;
    private transient boolean isFirstParty;

    @SerializedName(alternate = {"legIntPurposes"}, value = "legIntPurposeIds")
    @NotNull
    private List<String> legIntPurposeIds;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("namespace")
    @NotNull
    private String namespace;

    @SerializedName("namespaces")
    @Nullable
    private Vendor.Namespaces namespaces;

    @SerializedName("policyUrl")
    @Nullable
    private final String privacyPolicyUrl;

    @SerializedName(alternate = {"purposes"}, value = "purposeIds")
    @NotNull
    private List<String> purposeIds;

    @SerializedName(alternate = {"specialFeatures"}, value = "specialFeatureIds")
    @NotNull
    private List<String> specialFeatureIds;

    @SerializedName(alternate = {"specialPurposes"}, value = "specialPurposeIds")
    @NotNull
    private final List<String> specialPurposeIds;

    @SerializedName("urls")
    @Nullable
    private final List<Vendor.Url> urls;

    @SerializedName("usesNonCookieAccess")
    private final boolean usesNonCookieAccess;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("stdRetention")
        @Nullable
        private final Integer f66660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("purposes")
        @Nullable
        private final Map<String, Integer> f66661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("specialPurposes")
        @Nullable
        private final Map<String, Integer> f66662c;

        public a() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final Map<String, Integer> a() {
            return this.f66661b;
        }

        @Nullable
        public final Map<String, Integer> b() {
            return this.f66662c;
        }

        @Nullable
        public final Integer c() {
            return this.f66660a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f66660a, aVar.f66660a) && Intrinsics.areEqual(this.f66661b, aVar.f66661b) && Intrinsics.areEqual(this.f66662c, aVar.f66662c);
        }

        public int hashCode() {
            Integer num = this.f66660a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Map<String, Integer> map = this.f66661b;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, Integer> map2 = this.f66662c;
            return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DataRetention(stdRetention=" + this.f66660a + ", purposes=" + this.f66661b + ", specialPurposes=" + this.f66662c + ")";
        }

        public a(@Nullable Integer num, @Nullable Map<String, Integer> map, @Nullable Map<String, Integer> map2) {
            this.f66660a = num;
            this.f66661b = map;
            this.f66662c = map2;
        }

        public /* synthetic */ a(Integer num, Map map, Map map2, int i10, l lVar) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : map2);
        }
    }

    public InternalVendor() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, 4194303, null);
    }

    @NotNull
    public final String component1() {
        return this.f66659id;
    }

    @NotNull
    public final List<String> component10() {
        return this.specialPurposeIds;
    }

    @NotNull
    public final List<String> component11() {
        return this.featureIds;
    }

    @NotNull
    public final List<String> component12() {
        return this.specialFeatureIds;
    }

    @Nullable
    public final Long component13() {
        return this.cookieMaxAgeSeconds;
    }

    public final boolean component14() {
        return this.usesNonCookieAccess;
    }

    @Nullable
    public final String component15() {
        return this.deviceStorageDisclosureUrl;
    }

    @Nullable
    public final Set<String> component16() {
        return this.dataDeclaration;
    }

    @Nullable
    public final a component17() {
        return this.dataRetention;
    }

    @Nullable
    public final List<Vendor.Url> component18() {
        return this.urls;
    }

    @Nullable
    public final String component19() {
        return this.didomiId;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final String component20() {
        return this.deletedDate;
    }

    @NotNull
    public final List<String> component21() {
        return this.essentialPurposeIds;
    }

    public final boolean component22() {
        return this.isFirstParty;
    }

    @Nullable
    public final String component3() {
        return this.privacyPolicyUrl;
    }

    @NotNull
    public final String component4() {
        return this.namespace;
    }

    @Nullable
    public final Vendor.Namespaces component5() {
        return this.namespaces;
    }

    @NotNull
    public final List<String> component6() {
        return this.purposeIds;
    }

    @NotNull
    public final List<String> component7() {
        return this.legIntPurposeIds;
    }

    @Nullable
    public final String component8() {
        return this.iabId;
    }

    @NotNull
    public final List<String> component9() {
        return this.flexiblePurposeIds;
    }

    @NotNull
    public final InternalVendor copy(@NotNull String id2, @NotNull String name, @Nullable String str, @NotNull String namespace, @Nullable Vendor.Namespaces namespaces, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @Nullable String str2, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> specialFeatureIds, @Nullable Long l10, boolean z10, @Nullable String str3, @Nullable Set<String> set, @Nullable a aVar, @Nullable List<Vendor.Url> list, @Nullable String str4, @Nullable String str5, @NotNull List<String> essentialPurposeIds, boolean z11) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialPurposeIds, "specialPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
        Intrinsics.checkNotNullParameter(essentialPurposeIds, "essentialPurposeIds");
        return new InternalVendor(id2, name, str, namespace, namespaces, purposeIds, legIntPurposeIds, str2, flexiblePurposeIds, specialPurposeIds, featureIds, specialFeatureIds, l10, z10, str3, set, aVar, list, str4, str5, essentialPurposeIds, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternalVendor)) {
            return false;
        }
        InternalVendor internalVendor = (InternalVendor) obj;
        return Intrinsics.areEqual(this.f66659id, internalVendor.f66659id) && Intrinsics.areEqual(this.name, internalVendor.name) && Intrinsics.areEqual(this.privacyPolicyUrl, internalVendor.privacyPolicyUrl) && Intrinsics.areEqual(this.namespace, internalVendor.namespace) && Intrinsics.areEqual(this.namespaces, internalVendor.namespaces) && Intrinsics.areEqual(this.purposeIds, internalVendor.purposeIds) && Intrinsics.areEqual(this.legIntPurposeIds, internalVendor.legIntPurposeIds) && Intrinsics.areEqual(this.iabId, internalVendor.iabId) && Intrinsics.areEqual(this.flexiblePurposeIds, internalVendor.flexiblePurposeIds) && Intrinsics.areEqual(this.specialPurposeIds, internalVendor.specialPurposeIds) && Intrinsics.areEqual(this.featureIds, internalVendor.featureIds) && Intrinsics.areEqual(this.specialFeatureIds, internalVendor.specialFeatureIds) && Intrinsics.areEqual(this.cookieMaxAgeSeconds, internalVendor.cookieMaxAgeSeconds) && this.usesNonCookieAccess == internalVendor.usesNonCookieAccess && Intrinsics.areEqual(this.deviceStorageDisclosureUrl, internalVendor.deviceStorageDisclosureUrl) && Intrinsics.areEqual(this.dataDeclaration, internalVendor.dataDeclaration) && Intrinsics.areEqual(this.dataRetention, internalVendor.dataRetention) && Intrinsics.areEqual(this.urls, internalVendor.urls) && Intrinsics.areEqual(this.didomiId, internalVendor.didomiId) && Intrinsics.areEqual(this.deletedDate, internalVendor.deletedDate) && Intrinsics.areEqual(this.essentialPurposeIds, internalVendor.essentialPurposeIds) && this.isFirstParty == internalVendor.isFirstParty;
    }

    @Nullable
    public final Long getCookieMaxAgeSeconds() {
        return this.cookieMaxAgeSeconds;
    }

    @Nullable
    public final Set<String> getDataDeclaration() {
        return this.dataDeclaration;
    }

    @Nullable
    public final a getDataRetention() {
        return this.dataRetention;
    }

    @Nullable
    public final String getDeletedDate() {
        return this.deletedDate;
    }

    @Nullable
    public final String getDeviceStorageDisclosureUrl() {
        return this.deviceStorageDisclosureUrl;
    }

    @Nullable
    public final DeviceStorageDisclosures getDeviceStorageDisclosures() {
        return this.deviceStorageDisclosures;
    }

    @Nullable
    public final String getDidomiId() {
        return this.didomiId;
    }

    @NotNull
    public final List<String> getEssentialPurposeIds() {
        return this.essentialPurposeIds;
    }

    @NotNull
    public final List<String> getFeatureIds() {
        return this.featureIds;
    }

    @NotNull
    public final List<String> getFlexiblePurposeIds() {
        return this.flexiblePurposeIds;
    }

    public final boolean getHasLegIntClaim() {
        List<Vendor.Url> list = this.urls;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String legIntClaim = ((Vendor.Url) it.next()).getLegIntClaim();
                if (legIntClaim != null && !j.isBlank(legIntClaim)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public final String getIabId() {
        return this.iabId;
    }

    @NotNull
    public final String getId() {
        return this.f66659id;
    }

    @NotNull
    public final List<String> getLegIntPurposeIds() {
        return this.legIntPurposeIds;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNamespace() {
        return this.namespace;
    }

    @Nullable
    public final String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    @NotNull
    public final List<String> getPurposeIds() {
        return this.purposeIds;
    }

    @NotNull
    public final List<String> getSpecialFeatureIds() {
        return this.specialFeatureIds;
    }

    @NotNull
    public final List<String> getSpecialPurposeIds() {
        return this.specialPurposeIds;
    }

    @Nullable
    public final List<Vendor.Url> getUrls() {
        return this.urls;
    }

    public final boolean getUsesNonCookieAccess() {
        return this.usesNonCookieAccess;
    }

    public int hashCode() {
        int iHashCode = ((this.f66659id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.privacyPolicyUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.namespace.hashCode()) * 31;
        Vendor.Namespaces namespaces = this.namespaces;
        int iHashCode3 = (((((iHashCode2 + (namespaces == null ? 0 : namespaces.hashCode())) * 31) + this.purposeIds.hashCode()) * 31) + this.legIntPurposeIds.hashCode()) * 31;
        String str2 = this.iabId;
        int iHashCode4 = (((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.flexiblePurposeIds.hashCode()) * 31) + this.specialPurposeIds.hashCode()) * 31) + this.featureIds.hashCode()) * 31) + this.specialFeatureIds.hashCode()) * 31;
        Long l10 = this.cookieMaxAgeSeconds;
        int iHashCode5 = (((iHashCode4 + (l10 == null ? 0 : l10.hashCode())) * 31) + Boolean.hashCode(this.usesNonCookieAccess)) * 31;
        String str3 = this.deviceStorageDisclosureUrl;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Set<String> set = this.dataDeclaration;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        a aVar = this.dataRetention;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<Vendor.Url> list = this.urls;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.didomiId;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deletedDate;
        return ((((iHashCode10 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.essentialPurposeIds.hashCode()) * 31) + Boolean.hashCode(this.isFirstParty);
    }

    public final boolean isDeviceStorageDisclosureComplete() {
        return this.deviceStorageDisclosureUrl == null || this.isDeviceStorageDisclosureComplete;
    }

    public final boolean isFirstParty() {
        return this.isFirstParty;
    }

    public final boolean isIabVendor() {
        if (Intrinsics.areEqual(this.namespace, "iab")) {
            return true;
        }
        Vendor.Namespaces namespaces = getNamespaces();
        return (namespaces != null ? namespaces.getIab2() : null) != null;
    }

    public final void setDeviceStorageDisclosureComplete(boolean z10) {
        this.isDeviceStorageDisclosureComplete = z10;
    }

    public final void setDeviceStorageDisclosures(@Nullable DeviceStorageDisclosures deviceStorageDisclosures) {
        this.deviceStorageDisclosures = deviceStorageDisclosures;
    }

    public final void setEssentialPurposeIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.essentialPurposeIds = list;
    }

    public final void setFirstParty(boolean z10) {
        this.isFirstParty = z10;
    }

    public final void setFlexiblePurposeIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flexiblePurposeIds = list;
    }

    public final void setIabId(@Nullable String str) {
        this.iabId = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f66659id = str;
    }

    public final void setLegIntPurposeIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.legIntPurposeIds = list;
    }

    public final void setNamespace(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.namespace = str;
    }

    public void setNamespaces(@Nullable Vendor.Namespaces namespaces) {
        this.namespaces = namespaces;
    }

    public final void setPurposeIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.purposeIds = list;
    }

    public final void setSpecialFeatureIds(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.specialFeatureIds = list;
    }

    @NotNull
    public String toString() {
        return "InternalVendor(id=" + this.f66659id + ", name=" + this.name + ", privacyPolicyUrl=" + this.privacyPolicyUrl + ", namespace=" + this.namespace + ", namespaces=" + this.namespaces + ", purposeIds=" + this.purposeIds + ", legIntPurposeIds=" + this.legIntPurposeIds + ", iabId=" + this.iabId + ", flexiblePurposeIds=" + this.flexiblePurposeIds + ", specialPurposeIds=" + this.specialPurposeIds + ", featureIds=" + this.featureIds + ", specialFeatureIds=" + this.specialFeatureIds + ", cookieMaxAgeSeconds=" + this.cookieMaxAgeSeconds + ", usesNonCookieAccess=" + this.usesNonCookieAccess + ", deviceStorageDisclosureUrl=" + this.deviceStorageDisclosureUrl + ", dataDeclaration=" + this.dataDeclaration + ", dataRetention=" + this.dataRetention + ", urls=" + this.urls + ", didomiId=" + this.didomiId + ", deletedDate=" + this.deletedDate + ", essentialPurposeIds=" + this.essentialPurposeIds + ", isFirstParty=" + this.isFirstParty + ")";
    }

    public InternalVendor(@NotNull String id2, @NotNull String name, @Nullable String str, @NotNull String namespace, @Nullable Vendor.Namespaces namespaces, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @Nullable String str2, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> specialFeatureIds, @Nullable Long l10, boolean z10, @Nullable String str3, @Nullable Set<String> set, @Nullable a aVar, @Nullable List<Vendor.Url> list, @Nullable String str4, @Nullable String str5, @NotNull List<String> essentialPurposeIds, boolean z11) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialPurposeIds, "specialPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
        Intrinsics.checkNotNullParameter(essentialPurposeIds, "essentialPurposeIds");
        this.f66659id = id2;
        this.name = name;
        this.privacyPolicyUrl = str;
        this.namespace = namespace;
        this.namespaces = namespaces;
        this.purposeIds = purposeIds;
        this.legIntPurposeIds = legIntPurposeIds;
        this.iabId = str2;
        this.flexiblePurposeIds = flexiblePurposeIds;
        this.specialPurposeIds = specialPurposeIds;
        this.featureIds = featureIds;
        this.specialFeatureIds = specialFeatureIds;
        this.cookieMaxAgeSeconds = l10;
        this.usesNonCookieAccess = z10;
        this.deviceStorageDisclosureUrl = str3;
        this.dataDeclaration = set;
        this.dataRetention = aVar;
        this.urls = list;
        this.didomiId = str4;
        this.deletedDate = str5;
        this.essentialPurposeIds = essentialPurposeIds;
        this.isFirstParty = z11;
    }

    @Override // io.didomi.sdk.aa
    @Nullable
    public Vendor.Namespaces getNamespaces() {
        return this.namespaces;
    }

    public /* synthetic */ InternalVendor(String str, String str2, String str3, String str4, Vendor.Namespaces namespaces, List list, List list2, String str5, List list3, List list4, List list5, List list6, Long l10, boolean z10, String str6, Set set, a aVar, List list7, String str7, String str8, List list8, boolean z11, int i10, l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) == 0 ? str4 : "", (i10 & 16) != 0 ? null : namespaces, (i10 & 32) != 0 ? new ArrayList() : list, (i10 & 64) != 0 ? new ArrayList() : list2, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? b0.emptyList() : list3, (i10 & 512) != 0 ? b0.emptyList() : list4, (i10 & 1024) != 0 ? b0.emptyList() : list5, (i10 & 2048) != 0 ? b0.emptyList() : list6, (i10 & 4096) != 0 ? null : l10, (i10 & 8192) != 0 ? false : z10, (i10 & 16384) != 0 ? null : str6, (i10 & 32768) != 0 ? null : set, (i10 & 65536) != 0 ? null : aVar, (i10 & 131072) != 0 ? null : list7, (i10 & 262144) != 0 ? null : str7, (i10 & 524288) != 0 ? null : str8, (i10 & 1048576) != 0 ? new ArrayList() : list8, (i10 & 2097152) == 0 ? z11 : false);
    }
}
