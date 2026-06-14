package io.didomi.sdk;

import androidx.lifecycle.ViewModel;
import com.facebook.internal.AnalyticsEvents;
import com.mbridge.msdk.MBridgeConstans;
import io.didomi.sdk.models.DeviceStorageDisclosure;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalPurpose;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class l2 extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f66454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final h9 f66455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final wl f66456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final p9 f66457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private DeviceStorageDisclosure f66458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f66459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f66460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected DeviceStorageDisclosures f66461h;

    public l2(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull wl vendorRepository, @NotNull p9 logoProvider) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        this.f66454a = configurationRepository;
        this.f66455b = languagesHelper;
        this.f66456c = vendorRepository;
        this.f66457d = logoProvider;
    }

    protected final void a(@NotNull DeviceStorageDisclosures deviceStorageDisclosures) {
        Intrinsics.checkNotNullParameter(deviceStorageDisclosures, "<set-?>");
        this.f66461h = deviceStorageDisclosures;
    }

    public final void b(int i10) {
        this.f66458e = a(i10);
        this.f66459f = i10;
    }

    @Nullable
    public final String c(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        Long maxAgeSeconds = disclosure.getMaxAgeSeconds();
        if (maxAgeSeconds != null) {
            if (maxAgeSeconds.longValue() <= 0) {
                maxAgeSeconds = null;
            }
            if (maxAgeSeconds != null) {
                return h9.a(this.f66455b, "period_after_data_is_stored", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{humanizedStorageDuration}", d2.f65521a.b(this.f66455b, maxAgeSeconds.longValue()))), 2, (Object) null);
            }
        }
        return null;
    }

    @NotNull
    public final String d() {
        return h9.a(this.f66455b, "vendors_data_storage", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{vendorName}", s())), 2, (Object) null);
    }

    @NotNull
    protected final DeviceStorageDisclosures e() {
        DeviceStorageDisclosures deviceStorageDisclosures = this.f66461h;
        if (deviceStorageDisclosures != null) {
            return deviceStorageDisclosures;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disclosures");
        return null;
    }

    @NotNull
    public final String f() {
        return h9.a(this.f66455b, "domain", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String g() {
        return h9.a(this.f66455b, "expiration", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final p9 h() {
        return this.f66457d;
    }

    @NotNull
    public final String i() {
        return h9.a(this.f66455b, "name", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final a j() {
        return new a(k(), h9.a(this.f66455b, "vendor_device_storage_next_button", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String k() {
        return h9.a(this.f66455b, "next_storage", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final a l() {
        return new a(m(), h9.a(this.f66455b, "vendor_device_storage_previous_button", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String m() {
        return h9.a(this.f66455b, "previous_storage", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String n() {
        return h9.a(this.f66455b, "used_for_purposes", (ie) null, (Map) null, 6, (Object) null);
    }

    @Nullable
    public final DeviceStorageDisclosure o() {
        return this.f66458e;
    }

    public final int p() {
        return this.f66459f;
    }

    @NotNull
    public final String q() {
        return ta.f67811a.a(this.f66454a, this.f66455b);
    }

    @NotNull
    public final String r() {
        return h9.a(this.f66455b, "type", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String s() {
        String str = this.f66460g;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vendorName");
        return null;
    }

    public final boolean t() {
        List<DeviceStorageDisclosure> disclosuresList = e().getDisclosuresList();
        return disclosuresList != null && this.f66459f < disclosuresList.size() - 1;
    }

    public final boolean u() {
        return this.f66459f > 0;
    }

    public final void v() {
        b(this.f66459f + 1);
    }

    public final void w() {
        b(this.f66459f - 1);
    }

    public final void a(@NotNull String vendorName, @NotNull DeviceStorageDisclosures disclosures) {
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Intrinsics.checkNotNullParameter(disclosures, "disclosures");
        this.f66460g = vendorName;
        a(disclosures);
    }

    @Nullable
    public final String d(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        return disclosure.getIdentifier();
    }

    @NotNull
    protected final List<InternalPurpose> e(@NotNull DeviceStorageDisclosure disclosure) {
        Collection collectionEmptyList;
        Iterable iterableEmptyList;
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        List<String> purposes = disclosure.getPurposes();
        if (purposes != null) {
            collectionEmptyList = new ArrayList();
            Iterator<T> it = purposes.iterator();
            while (it.hasNext()) {
                InternalPurpose internalPurposeD = this.f66456c.d((String) it.next());
                if (internalPurposeD != null) {
                    collectionEmptyList.add(internalPurposeD);
                }
            }
        } else {
            collectionEmptyList = kotlin.collections.b0.emptyList();
        }
        List<String> didomiPurposes = disclosure.getDidomiPurposes();
        if (didomiPurposes == null || (iterableEmptyList = this.f66456c.a(kotlin.collections.b0.toSet(didomiPurposes))) == null) {
            iterableEmptyList = kotlin.collections.b0.emptyList();
        }
        return kotlin.collections.b0.plus(collectionEmptyList, iterableEmptyList);
    }

    @NotNull
    public final List<String> f(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        List<InternalPurpose> listE = e(disclosure);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalPurpose) it.next()).getName());
        }
        return kotlin.collections.b0.sorted(arrayList);
    }

    @Nullable
    public final String g(@NotNull DeviceStorageDisclosure disclosure) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        String type = disclosure.getType();
        if (type == null) {
            str = null;
        } else {
            int iHashCode = type.hashCode();
            if (iHashCode == -1354757532) {
                if (type.equals("cookie")) {
                    str2 = "cookie_storage";
                    str = str2;
                }
                str = null;
            } else if (iHashCode != 96801) {
                if (iHashCode == 117588 && type.equals(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_WEB)) {
                    str2 = "web_storage";
                    str = str2;
                }
                str = null;
            } else {
                if (type.equals(MBridgeConstans.DYNAMIC_VIEW_WX_APP)) {
                    str2 = "app_storage";
                    str = str2;
                }
                str = null;
            }
        }
        if (str == null) {
            return null;
        }
        return h9.a(this.f66455b, str, (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final a b() {
        return new a(h9.a(this.f66455b, "close", null, null, null, 14, null), h9.a(this.f66455b, "go_back_to_partner_configuration_view", null, kotlin.collections.o0.mapOf(TuplesKt.to("{vendorName}", s())), null, 10, null), null, false, null, 0, null, null, 252, null);
    }

    @Nullable
    public final DeviceStorageDisclosure a(int i10) {
        List<DeviceStorageDisclosure> disclosuresList = e().getDisclosuresList();
        if (disclosuresList != null) {
            return (DeviceStorageDisclosure) kotlin.collections.b0.getOrNull(disclosuresList, i10);
        }
        return null;
    }

    @Nullable
    public String a(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        ArrayList arrayList = new ArrayList();
        String domain = disclosure.getDomain();
        if (domain != null && domain.length() > 0) {
            arrayList.add(domain);
        }
        Long maxAgeSeconds = disclosure.getMaxAgeSeconds();
        if (maxAgeSeconds != null) {
            if (maxAgeSeconds.longValue() <= 0) {
                maxAgeSeconds = null;
            }
            if (maxAgeSeconds != null) {
                arrayList.add(d2.a(d2.f65521a, this.f66455b, maxAgeSeconds.longValue(), (String) null, false, 12, (Object) null));
            }
        }
        return kotlin.collections.b0.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
    }

    @NotNull
    public final List<h2> c() {
        List<DeviceStorageDisclosure> disclosuresList = e().getDisclosuresList();
        if (disclosuresList != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(disclosuresList, 10));
            for (DeviceStorageDisclosure deviceStorageDisclosure : disclosuresList) {
                long jHashCode = deviceStorageDisclosure.hashCode();
                String identifier = deviceStorageDisclosure.getIdentifier();
                String str = "";
                if (identifier == null) {
                    identifier = "";
                }
                String strA = a(deviceStorageDisclosure);
                if (strA != null) {
                    str = strA;
                }
                arrayList.add(new h2(jHashCode, identifier, str));
            }
            return arrayList;
        }
        return kotlin.collections.b0.emptyList();
    }

    @Nullable
    public final String b(@NotNull DeviceStorageDisclosure disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        return disclosure.getDomain();
    }

    public final boolean a() {
        return this.f66458e != null;
    }
}
