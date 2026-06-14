package io.didomi.sdk;

import io.didomi.sdk.models.DataCategory;
import io.didomi.sdk.models.Feature;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialPurpose;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class wl {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public static final a f68362x = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f68363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final h9 f68364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final sc f68365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Map<String, InternalPurpose> f68366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final List<InternalVendor> f68367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f68368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Map<String, InternalVendor> f68369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f68370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final List<cb> f68371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f68372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f68374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final Set<Feature> f68375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final Set<SpecialPurpose> f68376n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68380r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final nd f68381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68382t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68383u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68384v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68385w;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<DataCategory> invoke() {
            Collection<g0> collectionValues = wl.this.f68363a.e().e().values();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(h0.a((g0) it.next()));
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return kotlin.comparisons.a.compareValues(((DataCategory) t10).getId(), ((DataCategory) t11).getId());
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Set setO = wl.this.o();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setO) {
                if (((InternalVendor) obj).isIabVendor()) {
                    arrayList.add(obj);
                }
            }
            return Integer.valueOf(arrayList.size());
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Set setO = wl.this.o();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setO) {
                if (!((InternalVendor) obj).isIabVendor()) {
                    arrayList.add(obj);
                }
            }
            return Integer.valueOf(arrayList.size());
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PurposeCategory> invoke() {
            return lb.a(wl.this.f68363a.b().f().f(), wl.this.i());
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<InternalVendor> invoke() {
            Set set = wl.this.f68372j;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (!((InternalVendor) obj).isFirstParty()) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<InternalVendor> invoke() {
            Set<InternalVendor> setR = wl.this.r();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setR) {
                if (y8.h((InternalVendor) obj)) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<InternalVendor> invoke() {
            Set<InternalVendor> setU = wl.this.u();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setU) {
                if (y8.h((InternalVendor) obj)) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(wl.this.o().size());
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<InternalVendor> invoke() {
            Set set = wl.this.f68372j;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                InternalVendor internalVendor = (InternalVendor) obj;
                if (!internalVendor.getSpecialPurposeIds().isEmpty() && internalVendor.getLegIntPurposeIds().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    public wl(@NotNull n0 configurationRepository, @NotNull h9 languagesHelper, @NotNull sc purposesTranslationsRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(purposesTranslationsRepository, "purposesTranslationsRepository");
        this.f68363a = configurationRepository;
        this.f68364b = languagesHelper;
        this.f68365c = purposesTranslationsRepository;
        this.f68366d = tl.f67890a.a(configurationRepository, languagesHelper);
        List<InternalVendor> listA = configurationRepository.i().a();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listA, 10));
        for (InternalVendor internalVendor : listA) {
            arrayList.add(internalVendor.copy((3932159 & 1) != 0 ? internalVendor.f66659id : null, (3932159 & 2) != 0 ? internalVendor.name : null, (3932159 & 4) != 0 ? internalVendor.privacyPolicyUrl : null, (3932159 & 8) != 0 ? internalVendor.namespace : null, (3932159 & 16) != 0 ? internalVendor.namespaces : null, (3932159 & 32) != 0 ? internalVendor.purposeIds : null, (3932159 & 64) != 0 ? internalVendor.legIntPurposeIds : null, (3932159 & 128) != 0 ? internalVendor.iabId : null, (3932159 & 256) != 0 ? internalVendor.flexiblePurposeIds : null, (3932159 & 512) != 0 ? internalVendor.specialPurposeIds : null, (3932159 & 1024) != 0 ? internalVendor.featureIds : null, (3932159 & 2048) != 0 ? internalVendor.specialFeatureIds : null, (3932159 & 4096) != 0 ? internalVendor.cookieMaxAgeSeconds : null, (3932159 & 8192) != 0 ? internalVendor.usesNonCookieAccess : false, (3932159 & 16384) != 0 ? internalVendor.deviceStorageDisclosureUrl : null, (3932159 & 32768) != 0 ? internalVendor.dataDeclaration : null, (3932159 & 65536) != 0 ? internalVendor.dataRetention : null, (3932159 & 131072) != 0 ? internalVendor.urls : null, (3932159 & 262144) != 0 ? internalVendor.didomiId : internalVendor.getId(), (3932159 & 524288) != 0 ? internalVendor.deletedDate : null, (3932159 & 1048576) != 0 ? internalVendor.essentialPurposeIds : null, (3932159 & 2097152) != 0 ? internalVendor.isFirstParty : false));
        }
        this.f68367e = arrayList;
        Set<InternalVendor> setA = o.a(this.f68363a.b().a().n());
        this.f68368f = setA;
        tl tlVar = tl.f67890a;
        Map<String, InternalVendor> mapA = tlVar.a(this.f68366d, o.d(this.f68363a.b()), this.f68363a.e().a().values(), arrayList, setA);
        this.f68369g = mapA;
        Set<InternalVendor> setA2 = tlVar.a(mapA, o0.f(this.f68363a), this.f68363a.b().a().n().d(), this.f68363a.b().a().n().b(), setA);
        this.f68370h = setA2;
        this.f68371i = tlVar.a(this.f68363a, this.f68366d, setA2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setA2) {
            if (y8.a((InternalVendor) obj)) {
                arrayList2.add(obj);
            }
        }
        Set<InternalVendor> set = kotlin.collections.b0.toSet(arrayList2);
        xl.b(this, set);
        this.f68372j = set;
        this.f68373k = kotlin.g.lazy(new g());
        tl tlVar2 = tl.f67890a;
        this.f68374l = tlVar2.a(this.f68366d, set);
        this.f68375m = tlVar2.a(this.f68363a, set);
        this.f68376n = tlVar2.b(this.f68363a, set);
        this.f68377o = kotlin.g.lazy(new f());
        this.f68378p = kotlin.g.lazy(new h());
        this.f68379q = kotlin.g.lazy(new i());
        this.f68380r = kotlin.g.lazy(new k());
        this.f68381s = new nd(m(), j(), p(), q());
        this.f68382t = kotlin.g.lazy(new j());
        this.f68383u = kotlin.g.lazy(new d());
        this.f68384v = kotlin.g.lazy(new e());
        this.f68385w = kotlin.g.lazy(new b());
        C();
    }

    private final void B() {
        rc rcVarB = this.f68365c.b();
        if (rcVarB == null) {
            return;
        }
        Collection<InternalPurpose> collectionValues = this.f68366d.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            String iabId = ((InternalPurpose) obj).getIabId();
            if (iabId != null && iabId.length() != 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            InternalPurpose internalPurpose = (InternalPurpose) obj2;
            String iabId2 = internalPurpose.getIabId();
            Intrinsics.checkNotNull(iabId2, "null cannot be cast to non-null type kotlin.String");
            g0 g0Var = internalPurpose.isSpecialFeature() ? rcVarB.d().get(iabId2) : rcVarB.c().get(iabId2);
            if (g0Var != null) {
                a2.a(internalPurpose, g0Var);
            }
        }
        a2.a(this.f68375m, rcVarB.b());
        a2.a(this.f68376n, rcVarB.e());
        a2.a(a(), rcVarB.a());
    }

    private final void D() {
        this.f68364b.a(w(), b(), c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<InternalVendor> o() {
        return (Set) this.f68373k.getValue();
    }

    @NotNull
    public final Set<InternalVendor> A() {
        return (Set) this.f68380r.getValue();
    }

    public final void C() {
        B();
        for (CustomPurpose customPurpose : this.f68363a.b().a().c()) {
            String strComponent1 = customPurpose.component1();
            Map<String, String> mapComponent2 = customPurpose.component2();
            Map<String, String> mapComponent3 = customPurpose.component3();
            InternalPurpose internalPurpose = this.f68366d.get(strComponent1);
            if (internalPurpose != null) {
                internalPurpose.setName(h9.a(this.f68364b, mapComponent2, null, 2, null));
                internalPurpose.setDescription(h9.a(this.f68364b, mapComponent3, null, 2, null));
            }
        }
        D();
    }

    @NotNull
    public final List<cb> d() {
        return this.f68371i;
    }

    @NotNull
    public final List<PurposeCategory> e() {
        return (List) this.f68377o.getValue();
    }

    @NotNull
    public final Map<String, InternalPurpose> f() {
        return this.f68366d;
    }

    @NotNull
    public final Set<w1> g() {
        return kotlin.collections.s0.plus((Set) this.f68376n, (Iterable) this.f68375m);
    }

    @NotNull
    public final nd h() {
        return this.f68381s;
    }

    @NotNull
    public final Set<String> i() {
        Set<InternalPurpose> set = this.f68374l;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalPurpose) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<String> j() {
        Set<InternalPurpose> setN = n();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setN, 10));
        Iterator<T> it = setN.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalPurpose) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalPurpose> k() {
        return this.f68374l;
    }

    @NotNull
    public final Set<InternalPurpose> l() {
        Set<InternalPurpose> set = this.f68374l;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((InternalPurpose) obj).isConsentNotEssential()) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<String> m() {
        Set<InternalPurpose> setL = l();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setL, 10));
        Iterator<T> it = setL.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalPurpose) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalPurpose> n() {
        Set<InternalPurpose> set = this.f68374l;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (((InternalPurpose) obj).isLegitimateInterestNotEssential()) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<String> p() {
        Set<InternalVendor> setR = r();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setR, 10));
        Iterator<T> it = setR.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalVendor) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<String> q() {
        Set<InternalVendor> setU = u();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setU, 10));
        Iterator<T> it = setU.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalVendor) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalVendor> r() {
        Set<InternalVendor> set = this.f68372j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!((InternalVendor) obj).getPurposeIds().isEmpty()) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalVendor> s() {
        return (Set) this.f68378p.getValue();
    }

    @NotNull
    public final Set<String> t() {
        Set<InternalVendor> set = this.f68372j;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalVendor) it.next()).getId());
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalVendor> u() {
        Set<InternalVendor> set = this.f68372j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!((InternalVendor) obj).getLegIntPurposeIds().isEmpty()) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<InternalVendor> v() {
        return (Set) this.f68379q.getValue();
    }

    public final int w() {
        return ((Number) this.f68382t.getValue()).intValue();
    }

    @NotNull
    public final Set<String> x() {
        Set<InternalVendor> set = this.f68372j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (y8.b((InternalVendor) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((InternalVendor) obj2).getId());
        }
        return kotlin.collections.b0.toSet(arrayList2);
    }

    @NotNull
    public final Set<String> y() {
        Set<InternalVendor> set = this.f68372j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (y8.c((InternalVendor) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((InternalVendor) obj2).getId());
        }
        return kotlin.collections.b0.toSet(arrayList2);
    }

    @NotNull
    public final Map<String, InternalVendor> z() {
        return this.f68369g;
    }

    private final Set<DataCategory> a() {
        return (Set) this.f68385w.getValue();
    }

    public final int b() {
        return ((Number) this.f68383u.getValue()).intValue();
    }

    public final int c() {
        return ((Number) this.f68384v.getValue()).intValue();
    }

    @Nullable
    public final InternalPurpose d(@NotNull String iabId) {
        Object obj;
        Intrinsics.checkNotNullParameter(iabId, "iabId");
        Collection<InternalPurpose> collectionValues = this.f68366d.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!((InternalPurpose) obj2).isSpecialFeature()) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            if (Intrinsics.areEqual(((InternalPurpose) obj).getIabId(), iabId)) {
                break;
            }
        }
        return (InternalPurpose) obj;
    }

    @Nullable
    public final InternalPurpose e(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = this.f68366d.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InternalPurpose internalPurpose = (InternalPurpose) next;
            if (internalPurpose.isSpecialFeature() && Intrinsics.areEqual(internalPurpose.getIabId(), id2)) {
                break;
            }
        }
        return (InternalPurpose) next;
    }

    @Nullable
    public final SpecialPurpose f(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = this.f68376n.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((SpecialPurpose) next).getId(), id2)) {
                break;
            }
        }
        return (SpecialPurpose) next;
    }

    @Nullable
    public final InternalVendor g(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return y8.b(this.f68369g, id2);
    }

    @NotNull
    public final Set<InternalVendor> a(boolean z10) {
        return z10 ? this.f68372j : o();
    }

    @Nullable
    public final Feature b(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = this.f68375m.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Feature) next).getId(), id2)) {
                break;
            }
        }
        return (Feature) next;
    }

    @Nullable
    public final InternalPurpose c(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.f68366d.get(id2);
    }

    public static /* synthetic */ Set a(wl wlVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return wlVar.a(z10);
    }

    @NotNull
    public final Set<InternalPurpose> b(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        List<String> essentialPurposeIds = vendor.getEssentialPurposeIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = essentialPurposeIds.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeC = c((String) it.next());
            if (internalPurposeC != null) {
                arrayList.add(internalPurposeC);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @NotNull
    public final Set<w1> c(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<String> featureIds = vendor.getFeatureIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = featureIds.iterator();
        while (it.hasNext()) {
            Feature featureB = b((String) it.next());
            if (featureB != null) {
                arrayList.add(featureB);
            }
        }
        linkedHashSet.addAll(arrayList);
        List<String> specialFeatureIds = vendor.getSpecialFeatureIds();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = specialFeatureIds.iterator();
        while (it2.hasNext()) {
            InternalPurpose internalPurposeE = e((String) it2.next());
            if (internalPurposeE != null) {
                arrayList2.add(internalPurposeE);
            }
        }
        linkedHashSet.addAll(arrayList2);
        List<String> specialPurposeIds = vendor.getSpecialPurposeIds();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = specialPurposeIds.iterator();
        while (it3.hasNext()) {
            SpecialPurpose specialPurposeF = f((String) it3.next());
            if (specialPurposeF != null) {
                arrayList3.add(specialPurposeF);
            }
        }
        linkedHashSet.addAll(arrayList3);
        return linkedHashSet;
    }

    @NotNull
    public final Set<DataCategory> a(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Set<DataCategory> setA = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            DataCategory dataCategory = (DataCategory) obj;
            Set<String> dataDeclaration = vendor.getDataDeclaration();
            if (dataDeclaration != null && dataDeclaration.contains(dataCategory.getId())) {
                arrayList.add(obj);
            }
        }
        return kotlin.collections.b0.toSet(kotlin.collections.b0.sortedWith(arrayList, new c()));
    }

    @NotNull
    public final Set<InternalVendor> b(@NotNull Set<String> vendorIds) {
        Intrinsics.checkNotNullParameter(vendorIds, "vendorIds");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = vendorIds.iterator();
        while (it.hasNext()) {
            InternalVendor internalVendorG = g((String) it.next());
            if (internalVendorG != null) {
                arrayList.add(internalVendorG);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    @Nullable
    public final DataCategory a(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((DataCategory) next).getId(), id2)) {
                break;
            }
        }
        return (DataCategory) next;
    }

    @NotNull
    public final Set<InternalPurpose> a(@NotNull Set<String> purposeIds) {
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = purposeIds.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeC = c((String) it.next());
            if (internalPurposeC != null) {
                arrayList.add(internalPurposeC);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    public final void c(@NotNull Set<InternalPurpose> essentialPurposes) {
        Intrinsics.checkNotNullParameter(essentialPurposes, "essentialPurposes");
        for (InternalPurpose internalPurpose : essentialPurposes) {
            internalPurpose.setEssential(true);
            String id2 = internalPurpose.getId();
            for (InternalVendor internalVendor : this.f68372j) {
                boolean zRemove = internalVendor.getPurposeIds().remove(id2);
                boolean zRemove2 = internalVendor.getLegIntPurposeIds().remove(id2);
                if (zRemove || zRemove2) {
                    internalVendor.getEssentialPurposeIds().add(id2);
                }
            }
        }
    }
}
