package io.didomi.sdk;

import android.os.Build;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ironsource.C3411b4;
import com.ironsource.X1;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.events.PreferencesClickAgreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickAgreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickCategoryAgreeEvent;
import io.didomi.sdk.events.PreferencesClickCategoryDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllEvent;
import io.didomi.sdk.events.PreferencesClickDisagreeToAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickPurposeAgreeEvent;
import io.didomi.sdk.events.PreferencesClickPurposeDisagreeEvent;
import io.didomi.sdk.events.PreferencesClickResetAllPurposesEvent;
import io.didomi.sdk.events.PreferencesClickSaveChoicesEvent;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.models.UserStatus;
import io.didomi.sdk.n;
import io.didomi.sdk.ob;
import io.didomi.sdk.pb;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class tc extends ViewModel {

    @NotNull
    private final kotlin.f A;
    private boolean B;
    private boolean C;

    @NotNull
    private final kotlin.f D;

    @NotNull
    private final MutableLiveData<DidomiToggle.State> E;

    @NotNull
    private final MutableLiveData<DidomiToggle.State> F;

    @NotNull
    private final MutableLiveData<DidomiToggle.State> G;

    @Nullable
    private m8 H;

    @NotNull
    private final List<PurposeCategory> I;

    @NotNull
    private final List<String> J;

    @NotNull
    private final List<InternalPurpose> K;

    @NotNull
    private final kotlin.f L;

    @NotNull
    private final kotlin.f M;

    @NotNull
    private final kotlin.f N;

    @NotNull
    private final kotlin.f O;

    @NotNull
    private final kotlin.f P;

    @NotNull
    private final kotlin.f Q;

    @NotNull
    private final kotlin.f R;
    private final boolean S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.b f67816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final n0 f67817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final b1 f67818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final g1 f67819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final d7 f67820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final h9 f67821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final al f67822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final ll f67823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final uk f67824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final wl f67825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final p9 f67826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final ba f67827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private List<InternalPurpose> f67834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private List<PurposeCategory> f67835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final Set<InternalPurpose> f67837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final Set<InternalVendor> f67838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<InternalPurpose> f67839x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<PurposeCategory> f67840y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67841z;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f67842a;

        static {
            int[] iArr = new int[DidomiToggle.State.values().length];
            try {
                iArr[DidomiToggle.State.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DidomiToggle.State.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DidomiToggle.State.ENABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f67842a = iArr;
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(tc.this.F().b().f().a());
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(tc.this.F().b().f().d());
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
            return Boolean.valueOf((tc.this.A0() || tc.this.H0()) ? false : true);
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
            return Boolean.valueOf(io.didomi.sdk.o.c(tc.this.F().b()));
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
            return Boolean.valueOf(io.didomi.sdk.o.e(tc.this.F().b()));
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.f.a invoke() {
            return tc.this.F().b().f().b();
        }
    }

    static final class i extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f67849a = new i();

        i() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull PurposeCategory it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(lb.a(it) == PurposeCategory.Type.Purpose);
        }
    }

    static final class j extends Lambda implements oc.l {
        j() {
            super(1);
        }

        @Override // oc.l
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InternalPurpose invoke(@NotNull PurposeCategory it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return tc.this.b(it.getPurposeId());
        }
    }

    static final class k extends Lambda implements oc.l {
        k() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull InternalPurpose it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(tc.this.J.contains(it.getId()));
        }
    }

    static final class l extends Lambda implements oc.a {
        l() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final qc invoke() {
            return tc.this.G0() ? a0.f65145a : tc.this.I0() ? q9.f67366a : l7.f66476a;
        }
    }

    static final class m extends Lambda implements oc.a {
        m() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            n.f fVarF = tc.this.F().b().f();
            return Boolean.valueOf(fVarF.g() && !fVarF.a());
        }
    }

    static final class n extends Lambda implements oc.a {
        n() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(tc.this.F().b().f().e());
        }
    }

    static final class o extends Lambda implements oc.a {
        o() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(tc.this.F().b().f().g());
        }
    }

    static final class p extends Lambda implements oc.a {
        p() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke() {
            return tc.this.K0() ? tc.this.c0().h() : tc.this.c0().g();
        }
    }

    static final class q extends Lambda implements oc.a {
        q() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.j(tc.this.F()));
        }
    }

    static final class r extends Lambda implements oc.a {
        r() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.l(tc.this.F()));
        }
    }

    static final class s extends Lambda implements oc.a {
        s() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.m(tc.this.F()));
        }
    }

    static final class t extends Lambda implements oc.a {
        t() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o0.o(tc.this.F()));
        }
    }

    static final class u extends Lambda implements oc.a {
        u() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            Map<String, String> mapH = tc.this.c0().h();
            return Boolean.valueOf((mapH == null || mapH.isEmpty() || tc.this.H0()) ? false : true);
        }
    }

    public tc(@NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull g1 contextHelper, @NotNull d7 eventsRepository, @NotNull h9 languagesHelper, @NotNull al userChoicesInfoProvider, @NotNull ll userStatusRepository, @NotNull uk uiProvider, @NotNull wl vendorRepository, @NotNull p9 logoProvider, @NotNull ba navigationManager) {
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
        this.f67816a = apiEventsRepository;
        this.f67817b = configurationRepository;
        this.f67818c = consentRepository;
        this.f67819d = contextHelper;
        this.f67820e = eventsRepository;
        this.f67821f = languagesHelper;
        this.f67822g = userChoicesInfoProvider;
        this.f67823h = userStatusRepository;
        this.f67824i = uiProvider;
        this.f67825j = vendorRepository;
        this.f67826k = logoProvider;
        this.f67827l = navigationManager;
        this.f67828m = kotlin.g.lazy(new q());
        this.f67829n = kotlin.g.lazy(new r());
        this.f67830o = kotlin.g.lazy(new s());
        this.f67831p = kotlin.g.lazy(new f());
        this.f67832q = kotlin.g.lazy(new n());
        this.f67833r = kotlin.g.lazy(new d());
        this.f67834s = kotlin.collections.b0.toList(vendorRepository.k());
        this.f67835t = vendorRepository.e();
        this.f67836u = vendorRepository.l();
        this.f67837v = vendorRepository.n();
        this.f67838w = vendorRepository.u();
        this.f67839x = new MutableLiveData<>();
        this.f67840y = new MutableLiveData<>();
        this.f67841z = kotlin.g.lazy(new t());
        this.A = kotlin.g.lazy(new c());
        this.D = kotlin.g.lazy(new g());
        this.E = new MutableLiveData<>();
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        List<PurposeCategory> list = this.f67835t;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PurposeCategory purposeCategory = (PurposeCategory) obj;
            if (lb.a(purposeCategory) != PurposeCategory.Type.Category || !i(purposeCategory).isEmpty()) {
                arrayList.add(obj);
            }
        }
        this.I = arrayList;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            kotlin.collections.b0.addAll(arrayList2, i((PurposeCategory) obj2));
        }
        this.J = kotlin.collections.b0.distinct(arrayList2);
        this.K = kotlin.sequences.i.toList(kotlin.sequences.i.filterNot(kotlin.sequences.i.distinct(kotlin.sequences.i.plus(kotlin.sequences.i.mapNotNull(kotlin.sequences.i.filter(kotlin.collections.b0.asSequence(this.f67835t), i.f67849a), new j()), (Iterable) O0())), new k()));
        this.L = kotlin.g.lazy(new b());
        this.M = kotlin.g.lazy(new o());
        this.N = kotlin.g.lazy(new m());
        this.O = kotlin.g.lazy(new h());
        this.P = kotlin.g.lazy(new p());
        this.Q = kotlin.g.lazy(new u());
        this.R = kotlin.g.lazy(new l());
        this.S = a(this.f67834s);
    }

    private final String A() {
        return h9.a(this.f67821f, o0.i(this.f67817b) ? "you_allow" : "bulk_action_on_purposes_mobile", null, null, null, 14, null);
    }

    private final Map<String, String> E0() {
        return (Map) this.P.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean G0() {
        return ((Boolean) this.f67828m.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H0() {
        return ((Boolean) this.f67829n.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I0() {
        return ((Boolean) this.f67830o.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K0() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    private final boolean U0() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    private final void W0() {
        this.f67822g.g(new LinkedHashSet());
        this.f67822g.c(new LinkedHashSet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n.f.a c0() {
        return (n.f.a) this.O.getValue();
    }

    private final qc g0() {
        return (qc) this.R.getValue();
    }

    private final void n() {
        this.f67822g.e().clear();
        this.f67822g.j(kotlin.collections.b0.toMutableSet(this.f67838w));
    }

    private final void n1() {
        m();
        n();
        k();
        o();
    }

    private final void o1() {
        f();
        h();
        if (this.f67817b.b().f().c()) {
            j();
            i();
        } else {
            o();
            n();
        }
    }

    private final List<String> r() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f67821f, "reset_consent_action", null, b0(), null, 10, null), h9.a(this.f67821f, "disable_consent_action", null, b0(), null, 10, null), h9.a(this.f67821f, "enable_consent_action", null, b0(), null, 10, null)});
    }

    private final List<String> t() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f67821f, "enable_li_action", null, b0(), null, 10, null), h9.a(this.f67821f, "disable_li_action", null, b0(), null, 10, null), h9.a(this.f67821f, "enable_li_action", null, b0(), null, 10, null)});
    }

    private final List<String> v() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f67821f, "reset_this_purpose", null, null, null, 14, null), h9.a(this.f67821f, "disable_this_purpose", null, null, null, 14, null), h9.a(this.f67821f, "enable_this_purpose", null, null, null, 14, null)});
    }

    private final List<String> w() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f67821f, "reset_all_data_processing", null, null, null, 14, null), h9.a(this.f67821f, "disable_all_data_processing", null, null, null, 14, null), h9.a(this.f67821f, "enable_all_data_processing", null, null, null, 14, null)});
    }

    private final List<String> x() {
        return kotlin.collections.b0.listOf((Object[]) new String[]{h9.a(this.f67821f, X1.f36027e, null, null, null, 14, null), h9.a(this.f67821f, "enabled", null, null, null, 14, null), h9.a(this.f67821f, "unspecified", null, null, null, 14, null)});
    }

    public final boolean A0() {
        return ((Boolean) this.f67832q.getValue()).booleanValue();
    }

    @NotNull
    public final DidomiToggle.State B() {
        return b() ? DidomiToggle.State.ENABLED : a() ? DidomiToggle.State.DISABLED : DidomiToggle.State.UNKNOWN;
    }

    public final boolean B0() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    @NotNull
    public final io.didomi.sdk.a C() {
        return new io.didomi.sdk.a(h9.a(this.f67821f, "close", null, null, null, 14, null), h9.a(this.f67821f, "go_back_to_purposes_list", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final List<w1> C0() {
        return kotlin.collections.b0.sortedWith(this.f67825j.g(), new e());
    }

    @NotNull
    public final io.didomi.sdk.a D() {
        String strA;
        String strA2 = h9.a(this.f67821f, "close", null, null, null, 14, null);
        PurposeCategory value = this.f67840y.getValue();
        if (value == null || (strA = h9.a(this.f67821f, "go_back_to_category_configuration_view", null, kotlin.collections.o0.mapOf(TuplesKt.to("{categoryName}", e(value))), null, 10, null)) == null) {
            strA = h9.a(this.f67821f, "go_back_to_purposes_list", null, null, null, 14, null);
        }
        return new io.didomi.sdk.a(strA2, strA, null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String D0() {
        return ta.f67811a.a(this.f67817b, this.f67821f);
    }

    @NotNull
    public final io.didomi.sdk.a E() {
        return new io.didomi.sdk.a(h9.a(this.f67821f, "close", null, null, null, 14, null), h9.a(this.f67821f, "close_purpose_view", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    protected final n0 F() {
        return this.f67817b;
    }

    @NotNull
    public final uk F0() {
        return this.f67824i;
    }

    @NotNull
    protected final Set<InternalPurpose> G() {
        return this.f67836u;
    }

    @NotNull
    public final String H() {
        return T0() ? h9.a(this.f67821f, "opt_in", (ie) null, (Map) null, 6, (Object) null) : h9.a(this.f67821f, C3411b4.j.f36697b0, (ie) null, (Map) null, 6, (Object) null);
    }

    public final boolean I() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    @NotNull
    public final Set<InternalPurpose> J() {
        return this.f67822g.d();
    }

    public final boolean J0() {
        return ((Boolean) this.f67841z.getValue()).booleanValue();
    }

    @NotNull
    public final Set<InternalPurpose> K() {
        return this.f67822g.b();
    }

    @NotNull
    public final Set<InternalVendor> L() {
        return this.f67822g.c();
    }

    @NotNull
    protected final al L0() {
        return this.f67822g;
    }

    @NotNull
    public final Set<InternalVendor> M() {
        return this.f67822g.e();
    }

    @NotNull
    public final wl M0() {
        return this.f67825j;
    }

    @NotNull
    public final String N() {
        return h9.a(this.f67821f, "refuse_data_processing", null, null, null, 14, null);
    }

    @NotNull
    public final String N0() {
        return h9.a(this.f67821f, "manage_our_partners", null, null, null, 14, null);
    }

    @NotNull
    public final String O() {
        return h9.a(this.f67821f, this.f67817b.b().f().b().d(), "disagree_to_all_c0355616", (ie) null, 4, (Object) null);
    }

    @NotNull
    public final List<InternalPurpose> O0() {
        List<InternalPurpose> mutableList = kotlin.collections.b0.toMutableList((Collection) this.f67834s);
        x8.a(mutableList);
        if (!this.f67835t.isEmpty()) {
            a(mutableList, this.f67835t);
            this.C = false;
            for (InternalPurpose internalPurpose : mutableList) {
                Iterator<T> it = this.f67835t.iterator();
                while (it.hasNext()) {
                    a(internalPurpose, (PurposeCategory) it.next());
                }
            }
        }
        return mutableList;
    }

    @NotNull
    public final Set<InternalPurpose> P() {
        return this.f67822g.h();
    }

    protected final boolean P0() {
        return ((Boolean) this.f67831p.getValue()).booleanValue();
    }

    @NotNull
    public final Set<InternalPurpose> Q() {
        return this.f67822g.f();
    }

    public final boolean Q0() {
        return (p() && !v1()) || G0();
    }

    @NotNull
    public final Set<InternalVendor> R() {
        return this.f67822g.g();
    }

    public final boolean R0() {
        InternalPurpose value = this.f67839x.getValue();
        if (value == null) {
            return false;
        }
        return x8.a(Q(), value) || x8.a(K(), value) || !x8.a(this.f67836u, value);
    }

    @NotNull
    public final Set<InternalVendor> S() {
        return this.f67822g.i();
    }

    public final boolean S0() {
        InternalPurpose value = this.f67839x.getValue();
        return value != null && value.isEssential();
    }

    @NotNull
    public String T() {
        return h9.a(this.f67821f, "essential_purpose_label", ie.f66102b, null, null, 12, null);
    }

    public final boolean T0() {
        InternalPurpose value = this.f67839x.getValue();
        return value != null && value.isSpecialFeature();
    }

    public final boolean U() {
        return ((Boolean) this.f67833r.getValue()).booleanValue();
    }

    public final boolean V() {
        return this.S;
    }

    public final void V0() {
        UserStatus.Vendors vendors = this.f67823h.g().getVendors();
        for (InternalVendor internalVendor : j0()) {
            if (vendors.getGlobalConsent().getEnabled().contains(internalVendor.getId())) {
                this.f67822g.c(internalVendor);
            } else if (vendors.getConsent().getDisabled().contains(internalVendor.getId())) {
                this.f67822g.a(internalVendor);
            }
        }
    }

    @NotNull
    public final List<String> W() {
        ArrayList arrayList;
        List<String> illustrations;
        InternalPurpose value = this.f67839x.getValue();
        if (value == null || (illustrations = value.getIllustrations()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(illustrations, 10));
            Iterator<T> it = illustrations.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlin.text.j.trim((String) it.next()).toString());
            }
        }
        return arrayList == null ? kotlin.collections.b0.emptyList() : arrayList;
    }

    @NotNull
    public String X() {
        return h9.a(this.f67821f, "purpose_illustration_explanation", null, null, null, 14, null);
    }

    public final boolean X0() {
        if (Q().isEmpty() && K().isEmpty()) {
            return (P().isEmpty() || P().size() == this.f67837v.size()) && J().isEmpty();
        }
        return false;
    }

    @NotNull
    protected final h9 Y() {
        return this.f67821f;
    }

    public final void Y0() {
        n1();
        k1();
        a(new PreferencesClickAgreeToAllEvent());
        this.f67827l.b();
        this.f67827l.a();
    }

    @NotNull
    public final String Z() {
        return h9.a(this.f67821f, "legitimate_interest", (ie) null, (Map) null, 6, (Object) null);
    }

    public final void Z0() {
        m8 m8Var = this.H;
        if (m8Var != null) {
            n8.a(m8Var, this.f67822g);
        }
        j1();
    }

    protected void a(@NotNull List<InternalPurpose> purposes, @NotNull List<PurposeCategory> categories) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(categories, "categories");
    }

    @NotNull
    public final p9 a0() {
        return this.f67826k;
    }

    public final void a1() {
        this.H = m8.f66560e.a(this.f67822g);
    }

    @NotNull
    protected final Map<String, String> b0() {
        InternalPurpose value = this.f67839x.getValue();
        String name = value != null ? value.getName() : null;
        if (name == null) {
            name = "";
        }
        return kotlin.collections.o0.mapOf(TuplesKt.to("{targetName}", name));
    }

    public final void b1() {
        o1();
        k1();
        a(new PreferencesClickDisagreeToAllEvent());
        this.f67827l.b();
        this.f67827l.a();
    }

    public final void c1() {
        this.f67827l.b();
    }

    @NotNull
    public final String d0() {
        InternalPurpose value = this.f67839x.getValue();
        return he.q(value != null ? value.getDescriptionLegal() : null).toString();
    }

    public final void d1() {
        m8 m8Var = this.H;
        if (m8Var != null) {
            n8.a(m8Var, this.f67822g);
        }
        InternalPurpose value = this.f67839x.getValue();
        if (value != null) {
            this.F.setValue(h(value));
            this.E.setValue(f(value));
        }
        j1();
    }

    @NotNull
    protected final List<InternalPurpose> e0() {
        return this.K;
    }

    public final void e1() {
        this.H = m8.f66560e.a(this.f67822g);
    }

    @NotNull
    public final String f0() {
        return h9.a(this.f67821f, this.f67817b.b().f().b().j(), "preferences_message", (ie) null, 4, (Object) null);
    }

    protected final void f1() {
        this.f67816a.k();
    }

    @NotNull
    public final String g(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return kotlin.text.j.trim(purpose.getDescription()).toString();
    }

    public final void g1() {
        if (B0()) {
            return;
        }
        this.f67816a.l();
    }

    public final void h() {
        this.f67822g.g().clear();
        this.f67822g.d(kotlin.collections.b0.toMutableSet(j0()));
    }

    @NotNull
    protected final List<PurposeCategory> h0() {
        return this.f67835t;
    }

    public final void h1() {
        y1();
        a(new PreferencesClickSaveChoicesEvent());
        this.f67827l.b();
        this.f67827l.a();
    }

    @NotNull
    public final String i(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return purpose.getName();
    }

    @NotNull
    protected final Set<InternalPurpose> i0() {
        return this.f67837v;
    }

    public final void i1() {
        this.f67827l.b();
    }

    protected final void j() {
        this.f67822g.i(new LinkedHashSet());
        this.f67822g.e(kotlin.collections.b0.toMutableSet(this.f67837v));
    }

    @NotNull
    protected final Set<InternalVendor> j0() {
        return this.f67825j.r();
    }

    public void j1() {
        this.f67839x.setValue(null);
        this.E.setValue(null);
        this.F.setValue(null);
    }

    @Nullable
    public final Pair<String, io.didomi.sdk.a> k(@NotNull InternalPurpose purpose) {
        String strA;
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (!P0() || (strA = a(xl.a(this.f67825j, purpose).size())) == null) {
            return null;
        }
        return new Pair<>(strA, new io.didomi.sdk.a(strA, h9.a(this.f67821f, "view_partners_for_purpose_consent", null, kotlin.collections.o0.mapOf(TuplesKt.to("{targetName}", i(purpose))), null, 10, null), null, false, null, 0, null, null, 252, null));
    }

    @NotNull
    public final Set<InternalVendor> k0() {
        return this.f67838w;
    }

    public final void k1() {
        this.f67818c.a(Q(), K(), P(), J(), R(), L(), S(), M(), null, true, "click");
    }

    @Nullable
    public final Pair<String, io.didomi.sdk.a> l(@NotNull InternalPurpose purpose) {
        String strA;
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (!P0() || (strA = a(xl.b(this.f67825j, purpose).size())) == null) {
            return null;
        }
        return new Pair<>(strA, new io.didomi.sdk.a(strA, h9.a(this.f67821f, "view_partners_for_purpose_li", null, kotlin.collections.o0.mapOf(TuplesKt.to("{targetName}", i(purpose))), null, 10, null), null, false, null, 0, null, null, 252, null));
    }

    @NotNull
    public final String l0() {
        return h9.a(this.f67821f, E0(), g0().a(), (ie) null, 4, (Object) null);
    }

    public final boolean l1() {
        InternalPurpose value = this.f67839x.getValue();
        return value != null && value.isConsentNotEssential();
    }

    public final boolean m(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            if (internalPurposeH != null) {
                arrayList.add(internalPurposeH);
            }
        }
        return !c(arrayList);
    }

    @NotNull
    public final String m0() {
        return h9.a(this.f67821f, "disabled_save_button_description", null, null, null, 14, null);
    }

    public final boolean m1() {
        InternalPurpose value = this.f67839x.getValue();
        return (value == null || !value.isLegitimateInterestNotEssential() || value.isSpecialFeature()) ? false : true;
    }

    @NotNull
    public final String n0() {
        return h9.a(this.f67821f, this.f67817b.b().f().b().g(), "save_11a80ec3", (ie) null, 4, (Object) null);
    }

    public final boolean o(@Nullable InternalPurpose internalPurpose) {
        return !x8.a(this.f67822g.d(), internalPurpose);
    }

    @NotNull
    public final io.didomi.sdk.a o0() {
        return new io.didomi.sdk.a(n0(), h9.a(this.f67821f, "save_vendor_and_back_to_purpose", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    public final boolean p() {
        return Q().size() + K().size() == this.f67836u.size() && P().size() + J().size() == this.f67837v.size();
    }

    @NotNull
    public final io.didomi.sdk.a p0() {
        return new io.didomi.sdk.a(n0(), h9.a(this.f67821f, "save_data_processing_choices", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    public final boolean p1() {
        return this.f67817b.b().f().a() || !this.f67818c.g();
    }

    @NotNull
    public final String q() {
        return h9.a(this.f67821f, "accept_data_processing", null, null, null, 14, null);
    }

    @NotNull
    public final String q0() {
        return h9.a(this.f67821f, "disable_buttons_until_scroll_indicator", ie.f66102b, null, null, 12, null);
    }

    public final boolean q1() {
        return I() && !this.B;
    }

    @NotNull
    public final MutableLiveData<PurposeCategory> r0() {
        return this.f67840y;
    }

    public final boolean r1() {
        return !this.f67825j.g().isEmpty();
    }

    @NotNull
    public final String s() {
        return h9.a(this.f67821f, "consent_management", null, null, null, 14, null);
    }

    @NotNull
    public final MutableLiveData<DidomiToggle.State> s0() {
        return this.G;
    }

    public final boolean s1() {
        String descriptionLegal;
        InternalPurpose value = this.f67839x.getValue();
        if (value == null || (descriptionLegal = value.getDescriptionLegal()) == null) {
            return false;
        }
        return !kotlin.text.j.isBlank(descriptionLegal);
    }

    @NotNull
    public final MutableLiveData<InternalPurpose> t0() {
        return this.f67839x;
    }

    public final boolean t1() {
        return io.didomi.sdk.o.d(this.f67817b.b());
    }

    @NotNull
    protected final String u() {
        return h9.a(this.f67821f, "know_more_about_this_purpose", null, null, null, 14, null);
    }

    @NotNull
    public final io.didomi.sdk.a u0() {
        DidomiToggle.State value = this.E.getValue();
        if (value == null) {
            value = DidomiToggle.State.UNKNOWN;
        }
        int iOrdinal = value.ordinal();
        String strA = h9.a(this.f67821f, C3411b4.j.f36697b0, null, null, null, 14, null);
        InternalPurpose value2 = this.f67839x.getValue();
        String name = value2 != null ? value2.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strA + ", " + name, r().get(iOrdinal), x().get(iOrdinal), false, null, 0, null, null, 248, null);
    }

    public final boolean u1() {
        return r1();
    }

    @NotNull
    public final MutableLiveData<DidomiToggle.State> v0() {
        return this.E;
    }

    public final boolean v1() {
        return q1() && !p() && X0();
    }

    @NotNull
    public final io.didomi.sdk.a w0() {
        DidomiToggle.State value = this.F.getValue();
        if (value == null) {
            value = DidomiToggle.State.ENABLED;
        }
        Intrinsics.checkNotNull(value);
        DidomiToggle.State state = value == DidomiToggle.State.ENABLED ? value : DidomiToggle.State.UNKNOWN;
        String strA = h9.a(this.f67821f, "legitimate_interest", null, null, null, 14, null);
        InternalPurpose value2 = this.f67839x.getValue();
        String name = value2 != null ? value2.getName() : null;
        if (name == null) {
            name = "";
        }
        return new io.didomi.sdk.a(strA + ", " + name, t().get(state.ordinal()), x().get(value.ordinal()), false, null, 0, null, null, 248, null);
    }

    public final void w1() {
        bl.a(this.f67822g, this.f67818c.b(), this.f67825j);
    }

    @NotNull
    public final MutableLiveData<DidomiToggle.State> x0() {
        return this.F;
    }

    protected void x1() {
        for (InternalVendor internalVendor : kotlin.collections.s0.minus(kotlin.collections.s0.minus((Set) j0(), (Iterable) this.f67822g.g()), (Iterable) this.f67822g.c())) {
            if (a(internalVendor)) {
                this.f67822g.c(internalVendor);
            } else {
                this.f67822g.a(internalVendor);
            }
        }
        for (InternalVendor internalVendor2 : kotlin.collections.s0.minus(kotlin.collections.s0.minus((Set) this.f67838w, (Iterable) this.f67822g.i()), (Iterable) this.f67822g.e())) {
            if (a(internalVendor2)) {
                this.f67822g.d(internalVendor2);
            } else {
                this.f67822g.b(internalVendor2);
            }
        }
    }

    @NotNull
    public final String y() {
        return h9.a(this.f67821f, "list_of_additional_data_processing_on_purposes", null, null, null, 14, null);
    }

    public final boolean y0() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    public void y1() {
        x1();
        k1();
    }

    @NotNull
    public final String z() {
        return h9.a(this.f67821f, this.f67817b.b().f().b().a(), "agree_to_all_5b7ca45d", (ie) null, 4, (Object) null);
    }

    public final boolean z0() {
        return this.f67818c.m();
    }

    private final void i() {
        this.f67822g.i().clear();
        this.f67822g.f(kotlin.collections.b0.toMutableSet(this.f67838w));
    }

    public final void b(boolean z10) {
        this.B = z10;
    }

    protected final boolean c(@NotNull List<InternalPurpose> purposes) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        return o0.h(this.f67817b) && a(purposes) && purposes.size() > 1;
    }

    @NotNull
    public final List<ob> d(boolean z10) {
        ArrayList arrayList = new ArrayList();
        List<vb> listD = d();
        if (b(listD)) {
            arrayList.add(a(z10));
        }
        arrayList.addAll(listD);
        return kotlin.collections.b0.toList(arrayList);
    }

    @NotNull
    public final List<ob> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c());
        List<vb> listD = d();
        if (b(listD)) {
            arrayList.add(a(false));
        }
        arrayList.addAll(listD);
        if (r1()) {
            String strY = y();
            String strU = u();
            List<w1> listC0 = C0();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(listC0, 10));
            Iterator<T> it = listC0.iterator();
            while (it.hasNext()) {
                arrayList2.add(a((w1) it.next()));
            }
            arrayList.add(new pb(strY, strU, arrayList2));
        }
        if (t1()) {
            arrayList.add(new wb(h9.a(this.f67821f, "sdk_storage_disclosure_title", null, null, null, 14, null), h9.a(this.f67821f, "sdk_storage_disclosure_accessibility", null, null, null, 14, null)));
        }
        if (U0()) {
            arrayList.add(new tb(N0()));
        }
        return arrayList;
    }

    @NotNull
    public final DidomiToggle.State f(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            if (internalPurposeH != null) {
                arrayList.add(internalPurposeH);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (!((InternalPurpose) obj).isEssential()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            arrayList3.add(j((InternalPurpose) obj2));
        }
        List listDistinct = kotlin.collections.b0.distinct(arrayList3);
        return listDistinct.size() == 1 ? (DidomiToggle.State) kotlin.collections.b0.first(listDistinct) : DidomiToggle.State.UNKNOWN;
    }

    public final void g() {
        this.f67822g.g(new LinkedHashSet());
        this.f67822g.c(kotlin.collections.b0.toMutableSet(this.f67818c.a(this.f67825j.l())));
    }

    public final void o() {
        this.f67822g.i(kotlin.collections.b0.toMutableSet(this.f67837v));
        this.f67822g.e(new LinkedHashSet());
    }

    protected final void q(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        d(purpose);
        a(new PreferencesClickPurposeAgreeEvent(purpose.getId()));
    }

    public final void s(@NotNull InternalPurpose item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f67839x.setValue(item);
    }

    public final boolean u(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return purpose.isLegitimateInterestNotEssential();
    }

    private final boolean b(List<vb> list) {
        return o0.g(this.f67817b) && this.S && list.size() > 1;
    }

    private final DidomiToggle.State h(InternalPurpose internalPurpose) {
        if (x8.a(this.f67822g.d(), internalPurpose)) {
            return DidomiToggle.State.DISABLED;
        }
        return DidomiToggle.State.ENABLED;
    }

    private final boolean n(InternalPurpose internalPurpose) {
        return this.f67837v.contains(internalPurpose);
    }

    @NotNull
    public final List<ob> a(@NotNull PurposeCategory category, boolean z10) {
        Intrinsics.checkNotNullParameter(category, "category");
        ArrayList arrayList = new ArrayList();
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            if (internalPurposeH != null) {
                arrayList2.add(internalPurposeH);
            }
        }
        if (c(kotlin.collections.b0.distinct(arrayList2))) {
            arrayList.add(a(f(category), z10));
        }
        List<PurposeCategory> children2 = category.getChildren();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = children2.iterator();
        while (it2.hasNext()) {
            InternalPurpose internalPurposeH2 = h((PurposeCategory) it2.next());
            if (internalPurposeH2 != null) {
                arrayList3.add(internalPurposeH2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList3.get(i10);
            i10++;
            vb vbVarE = e((InternalPurpose) obj);
            if (vbVarE != null) {
                arrayList4.add(vbVarE);
            }
        }
        arrayList.addAll(kotlin.collections.b0.distinct(arrayList4));
        return kotlin.collections.b0.toList(arrayList);
    }

    @NotNull
    public final DidomiToggle.State j(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        DidomiToggle.State state = DidomiToggle.State.UNKNOWN;
        if ((x8.a(this.f67822g.f(), purpose) || !t(purpose)) && (x8.a(this.f67822g.h(), purpose) || !u(purpose))) {
            return DidomiToggle.State.ENABLED;
        }
        return ((x8.a(this.f67822g.b(), purpose) || !t(purpose)) && (x8.a(this.f67822g.d(), purpose) || !u(purpose))) ? DidomiToggle.State.DISABLED : state;
    }

    protected final void p(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        b(purpose);
        a(new PreferencesClickPurposeDisagreeEvent(purpose.getId()));
    }

    @Nullable
    public final InternalPurpose b(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = this.f67834s.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((InternalPurpose) next).getId(), id2)) {
                break;
            }
        }
        return (InternalPurpose) next;
    }

    @NotNull
    protected final Set<String> i(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            String id2 = internalPurposeH != null ? internalPurposeH.getId() : null;
            if (id2 != null) {
                arrayList.add(id2);
            }
        }
        return kotlin.collections.b0.toSet(arrayList);
    }

    private final vb g(PurposeCategory purposeCategory) {
        String str;
        if (purposeCategory == null) {
            return null;
        }
        String strE = e(purposeCategory);
        String strT = T();
        boolean zK = k(purposeCategory);
        long jHashCode = purposeCategory.getId().hashCode();
        ob.a aVar = ob.a.f67031c;
        String id2 = purposeCategory.getId();
        int iA = this.C ? this.f67819d.a(purposeCategory.getIcon()) : -1;
        DidomiToggle.State stateF = f(purposeCategory);
        if (zK) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{strE, strT}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str2;
        } else {
            str = strE;
        }
        return new vb(jHashCode, aVar, id2, iA, strE, strT, zK, false, str, u(), stateF, v(), x(), false);
    }

    private final void r(InternalPurpose internalPurpose) {
        if (t(internalPurpose)) {
            this.f67822g.e(internalPurpose);
        }
        if (u(internalPurpose)) {
            c(internalPurpose);
        }
    }

    public final boolean b() {
        return this.f67818c.a(new HashSet(this.f67836u)).size() == this.f67822g.f().size() && this.f67818c.a(new HashSet(this.f67837v)).size() == this.f67822g.h().size();
    }

    @NotNull
    public final List<ob> c(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        ArrayList arrayList = new ArrayList();
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            if (internalPurposeH != null) {
                arrayList2.add(internalPurposeH);
            }
        }
        if (J0()) {
            arrayList.add(new rb("", d(category)));
        } else {
            arrayList.add(new rb(e(category), d(category)));
        }
        boolean zC = c(arrayList2);
        int i10 = 0;
        if (zC) {
            arrayList.add(a(f(category), false));
        }
        List<PurposeCategory> children2 = category.getChildren();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = children2.iterator();
        while (it2.hasNext()) {
            InternalPurpose internalPurposeH2 = h((PurposeCategory) it2.next());
            if (internalPurposeH2 != null) {
                arrayList3.add(internalPurposeH2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        while (i10 < size) {
            Object obj = arrayList3.get(i10);
            i10++;
            vb vbVarE = e((InternalPurpose) obj);
            if (vbVarE != null) {
                arrayList4.add(vbVarE);
            }
        }
        arrayList.addAll(kotlin.collections.b0.distinct(arrayList4));
        return arrayList;
    }

    public final boolean t(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return purpose.isConsentNotEssential();
    }

    public final boolean v(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return purpose.isLegitimateInterestOnly();
    }

    @Nullable
    protected final InternalPurpose h(@NotNull PurposeCategory purposeCategory) {
        Intrinsics.checkNotNullParameter(purposeCategory, "purposeCategory");
        if (lb.a(purposeCategory) == PurposeCategory.Type.Purpose) {
            return b(purposeCategory.getPurposeId());
        }
        return null;
    }

    @NotNull
    public final List<vb> d() {
        Object next;
        vb vbVarE;
        ArrayList arrayList = new ArrayList();
        List<PurposeCategory> list = this.I;
        ArrayList arrayList2 = new ArrayList();
        for (PurposeCategory purposeCategory : list) {
            if (lb.a(purposeCategory) == PurposeCategory.Type.Category) {
                vbVarE = g(purposeCategory);
            } else {
                Iterator<T> it = this.K.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(purposeCategory.getPurposeId(), ((InternalPurpose) next).getId())) {
                        break;
                    }
                }
                vbVarE = e((InternalPurpose) next);
            }
            if (vbVarE != null) {
                arrayList2.add(vbVarE);
            }
        }
        arrayList.addAll(arrayList2);
        List<InternalPurpose> list2 = this.K;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (((InternalPurpose) obj).getCategory() == null) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            vb vbVarE2 = e((InternalPurpose) obj2);
            if (vbVarE2 != null) {
                arrayList4.add(vbVarE2);
            }
        }
        arrayList.addAll(arrayList4);
        return arrayList;
    }

    public final void m(@NotNull InternalPurpose selectedPurpose) {
        Intrinsics.checkNotNullParameter(selectedPurpose, "selectedPurpose");
        this.F.setValue(h(selectedPurpose));
        this.E.setValue(f(selectedPurpose));
    }

    public final void b(@NotNull DidomiToggle.State value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.E.setValue(value);
    }

    public final void b(@NotNull InternalPurpose purpose, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(state, "state");
        a(purpose, state);
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            a(new PreferencesClickPurposeDisagreeEvent(purpose.getId()));
        } else if (i10 == 3) {
            a(new PreferencesClickPurposeAgreeEvent(purpose.getId()));
        }
        this.E.setValue(state);
        f1();
    }

    public final void j(@NotNull PurposeCategory selectedCategory) {
        Intrinsics.checkNotNullParameter(selectedCategory, "selectedCategory");
        this.G.setValue(f(selectedCategory));
    }

    public final boolean k(@NotNull PurposeCategory purposeCategory) {
        Intrinsics.checkNotNullParameter(purposeCategory, "purposeCategory");
        List<PurposeCategory> children = purposeCategory.getChildren();
        boolean z10 = false;
        if (children.isEmpty()) {
            return false;
        }
        if (!children.isEmpty()) {
            Iterator<T> it = children.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
                if (internalPurposeH != null && !internalPurposeH.isEssential()) {
                    z10 = true;
                    break;
                }
            }
        }
        return !z10;
    }

    public final void l(@NotNull PurposeCategory item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f67840y.setValue(item);
    }

    public final void m() {
        this.f67822g.c().clear();
        this.f67822g.h(kotlin.collections.b0.toMutableSet(j0()));
    }

    public final void l() {
        this.f67822g.g(kotlin.collections.b0.toMutableSet(this.f67818c.a(this.f67825j.l())));
        this.f67822g.c(new LinkedHashSet());
    }

    public final void k() {
        this.f67822g.g(kotlin.collections.b0.toMutableSet(this.f67825j.l()));
        this.f67822g.c(new LinkedHashSet());
    }

    private final void b(InternalPurpose internalPurpose) {
        if (t(internalPurpose)) {
            this.f67822g.a(internalPurpose);
        }
        if (u(internalPurpose)) {
            a(internalPurpose);
        }
    }

    private final void b(PurposeCategory purposeCategory) {
        if (this.C) {
            return;
        }
        this.C = this.f67819d.a(purposeCategory.getIcon()) != 0;
    }

    public final void f() {
        this.f67822g.g(new LinkedHashSet());
        this.f67822g.c(kotlin.collections.b0.toMutableSet(this.f67825j.l()));
    }

    private final DidomiToggle.State f(InternalPurpose internalPurpose) {
        return x8.a(this.f67822g.b(), internalPurpose) ? DidomiToggle.State.DISABLED : x8.a(this.f67822g.f(), internalPurpose) ? DidomiToggle.State.ENABLED : DidomiToggle.State.UNKNOWN;
    }

    @NotNull
    public final String e(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return h9.a(this.f67821f, category.getName(), null, 2, null);
    }

    public final void e(@NotNull InternalPurpose purpose, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            p(purpose);
        } else if (i10 == 2) {
            r(purpose);
        } else if (i10 == 3) {
            q(purpose);
        }
        f1();
    }

    private final qb a(DidomiToggle.State state, boolean z10) {
        String strA = A();
        boolean z11 = Build.VERSION.SDK_INT >= 30;
        return new qb(strA, z11 ? strA : null, false, state, w(), x(), z10, z11 ? null : strA, 4, null);
    }

    @NotNull
    public final String d(@NotNull PurposeCategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return h9.a(this.f67821f, category.getDescription(), null, 2, null);
    }

    private final void d(InternalPurpose internalPurpose, DidomiToggle.State state) {
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            a(internalPurpose);
            a(new PreferencesClickPurposeDisagreeEvent(internalPurpose.getId()));
        } else {
            if (i10 != 3) {
                return;
            }
            c(internalPurpose);
            a(new PreferencesClickPurposeAgreeEvent(internalPurpose.getId()));
        }
    }

    private final ub c() {
        SpannableString spannableString;
        String strF0 = f0();
        String strL = this.f67817b.b().a().l();
        boolean z10 = strL.length() > 0 && !he.a(f0(), strL);
        if (z10) {
            spannableString = new SpannableString(h9.a(this.f67821f, "our_privacy_policy", null, null, null, 14, null) + "[§]");
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        } else {
            spannableString = null;
        }
        return new ub(he.p(he.c(strF0)), spannableString, z10 ? h9.a(this.f67821f, "link_privacy_policy", null, null, null, 14, null) : null, strL);
    }

    private final vb e(InternalPurpose internalPurpose) {
        int iA;
        String str;
        if (internalPurpose == null) {
            return null;
        }
        String strI = i(internalPurpose);
        String strT = T();
        long jHashCode = internalPurpose.getId().hashCode();
        ob.a aVar = ob.a.f67034f;
        String id2 = internalPurpose.getId();
        if (this.C) {
            g1 g1Var = this.f67819d;
            PurposeCategory category = internalPurpose.getCategory();
            iA = g1Var.a(category != null ? category.getIcon() : null);
        } else {
            iA = -1;
        }
        int i10 = iA;
        boolean zIsEssential = internalPurpose.isEssential();
        boolean zIsLegitimateInterestOnly = internalPurpose.isLegitimateInterestOnly();
        DidomiToggle.State stateJ = j(internalPurpose);
        if (internalPurpose.isEssential()) {
            kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
            String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{strI, strT}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str2;
        } else {
            str = strI;
        }
        return new vb(jHashCode, aVar, id2, i10, strI, strT, zIsEssential, zIsLegitimateInterestOnly, str, u(), stateJ, v(), x(), false);
    }

    private final pb.a a(w1 w1Var) {
        SpannableString spannableString = new SpannableString(kotlin.text.j.trim(w1Var.getName()).toString());
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        return new pb.a(spannableString, w1Var);
    }

    private final void d(InternalPurpose internalPurpose) {
        if (t(internalPurpose)) {
            this.f67822g.c(internalPurpose);
        }
        if (u(internalPurpose)) {
            c(internalPurpose);
        }
    }

    private final qb a(boolean z10) {
        String strA = A();
        boolean z11 = Build.VERSION.SDK_INT >= 30;
        return new qb(strA, z11 ? strA : null, o0.i(this.f67817b), B(), w(), x(), z10, z11 ? null : strA);
    }

    private final void d(DidomiToggle.State state) {
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            g();
            j();
        } else if (i10 == 2) {
            W0();
            o();
        } else {
            if (i10 != 3) {
                return;
            }
            l();
            o();
        }
    }

    protected final void c(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (n(purpose)) {
            this.f67822g.d(purpose);
        }
    }

    public final void a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f67820e.c(event);
    }

    @Nullable
    public final PurposeCategory a(@NotNull String id2) {
        Object next;
        Intrinsics.checkNotNullParameter(id2, "id");
        Iterator<T> it = this.f67835t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PurposeCategory) next).getId(), id2)) {
                break;
            }
        }
        return (PurposeCategory) next;
    }

    public final boolean c(boolean z10) throws w8 {
        io.didomi.sdk.n nVarB = this.f67817b.b();
        if (nVarB.a().m()) {
            return true;
        }
        return z10 && nVarB.f().g();
    }

    @Nullable
    public final String a(int i10) {
        if (i10 <= 0) {
            return null;
        }
        return h9.a(this.f67821f, i10 == 1 ? "single_partner_count" : "simple_partners_count", null, kotlin.collections.o0.mapOf(TuplesKt.to("{nb}", String.valueOf(i10))), null, 10, null);
    }

    public final void c(@Nullable DidomiToggle.State state) {
        this.F.setValue(state);
    }

    public final void c(@NotNull InternalPurpose purpose, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(state, "state");
        d(purpose, state);
        c(state);
        f1();
    }

    public final boolean a(@Nullable PurposeCategory purposeCategory) {
        int i10;
        if (purposeCategory != null) {
            Set<String> setI = i(purposeCategory);
            if ((setI instanceof Collection) && setI.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it = setI.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    InternalPurpose internalPurposeB = b((String) it.next());
                    if (internalPurposeB != null && (x8.a(Q(), internalPurposeB) || x8.a(K(), internalPurposeB) || internalPurposeB.isEssential() || !x8.a(this.f67836u, internalPurposeB))) {
                        i10++;
                        if (i10 < 0) {
                            kotlin.collections.b0.throwCountOverflow();
                        }
                    }
                }
            }
            if (i10 == setI.size()) {
                return true;
            }
        }
        return false;
    }

    protected final void a(@NotNull InternalPurpose purpose) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        if (n(purpose)) {
            this.f67822g.b(purpose);
        }
    }

    private final boolean a() {
        return this.f67818c.a(new HashSet(this.f67836u)).size() == this.f67822g.b().size() && this.f67818c.a(new HashSet(this.f67837v)).size() == this.f67822g.d().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final boolean a(@org.jetbrains.annotations.NotNull io.didomi.sdk.models.InternalVendor r5) {
        /*
            r4 = this;
            java.lang.String r0 = "vendor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r5.getPurposeIds()
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            if (r1 == 0) goto L15
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L15
            goto L2e
        L15:
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            io.didomi.sdk.al r3 = r4.f67822g
            boolean r1 = io.didomi.sdk.bl.b(r3, r1)
            if (r1 == 0) goto L19
            goto L89
        L2e:
            java.util.List r0 = r5.getLegIntPurposeIds()
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L3d
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L3d
            goto L56
        L3d:
            java.util.Iterator r0 = r0.iterator()
        L41:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L56
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            io.didomi.sdk.al r3 = r4.f67822g
            boolean r1 = io.didomi.sdk.bl.b(r3, r1)
            if (r1 == 0) goto L41
            goto L89
        L56:
            java.util.List r5 = r5.getSpecialFeatureIds()
            boolean r0 = r5 instanceof java.util.Collection
            if (r0 == 0) goto L65
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L65
            goto L8a
        L65:
            java.util.Iterator r5 = r5.iterator()
        L69:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            io.didomi.sdk.wl r1 = r4.f67825j
            io.didomi.sdk.models.InternalPurpose r0 = r1.e(r0)
            if (r0 == 0) goto L69
            io.didomi.sdk.al r1 = r4.f67822g
            java.lang.String r0 = r0.getId()
            boolean r0 = io.didomi.sdk.bl.b(r1, r0)
            if (r0 != r2) goto L69
        L89:
            return r2
        L8a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.tc.a(io.didomi.sdk.models.InternalVendor):boolean");
    }

    public final void a(@NotNull PurposeCategory category, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(state, "state");
        List<PurposeCategory> children = category.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            InternalPurpose internalPurposeH = h((PurposeCategory) it.next());
            if (internalPurposeH != null) {
                arrayList.add(internalPurposeH);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (!((InternalPurpose) obj).isEssential()) {
                arrayList2.add(obj);
            }
        }
        int i12 = a.f67842a[state.ordinal()];
        if (i12 == 1) {
            a(new PreferencesClickCategoryDisagreeEvent(category.getId()));
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                b((InternalPurpose) obj2);
            }
        } else if (i12 != 3) {
            int size3 = arrayList2.size();
            while (i10 < size3) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                r((InternalPurpose) obj3);
            }
        } else {
            a(new PreferencesClickCategoryAgreeEvent(category.getId()));
            int size4 = arrayList2.size();
            while (i10 < size4) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                d((InternalPurpose) obj4);
            }
        }
        this.f67816a.j();
    }

    private final void a(InternalPurpose internalPurpose, DidomiToggle.State state) {
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            this.f67822g.a(internalPurpose);
        } else if (i10 == 2) {
            this.f67822g.e(internalPurpose);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.f67822g.c(internalPurpose);
        }
    }

    public final void a(@NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = a.f67842a[state.ordinal()];
        if (i10 == 1) {
            a(new PreferencesClickDisagreeToAllPurposesEvent());
        } else if (i10 == 2) {
            a(new PreferencesClickResetAllPurposesEvent());
        } else if (i10 == 3) {
            a(new PreferencesClickAgreeToAllPurposesEvent());
        }
        d(state);
    }

    private final void a(InternalPurpose internalPurpose, PurposeCategory purposeCategory) {
        if (kotlin.text.j.isBlank(internalPurpose.getId()) || !Intrinsics.areEqual(internalPurpose.getId(), purposeCategory.getPurposeId())) {
            return;
        }
        internalPurpose.setCategory(purposeCategory);
        b(purposeCategory);
    }

    private final boolean a(List<InternalPurpose> list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((InternalPurpose) it.next()).isEssential()) {
                return true;
            }
        }
        return false;
    }
}
