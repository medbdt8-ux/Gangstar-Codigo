package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentStatus;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final wl f65567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final rk f65568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f65569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65570d;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            Set set = dc.this.f65569c;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((InternalPurpose) it.next()).getId());
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    public dc(@NotNull n0 configurationRepository, @NotNull wl vendorRepository, @NotNull rk tokenRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        this.f65567a = vendorRepository;
        this.f65568b = tokenRepository;
        this.f65569c = a(configurationRepository, vendorRepository);
        this.f65570d = kotlin.g.lazy(new a());
    }

    @NotNull
    public final Set<String> b() {
        return (Set) this.f65570d.getValue();
    }

    @NotNull
    public final ConsentStatus c(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        return this.f65567a.c(purposeId) == null ? ConsentStatus.UNKNOWN : e(purposeId) ? ConsentStatus.ENABLE : f1.a(a(), purposeId);
    }

    @NotNull
    public final ConsentStatus d(@NotNull String vendorId) {
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        InternalVendor internalVendorG = this.f65567a.g(vendorId);
        if (internalVendorG == null) {
            return ConsentStatus.UNKNOWN;
        }
        ConsentStatus consentStatusD = f1.d(a(), vendorId);
        ConsentStatus consentStatus = ConsentStatus.DISABLE;
        if (consentStatusD == consentStatus) {
            return consentStatus;
        }
        if (y8.b(internalVendorG)) {
            return ConsentStatus.ENABLE;
        }
        Iterator<T> it = internalVendorG.getLegIntPurposeIds().iterator();
        while (it.hasNext()) {
            ConsentStatus consentStatusC = c((String) it.next());
            ConsentStatus consentStatus2 = ConsentStatus.DISABLE;
            if (consentStatusC == consentStatus2) {
                return consentStatus2;
            }
        }
        return ConsentStatus.ENABLE;
    }

    public final boolean e(@NotNull String purposeID) {
        Intrinsics.checkNotNullParameter(purposeID, "purposeID");
        return b().contains(purposeID);
    }

    @NotNull
    public final ConsentToken a() {
        return this.f65568b.a();
    }

    @NotNull
    public final ConsentStatus b(@NotNull String vendorId) {
        Object next;
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        InternalVendor internalVendorG = this.f65567a.g(vendorId);
        if (internalVendorG == null) {
            return ConsentStatus.UNKNOWN;
        }
        if (y8.b(internalVendorG)) {
            return ConsentStatus.ENABLE;
        }
        if (f1.c(a(), vendorId) != ConsentStatus.ENABLE) {
            return ConsentStatus.DISABLE;
        }
        Iterator<T> it = internalVendorG.getPurposeIds().iterator();
        while (it.hasNext()) {
            if (a((String) it.next()) != ConsentStatus.ENABLE) {
                return ConsentStatus.DISABLE;
            }
        }
        for (String str : internalVendorG.getSpecialFeatureIds()) {
            Iterator<T> it2 = this.f65567a.k().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                InternalPurpose internalPurpose = (InternalPurpose) next;
                if (internalPurpose.isSpecialFeature() && Intrinsics.areEqual(internalPurpose.getIabId(), str)) {
                    break;
                }
            }
            InternalPurpose internalPurpose2 = (InternalPurpose) next;
            if (internalPurpose2 != null && a(internalPurpose2.getId()) != ConsentStatus.ENABLE) {
                return ConsentStatus.DISABLE;
            }
        }
        return ConsentStatus.ENABLE;
    }

    @NotNull
    public final ConsentStatus a(@NotNull String purposeId) {
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        if (e(purposeId)) {
            return ConsentStatus.ENABLE;
        }
        return f1.b(a(), purposeId);
    }

    private final Set<InternalPurpose> a(n0 n0Var, wl wlVar) {
        Set set = kotlin.collections.b0.toSet(o.d(n0Var.b().a()));
        if (set.isEmpty()) {
            return kotlin.collections.s0.emptySet();
        }
        List<CustomPurpose> listC = n0Var.b().a().c();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((CustomPurpose) it.next()).getId());
        }
        Set<InternalPurpose> setK = wlVar.k();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setK) {
            InternalPurpose internalPurpose = (InternalPurpose) obj;
            if (set.contains(internalPurpose.getId()) && arrayList.contains(internalPurpose.getId())) {
                arrayList2.add(obj);
            }
        }
        Set<InternalPurpose> set2 = kotlin.collections.b0.toSet(arrayList2);
        wlVar.c(set2);
        return set2;
    }
}
