package io.didomi.sdk;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Handler;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import io.didomi.sdk.events.HideNoticeEvent;
import io.didomi.sdk.events.ShowNoticeEvent;
import io.didomi.sdk.events.ShowPreferencesEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f65345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final d7 f65346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.b f65347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final b1 f65348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final uk f65349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final al f65350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f65351g;

    public ba(@NotNull n0 configurationRepository, @NotNull d7 eventsRepository, @NotNull io.didomi.sdk.apiEvents.b apiEventsRepository, @NotNull b1 consentRepository, @NotNull uk uiProvider, @NotNull al userChoicesInfoProvider, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(apiEventsRepository, "apiEventsRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f65345a = configurationRepository;
        this.f65346b = eventsRepository;
        this.f65347c = apiEventsRepository;
        this.f65348d = consentRepository;
        this.f65349e = uiProvider;
        this.f65350f = userChoicesInfoProvider;
        this.f65351g = sharedPreferences;
    }

    public final void a(@Nullable FragmentActivity fragmentActivity) {
        this.f65348d.l();
        if (fragmentActivity == null) {
            Log.w$default("Activity passed to forceShowNotice is null", null, 2, null);
            return;
        }
        if (o0.n(this.f65345a)) {
            Log.w$default("Cannot show notice when regulation is NONE", null, 2, null);
            return;
        }
        if (!this.f65345a.j()) {
            this.f65346b.c(new ShowNoticeEvent());
        }
        if (this.f65345a.b().e().j()) {
            this.f65349e.a(fragmentActivity);
        }
        if (this.f65345a.b().f().g()) {
            a(this, fragmentActivity, null, 2, null);
        }
        this.f65347c.g();
    }

    public final void b(@Nullable FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Log.w$default("Activity passed to showNotice is null", null, 2, null);
            return;
        }
        if (this.f65348d.m()) {
            a(fragmentActivity);
        }
        a((Activity) fragmentActivity);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r2 = this;
            io.didomi.sdk.n0 r0 = r2.f65345a
            boolean r0 = r0.j()
            if (r0 == 0) goto L1b
            io.didomi.sdk.uk r0 = r2.f65349e
            boolean r1 = r0 instanceof io.didomi.sdk.sm
            if (r1 == 0) goto L11
            io.didomi.sdk.sm r0 = (io.didomi.sdk.sm) r0
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L25
            boolean r0 = r0.i()
            r1 = 1
            if (r0 != r1) goto L25
        L1b:
            io.didomi.sdk.d7 r0 = r2.f65346b
            io.didomi.sdk.events.HidePreferencesEvent r1 = new io.didomi.sdk.events.HidePreferencesEvent
            r1.<init>()
            r0.c(r1)
        L25:
            io.didomi.sdk.uk r0 = r2.f65349e
            r0.e()
            io.didomi.sdk.al r0 = r2.f65350f
            r0.j()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.ba.b():void");
    }

    public final void b(@NotNull FragmentManager parentFragmentManager) {
        Intrinsics.checkNotNullParameter(parentFragmentManager, "parentFragmentManager");
        bm.f65383j.a(parentFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        new qm(new WebView(activity), null, 2, 0 == true ? 1 : 0).b();
    }

    public final void a() {
        this.f65346b.c(new HideNoticeEvent());
        this.f65349e.b();
    }

    public static /* synthetic */ void a(ba baVar, FragmentActivity fragmentActivity, ke keVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            keVar = ke.f66332b;
        }
        baVar.a(fragmentActivity, keVar);
    }

    public final void a(@Nullable FragmentActivity fragmentActivity, @NotNull ke subScreenType) {
        Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
        if (fragmentActivity == null) {
            Log.w$default("Activity passed to showPreferences is null", null, 2, null);
            return;
        }
        if (subScreenType == ke.f66331a && !o.e(this.f65345a.b())) {
            Log.w$default("Cannot open Vendors sub screen when vendor layer is disabled", null, 2, null);
            return;
        }
        if (!this.f65345a.j()) {
            this.f65346b.c(new ShowPreferencesEvent());
        }
        this.f65349e.a(fragmentActivity, subScreenType);
    }

    public final void a(@NotNull FragmentManager parentFragmentManager) {
        Intrinsics.checkNotNullParameter(parentFragmentManager, "parentFragmentManager");
        ud.f68064g.a(parentFragmentManager);
    }

    private final void a(final Activity activity) {
        if (!this.f65349e.a(this.f65351g) || ((Boolean) this.f65349e.h().getValue()).booleanValue() || ((Boolean) this.f65349e.d().getValue()).booleanValue()) {
            return;
        }
        new Handler(activity.getMainLooper()).post(new Runnable() { // from class: io.didomi.sdk.ym
            @Override // java.lang.Runnable
            public final void run() {
                ba.b(activity);
            }
        });
    }
}
