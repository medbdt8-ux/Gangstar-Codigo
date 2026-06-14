package io.didomi.sdk;

import io.didomi.sdk.consent.model.ConsentStatus;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f1 {
    @NotNull
    public static final synchronized ConsentStatus a(@NotNull ConsentToken consentToken, @Nullable String str) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (consentToken.getEnabledLegitimatePurposes().containsKey(str)) {
            return ConsentStatus.ENABLE;
        }
        if (consentToken.getDisabledLegitimatePurposes().containsKey(str)) {
            return ConsentStatus.DISABLE;
        }
        return ConsentStatus.UNKNOWN;
    }

    @Nullable
    public static final synchronized String b(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return d2.f65521a.d(consentToken.getCreated());
    }

    @NotNull
    public static final synchronized Set<String> c(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledLegitimatePurposes().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalPurpose> d(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledLegitimatePurposes().values());
    }

    @NotNull
    public static final synchronized Set<String> e(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledLegitimateVendors().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalVendor> f(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledLegitimateVendors().values());
    }

    @NotNull
    public static final synchronized Set<String> g(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledPurposes().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalPurpose> h(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledPurposes().values());
    }

    @NotNull
    public static final synchronized Set<String> i(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledVendors().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalVendor> j(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getDisabledVendors().values());
    }

    @NotNull
    public static final synchronized Set<String> k(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledLegitimatePurposes().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalPurpose> l(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledLegitimatePurposes().values());
    }

    @NotNull
    public static final synchronized Set<String> m(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledLegitimateVendors().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalVendor> n(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledLegitimateVendors().values());
    }

    @NotNull
    public static final synchronized Set<String> o(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledPurposes().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalPurpose> p(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledPurposes().values());
    }

    @NotNull
    public static final synchronized Set<String> q(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledVendors().keySet());
    }

    @NotNull
    public static final synchronized Set<InternalVendor> r(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return kotlin.collections.b0.toSet(consentToken.getEnabledVendors().values());
    }

    @Nullable
    public static final synchronized String s(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return d2.f65521a.d(consentToken.getUpdated());
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r2.getDisabledLegitimateVendors().isEmpty() == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized boolean t(@org.jetbrains.annotations.NotNull io.didomi.sdk.consent.model.ConsentToken r2) {
        /*
            java.lang.Class<io.didomi.sdk.f1> r0 = io.didomi.sdk.f1.class
            monitor-enter(r0)
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)     // Catch: java.lang.Throwable -> L37
            boolean r1 = u(r2)     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L3c
            java.util.Map r1 = r2.getDisabledPurposes()     // Catch: java.lang.Throwable -> L37
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L39
            java.util.Map r1 = r2.getDisabledLegitimatePurposes()     // Catch: java.lang.Throwable -> L37
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L39
            java.util.Map r1 = r2.getDisabledVendors()     // Catch: java.lang.Throwable -> L37
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L39
            java.util.Map r2 = r2.getDisabledLegitimateVendors()     // Catch: java.lang.Throwable -> L37
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r2 != 0) goto L3c
            goto L39
        L37:
            r2 = move-exception
            goto L3f
        L39:
            monitor-exit(r0)
            r2 = 1
            return r2
        L3c:
            monitor-exit(r0)
            r2 = 0
            return r2
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.f1.t(io.didomi.sdk.consent.model.ConsentToken):boolean");
    }

    public static final synchronized boolean u(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (consentToken.getDisabledPurposes().isEmpty() && consentToken.getEnabledPurposes().isEmpty() && consentToken.getDisabledVendors().isEmpty() && consentToken.getEnabledVendors().isEmpty() && consentToken.getDisabledLegitimatePurposes().isEmpty() && consentToken.getEnabledLegitimatePurposes().isEmpty() && consentToken.getDisabledLegitimateVendors().isEmpty()) {
            if (consentToken.getEnabledLegitimateVendors().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static final synchronized boolean v(@NotNull ConsentToken consentToken) {
        try {
            Intrinsics.checkNotNullParameter(consentToken, "<this>");
            if (!consentToken.getDisabledPurposes().isEmpty() || !consentToken.getDisabledVendors().isEmpty()) {
                if (consentToken.getEnabledPurposes().isEmpty()) {
                    if (consentToken.getEnabledVendors().isEmpty()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final boolean w(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return u(consentToken) && consentToken.getEnabledPurposes().isEmpty() && consentToken.getEnabledVendors().isEmpty() && consentToken.getEnabledLegitimatePurposes().isEmpty() && consentToken.getEnabledLegitimateVendors().isEmpty();
    }

    public static final synchronized boolean x(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (consentToken.getEnabledLegitimatePurposes().isEmpty()) {
            if (consentToken.getDisabledLegitimatePurposes().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final synchronized ConsentStatus b(@NotNull ConsentToken consentToken, @Nullable String str) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (consentToken.getEnabledPurposes().containsKey(str)) {
            return ConsentStatus.ENABLE;
        }
        if (consentToken.getDisabledPurposes().containsKey(str)) {
            return ConsentStatus.DISABLE;
        }
        return ConsentStatus.UNKNOWN;
    }

    @NotNull
    public static final synchronized ConsentStatus c(@NotNull ConsentToken consentToken, @Nullable String str) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (y8.a(consentToken.getEnabledVendors(), str)) {
            return ConsentStatus.ENABLE;
        }
        if (y8.a(consentToken.getDisabledVendors(), str)) {
            return ConsentStatus.DISABLE;
        }
        return ConsentStatus.UNKNOWN;
    }

    @NotNull
    public static final synchronized ConsentStatus d(@NotNull ConsentToken consentToken, @Nullable String str) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        if (y8.a(consentToken.getEnabledLegitimateVendors(), str)) {
            return ConsentStatus.ENABLE;
        }
        if (y8.a(consentToken.getDisabledLegitimateVendors(), str)) {
            return ConsentStatus.DISABLE;
        }
        return ConsentStatus.UNKNOWN;
    }

    @NotNull
    public static final synchronized ConsentStatus a(@NotNull ConsentToken consentToken, @NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return c(consentToken, vendor.getId());
    }

    public static final synchronized boolean a(@NotNull ConsentToken consentToken, @Nullable Set<InternalPurpose> set, @Nullable Set<InternalPurpose> set2, @Nullable Set<InternalPurpose> set3, @Nullable Set<InternalPurpose> set4, @Nullable Set<InternalVendor> set5, @Nullable Set<InternalVendor> set6, @Nullable Set<InternalVendor> set7, @Nullable Set<InternalVendor> set8) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        try {
            Intrinsics.checkNotNullParameter(consentToken, "<this>");
            ArrayList arrayList8 = null;
            if (Intrinsics.areEqual(consentToken.getEnabledPurposes().keySet(), set != null ? x8.a((Collection<InternalPurpose>) set) : null)) {
                if (Intrinsics.areEqual(consentToken.getDisabledPurposes().keySet(), set2 != null ? x8.a((Collection<InternalPurpose>) set2) : null)) {
                    if (Intrinsics.areEqual(consentToken.getEnabledLegitimatePurposes().keySet(), set3 != null ? x8.a((Collection<InternalPurpose>) set3) : null)) {
                        if (Intrinsics.areEqual(consentToken.getDisabledLegitimatePurposes().keySet(), set4 != null ? x8.a((Collection<InternalPurpose>) set4) : null)) {
                            if (Intrinsics.areEqual(consentToken.getEnabledVendors().keySet(), set5 != null ? y8.b(set5) : null)) {
                                if (Intrinsics.areEqual(consentToken.getDisabledVendors().keySet(), set6 != null ? y8.b(set6) : null)) {
                                    if (Intrinsics.areEqual(consentToken.getEnabledLegitimateVendors().keySet(), set7 != null ? y8.b(set7) : null)) {
                                        if (Intrinsics.areEqual(consentToken.getDisabledLegitimateVendors().keySet(), set8 != null ? y8.b(set8) : null)) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Map<String, InternalPurpose> enabledPurposes = consentToken.getEnabledPurposes();
            if (set != null) {
                arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set, 10));
                for (InternalPurpose internalPurpose : set) {
                    arrayList.add(TuplesKt.to(internalPurpose.getId(), internalPurpose));
                }
            } else {
                arrayList = null;
            }
            a(enabledPurposes, arrayList);
            Map<String, InternalPurpose> disabledPurposes = consentToken.getDisabledPurposes();
            if (set2 != null) {
                arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set2, 10));
                for (InternalPurpose internalPurpose2 : set2) {
                    arrayList2.add(TuplesKt.to(internalPurpose2.getId(), internalPurpose2));
                }
            } else {
                arrayList2 = null;
            }
            a(disabledPurposes, arrayList2);
            Map<String, InternalPurpose> enabledLegitimatePurposes = consentToken.getEnabledLegitimatePurposes();
            if (set3 != null) {
                arrayList3 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set3, 10));
                for (InternalPurpose internalPurpose3 : set3) {
                    arrayList3.add(TuplesKt.to(internalPurpose3.getId(), internalPurpose3));
                }
            } else {
                arrayList3 = null;
            }
            a(enabledLegitimatePurposes, arrayList3);
            Map<String, InternalPurpose> disabledLegitimatePurposes = consentToken.getDisabledLegitimatePurposes();
            if (set4 != null) {
                arrayList4 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set4, 10));
                for (InternalPurpose internalPurpose4 : set4) {
                    arrayList4.add(TuplesKt.to(internalPurpose4.getId(), internalPurpose4));
                }
            } else {
                arrayList4 = null;
            }
            a(disabledLegitimatePurposes, arrayList4);
            Map<String, InternalVendor> enabledVendors = consentToken.getEnabledVendors();
            if (set5 != null) {
                arrayList5 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set5, 10));
                for (InternalVendor internalVendor : set5) {
                    arrayList5.add(TuplesKt.to(internalVendor.getId(), internalVendor));
                }
            } else {
                arrayList5 = null;
            }
            a(enabledVendors, arrayList5);
            Map<String, InternalVendor> disabledVendors = consentToken.getDisabledVendors();
            if (set6 != null) {
                arrayList6 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set6, 10));
                for (InternalVendor internalVendor2 : set6) {
                    arrayList6.add(TuplesKt.to(internalVendor2.getId(), internalVendor2));
                }
            } else {
                arrayList6 = null;
            }
            a(disabledVendors, arrayList6);
            Map<String, InternalVendor> enabledLegitimateVendors = consentToken.getEnabledLegitimateVendors();
            if (set7 != null) {
                arrayList7 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set7, 10));
                for (InternalVendor internalVendor3 : set7) {
                    arrayList7.add(TuplesKt.to(internalVendor3.getId(), internalVendor3));
                }
            } else {
                arrayList7 = null;
            }
            a(enabledLegitimateVendors, arrayList7);
            Map<String, InternalVendor> disabledLegitimateVendors = consentToken.getDisabledLegitimateVendors();
            if (set8 != null) {
                arrayList8 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(set8, 10));
                for (InternalVendor internalVendor4 : set8) {
                    arrayList8.add(TuplesKt.to(internalVendor4.getId(), internalVendor4));
                }
            }
            a(disabledLegitimateVendors, arrayList8);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public static final synchronized ConsentStatus b(@NotNull ConsentToken consentToken, @Nullable InternalVendor internalVendor) {
        try {
            Intrinsics.checkNotNullParameter(consentToken, "<this>");
        } catch (Throwable th) {
            throw th;
        }
        return d(consentToken, internalVendor != null ? internalVendor.getId() : null);
    }

    @NotNull
    public static final synchronized ConsentToken a(@NotNull ConsentToken consentToken) {
        Intrinsics.checkNotNullParameter(consentToken, "<this>");
        return consentToken.copy((255 & 1) != 0 ? consentToken.created : null, (255 & 2) != 0 ? consentToken.updated : null, (255 & 4) != 0 ? consentToken.lastSyncDate : null, (255 & 8) != 0 ? consentToken.lastSyncedUserId : null, (255 & 16) != 0 ? consentToken.lastSignedDcsUserId : null, (255 & 32) != 0 ? consentToken.lastSignedDcsUserAuth : null, (255 & 64) != 0 ? consentToken.lastUserAuth : null, (255 & 128) != 0 ? consentToken.tcfVersion : 0, (255 & 256) != 0 ? consentToken.enabledPurposes : kotlin.collections.o0.toMutableMap(consentToken.getEnabledPurposes()), (255 & 512) != 0 ? consentToken.disabledPurposes : kotlin.collections.o0.toMutableMap(consentToken.getDisabledPurposes()), (255 & 1024) != 0 ? consentToken.enabledLegitimatePurposes : kotlin.collections.o0.toMutableMap(consentToken.getEnabledLegitimatePurposes()), (255 & 2048) != 0 ? consentToken.disabledLegitimatePurposes : kotlin.collections.o0.toMutableMap(consentToken.getDisabledLegitimatePurposes()), (255 & 4096) != 0 ? consentToken.enabledVendors : kotlin.collections.o0.toMutableMap(consentToken.getEnabledVendors()), (255 & 8192) != 0 ? consentToken.disabledVendors : kotlin.collections.o0.toMutableMap(consentToken.getDisabledVendors()), (255 & 16384) != 0 ? consentToken.enabledLegitimateVendors : kotlin.collections.o0.toMutableMap(consentToken.getEnabledLegitimateVendors()), (255 & 32768) != 0 ? consentToken.disabledLegitimateVendors : kotlin.collections.o0.toMutableMap(consentToken.getDisabledLegitimateVendors()));
    }

    private static final <K, V> void a(Map<? super K, ? super V> map, Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        map.clear();
        if (iterable != null) {
            for (Pair<? extends K, ? extends V> pair : iterable) {
                map.put(pair.component1(), pair.component2());
            }
        }
    }
}
