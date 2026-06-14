package io.didomi.sdk;

import android.graphics.Bitmap;
import io.didomi.sdk.a1;
import io.didomi.sdk.events.NoticeClickPrivacyPolicyEvent;
import io.didomi.sdk.n;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class bf extends a1 {

    @NotNull
    private final String A;
    private final boolean B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final vk f65368u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f65369v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f65370w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f65371x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f65372y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65373z;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(!bf.this.x() && bf.this.A());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(@NotNull n0 configurationRepository, @NotNull b1 consentRepository, @NotNull d7 eventsRepository, @NotNull wl vendorRepository, @NotNull od resourcesHelper, @NotNull h9 languagesHelper, @NotNull p9 logoProvider, @NotNull ba navigationManager, @NotNull vk uiStateRepository, @NotNull ja organizationUserRepository) {
        super(configurationRepository, consentRepository, eventsRepository, vendorRepository, resourcesHelper, languagesHelper, logoProvider, navigationManager, organizationUserRepository);
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(navigationManager, "navigationManager");
        Intrinsics.checkNotNullParameter(uiStateRepository, "uiStateRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        this.f65368u = uiStateRepository;
        this.f65369v = !configurationRepository.b().e().b();
        this.f65370w = !x();
        this.f65371x = x() || e() != n.h.a.f66823e;
        this.f65372y = !x();
        this.f65373z = kotlin.g.lazy(new a());
        String strL = configurationRepository.b().a().l();
        this.A = strL;
        this.B = (x() || kotlin.text.j.isBlank(strL)) ? false : true;
    }

    @NotNull
    public final String F() {
        return h9.a(i(), "external_link_description", (ie) null, kotlin.collections.o0.mapOf(TuplesKt.to("{url}", this.A)), 2, (Object) null);
    }

    @NotNull
    public final String G() {
        return i().a(d().b().e().a().e(), "our_privacy_policy", ie.f66102b);
    }

    @NotNull
    public final io.didomi.sdk.a H() {
        return new io.didomi.sdk.a(G(), h9.a(i(), "link_privacy_policy", null, null, null, 14, null), null, false, null, 0, null, null, 252, null);
    }

    @NotNull
    public final String I() {
        return h9.a(i(), "select_colon", (ie) null, (Map) null, 6, (Object) null);
    }

    public final boolean J() {
        return this.f65370w;
    }

    public final boolean K() {
        return this.f65371x;
    }

    public final boolean L() {
        return this.f65372y;
    }

    public final boolean M() {
        return ((Boolean) this.f65373z.getValue()).booleanValue();
    }

    public final boolean N() {
        return this.B;
    }

    public final boolean O() {
        return this.f65369v;
    }

    public final void P() {
        this.f65368u.a(true);
    }

    public final void Q() {
        a(new NoticeClickPrivacyPolicyEvent());
    }

    @Nullable
    public final Bitmap a(int i10) {
        return vc.f68230a.a(d().b().a().l(), i10);
    }

    @Override // io.didomi.sdk.a1
    @NotNull
    public a1.b p() {
        return new a1.b(x() ? u() : q(), false, !A() ? null : (!y() || h()) ? n() : h9.a(i(), "manage_our_partners_with_counts", (ie) null, (Map) null, 6, (Object) null));
    }
}
