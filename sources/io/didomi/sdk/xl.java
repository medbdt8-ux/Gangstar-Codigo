package io.didomi.sdk;

import com.facebook.AccessToken;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class xl {
    @NotNull
    public static final Set<InternalVendor> a(@NotNull wl wlVar, @NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        Intrinsics.checkNotNullParameter(category, "category");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (lb.a((PurposeCategory) obj) == PurposeCategory.Type.Purpose) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            InternalPurpose internalPurpose = wlVar.f().get(((PurposeCategory) obj2).getPurposeId());
            if (internalPurpose != null) {
                arrayList2.add(internalPurpose);
            }
        }
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            linkedHashSet.addAll(c(wlVar, (InternalPurpose) obj3));
        }
        return kotlin.collections.b0.toSet(linkedHashSet);
    }

    @NotNull
    public static final List<InternalVendor> b(@NotNull wl wlVar, @NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Set<InternalVendor> setU = wlVar.u();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setU) {
            InternalVendor internalVendor = (InternalVendor) obj;
            if (!internalVendor.isFirstParty() && internalVendor.getLegIntPurposeIds().contains(purpose.getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<InternalVendor> c(@NotNull wl wlVar, @NotNull InternalPurpose purpose) {
        String iabId;
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (!purpose.isSpecialFeature() || (iabId = purpose.getIabId()) == null || kotlin.text.j.isBlank(iabId)) {
            Set<InternalVendor> setA = wlVar.a(false);
            ArrayList arrayList = new ArrayList();
            for (Object obj : setA) {
                if (y8.a((InternalVendor) obj, purpose.getId())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        Set<InternalVendor> setA2 = wlVar.a(false);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setA2) {
            if (y8.b((InternalVendor) obj2, purpose.getIabId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static final void b(@NotNull wl wlVar, @NotNull Set<InternalVendor> requiredVendors) {
        InternalVendor internalVendorA;
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        Intrinsics.checkNotNullParameter(requiredVendors, "requiredVendors");
        InternalVendor internalVendorG = wlVar.g(AccessToken.DEFAULT_GRAPH_DOMAIN);
        if (internalVendorG != null) {
            if (!y8.e(internalVendorG) || !requiredVendors.contains(internalVendorG)) {
                internalVendorG = null;
            }
            if (internalVendorG == null || (internalVendorA = a(wlVar, (Set<InternalVendor>) kotlin.collections.b0.toSet(wlVar.z().values()))) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(internalVendorA.getPurposeIds());
            internalVendorG.setPurposeIds(arrayList);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(internalVendorA.getLegIntPurposeIds());
            internalVendorG.setLegIntPurposeIds(arrayList2);
        }
    }

    @NotNull
    public static final List<InternalVendor> a(@NotNull wl wlVar, @NotNull InternalPurpose purpose) {
        String iabId;
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (purpose.isSpecialFeature() && (iabId = purpose.getIabId()) != null && !kotlin.text.j.isBlank(iabId)) {
            Set<InternalVendor> setR = wlVar.r();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setR) {
                InternalVendor internalVendor = (InternalVendor) obj;
                if (!internalVendor.isFirstParty() && y8.b(internalVendor, purpose.getIabId())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        Set<InternalVendor> setR2 = wlVar.r();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setR2) {
            InternalVendor internalVendor2 = (InternalVendor) obj2;
            if (!internalVendor2.isFirstParty() && internalVendor2.getPurposeIds().contains(purpose.getId())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ InternalVendor a(wl wlVar, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            set = wl.a(wlVar, false, 1, null);
        }
        return a(wlVar, (Set<InternalVendor>) set);
    }

    private static final InternalVendor a(wl wlVar, Set<InternalVendor> set) {
        InternalVendor internalVendorG = wlVar.g(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE);
        if (internalVendorG != null && internalVendorG.isIabVendor() && set.contains(internalVendorG)) {
            return internalVendorG;
        }
        return null;
    }

    public static final boolean a(@NotNull wl wlVar) {
        Intrinsics.checkNotNullParameter(wlVar, "<this>");
        return a(wlVar, null, 1, null) != null;
    }
}
