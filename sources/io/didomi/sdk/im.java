package io.didomi.sdk;

import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ironsource.X1;
import io.didomi.sdk.Vendor;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.events.PreferencesClickAgreeToAllVendorsEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllVendorsEvent;
import io.didomi.sdk.events.PreferencesClickVendorAgreeEvent;
import io.didomi.sdk.events.PreferencesClickVendorDisagreeEvent;
import io.didomi.sdk.models.DataCategory;
import io.didomi.sdk.models.DeviceStorageDisclosure;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.SpecialPurpose;
import io.didomi.sdk.n;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.vl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.ranges.CharRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class im extends ViewModel {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final a f66174w = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.b f66175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final n0 f66176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final d7 f66177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final h9 f66178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final ok f66179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final al f66180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final wl f66181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final p9 f66182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f66183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f66185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<InternalVendor> f66192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<DidomiToggle.State> f66193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<DidomiToggle.State> f66194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f66195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66196v;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66197a;

        static {
            int[] iArr = new int[DidomiToggle.State.values().length];
            try {
                iArr[DidomiToggle.State.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DidomiToggle.State.ENABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DidomiToggle.State.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f66197a = iArr;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<InternalVendor> invoke() {
            return y8.c(kotlin.collections.b0.toList(im.this.f66181g.a(false)));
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
            return Boolean.valueOf(o0.e(im.this.f66176b));
        }
    }

    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return kotlin.comparisons.a.compareValues(((w1) t10).getName(), ((w1) t11).getName());
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.d(im.this.f66176b.b()));
        }
    }

    static final class g extends Lambda implements oc.a {
        g() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.e(im.this.f66176b.b()));
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.vendors.mobile.VendorsViewModel$loadVendorDeviceStorageDisclosures$1", f = "VendorsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66202a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InternalVendor f66204c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(InternalVendor internalVendor, jc.c<? super h> cVar) {
            super(2, cVar);
            this.f66204c = internalVendor;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return im.this.new h(this.f66204c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f66202a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            im.this.f66176b.a(this.f66204c);
            im.this.M().postValue(Boxing.boxBoolean(true));
            return kotlin.m.f77947a;
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.f.a invoke() {
            return im.this.f66176b.b().f().b();
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z10;
            List<InternalVendor> listL = im.this.l();
            im imVar = im.this;
            if ((listL instanceof Collection) && listL.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it = listL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (imVar.I((InternalVendor) it.next())) {
                        z10 = true;
                        if (im.this.l().size() <= 1) {
                            break;
                        }
                    }
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(im.this.f66176b.b().a().m());
        }
    }

    static final class l extends Lambda implements oc.a {
        l() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z10;
            if (im.this.l().isEmpty()) {
                z10 = false;
                break;
            }
            List<InternalVendor> listL = im.this.l();
            if (!(listL instanceof Collection) || !listL.isEmpty()) {
                Iterator<T> it = listL.iterator();
                while (it.hasNext()) {
                    if (!y8.g((InternalVendor) it.next())) {
                        z10 = false;
                        break;
                    }
                }
            }
            z10 = true;
            return Boolean.valueOf(z10);
        }
    }

    public im(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull h9 languagesHelper, @NotNull ok themeProvider, @NotNull al userChoicesInfoProvider, @NotNull wl vendorRepository, @NotNull p9 logoProvider, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f66175a = apiEventsRepository;
        this.f66176b = configurationRepository;
        this.f66177c = eventsRepository;
        this.f66178d = languagesHelper;
        this.f66179e = themeProvider;
        this.f66180f = userChoicesInfoProvider;
        this.f66181g = vendorRepository;
        this.f66182h = logoProvider;
        this.f66183i = coroutineDispatcher;
        this.f66184j = kotlin.g.lazy(new f());
        this.f66186l = kotlin.g.lazy(new c());
        this.f66187m = kotlin.g.lazy(new j());
        this.f66188n = kotlin.g.lazy(new d());
        this.f66189o = kotlin.g.lazy(new l());
        this.f66190p = kotlin.g.lazy(new i());
        this.f66191q = kotlin.g.lazy(new g());
        this.f66192r = new MutableLiveData<>();
        this.f66193s = new MutableLiveData<>();
        this.f66194t = new MutableLiveData<>();
        this.f66195u = new MutableLiveData<>();
        this.f66196v = kotlin.g.lazy(new k());
    }

    private final String A() {
        return h9.a(this.f66178d, "vendor_iab_transparency_button_title", null, null, null, 14, null);
    }

    private final n.f.a G() {
        return (n.f.a) this.f66190p.getValue();
    }

    private final boolean K(InternalVendor internalVendor) {
        boolean zF = F(internalVendor);
        boolean zG = G(internalVendor);
        boolean zContains = this.f66180f.g().contains(internalVendor);
        boolean z10 = (this.f66180f.e().contains(internalVendor) && zG) ? false : true;
        return ((zContains || !zF) && z10) || (R() && z10);
    }

    private final boolean R() {
        return ((Boolean) this.f66189o.getValue()).booleanValue();
    }

    private final boolean b0() {
        return ((Boolean) this.f66184j.getValue()).booleanValue();
    }

    private final List<String> c() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f66178d, "reset_consent_action", null, F(), null, 10, null), h9.a(this.f66178d, "disable_consent_action", null, F(), null, 10, null), h9.a(this.f66178d, "enable_consent_action", null, F(), null, 10, null)});
    }

    private final List<String> d() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f66178d, "enable_li_action", null, F(), null, 10, null), h9.a(this.f66178d, "disable_li_action", null, F(), null, 10, null), h9.a(this.f66178d, "enable_li_action", null, F(), null, 10, null)});
    }

    private final String e() {
        return h9.a(this.f66178d, "open_partner_details", null, null, null, 14, null);
    }

    private final List<String> f() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f66178d, "reset_all_partners", null, null, null, 14, null), h9.a(this.f66178d, "disable_all_partners", null, null, null, 14, null), h9.a(this.f66178d, "enable_all_partners", null, null, null, 14, null)});
    }

    private final List<String> g() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f66178d, "reset_this_partner", null, null, null, 14, null), h9.a(this.f66178d, "disable_this_partner", null, null, null, 14, null), h9.a(this.f66178d, "enable_this_partner", null, null, null, 14, null)});
    }

    private final List<String> h() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f66178d, X1.f36027e, null, null, null, 14, null), h9.a(this.f66178d, "enabled", null, null, null, 14, null), h9.a(this.f66178d, "unspecified", null, null, null, 14, null)});
    }

    private final boolean o() {
        return ((Boolean) this.f66188n.getValue()).booleanValue();
    }

    private final String u() {
        return h9.a(this.f66178d, "device_storage_link", null, null, null, 14, null);
    }

    public final void B(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f66183i), null, null, new h(vendor, null), 3, null);
    }

    public final boolean C() {
        return this.f66185k;
    }

    @NotNull
    public final String D() {
        return h9.a(this.f66178d, "data_processing_based_legitimate_interest", null, null, null, 14, null);
    }

    @NotNull
    public final p9 E() {
        return this.f66182h;
    }

    @NotNull
    protected final Map<String, String> F() {
        InternalVendor value = this.f66192r.getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return kotlin.collections.o0.mapOf(TuplesKt.to("{targetName}", name));
    }

    @NotNull
    public final io.didomi.sdk.a H() {
        return new io.didomi.sdk.a(I(), h9.a(this.f66178d, "save_vendor_and_back_to_purpose", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String I() {
        return h9.a(this.f66178d, G().g(), "save_11a80ec3", (ie) null, 4, (Object) null);
    }

    @NotNull
    public final MutableLiveData<InternalVendor> J() {
        return this.f66192r;
    }

    @NotNull
    public final MutableLiveData<DidomiToggle.State> L() {
        return this.f66193s;
    }

    @NotNull
    public final MutableLiveData<Boolean> M() {
        return this.f66195u;
    }

    @NotNull
    public io.didomi.sdk.a N() {
        DidomiToggle.State value = this.f66194t.getValue();
        if (value == null) {
            value = DidomiToggle.State.ENABLED;
        }
        Intrinsics.checkNotNull(value);
        DidomiToggle.State state = value == DidomiToggle.State.ENABLED ? value : DidomiToggle.State.UNKNOWN;
        String strD = D();
        InternalVendor value2 = this.f66192r.getValue();
        String name = value2 != null ? value2.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strD + ", " + name, d().get(state.ordinal()), h().get(value.ordinal()), false, null, 0, null, null, 248, null);
    }

    @NotNull
    public final MutableLiveData<DidomiToggle.State> O() {
        return this.f66194t;
    }

    public final boolean P() {
        return ((Boolean) this.f66187m.getValue()).booleanValue();
    }

    public final boolean Q() {
        return ((Boolean) this.f66196v.getValue()).booleanValue();
    }

    @NotNull
    public final SpannableString S() {
        SpannableString spannableString = new SpannableString(A() + "[§]");
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        return spannableString;
    }

    @NotNull
    public final SpannableString T() {
        SpannableString spannableString = new SpannableString(Y() + "[§]");
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        return spannableString;
    }

    @NotNull
    public final io.didomi.sdk.a U() {
        return new io.didomi.sdk.a(V(), h9.a(this.f66178d, "access_user_information", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String V() {
        return h9.a(this.f66178d, "user_information_title", null, null, null, 14, null);
    }

    @Nullable
    public final vl.a W() {
        if (!P()) {
            return null;
        }
        String strK = k();
        boolean z10 = Build.VERSION.SDK_INT >= 30;
        return new vl.a(strK, z10 ? strK : null, f(), h(), z10 ? null : strK, !R(), n(), 0, 128, null);
    }

    @NotNull
    public final List<vl> X() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vl.b(y(), x(), U(), V(), 0, 16, null));
        if (P()) {
            vl.a aVarW = W();
            Intrinsics.checkNotNull(aVarW, "null cannot be cast to non-null type io.didomi.sdk.vendors.mobile.model.VendorItem.Bulk");
            arrayList.add(aVarW);
        }
        arrayList.addAll(j());
        return arrayList;
    }

    @NotNull
    protected final String Y() {
        return h9.a(this.f66178d, "legitimate_interest", null, null, null, 14, null);
    }

    @NotNull
    public final String Z() {
        return h9.a(this.f66178d, "link_privacy_policy", null, null, null, 14, null);
    }

    public final boolean a0() {
        return Intrinsics.areEqual(this.f66195u.getValue(), Boolean.TRUE);
    }

    public final boolean c0() {
        return ((Boolean) this.f66191q.getValue()).booleanValue();
    }

    public final void d0() {
        this.f66175a.n();
    }

    public final void e0() {
        this.f66175a.m();
    }

    @NotNull
    public final String i() {
        return h9.a(this.f66178d, "additional_data_processing", null, null, null, 14, null);
    }

    @NotNull
    public final Spanned j(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        String strU = u();
        String deviceStorageDisclosureUrl = vendor.getDeviceStorageDisclosureUrl();
        if (deviceStorageDisclosureUrl == null) {
            deviceStorageDisclosureUrl = "";
        }
        return he.b(strU, deviceStorageDisclosureUrl);
    }

    @NotNull
    public final String k() {
        return h9.a(this.f66178d, "all_partners", null, null, null, 14, null) + " (" + l().size() + ")";
    }

    @NotNull
    public final List<InternalVendor> l() {
        return (List) this.f66186l.getValue();
    }

    @NotNull
    public final String m() {
        return ta.f67811a.a(this.f66176b, this.f66178d);
    }

    @NotNull
    public final DidomiToggle.State n() {
        return b() ? DidomiToggle.State.ENABLED : a() ? DidomiToggle.State.DISABLED : DidomiToggle.State.UNKNOWN;
    }

    @NotNull
    public final io.didomi.sdk.a p() {
        return new io.didomi.sdk.a(h9.a(this.f66178d, "close", null, null, null, 14, null), h9.a(this.f66178d, "go_back_to_purposes_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final io.didomi.sdk.a q() {
        return new io.didomi.sdk.a(h9.a(this.f66178d, "close", null, null, null, 14, null), h9.a(this.f66178d, "go_back_to_partners_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String r() {
        return h9.a(this.f66178d, "data_processing_based_consent", null, null, null, 14, null);
    }

    @NotNull
    public final String s() {
        return h9.a(this.f66178d, "device_storage", null, null, null, 14, null);
    }

    @NotNull
    protected final String t() {
        return h9.a(this.f66178d, "categories_of_data", null, null, null, 14, null);
    }

    @NotNull
    public final String v() {
        return h9.a(this.f66178d, "required_data_processing", null, null, null, 14, null);
    }

    @Nullable
    public final Spanned w() {
        Map<String, String> mapI = G().i();
        if (mapI != null) {
            return he.n(h9.a(this.f66178d, mapI, null, 2, null));
        }
        return null;
    }

    @Nullable
    public final Spanned x() {
        Map<String, String> mapK = G().k();
        if (mapK != null) {
            return he.p(h9.a(this.f66178d, mapK, null, 2, null));
        }
        return null;
    }

    @NotNull
    public final String y() {
        return h9.a(this.f66178d, "select_partners", null, null, null, 14, null);
    }

    @NotNull
    public final String z() {
        return h9.a(this.f66178d, "link_iab_tcf_website", null, null, null, 14, null);
    }

    private final boolean J(InternalVendor internalVendor) {
        boolean zF = F(internalVendor);
        boolean zG = G(internalVendor);
        return (this.f66180f.c().contains(internalVendor) || !zF) && (this.f66180f.e().contains(internalVendor) || !zG);
    }

    private final void L(InternalVendor internalVendor) {
        this.f66180f.e(internalVendor);
    }

    private final List<vl> j() {
        List<String> listG = g();
        List<String> listH = h();
        String strE = o() ? e() : null;
        List<InternalVendor> listL = l();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listL, 10));
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            List<String> list = listG;
            List<String> list2 = listG;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new vl.e((InternalVendor) it.next(), strE, list, listH, P(), R(), o(), null, 0, RendererCapabilities.MODE_SUPPORT_MASK, null));
            arrayList = arrayList2;
            listG = list2;
        }
        ArrayList arrayList3 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList3.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList3.get(i11);
            i11++;
            Character chFirstOrNull = kotlin.text.j.firstOrNull(((vl.e) obj).j().getName());
            Character chValueOf = chFirstOrNull != null ? Character.valueOf(Character.toUpperCase(chFirstOrNull.charValue())) : null;
            Character chValueOf2 = Character.valueOf((chValueOf != null && new CharRange('A', 'Z').contains(chValueOf.charValue())) ? chValueOf.charValue() : '#');
            Object arrayList4 = linkedHashMap.get(chValueOf2);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(chValueOf2, arrayList4);
            }
            ((List) arrayList4).add(obj);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            kotlin.collections.b0.addAll(arrayList5, kotlin.collections.b0.plus((Collection) kotlin.collections.b0.listOf(new vl.c(((Character) entry.getKey()).charValue(), 0, 2, null)), (Iterable) entry.getValue()));
        }
        int size2 = arrayList5.size();
        int i12 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList5.get(i10);
            i10++;
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            ((vl.d) obj2).a(i12);
            i12 = i13;
        }
        return arrayList5;
    }

    private final String s(InternalVendor internalVendor) {
        if (!y(internalVendor)) {
            return he.k(internalVendor.getName());
        }
        r rVar = r.f77944a;
        String str = String.format("%s, %s", Arrays.copyOf(new Object[]{he.k(internalVendor.getName()), "IAB TCF"}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final boolean z(InternalVendor internalVendor) {
        return b0() && internalVendor.isIabVendor() && internalVendor.getHasLegIntClaim();
    }

    public final void A(@NotNull InternalVendor selectedVendor) {
        Intrinsics.checkNotNullParameter(selectedVendor, "selectedVendor");
        this.f66185k = true;
        c(this.f66180f.e().contains(selectedVendor) ? DidomiToggle.State.DISABLED : DidomiToggle.State.ENABLED);
        b(this.f66180f.c().contains(selectedVendor) ? DidomiToggle.State.DISABLED : this.f66180f.g().contains(selectedVendor) ? DidomiToggle.State.ENABLED : DidomiToggle.State.UNKNOWN);
        this.f66185k = false;
    }

    @NotNull
    public final String B() {
        return "https://iabeurope.eu/iab-europe-transparency-consent-framework-policies/";
    }

    public void C(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this.f66192r.setValue(vendor);
        this.f66195u.setValue(Boolean.valueOf(vendor.isDeviceStorageDisclosureComplete()));
    }

    public final boolean D(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        String deviceStorageDisclosureUrl = vendor.getDeviceStorageDisclosureUrl();
        return he.e(deviceStorageDisclosureUrl) && !he.f(deviceStorageDisclosureUrl);
    }

    public final boolean E(@NotNull InternalVendor vendor) {
        List<DeviceStorageDisclosure> disclosuresList;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        DeviceStorageDisclosures deviceStorageDisclosures = vendor.getDeviceStorageDisclosures();
        return (deviceStorageDisclosures == null || (disclosuresList = deviceStorageDisclosures.getDisclosuresList()) == null || !(disclosuresList.isEmpty() ^ true)) ? false : true;
    }

    public final boolean F(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return !vendor.getPurposeIds().isEmpty();
    }

    public final boolean G(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return !vendor.getLegIntPurposeIds().isEmpty();
    }

    public final void a(boolean z10) {
        this.f66185k = z10;
    }

    public final void b(@NotNull DidomiToggle.State selectedVendorConsentState) {
        Intrinsics.checkNotNullParameter(selectedVendorConsentState, "selectedVendorConsentState");
        this.f66193s.setValue(selectedVendorConsentState);
    }

    @Nullable
    public final Pair<String, List<z1>> e(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Set<w1> setC = this.f66181g.c(vendor);
        if (setC.isEmpty()) {
            return null;
        }
        return new Pair<>(i(), a(setC, vendor.getDataRetention()));
    }

    @Nullable
    public final Pair<String, List<u1>> i(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Set<DataCategory> setA = this.f66181g.a(vendor);
        if (setA.isEmpty()) {
            return null;
        }
        String strT = t();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(setA, 10));
        for (DataCategory dataCategory : setA) {
            arrayList.add(new u1(dataCategory.getName(), kotlin.text.j.trim(dataCategory.getDescription()).toString()));
        }
        return new Pair<>(strT, arrayList);
    }

    @Nullable
    public final Pair<String, List<z1>> k(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Set<InternalPurpose> setB = this.f66181g.b(vendor);
        if (setB.isEmpty()) {
            return null;
        }
        return new Pair<>(v(), a(setB, vendor.getDataRetention()));
    }

    @Nullable
    public final String l(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Vendor.Url urlA = y8.a(vendor, this.f66178d.e(), this.f66178d.c(), "en");
        if (urlA != null) {
            return urlA.getLegIntClaim();
        }
        return null;
    }

    @NotNull
    public final List<InternalPurpose> m(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        List<String> legIntPurposeIds = vendor.getLegIntPurposeIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = legIntPurposeIds.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeA = a((String) it.next());
            if (internalPurposeA != null) {
                arrayList.add(internalPurposeA);
            }
        }
        return arrayList;
    }

    @NotNull
    public final String o(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return he.a(h9.a(this.f66178d, p(vendor), null, kotlin.collections.o0.mapOf(TuplesKt.to("{name}", vendor.getName())), null, 10, null));
    }

    @NotNull
    public final SpannableString r(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        SpannableString spannableString = new SpannableString(w(vendor) + "[§]");
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        return spannableString;
    }

    @NotNull
    public final vl.e t(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return new vl.e(vendor, o() ? e() : null, g(), h(), P(), R(), o(), u(vendor), 0, 256, null);
    }

    @NotNull
    public final vl.e.b u(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return new vl.e.b(v(vendor), s(vendor), I(vendor) ? x(vendor) : null, (y8.g(vendor) || R()) ? false : true);
    }

    @NotNull
    public final CharSequence v(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        if (!y(vendor)) {
            return he.k(vendor.getName());
        }
        r rVar = r.f77944a;
        String str = String.format("%s \t\t %s", Arrays.copyOf(new Object[]{he.k(vendor.getName()), "IAB TCF"}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length() - 7;
        spannableString.setSpan(new ForegroundColorSpan(this.f66179e.r()), length, spannableString.length(), 18);
        spannableString.setSpan(new StyleSpan(1), length, spannableString.length(), 18);
        return spannableString;
    }

    public final boolean y(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return b0() && vendor.isIabVendor();
    }

    public final void a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f66177c.c(event);
    }

    public final boolean b() {
        List<InternalVendor> listL = l();
        if ((listL instanceof Collection) && listL.isEmpty()) {
            return true;
        }
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            if (!K((InternalVendor) it.next())) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final String w(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return h9.a(this.f66178d, "vendor_privacy_policy_button_title", null, kotlin.collections.o0.mapOf(TuplesKt.to("{vendorName}", vendor.getName())), null, 10, null);
    }

    @NotNull
    public final DidomiToggle.State x(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return K(vendor) ? DidomiToggle.State.ENABLED : J(vendor) ? DidomiToggle.State.DISABLED : DidomiToggle.State.UNKNOWN;
    }

    private final InternalPurpose a(String str) {
        return this.f66181g.c(str);
    }

    public final boolean I(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return F(vendor) || G(vendor);
    }

    @Nullable
    public final Pair<String, List<z1>> n(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        List<InternalPurpose> listM = m(vendor);
        if (listM.isEmpty()) {
            return null;
        }
        return new Pair<>(D(), a(listM, vendor.getDataRetention()));
    }

    private final String p(InternalVendor internalVendor) {
        if (z(internalVendor)) {
            return "iab_vendor_disclaimer_li";
        }
        return y(internalVendor) ? "iab_vendor_disclaimer" : "non_iab_vendor_disclaimer";
    }

    public final boolean H(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        return G(vendor) && !F(vendor);
    }

    public final boolean a() {
        List<InternalVendor> listL = l();
        if ((listL instanceof Collection) && listL.isEmpty()) {
            return true;
        }
        Iterator<T> it = listL.iterator();
        while (it.hasNext()) {
            if (!J((InternalVendor) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void c(@NotNull DidomiToggle.State selectedVendorLegIntState) {
        Intrinsics.checkNotNullParameter(selectedVendorLegIntState, "selectedVendorLegIntState");
        this.f66194t.setValue(selectedVendorLegIntState);
    }

    public final void d(@NotNull DidomiToggle.State status) {
        Intrinsics.checkNotNullParameter(status, "status");
        al alVar = this.f66180f;
        alVar.g().clear();
        alVar.c().clear();
        alVar.i().clear();
        alVar.e().clear();
        for (InternalVendor internalVendor : l()) {
            if (F(internalVendor)) {
                if (status == DidomiToggle.State.DISABLED) {
                    alVar.c().add(internalVendor);
                } else if (status == DidomiToggle.State.ENABLED) {
                    alVar.g().add(internalVendor);
                }
            }
            if (G(internalVendor)) {
                if (status == DidomiToggle.State.DISABLED) {
                    alVar.e().add(internalVendor);
                } else {
                    alVar.i().add(internalVendor);
                }
            }
        }
    }

    @Nullable
    public final Pair<String, List<z1>> f(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        List<InternalPurpose> listG = g(vendor);
        if (listG.isEmpty()) {
            return null;
        }
        return new Pair<>(r(), a(listG, vendor.getDataRetention()));
    }

    @NotNull
    public final List<InternalPurpose> g(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        List<String> purposeIds = vendor.getPurposeIds();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = purposeIds.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeA = a((String) it.next());
            if (internalPurposeA != null) {
                arrayList.add(internalPurposeA);
            }
        }
        return arrayList;
    }

    @Nullable
    public final String h(@NotNull InternalVendor vendor) {
        String strB;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Map<String, String> mapMutableMapOf = kotlin.collections.o0.mutableMapOf(TuplesKt.to("{vendorName}", vendor.getName()));
        Long cookieMaxAgeSeconds = vendor.getCookieMaxAgeSeconds();
        String strA = vendor.getUsesNonCookieAccess() ? h9.a(this.f66178d, "other_means_of_storage", (ie) null, (Map) null, 6, (Object) null) : null;
        if (cookieMaxAgeSeconds == null) {
            return strA;
        }
        if (cookieMaxAgeSeconds.longValue() > 0) {
            mapMutableMapOf.put("{humanizedStorageDuration}", d2.f65521a.b(this.f66178d, cookieMaxAgeSeconds.longValue()));
            strB = this.f66178d.b("vendor_storage_duration", ie.f66101a, mapMutableMapOf) + ".";
        } else {
            strB = this.f66178d.b("browsing_session_storage_duration", ie.f66101a, mapMutableMapOf);
        }
        if (strA == null) {
            return strB;
        }
        r rVar = r.f77944a;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{strB, strA}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final String q(@NotNull InternalVendor vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        String privacyPolicyUrl = vendor.getPrivacyPolicyUrl();
        if (privacyPolicyUrl != null && !kotlin.text.j.isBlank(privacyPolicyUrl)) {
            return vendor.getPrivacyPolicyUrl();
        }
        Vendor.Url urlA = y8.a(vendor, this.f66178d.e(), this.f66178d.c(), "en");
        if (urlA != null) {
            return urlA.getPrivacy();
        }
        return null;
    }

    private final void c(InternalVendor internalVendor) {
        this.f66180f.c(internalVendor);
    }

    @NotNull
    public io.didomi.sdk.a K() {
        DidomiToggle.State value = this.f66193s.getValue();
        if (value == null) {
            value = DidomiToggle.State.UNKNOWN;
        }
        int iOrdinal = value.ordinal();
        String strR = r();
        InternalVendor value2 = this.f66192r.getValue();
        String name = value2 != null ? value2.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strR + ", " + name, c().get(iOrdinal), h().get(iOrdinal), false, null, 0, null, null, 248, null);
    }

    private final void b(InternalVendor internalVendor) {
        this.f66180f.b(internalVendor);
    }

    public final void c(@NotNull InternalVendor vendor, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = b.f66197a[state.ordinal()];
        if (i10 == 1) {
            if (F(vendor)) {
                a(vendor);
            }
            if (G(vendor)) {
                b(vendor);
            }
            a(new PreferencesClickVendorDisagreeEvent(vendor.getId()));
            return;
        }
        if (i10 == 2) {
            if (F(vendor)) {
                c(vendor);
            }
            if (G(vendor)) {
                d(vendor);
            }
            a(new PreferencesClickVendorAgreeEvent(vendor.getId()));
            return;
        }
        if (i10 != 3) {
            return;
        }
        boolean zF = F(vendor);
        if (zF) {
            L(vendor);
        }
        if (G(vendor)) {
            d(vendor);
            if (zF) {
                return;
            }
            a(new PreferencesClickVendorAgreeEvent(vendor.getId()));
        }
    }

    public final void b(@NotNull InternalVendor vendor, @NotNull DidomiToggle.State legIntState) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(legIntState, "legIntState");
        int i10 = b.f66197a[legIntState.ordinal()];
        if (i10 == 1) {
            b(vendor);
            a(new PreferencesClickVendorDisagreeEvent(vendor.getId()));
        } else {
            if (i10 != 2) {
                return;
            }
            d(vendor);
            a(new PreferencesClickVendorAgreeEvent(vendor.getId()));
        }
    }

    private final void a(InternalVendor internalVendor) {
        this.f66180f.a(internalVendor);
    }

    public final void a(@NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = b.f66197a[state.ordinal()];
        if (i10 == 1) {
            a(new PreferencesClickDisagreeToAllVendorsEvent());
        } else if (i10 == 2) {
            a(new PreferencesClickAgreeToAllVendorsEvent());
        }
        d0();
    }

    public final void a(@NotNull InternalVendor vendor, @NotNull DidomiToggle.State consentStatus) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
        int i10 = b.f66197a[consentStatus.ordinal()];
        if (i10 == 1) {
            a(vendor);
            a(new PreferencesClickVendorDisagreeEvent(vendor.getId()));
        } else if (i10 == 2) {
            c(vendor);
            a(new PreferencesClickVendorAgreeEvent(vendor.getId()));
        } else {
            if (i10 != 3) {
                return;
            }
            L(vendor);
        }
    }

    private final List<z1> a(Collection<? extends w1> collection, InternalVendor.a aVar) {
        Integer numC;
        String strA;
        z1 z1Var;
        List<w1> listSortedWith = kotlin.collections.b0.sortedWith(collection, new e());
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listSortedWith, 10));
        for (w1 w1Var : listSortedWith) {
            if (aVar == null) {
                z1Var = new z1(kotlin.text.j.trim(w1Var.getName()).toString(), null, null, 6, null);
            } else {
                if (w1Var instanceof InternalPurpose) {
                    Map<String, Integer> mapA = aVar.a();
                    if (mapA == null || (numC = mapA.get(w1Var.getId())) == null) {
                        Map<String, Integer> mapA2 = aVar.a();
                        numC = mapA2 != null ? mapA2.get(w1Var.getIabId()) : null;
                        if (numC == null) {
                            numC = aVar.c();
                        }
                    }
                } else if (w1Var instanceof SpecialPurpose) {
                    Map<String, Integer> mapB = aVar.b();
                    if (mapB == null || (numC = mapB.get(w1Var.getId())) == null) {
                        Map<String, Integer> mapB2 = aVar.b();
                        numC = mapB2 != null ? mapB2.get(w1Var.getIabId()) : null;
                        if (numC == null) {
                            numC = aVar.c();
                        }
                    }
                } else {
                    numC = null;
                }
                if (numC == null) {
                    strA = null;
                } else {
                    strA = numC.intValue() == 1 ? h9.a(this.f66178d, "day_singular", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(numC))), null, 10, null) : h9.a(this.f66178d, "day_plural", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(numC))), null, 10, null);
                }
                z1Var = new z1(kotlin.text.j.trim(w1Var.getName()).toString(), strA, strA != null ? h9.a(this.f66178d, "retention_time", null, null, null, 14, null) : null);
            }
            arrayList.add(z1Var);
        }
        return arrayList;
    }

    private final void d(InternalVendor internalVendor) {
        this.f66180f.d(internalVendor);
    }
}
