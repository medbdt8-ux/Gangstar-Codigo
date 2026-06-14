package io.didomi.sdk;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import com.google.gson.Gson;
import io.didomi.sdk.events.ErrorEvent;
import io.didomi.sdk.events.ErrorType;
import io.didomi.sdk.events.Event;
import io.didomi.sdk.models.UserStatus;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class tm extends ViewModel {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final a f67891s = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g1 f67893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final il f67894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final b1 f67895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final d7 f67896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final h9 f67897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final p9 f67898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final ba f67899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final uk f67900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f67901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final ja f67902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f67903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f67904m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f67905n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private b9 f67906o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final Gson f67907p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67908q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f67909r;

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
        public final String invoke() {
            return tm.this.f67893b.e() + "sdk/b4397b8fee076cf4a794030f822dc9b75d526282/modern/sdk.b4397b8fee076cf4a794030f822dc9b75d526282.js";
        }
    }

    public tm(@NotNull n0 configurationRepository, @NotNull g1 contextHelper, @NotNull il userRepository, @NotNull b1 consentRepository, @NotNull d7 eventsRepository, @NotNull h9 languagesHelper, @NotNull p9 logoProvider, @NotNull ba navigationManager, @NotNull uk uiProvider, @NotNull SharedPreferences sharedPreferences, @NotNull ja organizationUserRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(consentRepository, "consentRepository");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(languagesHelper, "languagesHelper");
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(navigationManager, "navigationManager");
        Intrinsics.checkNotNullParameter(uiProvider, "uiProvider");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        this.f67892a = configurationRepository;
        this.f67893b = contextHelper;
        this.f67894c = userRepository;
        this.f67895d = consentRepository;
        this.f67896e = eventsRepository;
        this.f67897f = languagesHelper;
        this.f67898g = logoProvider;
        this.f67899h = navigationManager;
        this.f67900i = uiProvider;
        this.f67901j = sharedPreferences;
        this.f67902k = organizationUserRepository;
        this.f67907p = new Gson();
        this.f67908q = kotlin.g.lazy(new b());
    }

    private final String d() {
        return (String) this.f67908q.getValue();
    }

    private final boolean f() {
        return this.f67903l || this.f67904m || this.f67905n;
    }

    private final void h() {
        b9 b9Var = this.f67906o;
        if (b9Var != null) {
            b9Var.a("hideVendors();");
        }
        this.f67905n = false;
    }

    private final boolean k() {
        return this.f67892a.b().f().a() || !this.f67895d.g();
    }

    public final boolean b() {
        return this.f67903l;
    }

    public final boolean c() {
        return this.f67904m;
    }

    public final void e() {
        if (this.f67905n) {
            h();
            return;
        }
        uk ukVar = this.f67900i;
        sm smVar = ukVar instanceof sm ? (sm) ukVar : null;
        if (smVar == null || !smVar.i()) {
            if (this.f67904m) {
                g();
            }
        } else if (k()) {
            this.f67899h.b();
        }
    }

    public final void g() {
        b9 b9Var = this.f67906o;
        if (b9Var != null) {
            b9Var.a("hidePreferences();");
        }
        this.f67904m = false;
    }

    public final boolean i() {
        return this.f67901j.getBoolean("Didomi_WebSdk_Cached", false);
    }

    public final void j() {
        if (i()) {
            return;
        }
        Log.d$default("Didomi Web SDK was successfully set in WebView cache", null, 2, null);
        SharedPreferences.Editor editorEdit = this.f67901j.edit();
        editorEdit.putBoolean("Didomi_WebSdk_Cached", true);
        editorEdit.apply();
    }

    public final void a(boolean z10) {
        this.f67903l = z10;
    }

    public final void b(boolean z10) {
        this.f67904m = z10;
    }

    public final void c(boolean z10) {
        this.f67905n = z10;
    }

    public final void a(@Nullable b9 b9Var) {
        this.f67906o = b9Var;
    }

    public final void b(@NotNull String statusStr) {
        Intrinsics.checkNotNullParameter(statusStr, "statusStr");
        UserStatus userStatus = (UserStatus) this.f67907p.fromJson(statusStr, UserStatus.class);
        this.f67895d.a(new kl(userStatus.getPurposes().getConsent().getEnabled(), userStatus.getPurposes().getConsent().getDisabled(), userStatus.getPurposes().getLegitimateInterest().getEnabled(), userStatus.getPurposes().getLegitimateInterest().getDisabled(), userStatus.getVendors().getConsent().getEnabled(), userStatus.getVendors().getConsent().getDisabled(), userStatus.getVendors().getLegitimateInterest().getEnabled(), userStatus.getVendors().getLegitimateInterest().getDisabled(), true, "click", null, 1024, null));
    }

    public final void c(@NotNull String errorJson) {
        Intrinsics.checkNotNullParameter(errorJson, "errorJson");
        a7 a7Var = (a7) this.f67907p.fromJson(errorJson, a7.class);
        if (Intrinsics.areEqual(a7Var.a(), "Resource failed to load")) {
            String str = "There was an error while loading a resource: " + a7Var.b() + ". This could be due to a connection issue or cached files no longer available.";
            if (!f()) {
                a();
                str = str + " The UI will be dismissed.";
            }
            if (this.f67909r) {
                Log.e$default("Error not triggered as an error event was already triggered. " + str, null, 2, null);
                return;
            }
            this.f67909r = true;
            a(new ErrorEvent(str, ErrorType.ERROR_LOADING_UI_RESOURCE));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x00c1  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(@org.jetbrains.annotations.Nullable java.lang.Integer r7) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.tm.a(java.lang.Integer):java.lang.String");
    }

    public final void a(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f67896e.c(event);
    }

    public final boolean a(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return kotlin.text.j.startsWith$default(url, this.f67893b.e(), false, 2, (Object) null);
    }

    public final void a() {
        this.f67899h.b();
        this.f67899h.a();
        this.f67906o = null;
    }
}
