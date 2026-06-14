package io.didomi.sdk;

import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private UserAuth f66244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private UserAuthParams f66245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f66246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Boolean f66247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private UserAuthParams[] f66248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private String f66249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private kk f66250g;

    public void a(@Nullable UserAuthParams userAuthParams) {
        this.f66245b = userAuthParams;
    }

    public void b(@Nullable UserAuth userAuth) {
        this.f66244a = userAuth;
        this.f66249f = userAuth != null ? yk.a(userAuth) : null;
    }

    @Nullable
    public UserAuthParams c() {
        return this.f66245b;
    }

    @Nullable
    public Boolean d() {
        return this.f66247d;
    }

    @Nullable
    public UserAuthParams[] e() {
        return this.f66248e;
    }

    @Nullable
    public UserAuth f() {
        return this.f66244a;
    }

    @Nullable
    public final String g() {
        return this.f66249f;
    }

    public boolean h() {
        return this.f66246c;
    }

    public void i() {
        kk kkVar = this.f66250g;
        if (kkVar != null) {
            Log.d$default("revertUser: " + kkVar, null, 2, null);
            a(kkVar.a());
            a(kkVar.b());
            b(kkVar.c());
            a(kkVar.d());
        }
        this.f66250g = null;
    }

    public void a(boolean z10) {
        this.f66246c = z10;
    }

    public void a(@Nullable Boolean bool) {
        this.f66247d = bool;
    }

    public void b() {
        b(null);
        a((UserAuthParams) null);
        a(false);
        a((Boolean) null);
        a((UserAuthParams[]) null);
        this.f66250g = null;
    }

    public void a(@Nullable UserAuthParams[] userAuthParamsArr) {
        this.f66248e = userAuthParamsArr;
    }

    public void a(@NotNull UserAuth userAuth) {
        Intrinsics.checkNotNullParameter(userAuth, "userAuth");
        a((UserAuthParams) null);
        a(Boolean.FALSE);
        a(false);
        b(userAuth);
    }

    public void a(@NotNull DidomiUserParameters userParameters) {
        Intrinsics.checkNotNullParameter(userParameters, "userParameters");
        a(Boolean.FALSE);
        a(userParameters.getDcsUserAuth());
        b(userParameters.getUserAuth());
        a(Intrinsics.areEqual(userParameters.isUnderage(), Boolean.TRUE));
    }

    public void a() {
        kk kkVar = new kk(c(), d(), f(), h());
        this.f66250g = kkVar;
        Log.d$default("saveCurrentUser: " + kkVar, null, 2, null);
    }
}
