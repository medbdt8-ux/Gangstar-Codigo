package io.didomi.sdk;

import io.didomi.sdk.models.Feature;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialPurpose;
import io.didomi.sdk.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class tl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final tl f67890a = new tl();

    private tl() {
    }

    @NotNull
    public final Map<String, InternalPurpose> a(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        List<InternalPurpose> listC = configurationRepository.i().c();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(listC, 10)), 16));
        for (Object obj : listC) {
            linkedHashMap.put(((InternalPurpose) obj).getId(), obj);
        }
        Map mutableMap = kotlin.collections.o0.toMutableMap(linkedHashMap);
        Pattern patternCompile = Pattern.compile("^[A-Za-z\\d-_]+$");
        List<CustomPurpose> listC2 = configurationRepository.b().a().c();
        ArrayList arrayList = new ArrayList();
        for (CustomPurpose customPurpose : listC2) {
            InternalPurpose internalPurpose = null;
            if (patternCompile.matcher(customPurpose.getId()).matches()) {
                String strA = h9.a(languagesHelper, customPurpose.getName(), null, 2, null);
                String strA2 = h9.a(languagesHelper, customPurpose.getDescription(), null, 2, null);
                InternalPurpose internalPurpose2 = (InternalPurpose) mutableMap.get(customPurpose.getId());
                if (internalPurpose2 == null || (internalPurpose = internalPurpose2.copy((62450 & 1) != 0 ? internalPurpose2.f66658id : customPurpose.getId(), (62450 & 2) != 0 ? internalPurpose2.iabId : null, (62450 & 4) != 0 ? internalPurpose2.name : strA, (62450 & 8) != 0 ? internalPurpose2.description : strA2, (62450 & 16) != 0 ? internalPurpose2.descriptionLegal : null, (62450 & 32) != 0 ? internalPurpose2.illustrations : null, (62450 & 64) != 0 ? internalPurpose2.isConsent : false, (62450 & 128) != 0 ? internalPurpose2.isEssential : false, (62450 & 256) != 0 ? internalPurpose2.isLegitimateInterest : false, (62450 & 512) != 0 ? internalPurpose2.isSpecialFeature : false, (62450 & 1024) != 0 ? internalPurpose2.type : customPurpose.getType(), (62450 & 2048) != 0 ? internalPurpose2.namespaces : customPurpose.getNamespaces(), (62450 & 4096) != 0 ? internalPurpose2.iabConsentRequired : false, (62450 & 8192) != 0 ? internalPurpose2.iabLiRequired : false, (62450 & 16384) != 0 ? internalPurpose2.isFirstPartyConsent : false, (62450 & 32768) != 0 ? internalPurpose2.isFirstPartyLi : false)) == null) {
                    internalPurpose = new InternalPurpose(customPurpose.getId(), null, strA, strA2, null, null, false, false, false, false, customPurpose.getType(), customPurpose.getNamespaces(), false, false, false, false, 62448, null);
                }
            } else {
                Log.e$default("The custom purpose ID " + customPurpose.getId() + " is invalid. It must be a lowercase string with only alphabetical characters, numbers, - or _ ([a-z0-9-_)])", null, 2, null);
            }
            if (internalPurpose != null) {
                arrayList.add(internalPurpose);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10)), 16));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            linkedHashMap2.put(((InternalPurpose) obj2).getId(), obj2);
        }
        mutableMap.putAll(linkedHashMap2);
        return x8.a((Map<String, InternalPurpose>) mutableMap, configurationRepository.i().b());
    }

    @NotNull
    public final Set<SpecialPurpose> b(@NotNull n0 configurationRepository, @NotNull Set<InternalVendor> requiredVendors) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(requiredVendors, "requiredVendors");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = requiredVendors.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(((InternalVendor) it.next()).getSpecialPurposeIds());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            g0 g0Var = configurationRepository.e().d().get((String) it2.next());
            SpecialPurpose specialPurposeE = g0Var != null ? h0.e(g0Var) : null;
            if (specialPurposeE != null) {
                arrayList.add(specialPurposeE);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Map<String, InternalVendor> a(@NotNull Map<String, InternalPurpose> availablePurposes, boolean z10, @NotNull Collection<InternalVendor> iabVendors, @NotNull Collection<InternalVendor> didomiVendors, @NotNull Collection<InternalVendor> customVendors) {
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        Intrinsics.checkNotNullParameter(iabVendors, "iabVendors");
        Intrinsics.checkNotNullParameter(didomiVendors, "didomiVendors");
        Intrinsics.checkNotNullParameter(customVendors, "customVendors");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iabVendors) {
            if (((InternalVendor) obj).getDeletedDate() == null || !z10) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            InternalVendor internalVendor = (InternalVendor) obj2;
            y8.a(internalVendor, availablePurposes);
            linkedHashMap.put(internalVendor.getId(), internalVendor);
        }
        Map mutableMap = kotlin.collections.o0.toMutableMap(y8.a(linkedHashMap, availablePurposes, didomiVendors, true));
        Pattern patternCompile = Pattern.compile("^(?:c:)?[A-Za-z\\d_-]+$");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : customVendors) {
            if (patternCompile.matcher(((InternalVendor) obj3).getId()).matches()) {
                arrayList2.add(obj3);
            }
        }
        return kotlin.collections.o0.toMutableMap(y8.a(mutableMap, availablePurposes, arrayList2, false));
    }

    @NotNull
    public final List<cb> a(@NotNull n0 configurationRepository, @NotNull Map<String, InternalPurpose> availablePurposes, @NotNull Set<InternalVendor> requiredVendors) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        Intrinsics.checkNotNullParameter(requiredVendors, "requiredVendors");
        db dbVar = new db(configurationRepository.b().a().n().d().i(), configurationRepository.e(), availablePurposes, requiredVendors);
        dbVar.a();
        return dbVar.b();
    }

    @NotNull
    public final Set<InternalPurpose> a(@NotNull Map<String, InternalPurpose> availablePurposes, @NotNull Set<InternalVendor> requiredVendors) {
        Intrinsics.checkNotNullParameter(availablePurposes, "availablePurposes");
        Intrinsics.checkNotNullParameter(requiredVendors, "requiredVendors");
        Set<InternalPurpose> linkedHashSet = new LinkedHashSet<>();
        for (InternalVendor internalVendor : requiredVendors) {
            boolean zIsIabVendor = internalVendor.isIabVendor();
            boolean zIsFirstParty = internalVendor.isFirstParty();
            List<String> purposeIds = internalVendor.getPurposeIds();
            ArrayList arrayList = new ArrayList();
            for (Object obj : purposeIds) {
                if (availablePurposes.containsKey((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                InternalPurpose internalPurpose = null;
                if (i11 >= size) {
                    break;
                }
                Object obj2 = arrayList.get(i11);
                i11++;
                InternalPurpose internalPurpose2 = availablePurposes.get((String) obj2);
                if (internalPurpose2 != null) {
                    internalPurpose2.setConsent(true);
                    if (zIsIabVendor) {
                        internalPurpose2.setIabConsentRequired$android_release(true);
                    }
                    if (zIsFirstParty) {
                        internalPurpose2.setFirstPartyConsent$android_release(true);
                    }
                    internalPurpose = internalPurpose2;
                }
                if (internalPurpose != null) {
                    arrayList2.add(internalPurpose);
                }
            }
            linkedHashSet.addAll(arrayList2);
            List<String> legIntPurposeIds = internalVendor.getLegIntPurposeIds();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : legIntPurposeIds) {
                if (availablePurposes.containsKey((String) obj3)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                InternalPurpose internalPurpose3 = availablePurposes.get((String) obj4);
                if (internalPurpose3 != null) {
                    internalPurpose3.setLegitimateInterest(true);
                    if (zIsIabVendor) {
                        internalPurpose3.setIabLiRequired$android_release(true);
                    }
                    if (zIsFirstParty) {
                        internalPurpose3.setFirstPartyLi$android_release(true);
                    }
                } else {
                    internalPurpose3 = null;
                }
                if (internalPurpose3 != null) {
                    arrayList4.add(internalPurpose3);
                }
            }
            linkedHashSet.addAll(arrayList4);
            List<String> essentialPurposeIds = internalVendor.getEssentialPurposeIds();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : essentialPurposeIds) {
                if (availablePurposes.containsKey((String) obj5)) {
                    arrayList5.add(obj5);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            int size3 = arrayList5.size();
            while (i10 < size3) {
                Object obj6 = arrayList5.get(i10);
                i10++;
                InternalPurpose internalPurpose4 = availablePurposes.get((String) obj6);
                if (internalPurpose4 != null) {
                    internalPurpose4.setEssential(true);
                } else {
                    internalPurpose4 = null;
                }
                if (internalPurpose4 != null) {
                    arrayList6.add(internalPurpose4);
                }
            }
            linkedHashSet.addAll(arrayList6);
            linkedHashSet = x8.a(linkedHashSet, availablePurposes, internalVendor);
        }
        return linkedHashSet;
    }

    @NotNull
    public final Set<Feature> a(@NotNull n0 configurationRepository, @NotNull Set<InternalVendor> requiredVendors) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(requiredVendors, "requiredVendors");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = requiredVendors.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(((InternalVendor) it.next()).getFeatureIds());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            g0 g0Var = configurationRepository.e().g().get((String) it2.next());
            Feature featureB = g0Var != null ? h0.b(g0Var) : null;
            if (featureB != null) {
                arrayList.add(featureB);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalVendor> a(@NotNull Map<String, InternalVendor> availableVendors, boolean z10, @NotNull n.a.b.C0906a iabVendors, @NotNull Set<String> didomiVendorsID, @NotNull Set<InternalVendor> customVendors) {
        Intrinsics.checkNotNullParameter(availableVendors, "availableVendors");
        Intrinsics.checkNotNullParameter(iabVendors, "iabVendors");
        Intrinsics.checkNotNullParameter(didomiVendorsID, "didomiVendorsID");
        Intrinsics.checkNotNullParameter(customVendors, "customVendors");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Boolean boolA = iabVendors.a();
        if (boolA != null) {
            z10 = boolA.booleanValue();
        }
        int i10 = 0;
        if (z10) {
            Collection<InternalVendor> collectionValues = availableVendors.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((InternalVendor) obj).isIabVendor()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                InternalVendor internalVendor = (InternalVendor) obj2;
                if (!(iabVendors.d().contains(internalVendor.getId()) || kotlin.collections.b0.contains(iabVendors.d(), internalVendor.getIabId()))) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashSet.addAll(arrayList2);
        } else {
            Set<String> setE = iabVendors.e();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = setE.iterator();
            while (it.hasNext()) {
                InternalVendor internalVendorB = y8.b(availableVendors, (String) it.next());
                if (internalVendorB != null) {
                    arrayList3.add(internalVendorB);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            while (i10 < size2) {
                Object obj3 = arrayList3.get(i10);
                i10++;
                if (!iabVendors.d().contains(((InternalVendor) obj3).getId())) {
                    arrayList4.add(obj3);
                }
            }
            linkedHashSet.addAll(arrayList4);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it2 = didomiVendorsID.iterator();
        while (it2.hasNext()) {
            InternalVendor internalVendor2 = availableVendors.get((String) it2.next());
            if (internalVendor2 != null) {
                arrayList5.add(internalVendor2);
            }
        }
        linkedHashSet.addAll(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it3 = customVendors.iterator();
        while (it3.hasNext()) {
            InternalVendor internalVendor3 = availableVendors.get(((InternalVendor) it3.next()).getId());
            if (internalVendor3 != null) {
                arrayList6.add(internalVendor3);
            }
        }
        linkedHashSet.addAll(arrayList6);
        return kotlin.collections.b0.toSet(linkedHashSet);
    }
}
