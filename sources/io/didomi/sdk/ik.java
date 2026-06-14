package io.didomi.sdk;

import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import com.ironsource.C3411b4;
import com.ironsource.X1;
import io.didomi.sdk.events.PreferencesClickViewVendorsEvent;
import io.didomi.sdk.ij;
import io.didomi.sdk.mi;
import io.didomi.sdk.models.DataCategory;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.uj;
import io.didomi.sdk.vendors.ctv.model.TVDataProcessingLegalType;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ik extends im {

    @NotNull
    private final wl A;

    @NotNull
    private final od B;

    @NotNull
    private final CoroutineDispatcher C;
    private int D;
    private int E;

    @Nullable
    private DataCategory F;

    @NotNull
    private final kotlin.f G;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final n0 f66164x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final h9 f66165y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    private final al f66166z;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66167a;

        static {
            int[] iArr = new int[TVDataProcessingLegalType.values().length];
            try {
                iArr[TVDataProcessingLegalType.CONSENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TVDataProcessingLegalType.LEGINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TVDataProcessingLegalType.ADDITIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TVDataProcessingLegalType.REQUIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66167a = iArr;
        }
    }

    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return kotlin.comparisons.a.compareValues(((w1) t10).getName(), ((w1) t11).getName());
        }
    }

    static final class c extends Lambda implements oc.l {
        c() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull z1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.b() == null) {
                return new SpannableString("• " + it.a());
            }
            SpannableString spannableString = new SpannableString("• " + it.a() + "    " + it.c() + " " + it.b());
            ik ikVar = ik.this;
            int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) spannableString, "    ", 0, false, 6, (Object) null);
            spannableString.setSpan(new RelativeSizeSpan(0.8f), iIndexOf$default, spannableString.length(), 33);
            spannableString.setSpan(new ForegroundColorSpan(ikVar.B.a(R.color.didomi_tv_common_text_with_alpha)), iIndexOf$default, spannableString.length(), 33);
            return spannableString;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.c(ik.this.f66164x.b()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull h9 languagesHelper, @NotNull ok themeProvider, @NotNull al userChoicesInfoProvider, @NotNull wl vendorRepository, @NotNull p9 logoProvider, @NotNull od resourcesHelper, @NotNull CoroutineDispatcher coroutineDispatcher) {
        super(apiEventsRepository, configurationRepository, eventsRepository, languagesHelper, themeProvider, userChoicesInfoProvider, vendorRepository, logoProvider, coroutineDispatcher);
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f66164x = configurationRepository;
        this.f66165y = languagesHelper;
        this.f66166z = userChoicesInfoProvider;
        this.A = vendorRepository;
        this.B = resourcesHelper;
        this.C = coroutineDispatcher;
        this.G = kotlin.g.lazy(new d());
    }

    private final List<mi.a> m0() {
        List<mi.a> listA;
        InternalVendor value = J().getValue();
        return (value == null || (listA = a(this.A.c(value))) == null) ? kotlin.collections.b0.emptyList() : listA;
    }

    private final List<mi.a> n0() {
        List<mi.a> listA;
        InternalVendor value = J().getValue();
        return (value == null || (listA = a(g(value))) == null) ? kotlin.collections.b0.emptyList() : listA;
    }

    private final List<mi.a> o0() {
        List<mi.a> listA;
        InternalVendor value = J().getValue();
        return (value == null || (listA = a(this.A.b(value))) == null) ? kotlin.collections.b0.emptyList() : listA;
    }

    private final List<mi.a> p0() {
        List<mi.a> listA;
        InternalVendor value = J().getValue();
        return (value == null || (listA = a(m(value))) == null) ? kotlin.collections.b0.emptyList() : listA;
    }

    private final String r0() {
        return h9.a(this.f66165y, "tab_menu_description", null, null, null, 14, null);
    }

    private final String s0() {
        return h9.a(this.f66165y, this.f66164x.b().f().b().c(), "bulk_action_on_vendors", (ie) null, 4, (Object) null);
    }

    @Nullable
    public final String A0() {
        InternalVendor value = J().getValue();
        if (value != null) {
            return value.getName();
        }
        return null;
    }

    @NotNull
    public final String B0() {
        return h9.a(this.f66165y, "settings", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @Override // io.didomi.sdk.im
    public void C(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.E = 0;
        super.C(vendor);
    }

    public final boolean C0() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    @NotNull
    public final List<uj.h> D0() {
        List<InternalVendor> listL = l();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listL, 10));
        int i10 = 0;
        for (Object obj : listL) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            arrayList.add(a(i10, (InternalVendor) obj));
            i10 = i11;
        }
        return arrayList;
    }

    @NotNull
    public final uj.a E0() {
        boolean zB = b();
        return new uj.a(new io.didomi.sdk.a(null, zB ? h9.a(this.f66165y, "disable_all_partners", null, null, null, 14, null) : h9.a(this.f66165y, "enable_all_partners", null, null, null, 14, null), zB ? h9.a(this.f66165y, "enabled", null, null, null, 14, null) : h9.a(this.f66165y, X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 249, null), s0(), b(zB), zB, 0, 16, null);
    }

    @NotNull
    public final String F0() {
        return h9.a(this.f66165y, C3411b4.j.f36697b0, (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String G0() {
        return h9.a(this.f66165y, "external_link_description", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{url}", B())), 2, (Object) null);
    }

    @NotNull
    public final String H0() {
        return h9.a(this.f66165y, "vendor_iab_transparency_button_title", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String I0() {
        String strA;
        InternalVendor value = J().getValue();
        if (value != null) {
            String strL = l(value);
            strA = (strL == null || kotlin.text.j.isBlank(strL)) ? "" : h9.a(this.f66165y, "external_link_description", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{url}", strL)), 2, (Object) null);
        } else {
            strA = null;
        }
        return strA == null ? "" : strA;
    }

    @NotNull
    public final String J0() {
        return Y();
    }

    @Override // io.didomi.sdk.im
    @NotNull
    public io.didomi.sdk.a K() {
        boolean z10 = L().getValue() == DidomiToggle.State.ENABLED;
        String strR = r();
        InternalVendor value = J().getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strR + ", " + name, h9.a(this.f66165y, z10 ? "disable_consent_action" : "enable_consent_action", null, F(), null, 10, null), h9.a(this.f66165y, z10 ? "enabled" : X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 248, null);
    }

    @NotNull
    public final String K0() {
        return h9.a(this.f66165y, "legitimate_interest", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final List<uj> L0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uj.d(0, 1, null));
        arrayList.add(new uj.f(T0(), 0, 2, null));
        Spanned spannedX = x();
        String string = spannedX != null ? spannedX.toString() : null;
        if (string == null) {
            string = "";
        }
        if (!kotlin.text.j.isBlank(string)) {
            arrayList.add(new uj.b(string, 0, 2, null));
        }
        arrayList.add(new uj.e(Q0(), 0, 2, null));
        arrayList.add(new uj.g(new io.didomi.sdk.a(R0(), h9.a(this.f66165y, "access_user_information", null, null, null, 14, null), null, false, null, 0, null, null, 252, null), R0(), 0, 4, null));
        int size = arrayList.size() - 1;
        if (P()) {
            arrayList.add(new uj.e(t0(), 0, 2, null));
            arrayList.add(E0());
        }
        arrayList.add(new uj.e(S0(), 0, 2, null));
        arrayList.addAll(D0());
        arrayList.add(new uj.c(0, 1, null));
        if (this.D == 0 && size >= 0) {
            this.D = size;
        }
        return arrayList;
    }

    @NotNull
    public final String M(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        if (!F(vendor) || !G(vendor)) {
            return F(vendor) ? b(this.f66166z.g().contains(vendor)) : G(vendor) ? b(!this.f66166z.e().contains(vendor)) : "";
        }
        boolean zContains = this.f66166z.g().contains(vendor);
        return h9.a(this.f66165y, zContains != (this.f66166z.e().contains(vendor) ^ true) ? "mix_status" : zContains ? "purposes_on" : "purposes_off", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String M0() {
        String strA;
        InternalVendor value = J().getValue();
        if (value != null) {
            String strQ = q(value);
            strA = (strQ == null || kotlin.text.j.isBlank(strQ)) ? "" : h9.a(this.f66165y, "external_link_description", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{url}", strQ)), 2, (Object) null);
        } else {
            strA = null;
        }
        return strA == null ? "" : strA;
    }

    public final boolean N(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        if (this.f66166z.g().contains(vendor)) {
            return true;
        }
        return H(vendor) && !this.f66166z.e().contains(vendor);
    }

    @NotNull
    public final String N0() {
        return h9.a(this.f66165y, "vendor_privacy_policy_screen_title", ie.f66102b, (Map) null, 4, (Object) null);
    }

    public final boolean O(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return !this.A.c(vendor).isEmpty();
    }

    @NotNull
    public final String O0() {
        return h9.a(this.f66165y, "read_more", (ie) null, (Map) null, 6, (Object) null);
    }

    public final boolean P(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return !vendor.getEssentialPurposeIds().isEmpty();
    }

    @NotNull
    public final io.didomi.sdk.a P0() {
        return new io.didomi.sdk.a(T0() + ", " + r0(), h9.a(this.f66165y, "manage_our_partners", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String Q0() {
        return h9.a(this.f66165y, "user_information_title", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final String R0() {
        return h9.a(this.f66165y, "view_user_information", (ie) null, (Map) null, 6, (Object) null);
    }

    @NotNull
    public final String S0() {
        return h9.a(this.f66165y, "our_partners_title", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final String T0() {
        return h9.a(this.f66165y, this.f66164x.b().f().b().e(), "our_partners_title", (ie) null, 4, (Object) null);
    }

    public final void U0() {
        a(new PreferencesClickViewVendorsEvent());
    }

    public final void V0() {
        this.E = 0;
        J().setValue(null);
    }

    public final void c(boolean z10) {
        DidomiToggle.State state = z10 ? DidomiToggle.State.ENABLED : DidomiToggle.State.DISABLED;
        d(state);
        a(state);
    }

    public final void d(int i10) {
        this.E = i10;
    }

    public final void e(int i10) {
        this.D = i10;
    }

    @Nullable
    public final SpannedString f0() {
        Pair<String, List<z1>> pairE;
        List<z1> second;
        InternalVendor value = J().getValue();
        if (value == null || (pairE = e(value)) == null || (second = pairE.getSecond()) == null) {
            return null;
        }
        return b(second);
    }

    @Nullable
    public final SpannedString g0() {
        Pair<String, List<z1>> pairF;
        List<z1> second;
        InternalVendor value = J().getValue();
        if (value == null || (pairF = f(value)) == null || (second = pairF.getSecond()) == null) {
            return null;
        }
        return b(second);
    }

    public final int h0() {
        return this.E;
    }

    @Nullable
    public final SpannedString i0() {
        Pair<String, List<z1>> pairK;
        List<z1> second;
        InternalVendor value = J().getValue();
        if (value == null || (pairK = k(value)) == null || (second = pairK.getSecond()) == null) {
            return null;
        }
        return b(second);
    }

    public final int j0() {
        return this.D;
    }

    @NotNull
    public final String k0() {
        return h9.a(this.f66165y, "purpose_legal_description", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @Nullable
    public final SpannedString l0() {
        Pair<String, List<z1>> pairN;
        List<z1> second;
        InternalVendor value = J().getValue();
        if (value == null || (pairN = n(value)) == null || (second = pairN.getSecond()) == null) {
            return null;
        }
        return b(second);
    }

    @NotNull
    public final Locale q0() {
        return this.f66165y.g();
    }

    @NotNull
    public final String t0() {
        return h9.a(this.f66165y, "bulk_action_section_title", ie.f66102b, (Map) null, 4, (Object) null);
    }

    @NotNull
    public final String u0() {
        String description;
        DataCategory dataCategory = this.F;
        return (dataCategory == null || (description = dataCategory.getDescription()) == null) ? "" : description;
    }

    @NotNull
    public final String v0() {
        String name;
        DataCategory dataCategory = this.F;
        return (dataCategory == null || (name = dataCategory.getName()) == null) ? "" : name;
    }

    @NotNull
    public final io.didomi.sdk.a w0() {
        boolean z10 = L().getValue() == DidomiToggle.State.ENABLED;
        String strR = r();
        InternalVendor value = J().getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strR + ", " + name, h9.a(this.f66165y, "read_more", null, null, null, 14, null), h9.a(this.f66165y, z10 ? "enabled" : X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 248, null);
    }

    @NotNull
    public final List<ij> x0() {
        InternalVendor value = J().getValue();
        if (value == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ij.i(0, 1, null));
        arrayList.add(new ij.l(value.getName(), y(value), 0, 4, null));
        arrayList.add(new ij.g(he.n(o(value)).toString(), 0, 2, null));
        String strQ = q(value);
        if (strQ != null && !kotlin.text.j.isBlank(strQ)) {
            arrayList.add(new ij.a(new io.didomi.sdk.a(null, Z(), null, false, null, 0, null, null, 253, null), w(value), ij.a.EnumC0901a.f66115b, 0, 8, null));
            int size = this.E;
            if (size <= 0) {
                size = arrayList.size() - 1;
            }
            this.E = size;
        }
        String strL = l(value);
        if (strL != null && !kotlin.text.j.isBlank(strL)) {
            arrayList.add(new ij.a(new io.didomi.sdk.a(null, Z(), null, false, null, 0, null, null, 253, null), J0(), ij.a.EnumC0901a.f66116c, 0, 8, null));
            int size2 = this.E;
            if (size2 <= 0) {
                size2 = arrayList.size() - 1;
            }
            this.E = size2;
        }
        if (y(value)) {
            arrayList.add(new ij.a(new io.didomi.sdk.a(null, z(), null, false, null, 0, null, null, 253, null), H0(), ij.a.EnumC0901a.f66114a, 0, 8, null));
            int size3 = this.E;
            if (size3 <= 0) {
                size3 = arrayList.size() - 1;
            }
            this.E = size3;
        }
        if (F(value) || G(value)) {
            arrayList.add(new ij.k(B0(), 0, 2, null));
        }
        if (F(value)) {
            boolean z10 = L().getValue() == DidomiToggle.State.ENABLED;
            arrayList.add(new ij.b(w0(), z10, r(), b(z10), 0, 16, null));
            int size4 = this.E;
            if (size4 <= 0) {
                size4 = arrayList.size() - 1;
            }
            this.E = size4;
        }
        if (G(value)) {
            boolean z11 = O().getValue() != DidomiToggle.State.DISABLED;
            arrayList.add(new ij.j(z0(), z11, D(), b(z11), 0, 16, null));
            int size5 = this.E;
            if (size5 <= 0) {
                size5 = arrayList.size() - 1;
            }
            this.E = size5;
        }
        Set<DataCategory> setA = this.A.a(value);
        if (!setA.isEmpty()) {
            arrayList.add(new ij.k(t(), 0, 2, null));
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setA, 10));
            for (DataCategory dataCategory : setA) {
                arrayList2.add(Boolean.valueOf(arrayList.add(new ij.d(new io.didomi.sdk.a(null, dataCategory.getName(), null, false, null, 0, null, null, 253, null), dataCategory.getName(), dataCategory.getId(), 0, 8, null))));
            }
        }
        if (O(value)) {
            arrayList.add(new ij.a(new io.didomi.sdk.a(null, i(), null, false, null, 0, null, null, 253, null), i(), ij.a.EnumC0901a.f66118e, 0, 8, null));
        }
        if (P(value)) {
            arrayList.add(new ij.a(new io.didomi.sdk.a(null, v(), null, false, null, 0, null, null, 253, null), v(), ij.a.EnumC0901a.f66117d, 0, 8, null));
        }
        if (y8.i(value)) {
            String strH = h(value);
            if (strH == null) {
                strH = "";
            }
            arrayList.add(new ij.c(strH, 0, 2, null));
        }
        arrayList.add(new ij.h(0, 1, null));
        return arrayList;
    }

    public final boolean y0() {
        InternalVendor value = J().getValue();
        return value != null && y(value);
    }

    @NotNull
    public final io.didomi.sdk.a z0() {
        boolean z10 = O().getValue() != DidomiToggle.State.DISABLED;
        String strD = D();
        InternalVendor value = J().getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strD + ", " + name, h9.a(this.f66165y, "read_more", null, null, null, 14, null), h9.a(this.f66165y, z10 ? "enabled" : X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 248, null);
    }

    @NotNull
    public final uj.h a(int i10, @NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        boolean zI = I(vendor);
        return new uj.h(new io.didomi.sdk.a(null, h9.a(this.f66165y, "open_partner_details", null, null, null, 14, null), null, false, null, 0, Integer.valueOf(i10 >= 0 ? i10 : l().indexOf(vendor)), null, 189, null), vendor, zI, vendor.getName(), M(vendor), zI && N(vendor), y(vendor), 0, 128, null);
    }

    @NotNull
    public final List<mi.a> b(@NotNull TVDataProcessingLegalType legalType) {
        Intrinsics.checkNotNullParameter(legalType, "legalType");
        int i10 = a.f66167a[legalType.ordinal()];
        if (i10 == 1) {
            return n0();
        }
        if (i10 == 2) {
            return p0();
        }
        if (i10 == 3) {
            return m0();
        }
        if (i10 == 4) {
            return o0();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void d(boolean z10) {
        if (z10) {
            b(DidomiToggle.State.ENABLED);
        } else {
            b(DidomiToggle.State.DISABLED);
        }
        d0();
    }

    public final void e(boolean z10) {
        if (z10) {
            c(DidomiToggle.State.ENABLED);
        } else {
            c(DidomiToggle.State.DISABLED);
        }
        d0();
    }

    @Override // io.didomi.sdk.im
    @NotNull
    public io.didomi.sdk.a N() {
        boolean z10 = O().getValue() != DidomiToggle.State.DISABLED;
        String strD = D();
        InternalVendor value = J().getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strD + ", " + name, h9.a(this.f66165y, z10 ? "disable_li_action" : "enable_li_action", null, F(), null, 10, null), h9.a(this.f66165y, z10 ? "enabled" : X1.f36027e, null, null, null, 14, null), false, null, 0, null, null, 248, null);
    }

    @NotNull
    public final String c(@NotNull TVDataProcessingLegalType legalType) {
        Intrinsics.checkNotNullParameter(legalType, "legalType");
        int i10 = a.f66167a[legalType.ordinal()];
        if (i10 == 1) {
            String upperCase = r().toUpperCase(this.f66165y.g());
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i10 == 2) {
            String upperCase2 = D().toUpperCase(this.f66165y.g());
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return upperCase2;
        }
        if (i10 == 3) {
            String upperCase3 = i().toUpperCase(this.f66165y.g());
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            return upperCase3;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String upperCase4 = v().toUpperCase(this.f66165y.g());
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    @NotNull
    public final String b(boolean z10) {
        if (z10) {
            return h9.a(this.f66165y, "purposes_on", (ie) null, (Map) null, 6, (Object) null);
        }
        return h9.a(this.f66165y, "purposes_off", (ie) null, (Map) null, 6, (Object) null);
    }

    @Nullable
    public final Bitmap b(int i10) {
        String strL;
        InternalVendor value = J().getValue();
        if (value == null || (strL = l(value)) == null) {
            return null;
        }
        return vc.f68230a.a(strL, i10);
    }

    @Nullable
    public final Bitmap c(int i10) {
        String strQ;
        InternalVendor value = J().getValue();
        if (value == null || (strQ = q(value)) == null) {
            return null;
        }
        return vc.f68230a.a(strQ, i10);
    }

    private final SpannedString b(Collection<z1> collection) {
        return c0.a(collection, "\n", null, null, 0, null, new c(), 30, null);
    }

    public final void b(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.F = this.A.a(id2);
    }

    @NotNull
    public final List<mi> a(@NotNull TVDataProcessingLegalType legalType) {
        Intrinsics.checkNotNullParameter(legalType, "legalType");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mi.c(0, 1, null));
        InternalVendor value = J().getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        arrayList.add(new mi.d(name, c(legalType), y0(), 0, 8, null));
        arrayList.addAll(b(legalType));
        arrayList.add(new mi.b(0, 1, null));
        return kotlin.collections.b0.toList(arrayList);
    }

    @Nullable
    public final Bitmap a(int i10) {
        return vc.f68230a.a(B(), i10);
    }

    private final List<mi.a> a(Collection<? extends w1> collection) {
        List<w1> listSortedWith = kotlin.collections.b0.sortedWith(collection, new b());
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listSortedWith, 10));
        for (w1 w1Var : listSortedWith) {
            arrayList.add(new mi.a(w1Var.getName(), w1Var.getDescriptionLegal(), 0, 4, null));
        }
        return arrayList;
    }
}
