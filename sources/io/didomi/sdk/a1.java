package io.didomi.sdk;

import androidx.lifecycle.ViewModel;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.events.NoticeClickAgreeEvent;
import io.didomi.sdk.events.NoticeClickDisagreeEvent;
import io.didomi.sdk.events.NoticeClickMoreInfoEvent;
import io.didomi.sdk.events.NoticeClickViewVendorsEvent;
import io.didomi.sdk.n;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class a1 extends ViewModel {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final a f65147t = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f65148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final b1 f65149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final d7 f65150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final wl f65151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final h9 f65152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final p9 f65153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final ba f65154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final ja f65155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65160m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65164q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65165r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65166s;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f65167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f65168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f65169c;

        public b(@NotNull String noticeText, boolean z10, @Nullable String str) {
            Intrinsics.checkNotNullParameter(noticeText, "noticeText");
            this.f65167a = noticeText;
            this.f65168b = z10;
            this.f65169c = str;
        }

        @NotNull
        public final String a() {
            return this.f65167a;
        }

        @Nullable
        public final String b() {
            return this.f65169c;
        }

        public final boolean c() {
            return this.f65168b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f65167a, bVar.f65167a) && this.f65168b == bVar.f65168b && Intrinsics.areEqual(this.f65169c, bVar.f65169c);
        }

        public int hashCode() {
            int iHashCode = ((this.f65167a.hashCode() * 31) + Boolean.hashCode(this.f65168b)) * 31;
            String str = this.f65169c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NoticeAndPartnersProperties(noticeText=" + this.f65167a + ", partnersLinkInText=" + this.f65168b + ", partnersButtonText=" + this.f65169c + ")";
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.h.a invoke() {
            return a1.this.w() ? n.h.a.f66823e : o.a(a1.this.o());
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
            return Boolean.valueOf(!a1.this.w() && o.b(a1.this.o()));
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(!a1.this.w() && o.c(a1.this.o()));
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
            return Boolean.valueOf(o.c(a1.this.d().b()));
        }
    }

    static final class g extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ od f65174a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(od odVar) {
            super(0);
            this.f65174a = odVar;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(this.f65174a.b());
        }
    }

    static final class h extends Lambda implements oc.a {
        h() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.e(a1.this.d().b()));
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.e invoke() {
            return a1.this.d().b().e();
        }
    }

    static final class j extends Lambda implements oc.a {
        j() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final fa invoke() {
            return a1.this.w() ? z.f68556a : k7.f66302a;
        }
    }

    static final class k extends Lambda implements oc.a {
        k() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n.i invoke() {
            return a1.this.d().b().k();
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
            return Boolean.valueOf(o0.j(a1.this.d()));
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
            return Boolean.valueOf(a1.this.f65155h.h());
        }
    }

    public a1(@NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull d7 eventsRepository, @NotNull wl vendorRepository, @NotNull od resourcesHelper, @NotNull h9 languagesHelper, @NotNull p9 logoProvider, @NotNull ba navigationManager, @NotNull ja organizationUserRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(navigationManager, "navigationManager");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        this.f65148a = configurationRepository;
        this.f65149b = consentRepository;
        this.f65150c = eventsRepository;
        this.f65151d = vendorRepository;
        this.f65152e = languagesHelper;
        this.f65153f = logoProvider;
        this.f65154g = navigationManager;
        this.f65155h = organizationUserRepository;
        this.f65156i = kotlin.g.lazy(new l());
        this.f65157j = kotlin.g.lazy(new j());
        this.f65158k = kotlin.g.lazy(new m());
        this.f65159l = kotlin.g.lazy(new i());
        this.f65160m = kotlin.g.lazy(new k());
        this.f65161n = kotlin.g.lazy(new h());
        this.f65162o = kotlin.g.lazy(new c());
        this.f65163p = kotlin.g.lazy(new d());
        this.f65164q = kotlin.g.lazy(new e());
        this.f65165r = kotlin.g.lazy(new f());
        this.f65166s = kotlin.g.lazy(new g(resourcesHelper));
    }

    private final String l() {
        return h9.a(this.f65152e, o().a().c(), t().b(), (ie) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n.e o() {
        return (n.e) this.f65159l.getValue();
    }

    private final fa t() {
        return (fa) this.f65157j.getValue();
    }

    private final n.i v() {
        return (n.i) this.f65160m.getValue();
    }

    public final boolean A() {
        return ((Boolean) this.f65161n.getValue()).booleanValue();
    }

    public final void B() {
        this.f65149b.a(true, true, true, true, "click");
        a(new NoticeClickAgreeEvent());
        this.f65154g.a();
    }

    public final void C() {
        boolean z10 = !o().d();
        this.f65149b.a(false, z10, false, z10, "click");
        a(new NoticeClickDisagreeEvent());
        this.f65154g.a();
    }

    public final void D() {
        a(new NoticeClickMoreInfoEvent());
    }

    public final void E() {
        a(new NoticeClickViewVendorsEvent());
    }

    @NotNull
    public final io.didomi.sdk.a c() {
        return new io.didomi.sdk.a(h9.a(this.f65152e, "close", null, null, null, 14, null), h9.a(this.f65152e, "close_consent_notice", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    protected final n0 d() {
        return this.f65148a;
    }

    @NotNull
    public final n.h.a e() {
        return (n.h.a) this.f65162o.getValue();
    }

    public final boolean f() {
        return ((Boolean) this.f65163p.getValue()).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) this.f65164q.getValue()).booleanValue();
    }

    protected final boolean h() {
        String strB = this.f65152e.b(o().a().d(), t().c());
        return kotlin.text.j.contains$default((CharSequence) strB, (CharSequence) "{numberOfPartners}", false, 2, (Object) null) || kotlin.text.j.contains$default((CharSequence) strB, (CharSequence) "{numberOfIABPartners}", false, 2, (Object) null);
    }

    @NotNull
    protected final h9 i() {
        return this.f65152e;
    }

    @NotNull
    public final io.didomi.sdk.a j() {
        return new io.didomi.sdk.a(je.a(l()), h9.a(this.f65152e, "go_to_purpose_configuration_view", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final CharSequence k() {
        return je.a(l(), 0, 1, (Object) null);
    }

    @NotNull
    public final p9 m() {
        return this.f65153f;
    }

    @NotNull
    public final String n() {
        return h9.a(this.f65152e, "manage_our_partners", null, null, null, 14, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.didomi.sdk.a1.b p() {
        /*
            r9 = this;
            java.lang.String r0 = r9.q()
            java.lang.String r0 = io.didomi.sdk.he.c(r0)
            boolean r1 = r9.a(r0)
            boolean r2 = r9.A()
            if (r2 != 0) goto L13
            goto L43
        L13:
            boolean r2 = r9.y()
            if (r2 == 0) goto L22
            if (r1 == 0) goto L22
            boolean r2 = r9.h()
            if (r2 == 0) goto L22
            goto L43
        L22:
            boolean r2 = r9.y()
            if (r2 == 0) goto L35
            io.didomi.sdk.h9 r3 = r9.f65152e
            r7 = 6
            r8 = 0
            java.lang.String r4 = "manage_our_partners_with_counts"
            r5 = 0
            r6 = 0
            java.lang.String r2 = io.didomi.sdk.h9.a(r3, r4, r5, r6, r7, r8)
            goto L44
        L35:
            boolean r2 = r9.w()
            if (r2 != 0) goto L43
            if (r1 == 0) goto L3e
            goto L43
        L3e:
            java.lang.String r2 = r9.n()
            goto L44
        L43:
            r2 = 0
        L44:
            io.didomi.sdk.a1$b r3 = new io.didomi.sdk.a1$b
            r3.<init>(r0, r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.a1.p():io.didomi.sdk.a1$b");
    }

    @NotNull
    public final String q() {
        return h9.a(this.f65152e, o().a().d(), t().c(), (ie) null, 4, (Object) null);
    }

    @NotNull
    public final String r() {
        return x() ? "" : h9.a(this.f65152e, o().a().f(), t().d(), (ie) null, 4, (Object) null);
    }

    @NotNull
    public final String s() {
        return h9.a(this.f65152e, o().a().e(), "our_privacy_policy", (ie) null, 4, (Object) null);
    }

    @NotNull
    public final String u() {
        return h9.a(this.f65152e, v().a().a(), null, 2, null);
    }

    public final boolean w() {
        return ((Boolean) this.f65156i.getValue()).booleanValue();
    }

    public final boolean x() {
        return ((Boolean) this.f65158k.getValue()).booleanValue();
    }

    protected boolean y() {
        return ((Boolean) this.f65165r.getValue()).booleanValue();
    }

    public final boolean z() {
        return ((Boolean) this.f65166s.getValue()).booleanValue();
    }

    @NotNull
    public final io.didomi.sdk.a a() {
        return new io.didomi.sdk.a(b(), h9.a(this.f65152e, "accept_our_data_processing_and_close_notice", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String b() {
        return h9.a(this.f65152e, o().a().a(), t().a(), (ie) null, 4, (Object) null);
    }

    private final String c(boolean z10) {
        if (x()) {
            return h9.a(this.f65152e, v().a().b(), null, 2, null);
        }
        return h9.a(this.f65152e, o().a().b(), z10 ? "continue_without_agreeing" : "decline_7eeb5ff4", (ie) null, 4, (Object) null);
    }

    @NotNull
    public final io.didomi.sdk.a a(boolean z10) {
        String strC = c(z10);
        if (x()) {
            return new io.didomi.sdk.a(strC, h9.a(this.f65152e, "acknowledge_and_close_notice", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
        }
        return new io.didomi.sdk.a(strC, h9.a(this.f65152e, "refuse_our_data_processing_and_close_notice", (ie) null, (Map) null, 6, (Object) null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final CharSequence b(boolean z10) {
        if (z10) {
            String upperCase = c(true).toUpperCase(this.f65152e.g());
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return je.a(je.b(upperCase), 0, 1, (Object) null);
        }
        return c(false);
    }

    public final boolean a(@NotNull String contentText) {
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        return kotlin.text.j.contains$default((CharSequence) new Regex("[`'\"]").replace(contentText, ""), (CharSequence) "javascript:Didomi.preferences.show(vendors)", false, 2, (Object) null);
    }

    public final void a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f65150c.c(event);
    }
}
