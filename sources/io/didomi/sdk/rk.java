package io.didomi.sdk;

import android.content.SharedPreferences;
import io.didomi.sdk.consent.model.ConsentToken;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class rk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final h8 f67544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ja f67545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final wl f67546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final i7 f67547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final SharedPreferences f67548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile ConsentToken f67550h;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return rk.this.f67543a.h().getTokenKey();
        }
    }

    public rk(@NotNull n0 configurationRepository, @NotNull h8 iabStorageRepository, @NotNull ja organizationUserRepository, @NotNull wl vendorRepository, @NotNull i7 gcmRepository, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(iabStorageRepository, "iabStorageRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(gcmRepository, "gcmRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f67543a = configurationRepository;
        this.f67544b = iabStorageRepository;
        this.f67545c = organizationUserRepository;
        this.f67546d = vendorRepository;
        this.f67547e = gcmRepository;
        this.f67548f = sharedPreferences;
        this.f67549g = kotlin.g.lazy(new a());
    }

    private final String b() {
        return (String) this.f67549g.getValue();
    }

    public final boolean c() {
        String lastSignedDcsUserId;
        if (a().getLastSignedDcsUserAuth() != null || (lastSignedDcsUserId = a().getLastSignedDcsUserId()) == null || kotlin.text.j.isBlank(lastSignedDcsUserId)) {
            return !Intrinsics.areEqual(this.f67545c.c(), a().getLastSignedDcsUserAuth());
        }
        UserAuthParams userAuthParamsC = this.f67545c.c();
        return !Intrinsics.areEqual(userAuthParamsC != null ? userAuthParamsC.getId() : null, a().getLastSignedDcsUserId());
    }

    public final boolean d() {
        String lastSyncedUserId;
        if (a().getLastUserAuth() != null || (lastSyncedUserId = a().getLastSyncedUserId()) == null || kotlin.text.j.isBlank(lastSyncedUserId)) {
            return !Intrinsics.areEqual(this.f67545c.f(), a().getLastUserAuth());
        }
        UserAuth userAuthF = this.f67545c.f();
        return !Intrinsics.areEqual(userAuthF != null ? userAuthF.getId() : null, a().getLastSyncedUserId());
    }

    public final synchronized boolean e() {
        try {
            this.f67550h = a(this.f67544b.getVersion());
        } catch (Exception unused) {
            f();
            return false;
        }
        return true;
    }

    public final synchronized void f() {
        this.f67550h = new ConsentToken(d2.f65521a.a());
        this.f67547e.c();
    }

    public final void g() {
        if (a().getLastSignedDcsUserAuth() == null && a().getLastSignedDcsUserId() == null) {
            return;
        }
        a().setLastSignedDcsUserAuth(null);
        a().setLastSignedDcsUserId(null);
        i();
    }

    public final void h() {
        ConsentToken consentTokenA = a();
        consentTokenA.setLastSyncDate(null);
        consentTokenA.setLastSyncedUserId(null);
        consentTokenA.setLastSignedDcsUserId(null);
        consentTokenA.setLastSignedDcsUserAuth(null);
        consentTokenA.setLastUserAuth(null);
    }

    @NotNull
    public final synchronized ConsentToken i() {
        a().setTcfVersion(this.f67544b.getVersion());
        try {
            String string = e1.a(a()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SharedPreferences.Editor editorEdit = this.f67548f.edit();
            editorEdit.putString(b(), string);
            editorEdit.apply();
        } catch (Exception e10) {
            Log.e("Unable to save the Didomi token to shared preferences", e10);
        }
        return a();
    }

    public final void j() {
        a().setLastSyncDate(d2.f65521a.a());
        a().setLastUserAuth(this.f67545c.f());
        a().setLastSyncedUserId(null);
    }

    public final void k() {
        a().setUpdated(d2.f65521a.a());
        a().setLastUserAuth(this.f67545c.f());
        a().setLastSyncedUserId(null);
    }

    @NotNull
    public final ConsentToken a() {
        ConsentToken consentToken = this.f67550h;
        if (consentToken != null) {
            return consentToken;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentToken");
        return null;
    }

    public final void b(@NotNull UserAuthParams lastSignedDcsUser) {
        Intrinsics.checkNotNullParameter(lastSignedDcsUser, "lastSignedDcsUser");
        a().setLastSignedDcsUserId(null);
        a().setLastSignedDcsUserAuth(lastSignedDcsUser);
        i();
    }

    public final boolean a(@Nullable UserAuthParams userAuthParams) {
        return Intrinsics.areEqual(a().getLastSignedDcsUserAuth(), userAuthParams);
    }

    private final ConsentToken a(int i10) throws Exception {
        try {
            ConsentToken consentTokenA = d1.f65519a.a(this.f67548f.getString(b(), null), this.f67546d);
            if (consentTokenA.getTcfVersion() == i10) {
                if (c1.f65413a.a(consentTokenA.getUpdated(), f1.v(consentTokenA), this.f67543a.b())) {
                    throw new Exception("Consent from shared preferences is older than allowed by configuration");
                }
                return consentTokenA;
            }
            throw new Exception("Invalid TCF version from token");
        } catch (Exception unused) {
            throw new Exception("Could not load the Didomi token from shared preferences");
        }
    }
}
