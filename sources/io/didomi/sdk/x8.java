package io.didomi.sdk;

import io.didomi.sdk.models.DataProcessingNamespaces;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialFeature;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x8 {

    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            String name = ((InternalPurpose) t10).getName();
            Normalizer.Form form = Normalizer.Form.NFD;
            return kotlin.comparisons.a.compareValues(Normalizer.normalize(name, form), Normalizer.normalize(((InternalPurpose) t11).getName(), form));
        }
    }

    @NotNull
    public static final Purpose a(@NotNull InternalPurpose internalPurpose) {
        Intrinsics.checkNotNullParameter(internalPurpose, "<this>");
        return new Purpose(internalPurpose.getId(), internalPurpose.getName(), internalPurpose.getDescription());
    }

    public static final boolean b(@NotNull Collection<InternalPurpose> collection, @NotNull InternalPurpose purpose) {
        Object next;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Iterator<T> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((InternalPurpose) next).getId(), purpose.getId())) {
                break;
            }
        }
        InternalPurpose internalPurpose = (InternalPurpose) next;
        if (internalPurpose != null) {
            return collection.remove(internalPurpose);
        }
        return false;
    }

    @NotNull
    public static final List<Integer> b(@NotNull Iterable<InternalPurpose> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<InternalPurpose> it = iterable.iterator();
        while (it.hasNext()) {
            DataProcessingNamespaces namespaces = it.next().getNamespaces();
            Integer pub = namespaces != null ? namespaces.getPub() : null;
            if (pub != null) {
                arrayList.add(pub);
            }
        }
        return kotlin.collections.b0.distinct(arrayList);
    }

    public static final boolean a(@NotNull Collection<InternalPurpose> collection, @Nullable InternalPurpose internalPurpose) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return a(collection, internalPurpose != null ? internalPurpose.getId() : null);
    }

    @NotNull
    public static final Set<InternalPurpose> a(@NotNull Collection<InternalPurpose> collection, @NotNull Map<String, InternalPurpose> availablePurposes, @NotNull InternalVendor vendor) {
        Object next;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Set<InternalPurpose> mutableSet = kotlin.collections.b0.toMutableSet(collection);
        for (String str : vendor.getSpecialFeatureIds()) {
            Iterator<T> it = availablePurposes.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                InternalPurpose internalPurpose = (InternalPurpose) next;
                if (internalPurpose.isSpecialFeature() && Intrinsics.areEqual(internalPurpose.getIabId(), str)) {
                    break;
                }
            }
            InternalPurpose internalPurpose2 = (InternalPurpose) next;
            if (internalPurpose2 != null) {
                internalPurpose2.setConsent(true);
                if (vendor.isIabVendor()) {
                    internalPurpose2.setIabConsentRequired$android_release(true);
                }
                mutableSet.add(internalPurpose2);
            }
        }
        return mutableSet;
    }

    @NotNull
    public static final Set<String> a(@NotNull Collection<InternalPurpose> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalPurpose) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    public static final boolean a(@NotNull Collection<InternalPurpose> collection, @Nullable String str) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((InternalPurpose) it.next()).getId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final void a(@NotNull List<InternalPurpose> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() > 1) {
            kotlin.collections.b0.sortWith(list, new a());
        }
    }

    @NotNull
    public static final Map<String, InternalPurpose> a(@NotNull Map<String, InternalPurpose> map, @NotNull Collection<SpecialFeature> specialFeatures) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(specialFeatures, "specialFeatures");
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(specialFeatures, 10)), 16));
        for (SpecialFeature specialFeature : specialFeatures) {
            Pair pair = TuplesKt.to(specialFeature.getId(), ee.a(specialFeature));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return kotlin.collections.o0.plus(map, linkedHashMap);
    }

    @NotNull
    public static final List<Integer> a(@NotNull Iterable<InternalPurpose> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (InternalPurpose internalPurpose : iterable) {
            Integer numValueOf = null;
            try {
                String iabId = internalPurpose.getIabId();
                if (iabId != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(iabId));
                }
            } catch (Exception e10) {
                Log.e("Invalid IAB purpose ID \"" + internalPurpose.getIabId() + "\" cannot be converted to an integer", e10);
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        return kotlin.collections.b0.distinct(arrayList);
    }
}
