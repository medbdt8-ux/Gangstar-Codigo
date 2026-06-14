package io.didomi.sdk;

import io.didomi.sdk.Vendor;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class y8 {

    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InternalVendor f68520a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InternalVendor internalVendor) {
            super(1);
            this.f68520a = internalVendor;
        }

        @Override // oc.l
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Vendor.Url invoke(@NotNull String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            List<Vendor.Url> urls = this.f68520a.getUrls();
            Object obj = null;
            if (urls == null) {
                return null;
            }
            Iterator<T> it = urls.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Vendor.Url) next).getLangId(), language)) {
                    obj = next;
                    break;
                }
            }
            return (Vendor.Url) obj;
        }
    }

    static final class b extends Lambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68521a = new b();

        b() {
            super(2);
        }

        @Override // oc.p
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InternalVendor firstVendor, @NotNull InternalVendor secondVendor) {
            Intrinsics.checkNotNullParameter(firstVendor, "firstVendor");
            Intrinsics.checkNotNullParameter(secondVendor, "secondVendor");
            return Integer.valueOf(kotlin.text.j.compareTo(firstVendor.getName(), secondVendor.getName(), true));
        }
    }

    public static final boolean a(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        if (!internalVendor.getPurposeIds().isEmpty() || !internalVendor.getLegIntPurposeIds().isEmpty() || !internalVendor.getSpecialPurposeIds().isEmpty() || !internalVendor.getEssentialPurposeIds().isEmpty() || !internalVendor.getFeatureIds().isEmpty() || !internalVendor.getSpecialFeatureIds().isEmpty()) {
            return true;
        }
        Set<String> dataDeclaration = internalVendor.getDataDeclaration();
        return (dataDeclaration == null || dataDeclaration.isEmpty()) ? false : true;
    }

    public static final boolean c(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return internalVendor.getPurposeIds().isEmpty() && internalVendor.getLegIntPurposeIds().isEmpty() && internalVendor.getEssentialPurposeIds().isEmpty();
    }

    public static final boolean d(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return !internalVendor.getPurposeIds().isEmpty();
    }

    public static final boolean e(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return Intrinsics.areEqual(internalVendor.getNamespace(), "didomi");
    }

    public static final boolean f(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return !internalVendor.getLegIntPurposeIds().isEmpty();
    }

    public static final boolean g(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return f(internalVendor) && !d(internalVendor);
    }

    public static final boolean h(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return internalVendor.isFirstParty();
    }

    public static final boolean i(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return internalVendor.getCookieMaxAgeSeconds() != null || internalVendor.getUsesNonCookieAccess();
    }

    public static final boolean j(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return i(internalVendor) || internalVendor.getDeviceStorageDisclosureUrl() != null;
    }

    @NotNull
    public static final Vendor k(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        String didomiId = internalVendor.getDidomiId();
        if (didomiId == null) {
            didomiId = internalVendor.getId();
        }
        return new Vendor(didomiId, internalVendor.getName(), internalVendor.getNamespaces(), internalVendor.getPrivacyPolicyUrl(), internalVendor.getPurposeIds(), internalVendor.getLegIntPurposeIds(), internalVendor.getFeatureIds(), internalVendor.getFlexiblePurposeIds(), internalVendor.getSpecialFeatureIds(), internalVendor.getSpecialPurposeIds(), internalVendor.getUrls(), internalVendor.isIabVendor());
    }

    public static final boolean b(@NotNull InternalVendor internalVendor) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        return internalVendor.getPurposeIds().isEmpty() && internalVendor.getLegIntPurposeIds().isEmpty() && !internalVendor.getEssentialPurposeIds().isEmpty();
    }

    @NotNull
    public static final List<InternalVendor> c(@NotNull Collection<InternalVendor> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        final b bVar = b.f68521a;
        return kotlin.collections.b0.sortedWith(collection, new Comparator() { // from class: io.didomi.sdk.fs
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return y8.a(bVar, obj, obj2);
            }
        });
    }

    public static final boolean b(@NotNull InternalVendor internalVendor, @NotNull String purposeIabId) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        Intrinsics.checkNotNullParameter(purposeIabId, "purposeIabId");
        return internalVendor.getSpecialFeatureIds().contains(purposeIabId);
    }

    @Nullable
    public static final InternalVendor b(@NotNull Map<String, InternalVendor> map, @Nullable String str) {
        Object next;
        Intrinsics.checkNotNullParameter(map, "<this>");
        InternalVendor internalVendor = map.get(str);
        if (internalVendor != null) {
            return internalVendor;
        }
        Iterator<T> it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InternalVendor internalVendor2 = (InternalVendor) next;
            if (internalVendor2.isIabVendor() && Intrinsics.areEqual(internalVendor2.getIabId(), str)) {
                break;
            }
        }
        return (InternalVendor) next;
    }

    @NotNull
    public static final Set<String> b(@Nullable Collection<InternalVendor> collection) {
        Set<String> set;
        if (collection != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((InternalVendor) it.next()).getId());
            }
            set = kotlin.collections.b0.toSet(arrayList);
        } else {
            set = null;
        }
        return set == null ? kotlin.collections.s0.emptySet() : set;
    }

    public static final void a(@NotNull InternalVendor internalVendor, @NotNull InternalVendor vendor, boolean z10) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Vendor.Namespaces namespaces = internalVendor.getNamespaces();
        if ((namespaces != null ? namespaces.getIab2() : null) == null) {
            internalVendor.setIabId(internalVendor.getId());
        }
        if (z10) {
            internalVendor.setId(vendor.getId());
        }
        internalVendor.setNamespace(vendor.getNamespace());
        internalVendor.setNamespaces(vendor.getNamespaces());
    }

    public static final void a(@NotNull InternalVendor internalVendor, @NotNull Map<String, InternalPurpose> availablePurposes) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        List<String> purposeIds = internalVendor.getPurposeIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : purposeIds) {
            if (availablePurposes.containsKey((String) obj)) {
                arrayList.add(obj);
            }
        }
        internalVendor.setPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList));
        List<String> legIntPurposeIds = internalVendor.getLegIntPurposeIds();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : legIntPurposeIds) {
            if (availablePurposes.containsKey((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        internalVendor.setLegIntPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList2));
    }

    public static final void a(@NotNull InternalVendor internalVendor, @Nullable DeviceStorageDisclosures deviceStorageDisclosures) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        internalVendor.setDeviceStorageDisclosureComplete(true);
        internalVendor.setDeviceStorageDisclosures(deviceStorageDisclosures);
    }

    public static final boolean a(@NotNull InternalVendor internalVendor, @NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        return internalVendor.getPurposeIds().contains(purposeId) || internalVendor.getLegIntPurposeIds().contains(purposeId) || internalVendor.getEssentialPurposeIds().contains(purposeId);
    }

    @Nullable
    public static final Vendor.Url a(@NotNull InternalVendor internalVendor, @NotNull String... languages) {
        Intrinsics.checkNotNullParameter(internalVendor, "<this>");
        Intrinsics.checkNotNullParameter(languages, "languages");
        return (Vendor.Url) kotlin.sequences.i.firstOrNull(kotlin.sequences.i.mapNotNull(kotlin.collections.n.asSequence(languages), new a(internalVendor)));
    }

    @Nullable
    public static final InternalVendor a(@NotNull Collection<InternalVendor> collection, @NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InternalVendor internalVendor = (InternalVendor) next;
            if (Intrinsics.areEqual(internalVendor.getId(), id2) || (internalVendor.isIabVendor() && Intrinsics.areEqual(internalVendor.getIabId(), id2))) {
                break;
            }
        }
        return (InternalVendor) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int a(oc.p tmp0, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public static final boolean a(@NotNull Map<String, InternalVendor> map, @Nullable String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return b(map, str) != null;
    }

    @NotNull
    public static final Map<String, InternalVendor> a(@NotNull Map<String, InternalVendor> map, @NotNull Map<String, InternalPurpose> availablePurposes, @NotNull Collection<InternalVendor> vendorsToMerge, boolean z10) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        Intrinsics.checkNotNullParameter(vendorsToMerge, "vendorsToMerge");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InternalVendor internalVendor : vendorsToMerge) {
            InternalVendor internalVendorA = a(map, internalVendor);
            if (internalVendorA != null) {
                if (Intrinsics.areEqual(internalVendorA.getId(), internalVendor.getId()) && internalVendorA.getIabId() != null) {
                    String iabId = internalVendorA.getIabId();
                    Intrinsics.checkNotNull(iabId, "null cannot be cast to non-null type kotlin.String");
                    arrayList.add(iabId);
                } else {
                    arrayList.add(internalVendorA.getId());
                    linkedHashMap.put(internalVendorA.getId(), internalVendorA);
                    a(internalVendorA, internalVendor, z10);
                }
                linkedHashMap.put(internalVendor.getId(), internalVendorA);
            } else {
                a(internalVendor, availablePurposes);
                linkedHashMap.put(internalVendor.getId(), internalVendor);
            }
        }
        for (Map.Entry<String, InternalVendor> entry : map.entrySet()) {
            String key = entry.getKey();
            InternalVendor value = entry.getValue();
            if (!arrayList.contains(key)) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    private static final InternalVendor a(Map<String, InternalVendor> map, InternalVendor internalVendor) {
        String iab2;
        Vendor.Namespaces namespaces = internalVendor.getNamespaces();
        if (namespaces == null || (iab2 = namespaces.getIab2()) == null) {
            return null;
        }
        InternalVendor internalVendorB = b(map, iab2);
        if (internalVendorB != null && internalVendorB.isIabVendor()) {
            return internalVendorB;
        }
        namespaces.setIab2(null);
        return null;
    }

    @NotNull
    public static final List<Integer> a(@NotNull Collection<InternalVendor> collection) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList();
        for (InternalVendor internalVendor : collection) {
            Integer num = null;
            if (Intrinsics.areEqual(internalVendor.getNamespace(), "iab")) {
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt(internalVendor.getId()));
                    num = numValueOf;
                } catch (Exception e10) {
                    Log.e("Invalid vendor ID '" + internalVendor.getId() + "' cannot be converted to an integer", e10);
                }
            } else if (internalVendor.getIabId() != null) {
                try {
                    String iabId = internalVendor.getIabId();
                    if (iabId != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(iabId));
                        num = numValueOf;
                    }
                } catch (Exception e11) {
                    Log.e("Invalid IAB vendor ID '" + internalVendor.getIabId() + "' cannot be converted to an integer", e11);
                }
            }
            if (num != null) {
                arrayList.add(num);
            }
        }
        return kotlin.collections.b0.distinct(arrayList);
    }
}
