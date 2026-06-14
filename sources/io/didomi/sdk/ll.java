package io.didomi.sdk;

import android.content.SharedPreferences;
import io.didomi.sdk.consent.model.ConsentStatus;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.CurrentUserStatus;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.UserStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ll {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f66498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d f66499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final r1 f66500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final p7 f66501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final h8 f66502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final dc f66503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final rk f66504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final il f66505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final wl f66506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f66507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66509l;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(ll.this.f() == Regulation.NONE);
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regulation invoke() {
            return ll.this.a().h();
        }
    }

    public ll(@NotNull n0 configurationRepository, @NotNull d additionalConsentRepository, @NotNull r1 dcsRepository, @NotNull p7 gppRepository, @NotNull h8 iabStorageRepository, @NotNull dc purposeStatusRepository, @NotNull rk tokenRepository, @NotNull il userRepository, @NotNull wl vendorRepository, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(additionalConsentRepository, "additionalConsentRepository");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(gppRepository, "gppRepository");
        Intrinsics.checkNotNullParameter(iabStorageRepository, "iabStorageRepository");
        Intrinsics.checkNotNullParameter(purposeStatusRepository, "purposeStatusRepository");
        Intrinsics.checkNotNullParameter(tokenRepository, "tokenRepository");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f66498a = configurationRepository;
        this.f66499b = additionalConsentRepository;
        this.f66500c = dcsRepository;
        this.f66501d = gppRepository;
        this.f66502e = iabStorageRepository;
        this.f66503f = purposeStatusRepository;
        this.f66504g = tokenRepository;
        this.f66505h = userRepository;
        this.f66506i = vendorRepository;
        this.f66507j = sharedPreferences;
        this.f66508k = kotlin.g.lazy(new b());
        this.f66509l = kotlin.g.lazy(new a());
    }

    private final ConsentToken c() {
        return this.f66504g.a();
    }

    private final String e() {
        return this.f66499b.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Regulation f() {
        return (Regulation) this.f66508k.getValue();
    }

    private final UserStatus.Ids h() {
        if (i()) {
            return new UserStatus.Ids(null, this.f66506i.i(), 1, null);
        }
        Set setPlus = kotlin.collections.s0.plus(kotlin.collections.s0.plus(kotlin.collections.b0.toSet(this.f66503f.b()), (Iterable) f1.o(c())), (Iterable) f1.k(c()));
        return new UserStatus.Ids(kotlin.collections.b0.subtract(this.f66506i.i(), setPlus), setPlus);
    }

    private final boolean i() {
        return ((Boolean) this.f66509l.getValue()).booleanValue();
    }

    @Nullable
    public final String b() {
        return this.f66502e.a(this.f66507j);
    }

    @NotNull
    public final CurrentUserStatus d() {
        Set<InternalPurpose> setK = this.f66506i.k();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(setK, 10)), 16));
        Iterator<T> it = setK.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            InternalPurpose internalPurpose = (InternalPurpose) it.next();
            String id2 = internalPurpose.getId();
            String id3 = internalPurpose.getId();
            if (f() != Regulation.NONE && ((internalPurpose.isConsent() && this.f66503f.a(internalPurpose.getId()) != ConsentStatus.ENABLE) || (internalPurpose.isLegitimateInterest() && this.f66503f.c(internalPurpose.getId()) == ConsentStatus.DISABLE))) {
                z10 = false;
            }
            Pair pair = TuplesKt.to(id2, new CurrentUserStatus.PurposeStatus(id3, z10));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Set<InternalVendor> setA = wl.a(this.f66506i, false, 1, null);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(setA, 10)), 16));
        for (InternalVendor internalVendor : setA) {
            String didomiId = internalVendor.getDidomiId();
            if (didomiId == null) {
                didomiId = internalVendor.getId();
            }
            Pair pair2 = TuplesKt.to(didomiId, new CurrentUserStatus.VendorStatus(didomiId, f() == Regulation.NONE || ((!y8.d(internalVendor) || this.f66503f.b(internalVendor.getId()) == ConsentStatus.ENABLE) && !(y8.f(internalVendor) && this.f66503f.d(internalVendor.getId()) == ConsentStatus.DISABLE))));
            linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
        }
        String strB = this.f66505h.b();
        String strB2 = f1.b(c());
        String str = strB2 == null ? "" : strB2;
        String strS = f1.s(c());
        String str2 = strS == null ? "" : strS;
        String strB3 = b();
        String str3 = strB3 == null ? "" : strB3;
        String strE = e();
        String str4 = strE == null ? "" : strE;
        String strD = this.f66500c.d();
        String str5 = strD == null ? "" : strD;
        String strB4 = this.f66501d.b();
        return new CurrentUserStatus(strB, str, str2, str3, str4, str5, strB4 == null ? "" : strB4, f(), linkedHashMap, linkedHashMap2);
    }

    @NotNull
    public final UserStatus g() {
        Set<String> setX = this.f66506i.x();
        Set<String> setY = this.f66506i.y();
        UserStatus.Ids idsA = a(setX);
        UserStatus.Ids idsB = b(setX);
        UserStatus.Ids ids = i() ? new UserStatus.Ids(null, this.f66506i.m(), 1, null) : new UserStatus.Ids(f1.g(c()), f1.o(c()));
        UserStatus.Purposes purposes = new UserStatus.Purposes(h(), ids, i() ? new UserStatus.Ids(null, this.f66506i.j(), 1, null) : new UserStatus.Ids(f1.c(c()), f1.k(c())), this.f66503f.b());
        UserStatus.Ids ids2 = i() ? new UserStatus.Ids(null, this.f66506i.p(), 1, null) : new UserStatus.Ids(f1.i(c()), f1.q(c()));
        UserStatus.Ids idsA2 = a(idsA, idsB, setY);
        if (i()) {
            idsA = new UserStatus.Ids(null, this.f66506i.p(), 1, null);
        }
        UserStatus.Ids ids3 = idsA;
        if (i()) {
            idsB = new UserStatus.Ids(null, this.f66506i.q(), 1, null);
        }
        UserStatus.Vendors vendors = new UserStatus.Vendors(idsA2, ids3, idsB, ids2, i() ? new UserStatus.Ids(null, this.f66506i.q(), 1, null) : new UserStatus.Ids(f1.e(c()), f1.m(c())));
        String strE = e();
        String str = strE == null ? "" : strE;
        String strB = b();
        String str2 = strB == null ? "" : strB;
        String strB2 = f1.b(c());
        String str3 = strB2 == null ? "" : strB2;
        String strS = f1.s(c());
        String str4 = strS == null ? "" : strS;
        String strB3 = this.f66505h.b();
        String strD = this.f66500c.d();
        return new UserStatus(purposes, vendors, strB3, str3, str4, str2, str, strD == null ? "" : strD, f().getValue());
    }

    private final UserStatus.Ids b(Set<String> set) {
        Set<String> setM = f1.m(c());
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM) {
            if (this.f66503f.d((String) obj) == ConsentStatus.ENABLE) {
                arrayList.add(obj);
            }
        }
        Set setPlus = kotlin.collections.s0.plus(kotlin.collections.b0.toSet(arrayList), (Iterable) set);
        return new UserStatus.Ids(kotlin.collections.b0.subtract(this.f66506i.q(), setPlus), setPlus);
    }

    @NotNull
    public final n0 a() {
        return this.f66498a;
    }

    @Nullable
    public final ol a(@NotNull CurrentUserStatus currentUserStatus) {
        Intrinsics.checkNotNullParameter(currentUserStatus, "currentUserStatus");
        if (!o1.a(currentUserStatus)) {
            Log.e$default("currentUserStatus is not valid, user status not set", null, 2, null);
            return null;
        }
        if (i()) {
            Log.e$default("Regulation is NONE, user status not set", null, 2, null);
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        for (InternalPurpose internalPurpose : this.f66506i.a(currentUserStatus.getPurposes().keySet())) {
            CurrentUserStatus.PurposeStatus purposeStatus = currentUserStatus.getPurposes().get(internalPurpose.getId());
            if (purposeStatus != null) {
                if (internalPurpose.isLegitimateInterest()) {
                    if (purposeStatus.getEnabled()) {
                        linkedHashSet3.add(internalPurpose);
                    } else {
                        linkedHashSet4.add(internalPurpose);
                    }
                }
                if (internalPurpose.isConsent()) {
                    if (purposeStatus.getEnabled()) {
                        linkedHashSet.add(internalPurpose);
                    } else {
                        linkedHashSet2.add(internalPurpose);
                    }
                }
            }
        }
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        int i10 = 0;
        Set setA = wl.a(this.f66506i, false, 1, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            if (kotlin.collections.b0.contains(currentUserStatus.getVendors().keySet(), ((InternalVendor) obj).getDidomiId())) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            InternalVendor internalVendor = (InternalVendor) obj2;
            CurrentUserStatus.VendorStatus vendorStatus = currentUserStatus.getVendors().get(internalVendor.getDidomiId());
            if (vendorStatus != null) {
                if (y8.f(internalVendor)) {
                    if (vendorStatus.getEnabled()) {
                        linkedHashSet7.add(internalVendor);
                    } else {
                        linkedHashSet8.add(internalVendor);
                    }
                }
                if (y8.d(internalVendor)) {
                    if (vendorStatus.getEnabled()) {
                        linkedHashSet5.add(internalVendor);
                    } else {
                        linkedHashSet6.add(internalVendor);
                    }
                }
            }
        }
        return new ol(linkedHashSet, linkedHashSet2, linkedHashSet3, linkedHashSet4, linkedHashSet5, linkedHashSet6, linkedHashSet7, linkedHashSet8);
    }

    private final UserStatus.Ids a(Set<String> set) {
        Set<String> setQ = f1.q(c());
        ArrayList arrayList = new ArrayList();
        for (Object obj : setQ) {
            if (this.f66503f.b((String) obj) == ConsentStatus.ENABLE) {
                arrayList.add(obj);
            }
        }
        Set setPlus = kotlin.collections.s0.plus(kotlin.collections.b0.toSet(arrayList), (Iterable) set);
        return new UserStatus.Ids(kotlin.collections.b0.subtract(this.f66506i.p(), setPlus), setPlus);
    }

    private final UserStatus.Ids a(UserStatus.Ids ids, UserStatus.Ids ids2, Set<String> set) {
        if (i()) {
            return new UserStatus.Ids(null, this.f66506i.t(), 1, null);
        }
        Set setPlus = kotlin.collections.s0.plus(kotlin.collections.b0.subtract(kotlin.collections.b0.subtract(kotlin.collections.s0.plus((Set) ids.getEnabled(), (Iterable) ids2.getEnabled()), ids.getDisabled()), ids2.getDisabled()), (Iterable) set);
        return new UserStatus.Ids(kotlin.collections.b0.subtract(kotlin.collections.s0.plus((Set) this.f66506i.p(), (Iterable) this.f66506i.q()), setPlus), setPlus);
    }
}
