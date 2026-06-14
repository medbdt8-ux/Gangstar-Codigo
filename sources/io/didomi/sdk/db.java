package io.didomi.sdk;

import io.didomi.iabtcf.decoder.v2.RestrictionType;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class db {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65559e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final d8 f65560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Map<String, InternalPurpose> f65561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f65562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<cb> f65563d;

    public static final class a {

        /* JADX INFO: renamed from: io.didomi.sdk.db$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0897a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f65564a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f65565b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final /* synthetic */ int[] f65566c;

            static {
                int[] iArr = new int[n.a.b.C0906a.C0908b.EnumC0913b.values().length];
                try {
                    iArr[n.a.b.C0906a.C0908b.EnumC0913b.f66745d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[n.a.b.C0906a.C0908b.EnumC0913b.f66744c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[n.a.b.C0906a.C0908b.EnumC0913b.f66746e.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[n.a.b.C0906a.C0908b.EnumC0913b.f66747f.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f65564a = iArr;
                int[] iArr2 = new int[n.a.b.C0906a.C0908b.C0909a.EnumC0910a.values().length];
                try {
                    iArr2[n.a.b.C0906a.C0908b.C0909a.EnumC0910a.f66736c.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[n.a.b.C0906a.C0908b.C0909a.EnumC0910a.f66737d.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                f65565b = iArr2;
                int[] iArr3 = new int[RestrictionType.values().length];
                try {
                    iArr3[RestrictionType.NOT_ALLOWED.ordinal()] = 1;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr3[RestrictionType.REQUIRE_CONSENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[RestrictionType.REQUIRE_LEGITIMATE_INTEREST.ordinal()] = 3;
                } catch (NoSuchFieldError unused9) {
                }
                f65566c = iArr3;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final void c(InternalVendor internalVendor, String str) {
            if (internalVendor.getPurposeIds().contains(str)) {
                List<String> purposeIds = internalVendor.getPurposeIds();
                ArrayList arrayList = new ArrayList();
                for (Object obj : purposeIds) {
                    if (!Intrinsics.areEqual((String) obj, str)) {
                        arrayList.add(obj);
                    }
                }
                internalVendor.setPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList));
                if (!internalVendor.getFlexiblePurposeIds().contains(str) || internalVendor.getLegIntPurposeIds().contains(str)) {
                    return;
                }
                List<String> listMutableListOf = kotlin.collections.b0.mutableListOf(str);
                listMutableListOf.addAll(internalVendor.getLegIntPurposeIds());
                internalVendor.setLegIntPurposeIds(listMutableListOf);
            }
        }

        private final void d(InternalVendor internalVendor, String str) {
            List<String> specialFeatureIds = internalVendor.getSpecialFeatureIds();
            ArrayList arrayList = new ArrayList();
            for (Object obj : specialFeatureIds) {
                if (!Intrinsics.areEqual((String) obj, str)) {
                    arrayList.add(obj);
                }
            }
            internalVendor.setSpecialFeatureIds(arrayList);
        }

        public final boolean b(@NotNull InternalVendor vendor, @NotNull cb restriction) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(restriction, "restriction");
            String strB = restriction.b();
            int i10 = C0897a.f65566c[restriction.c().ordinal()];
            return i10 != 1 ? i10 != 2 ? i10 == 3 && vendor.getPurposeIds().contains(strB) && vendor.getFlexiblePurposeIds().contains(strB) : vendor.getLegIntPurposeIds().contains(strB) && vendor.getFlexiblePurposeIds().contains(strB) : !restriction.d() && (vendor.getPurposeIds().contains(strB) || vendor.getLegIntPurposeIds().contains(strB));
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final cb a(int i10, Map<String, InternalPurpose> map, Set<InternalVendor> set, n.a.b.C0906a.C0908b c0908b) {
            String strB = c0908b.b();
            InternalPurpose internalPurpose = map.get(strB);
            if (internalPurpose == null) {
                Log.e$default("Purpose id " + strB + " specified in publisher restrictions is not an existing purpose", null, 2, null);
                return null;
            }
            Integer numA = a(internalPurpose);
            if (numA == null) {
                return null;
            }
            int iIntValue = numA.intValue();
            if (!a(internalPurpose, o.a(c0908b))) {
                return null;
            }
            n.a.b.C0906a.C0908b.C0909a c0909aD = c0908b.d();
            if (c0909aD == null) {
                Log.e$default("No Vendor information for publisher restriction " + c0908b.a(), null, 2, null);
                return null;
            }
            boolean z10 = o.a(c0908b) == n.a.b.C0906a.C0908b.EnumC0913b.f66744c;
            boolean zIsSpecialFeature = internalPurpose.isSpecialFeature();
            if (strB == null) {
                strB = "";
            }
            cb cbVarA = a(strB, iIntValue, zIsSpecialFeature, o.a(c0908b));
            if (cbVarA == null) {
                return null;
            }
            return a(cbVarA, set, i10, c0908b.a(), z10, internalPurpose, c0909aD);
        }

        private final void b(InternalVendor internalVendor, String str) {
            if (internalVendor.getLegIntPurposeIds().contains(str)) {
                List<String> legIntPurposeIds = internalVendor.getLegIntPurposeIds();
                ArrayList arrayList = new ArrayList();
                for (Object obj : legIntPurposeIds) {
                    if (!Intrinsics.areEqual((String) obj, str)) {
                        arrayList.add(obj);
                    }
                }
                internalVendor.setLegIntPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList));
                if (!internalVendor.getFlexiblePurposeIds().contains(str) || internalVendor.getPurposeIds().contains(str)) {
                    return;
                }
                List<String> listMutableListOf = kotlin.collections.b0.mutableListOf(str);
                listMutableListOf.addAll(internalVendor.getPurposeIds());
                internalVendor.setPurposeIds(listMutableListOf);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final io.didomi.sdk.cb a(java.lang.String r12, int r13, boolean r14, io.didomi.sdk.n.a.b.C0906a.C0908b.EnumC0913b r15) {
            /*
                r11 = this;
                int[] r0 = io.didomi.sdk.db.a.C0897a.f65564a
                int r15 = r15.ordinal()
                r15 = r0[r15]
                r0 = 1
                r1 = 0
                if (r15 == r0) goto L21
                r0 = 2
                if (r15 == r0) goto L1e
                r0 = 3
                if (r15 == r0) goto L1b
                r0 = 4
                if (r15 == r0) goto L17
                r6 = r1
                goto L24
            L17:
                io.didomi.iabtcf.decoder.v2.RestrictionType r15 = io.didomi.iabtcf.decoder.v2.RestrictionType.REQUIRE_LEGITIMATE_INTEREST
            L19:
                r6 = r15
                goto L24
            L1b:
                io.didomi.iabtcf.decoder.v2.RestrictionType r15 = io.didomi.iabtcf.decoder.v2.RestrictionType.REQUIRE_CONSENT
                goto L19
            L1e:
                io.didomi.iabtcf.decoder.v2.RestrictionType r15 = io.didomi.iabtcf.decoder.v2.RestrictionType.NOT_ALLOWED
                goto L19
            L21:
                io.didomi.iabtcf.decoder.v2.RestrictionType r15 = io.didomi.iabtcf.decoder.v2.RestrictionType.NOT_ALLOWED
                goto L19
            L24:
                if (r6 != 0) goto L27
                return r1
            L27:
                io.didomi.sdk.cb r15 = new io.didomi.sdk.cb
                r9 = 48
                r10 = 0
                r7 = 0
                r8 = 0
                r2 = r15
                r3 = r12
                r4 = r13
                r5 = r14
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.db.a.a(java.lang.String, int, boolean, io.didomi.sdk.n$a$b$a$b$b):io.didomi.sdk.cb");
        }

        private final Integer a(InternalPurpose internalPurpose) {
            String iabId = internalPurpose.getIabId();
            if (iabId == null) {
                Log.e$default("Purpose " + internalPurpose.getId() + " specified in publisher restrictions is not a TCF purpose", null, 2, null);
                return null;
            }
            try {
                return Integer.valueOf(Integer.parseInt(iabId));
            } catch (NumberFormatException unused) {
                Log.e$default("Error: Purpose iabId " + iabId + " is not an integer", null, 2, null);
                return null;
            }
        }

        private final boolean a(InternalPurpose internalPurpose, n.a.b.C0906a.C0908b.EnumC0913b enumC0913b) {
            if (internalPurpose.isSpecialFeature() && enumC0913b != n.a.b.C0906a.C0908b.EnumC0913b.f66745d) {
                Log.e$default("Invalid restriction type " + enumC0913b + " for purpose " + internalPurpose.getId() + ": Only 'disallow' type is valid for special features", null, 2, null);
                return false;
            }
            if (!Intrinsics.areEqual(internalPurpose.getId(), "cookies") || enumC0913b == n.a.b.C0906a.C0908b.EnumC0913b.f66744c || enumC0913b == n.a.b.C0906a.C0908b.EnumC0913b.f66745d) {
                return enumC0913b != n.a.b.C0906a.C0908b.EnumC0913b.f66748g;
            }
            Log.e$default("Invalid restriction type " + enumC0913b + " for purpose cookies: Only 'allow' and 'disallow' type are valid for Cookies purpose", null, 2, null);
            return false;
        }

        private final cb a(cb cbVar, Set<InternalVendor> set, int i10, String str, boolean z10, InternalPurpose internalPurpose, n.a.b.C0906a.C0908b.C0909a c0909a) {
            Integer numValueOf;
            if (c0909a == null) {
                Log.e$default("No Vendor information for publisher restriction " + str, null, 2, null);
                return null;
            }
            n.a.b.C0906a.C0908b.C0909a.EnumC0910a enumC0910aB = c0909a.b();
            if (z10 && enumC0910aB == n.a.b.C0906a.C0908b.C0909a.EnumC0910a.f66736c) {
                Log.d$default("Ignored restriction of type 'allow' with vendors type 'all' for purpose " + internalPurpose.getId(), null, 2, null);
                return null;
            }
            if (internalPurpose.isSpecialFeature() && enumC0910aB != n.a.b.C0906a.C0908b.C0909a.EnumC0910a.f66736c) {
                Log.e$default("Invalid restriction vendors type " + enumC0910aB + " for purpose " + internalPurpose.getId() + ": Only vendor restriction 'all' is valid for special features", null, 2, null);
                return null;
            }
            int i11 = C0897a.f65565b[enumC0910aB.ordinal()];
            if (i11 == 1) {
                cbVar.b(a(this, set, (Set) null, 2, (Object) null));
                cbVar.a(a(i10));
            } else {
                if (i11 != 2) {
                    Log.e$default("Invalid restriction vendors type: " + c0909a.b(), null, 2, null);
                    return null;
                }
                if (z10) {
                    cbVar.b(a(set, c0909a.a()));
                    Set<String> setA = c0909a.a();
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : setA) {
                        try {
                            numValueOf = Integer.valueOf(Integer.parseInt(str2));
                        } catch (NumberFormatException unused) {
                            Log.e$default("Invalid vendor id " + str2 + " in publisher restriction for purpose " + internalPurpose.getId(), null, 2, null);
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            arrayList.add(numValueOf);
                        }
                    }
                    cbVar.a(a(i10, arrayList));
                } else {
                    a(cbVar, set, c0909a.a());
                }
            }
            Set<String> setF = cbVar.f();
            if (setF != null && !setF.isEmpty()) {
                return cbVar;
            }
            Log.e$default("No valid vendor information for publisher restriction " + str, null, 2, null);
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ Set a(a aVar, Set set, Set set2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                set2 = null;
            }
            return aVar.a((Set<InternalVendor>) set, (Set<String>) set2);
        }

        private final Set<Integer> a(int i10) {
            return kotlin.collections.b0.toSet(new IntRange(1, i10));
        }

        private final Set<Integer> a(int i10, List<Integer> list) {
            IntRange intRange = new IntRange(1, i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : intRange) {
                if (!list.contains(Integer.valueOf(((Number) obj).intValue()))) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }

        private final void a(cb cbVar, Set<InternalVendor> set, Set<String> set2) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (String str : set2) {
                InternalVendor internalVendorA = y8.a(set, str);
                if (internalVendorA != null) {
                    if (internalVendorA.isIabVendor()) {
                        linkedHashSet.add(str);
                        if (b(internalVendorA, cbVar)) {
                            try {
                                linkedHashSet2.add(Integer.valueOf(Integer.parseInt(str)));
                            } catch (NumberFormatException unused) {
                                Log.e$default("Vendor ids for publisher restrictions should be numerical values. Invalid value: " + str, null, 2, null);
                            }
                        }
                    } else {
                        Log.e$default("Vendor " + str + " specified in publisher restrictions is not a valid IAB vendor.", null, 2, null);
                    }
                }
            }
            cbVar.b(linkedHashSet);
            cbVar.a(linkedHashSet2);
        }

        public final void a(@NotNull InternalVendor vendor, @NotNull cb restriction) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(restriction, "restriction");
            int i10 = C0897a.f65566c[restriction.c().ordinal()];
            if (i10 == 1) {
                if (restriction.d()) {
                    d(vendor, String.valueOf(restriction.a()));
                    return;
                } else {
                    a(vendor, restriction.b());
                    return;
                }
            }
            if (i10 == 2) {
                b(vendor, restriction.b());
            } else {
                if (i10 != 3) {
                    return;
                }
                c(vendor, restriction.b());
            }
        }

        private final void a(InternalVendor internalVendor, String str) {
            if (internalVendor.getPurposeIds().contains(str)) {
                List<String> purposeIds = internalVendor.getPurposeIds();
                ArrayList arrayList = new ArrayList();
                for (Object obj : purposeIds) {
                    if (!Intrinsics.areEqual((String) obj, str)) {
                        arrayList.add(obj);
                    }
                }
                internalVendor.setPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList));
            }
            if (internalVendor.getLegIntPurposeIds().contains(str)) {
                List<String> legIntPurposeIds = internalVendor.getLegIntPurposeIds();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : legIntPurposeIds) {
                    if (!Intrinsics.areEqual((String) obj2, str)) {
                        arrayList2.add(obj2);
                    }
                }
                internalVendor.setLegIntPurposeIds(kotlin.collections.b0.toMutableList((Collection) arrayList2));
            }
        }

        private final Set<String> a(Set<InternalVendor> set, Set<String> set2) {
            ArrayList arrayList = new ArrayList();
            for (InternalVendor internalVendor : set) {
                String iabId = internalVendor.getIabId();
                if (iabId == null) {
                    iabId = internalVendor.getId();
                }
                if (set2 != null && set2.contains(iabId)) {
                    iabId = null;
                }
                if (iabId != null) {
                    arrayList.add(iabId);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public db(@org.jetbrains.annotations.Nullable java.util.List<io.didomi.sdk.n.a.b.C0906a.C0908b> r4, @org.jetbrains.annotations.NotNull io.didomi.sdk.d8 r5, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, io.didomi.sdk.models.InternalPurpose> r6, @org.jetbrains.annotations.NotNull java.util.Set<io.didomi.sdk.models.InternalVendor> r7) {
        /*
            r3 = this;
            java.lang.String r0 = "iabConfiguration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "availablePurposes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "requiredVendors"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r3.<init>()
            r3.f65560a = r5
            r3.f65561b = r6
            r3.f65562c = r7
            if (r4 == 0) goto L4b
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L23:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L45
            java.lang.Object r6 = r4.next()
            io.didomi.sdk.n$a$b$a$b r6 = (io.didomi.sdk.n.a.b.C0906a.C0908b) r6
            io.didomi.sdk.db$a r7 = io.didomi.sdk.db.f65559e
            io.didomi.sdk.d8 r0 = r3.f65560a
            int r0 = r0.f()
            java.util.Map<java.lang.String, io.didomi.sdk.models.InternalPurpose> r1 = r3.f65561b
            java.util.Set<io.didomi.sdk.models.InternalVendor> r2 = r3.f65562c
            io.didomi.sdk.cb r6 = io.didomi.sdk.db.a.a(r7, r0, r1, r2, r6)
            if (r6 == 0) goto L23
            r5.add(r6)
            goto L23
        L45:
            java.util.List r4 = kotlin.collections.b0.distinct(r5)
            if (r4 != 0) goto L4f
        L4b:
            java.util.List r4 = kotlin.collections.b0.emptyList()
        L4f:
            r3.f65563d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.db.<init>(java.util.List, io.didomi.sdk.d8, java.util.Map, java.util.Set):void");
    }

    public final void a() {
        for (cb cbVar : this.f65563d) {
            Set<String> setF = cbVar.f();
            if (setF != null) {
                Iterator<T> it = setF.iterator();
                while (it.hasNext()) {
                    InternalVendor internalVendorA = y8.a(this.f65562c, (String) it.next());
                    if (internalVendorA != null) {
                        f65559e.a(internalVendorA, cbVar);
                    }
                }
            }
        }
    }

    @NotNull
    public final List<cb> b() {
        return this.f65563d;
    }
}
