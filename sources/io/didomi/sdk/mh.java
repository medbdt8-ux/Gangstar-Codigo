package io.didomi.sdk;

import com.ironsource.C3411b4;
import com.ironsource.X1;
import io.didomi.sdk.cg;
import io.didomi.sdk.events.PreferencesClickAgreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickViewPurposesEvent;
import io.didomi.sdk.exceptions.DidomiNotReadyException;
import io.didomi.sdk.kg;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.of;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class mh extends tc {

    @NotNull
    private final List<PurposeCategory> T;
    private int U;
    private int V;
    private int W;
    private int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull g1 contextHelper, @NotNull d7 eventsRepository, @NotNull h9 languagesHelper, @NotNull al userChoicesInfoProvider, @NotNull ll userStatusRepository, @NotNull uk uiProvider, @NotNull wl vendorRepository, @NotNull p9 logoProvider, @NotNull ba navigationManager) {
        super(apiEventsRepository, configurationRepository, consentRepository, contextHelper, eventsRepository, languagesHelper, userChoicesInfoProvider, userStatusRepository, uiProvider, vendorRepository, logoProvider, navigationManager);
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
        Intrinsics.checkNotNullParameter(userStatusRepository, "userStatusRepository");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(navigationManager, "navigationManager");
        List<PurposeCategory> listH0 = h0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH0) {
            PurposeCategory purposeCategory = (PurposeCategory) obj;
            if (lb.a(purposeCategory) == PurposeCategory.Type.Category && !i(purposeCategory).isEmpty()) {
                arrayList.add(obj);
            }
        }
        this.T = arrayList;
        this.U = -1;
    }

    private final void A1() {
        try {
            l();
            o();
            a(new PreferencesClickAgreeToAllPurposesEvent());
        } catch (DidomiNotReadyException e10) {
            e10.printStackTrace();
        }
    }

    private final String N1() {
        return h9.a(Y(), "tab_menu_description", null, null, null, 14, null);
    }

    public static /* synthetic */ cg.f a(mh mhVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return mhVar.e(z10);
    }

    private final boolean d2() {
        if (P0()) {
            return l1() || m1();
        }
        return false;
    }

    private final void z1() {
        try {
            g();
            j();
            a(new PreferencesClickDisagreeToAllPurposesEvent());
        } catch (DidomiNotReadyException e10) {
            e10.printStackTrace();
        }
    }

    @NotNull
    public final String B1() {
        return h9.a(Y(), "list_of_additional_data_processing_on_purposes", null, null, null, 14, null);
    }

    @NotNull
    public final String C1() {
        return h9.a(Y(), "additional_data_processing", ie.f66102b, null, null, 12, null);
    }

    @NotNull
    public final List<of> D1() {
        String strX;
        String strW;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new of.c(0, 1, null));
        InternalPurpose value = t0().getValue();
        if (value != null) {
            Intrinsics.checkNotNull(value);
            arrayList.add(new of.e(i(value), 0, 2, null));
            String strD0 = d0();
            if (kotlin.text.j.isBlank(strD0)) {
                strD0 = null;
            }
            if (strD0 != null) {
                arrayList.add(new of.d(S1(), 0, 2, null));
                arrayList.add(new of.a(strD0, 0, 2, null));
            }
            List<String> listW = W();
            if (listW.isEmpty()) {
                listW = null;
            }
            if (listW != null) {
                arrayList.add(new of.d(X(), 0, 2, null));
                int i10 = 0;
                for (Object obj : listW) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        kotlin.collections.b0.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    if (i10 < kotlin.text.j.getLastIndex(str)) {
                        str = str + "\n";
                    }
                    arrayList.add(new of.a(str, 0, 2, null));
                    i10 = i11;
                }
            }
            if (l1() && (strW = w(value)) != null) {
                arrayList.add(new of.f(new a("", h9.a(Y(), "view_partners_for_purpose_consent", null, b0(), null, 10, null), null, false, null, 0, null, null, 252, null), h9.a(Y(), C3411b4.j.f36697b0, ie.f66102b, (Map) null, 4, (Object) null), strW, em.f65651c, 0, 16, null));
            }
            if (m1() && (strX = x(value)) != null) {
                arrayList.add(new of.f(new a("", h9.a(Y(), "view_partners_for_purpose_li", null, b0(), null, 10, null), null, false, null, 0, null, null, 252, null), h9.a(Y(), "legitimate_interest", ie.f66102b, (Map) null, 4, (Object) null), strX, em.f65652d, 0, 16, null));
            }
            arrayList.add(new of.b(0, 1, null));
        }
        return arrayList;
    }

    @NotNull
    public final String E1() {
        return h9.a(Y(), "section_title_on_categories", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final kg.c F1() {
        PurposeCategory value = r0().getValue();
        if (value == null) {
            return new kg.c(new a(null, h9.a(Y(), "enable_all_data_processing", null, null, null, 14, null), h9.a(Y(), X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 249, null), Z1(), l(false), false, 0, 16, null);
        }
        boolean z10 = f(value) == DidomiToggle.State.ENABLED;
        return new kg.c(new a(null, z10 ? h9.a(Y(), "disable_all_data_processing", null, null, null, 14, null) : h9.a(Y(), "enable_all_data_processing", null, null, null, 14, null), z10 ? h9.a(Y(), "enabled", null, null, null, 14, null) : h9.a(Y(), X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 249, null), Z1(), l(z10), z10, 0, 16, null);
    }

    @NotNull
    public final List<kg.d> G1() {
        List<PurposeCategory> list = this.T;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n((PurposeCategory) it.next()));
        }
        return arrayList;
    }

    public final int H1() {
        return this.U;
    }

    @NotNull
    public final a I1() {
        return new a(J1() + ", " + N1(), h9.a(Y(), "go_to_purpose_configuration_view", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String J1() {
        return Y().a(F().b().f().b().f(), "view_all_purposes", ie.f66102b);
    }

    public final int K1() {
        return this.X;
    }

    public final int L1() {
        return this.V;
    }

    public final int M1() {
        return this.W;
    }

    @NotNull
    public final kg.c O1() {
        boolean zB = b();
        return new kg.c(new a(null, zB ? h9.a(Y(), "disable_all_data_processing", null, null, null, 14, null) : h9.a(Y(), "enable_all_data_processing", null, null, null, 14, null), zB ? h9.a(Y(), "enabled", null, null, null, 14, null) : h9.a(Y(), X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 249, null), Z1(), l(zB), zB, 0, 16, null);
    }

    @NotNull
    public final List<kg.i> P1() {
        List<InternalPurpose> listE0 = e0();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listE0, 10));
        Iterator<T> it = listE0.iterator();
        while (it.hasNext()) {
            arrayList.add(z((InternalPurpose) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public final List<kg.i> Q1() {
        List<PurposeCategory> children;
        PurposeCategory value = r0().getValue();
        if (value != null && (children = value.getChildren()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
                if (internalPurposeH != null) {
                    arrayList.add(internalPurposeH);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                InternalPurpose internalPurpose = (InternalPurpose) obj;
                boolean zY = y(internalPurpose);
                arrayList2.add(new kg.i(new a(null, h9.a(Y(), "know_more_about_this_purpose", null, null, null, 14, null), null, false, null, 0, null, null, 253, null), internalPurpose, i(internalPurpose), a(internalPurpose, zY), zY, 0, 32, null));
            }
            List<kg.i> listDistinct = kotlin.collections.b0.distinct(arrayList2);
            if (listDistinct != null) {
                return listDistinct;
            }
        }
        return kotlin.collections.b0.emptyList();
    }

    @NotNull
    public final String R1() {
        return h9.a(Y(), "legitimate_interest", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String S1() {
        return h9.a(Y(), "purpose_legal_description", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @Override // io.didomi.sdk.tc
    @NotNull
    public String T() {
        return h9.a(Y(), "essential_purpose_label", null, null, null, 14, null);
    }

    @NotNull
    public final List<kg> T1() {
        int size;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kg.h(0, 1, null));
        arrayList.add(new kg.l(J1(), 0, 2, null));
        String string = he.p(f0()).toString();
        if (!kotlin.text.j.isBlank(string)) {
            arrayList.add(new kg.e(string, 0, 2, null));
        }
        List<kg.d> listG1 = G1();
        List<kg.i> listP1 = P1();
        if (V() && o0.g(F())) {
            arrayList.add(new kg.k(a2(), 0, 2, null));
            size = arrayList.size();
            arrayList.add(O1());
        } else {
            size = (listG1.isEmpty() && listP1.isEmpty()) ? 0 : arrayList.size() + 1;
        }
        if (!listG1.isEmpty()) {
            arrayList.add(new kg.k(E1(), 0, 2, null));
            arrayList.addAll(listG1);
        }
        if (!listP1.isEmpty()) {
            arrayList.add(new kg.k(Y1(), 0, 2, null));
            arrayList.addAll(listP1);
        }
        if (r1()) {
            arrayList.add(new kg.f(0, 1, null));
            arrayList.add(new kg.a(B1(), 0, 2, null));
            arrayList.add(new kg.k(C1(), 0, 2, null));
            List<w1> listC0 = C0();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listC0, 10));
            int i10 = 0;
            for (Object obj : listC0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                w1 w1Var = (w1) obj;
                String string2 = kotlin.text.j.trim(w1Var.getName()).toString();
                arrayList2.add(new kg.b(new a(string2, u(), null, false, null, 0, null, null, 252, null), string2, i10, w1Var, 0, 16, null));
                i10 = i11;
            }
            arrayList.addAll(arrayList2);
        }
        if (t1()) {
            arrayList.add(new kg.f(0, 1, null));
            arrayList.add(new kg.k(h9.a(Y(), "section_title_on_storage", ie.f66102b, null, null, 12, null), 0, 2, null));
            arrayList.add(new kg.j(new a(h9.a(Y(), "sdk_storage_disclosure_title", null, null, null, 14, null), h9.a(Y(), "sdk_storage_disclosure_accessibility", null, null, null, 14, null), null, false, null, 0, null, null, 252, null), h9.a(Y(), "sdk_storage_disclosure_title", null, null, null, 14, null), 0, 4, null));
            arrayList.add(new kg.f(0, 1, null));
        }
        arrayList.add(new kg.g(0, 1, null));
        if (this.V == 0 && size >= 0) {
            this.V = size;
        }
        return arrayList;
    }

    @NotNull
    public final List<kg> U1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kg.h(0, 1, null));
        PurposeCategory value = r0().getValue();
        if (value == null) {
            return arrayList;
        }
        Intrinsics.checkNotNull(value);
        arrayList.add(new kg.l(e(value), 0, 2, null));
        String strD = d(value);
        if (!kotlin.text.j.isBlank(strD)) {
            arrayList.add(new kg.e(strD, 0, 2, null));
        }
        List<kg.i> listQ1 = Q1();
        if (!listQ1.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listQ1, 10));
            Iterator<T> it = listQ1.iterator();
            while (it.hasNext()) {
                arrayList2.add(((kg.i) it.next()).d());
            }
            if (c(arrayList2)) {
                arrayList.add(new kg.k(a2(), 0, 2, null));
                if (this.W == 0) {
                    this.W = arrayList.size();
                }
                arrayList.add(F1());
            }
            arrayList.add(new kg.k(Y1(), 0, 2, null));
            if (this.W == 0) {
                this.W = arrayList.size();
            }
            arrayList.addAll(listQ1);
        }
        arrayList.add(new kg.g(0, 1, null));
        return arrayList;
    }

    @NotNull
    public final a V1() {
        return new a(h9.a(Y(), "read_more", (ie) null, (Map) null, 6, (Object) null), h9.a(Y(), "read_more", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String W1() {
        return h9.a(Y(), "read_more", (ie) null, (Map) null, 6, (Object) null);
    }

    @Override // io.didomi.sdk.tc
    @NotNull
    public String X() {
        return h9.a(Y(), "purpose_illustration_explanation", ie.f66102b, null, null, 12, null);
    }

    @NotNull
    public final String X1() {
        return h9.a(Y(), "settings", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final String Y1() {
        return h9.a(Y(), "section_title_on_purposes", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final String Z1() {
        return h9.a(Y(), F().b().f().b().b(), "bulk_action_on_purposes", (ie) null, 4, (Object) null);
    }

    @NotNull
    public final String a2() {
        return h9.a(Y(), "bulk_action_section_title", ie.f66102b, (Map) null, 4, (Object) null);
    }

    public final void b(int i10) {
        this.U = i10;
    }

    @NotNull
    public final List<cg> b2() {
        InternalPurpose value = t0().getValue();
        if (value == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cg.d(0, 1, null));
        arrayList.add(new cg.g(i(value), 0, 2, null));
        String strG = g(value);
        if (!kotlin.text.j.isBlank(strG)) {
            arrayList.add(new cg.b(strG, 0, 2, null));
        }
        if (c2()) {
            arrayList.add(new cg.a(V1(), W1(), 0, 4, null));
            int size = this.X;
            if (size <= 0) {
                size = arrayList.size() - 1;
            }
            this.X = size;
        }
        if (value.isConsentNotEssential() || value.isLegitimateInterestNotEssential()) {
            arrayList.add(new cg.e(X1(), 0, 2, null));
        }
        if (value.isConsentNotEssential()) {
            arrayList.add(a(this, false, 1, null));
            int size2 = this.X;
            if (size2 <= 0) {
                size2 = arrayList.size() - 1;
            }
            this.X = size2;
        }
        if (!T0() && value.isLegitimateInterestNotEssential()) {
            arrayList.add(b(this, false, 1, null));
            int size3 = this.X;
            if (size3 <= 0) {
                size3 = arrayList.size() - 1;
            }
            this.X = size3;
        }
        arrayList.add(new cg.c(0, 1, null));
        return arrayList;
    }

    public final void c(int i10) {
        this.X = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c2() {
        /*
            r4 = this;
            androidx.lifecycle.MutableLiveData r0 = r4.t0()
            java.lang.Object r0 = r0.getValue()
            io.didomi.sdk.models.InternalPurpose r0 = (io.didomi.sdk.models.InternalPurpose) r0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2e
            java.lang.String r3 = r0.getDescriptionLegal()
            if (r3 == 0) goto L1a
            boolean r3 = kotlin.text.j.isBlank(r3)
            r3 = r3 ^ r2
            goto L1b
        L1a:
            r3 = r1
        L1b:
            if (r3 != 0) goto L2c
            java.util.List r0 = r0.getIllustrations()
            if (r0 == 0) goto L29
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto L2e
        L2c:
            r0 = r2
            goto L2f
        L2e:
            r0 = r1
        L2f:
            if (r0 != 0) goto L39
            boolean r0 = r4.d2()
            if (r0 == 0) goto L38
            goto L39
        L38:
            return r1
        L39:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.mh.c2():boolean");
    }

    public final void d(int i10) {
        this.V = i10;
    }

    public final void e(int i10) {
        this.W = i10;
    }

    public final boolean e2() {
        if (this.U >= C0().size() - 1) {
            return false;
        }
        this.V++;
        this.U++;
        return true;
    }

    @NotNull
    public final cg.f f(boolean z10) {
        String strX;
        boolean zO = o(t0().getValue());
        String strL = l(zO);
        a aVarK = k(zO);
        String strR1 = R1();
        InternalPurpose value = t0().getValue();
        if (value == null || (strX = x(value)) == null) {
            strX = "";
        }
        return new cg.f(aVarK, zO, strR1, strX, strL, false, z10 ? strL : null, 0, 128, null);
    }

    public final boolean f2() {
        int i10 = this.U;
        if (i10 <= 0) {
            return false;
        }
        this.U = i10 - 1;
        this.V--;
        return true;
    }

    public final void g(boolean z10) {
        if (z10) {
            A1();
        } else {
            z1();
        }
        f1();
    }

    public final void g2() {
        a(new PreferencesClickViewPurposesEvent());
    }

    public final void h(boolean z10) {
        InternalPurpose value = t0().getValue();
        if (value == null) {
            return;
        }
        if (z10) {
            L0().c(value);
            b(DidomiToggle.State.ENABLED);
        } else {
            L0().a(value);
            b(DidomiToggle.State.DISABLED);
        }
        f1();
    }

    public final void i(boolean z10) {
        InternalPurpose value = t0().getValue();
        if (value == null) {
            return;
        }
        if (z10) {
            c(value);
            c(DidomiToggle.State.ENABLED);
        } else {
            a(value);
            c(DidomiToggle.State.DISABLED);
        }
        f1();
    }

    @NotNull
    public final a j(boolean z10) {
        return new a(null, z10 ? h9.a(Y(), "disable_consent_action", null, b0(), null, 10, null) : h9.a(Y(), "enable_consent_action", null, b0(), null, 10, null), null, false, null, 0, null, null, 253, null);
    }

    @Override // io.didomi.sdk.tc
    public void j1() {
        super.j1();
        this.X = 0;
    }

    @NotNull
    public final a k(boolean z10) {
        return new a(null, z10 ? h9.a(Y(), "disable_li_action", null, b0(), null, 10, null) : h9.a(Y(), "enable_li_action", null, b0(), null, 10, null), null, false, null, 0, null, null, 253, null);
    }

    @NotNull
    public final String l(boolean z10) {
        return z10 ? h9.a(Y(), "purposes_on", (ie) null, (Map) null, 6, (Object) null) : h9.a(Y(), "purposes_off", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final kg.d n(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        boolean z10 = f(category) == DidomiToggle.State.ENABLED;
        return new kg.d(new a(null, h9.a(Y(), "know_more_about_this_purpose", null, null, null, 14, null), null, false, null, 0, null, null, 253, null), category, e(category), b(category, z10), k(category), z10, 0, 64, null);
    }

    @Nullable
    public final String w(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (P0()) {
            return a(xl.a(M0(), purpose).size());
        }
        return null;
    }

    @Nullable
    public final String x(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (P0()) {
            return a(xl.b(M0(), purpose).size());
        }
        return null;
    }

    @Override // io.didomi.sdk.tc
    protected void x1() {
        for (InternalVendor internalVendor : kotlin.collections.s0.minus(kotlin.collections.s0.minus((Set) j0(), (Iterable) L0().g()), (Iterable) L0().c())) {
            if (b(internalVendor)) {
                L0().c(internalVendor);
            } else {
                L0().a(internalVendor);
            }
        }
        for (InternalVendor internalVendor2 : kotlin.collections.s0.minus(kotlin.collections.s0.minus((Set) k0(), (Iterable) L0().i()), (Iterable) L0().e())) {
            if (a(internalVendor2)) {
                L0().d(internalVendor2);
            } else {
                L0().b(internalVendor2);
            }
        }
    }

    public final boolean y(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (x8.a(Q(), purpose)) {
            return true;
        }
        return v(purpose) && x8.a(P(), purpose);
    }

    @Override // io.didomi.sdk.tc
    public void y1() {
        L0().a(G());
        L0().b(i0());
        super.y1();
    }

    @NotNull
    public final kg.i z(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        boolean zY = y(purpose);
        return new kg.i(new a(null, h9.a(Y(), "know_more_about_this_purpose", null, null, null, 14, null), null, false, null, 0, null, null, 253, null), purpose, i(purpose), a(purpose, zY), zY, 0, 32, null);
    }

    public static /* synthetic */ cg.f b(mh mhVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return mhVar.f(z10);
    }

    @Override // io.didomi.sdk.tc
    protected void a(@NotNull List<InternalPurpose> purposes, @NotNull List<PurposeCategory> categories) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Collections.sort(purposes, new hb(categories));
    }

    @NotNull
    public final cg.f e(boolean z10) {
        String strW;
        boolean z11 = v0().getValue() == DidomiToggle.State.ENABLED;
        String strL = l(z11);
        a aVarJ = j(z11);
        String strH = H();
        InternalPurpose value = t0().getValue();
        if (value == null || (strW = w(value)) == null) {
            strW = "";
        }
        return new cg.f(aVarJ, z11, strH, strW, strL, true, z10 ? strL : null, 0, 128, null);
    }

    private final String a(InternalPurpose internalPurpose, boolean z10) {
        if (internalPurpose.isEssential()) {
            return T();
        }
        if (!internalPurpose.isConsent() && !internalPurpose.isLegitimateInterestOnly()) {
            return h9.a(Y(), "purposes_off", (ie) null, (Map) null, 6, (Object) null);
        }
        if (z10) {
            return h9.a(Y(), "purposes_on", (ie) null, (Map) null, 6, (Object) null);
        }
        return h9.a(Y(), "purposes_off", (ie) null, (Map) null, 6, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean b(io.didomi.sdk.models.InternalVendor r5) {
        /*
            r4 = this;
            java.util.List r0 = r5.getPurposeIds()
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            if (r1 == 0) goto L10
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L10
            goto L2b
        L10:
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            io.didomi.sdk.al r3 = r4.L0()
            boolean r1 = io.didomi.sdk.bl.a(r3, r1)
            if (r1 == 0) goto L14
            goto L62
        L2b:
            java.util.List r5 = r5.getSpecialFeatureIds()
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L3a
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L3a
            goto L63
        L3a:
            java.util.Iterator r5 = r5.iterator()
        L3e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            io.didomi.sdk.wl r1 = r4.M0()
            io.didomi.sdk.models.InternalPurpose r0 = r1.e(r0)
            if (r0 == 0) goto L3e
            io.didomi.sdk.al r1 = r4.L0()
            java.lang.String r0 = r0.getId()
            boolean r0 = io.didomi.sdk.bl.b(r1, r0)
            if (r0 != r2) goto L3e
        L62:
            return r2
        L63:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.mh.b(io.didomi.sdk.models.InternalVendor):boolean");
    }

    private final String b(PurposeCategory purposeCategory, boolean z10) {
        if (k(purposeCategory)) {
            return T();
        }
        if (z10) {
            return h9.a(Y(), "purposes_on", (ie) null, (Map) null, 6, (Object) null);
        }
        return h9.a(Y(), "purposes_off", (ie) null, (Map) null, 6, (Object) null);
    }
}
