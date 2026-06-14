package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.Ee;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3761ve {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final U9 f39691a = new U9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3655p9 f39692b = new C3655p9(IronSourceThreadManager.INSTANCE.getInitHandler());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3805y7 f39693c = Ib.f35102s.d().i();

    /* JADX INFO: renamed from: com.ironsource.ve$a */
    public static final class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f39694b;

        a(Runnable runnable) {
            this.f39694b = runnable;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f39694b.run();
        }
    }

    public final void a(@NotNull AbstractRunnableC3403ae safeRunnable) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        a(this, safeRunnable, 0L, 2, (Object) null);
    }

    @NotNull
    public final InterfaceC3805y7 b() {
        return this.f39693c;
    }

    @NotNull
    public final U9 c() {
        return this.f39691a;
    }

    public final void d(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }

    public final void e(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new a(callback), 0L, 2, null);
    }

    public final void f() {
        com.ironsource.mediationsdk.r.m().S();
    }

    public final void g() {
        Ib.f35102s.d().q().a(new C3820z5(A5.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.b(false)));
    }

    public static /* synthetic */ void a(C3761ve c3761ve, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3761ve.a(runnable, j10);
    }

    public final void b(@NotNull AbstractRunnableC3403ae safeRunnable) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        this.f39692b.a(safeRunnable);
    }

    public final void c(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f39692b.b(runnable);
    }

    @Nullable
    public final C3417ba d() {
        return com.ironsource.mediationsdk.r.m().s();
    }

    public final void a(@NotNull Runnable runnable, long j10) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, j10);
    }

    public final void b(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    public final boolean c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return IronSourceUtils.g(context);
    }

    public final void a(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f39692b.a(callback);
    }

    @NotNull
    public final String b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strM = this.f39693c.M(context);
        Intrinsics.checkNotNullExpressionValue(strM, "deviceInfoService.getOrG…UniqueIdentifier(context)");
        return strM;
    }

    public final boolean e() {
        return IronSourceUtils.g();
    }

    public final void a(@NotNull AbstractRunnableC3403ae safeRunnable, long j10) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        this.f39692b.a(safeRunnable, j10);
    }

    public static /* synthetic */ void a(C3761ve c3761ve, AbstractRunnableC3403ae abstractRunnableC3403ae, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3761ve.a(abstractRunnableC3403ae, j10);
    }

    public final void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        K6.a().a(key, value);
    }

    public final void a(long j10, @NotNull Ee.a responseOrigin) {
        Intrinsics.checkNotNullParameter(responseOrigin, "responseOrigin");
        com.ironsource.mediationsdk.r.m().a(j10, responseOrigin);
    }

    @NotNull
    public final String a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strB = com.ironsource.mediationsdk.r.m().b(context);
        Intrinsics.checkNotNullExpressionValue(strB, "getInstance().getAdvertiserId(context)");
        return strB;
    }

    @Nullable
    public final Ee a(@NotNull Context context, @NotNull String appKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return com.ironsource.mediationsdk.r.m().a(context, appKey);
    }

    public final void a(@NotNull C1 reporterSettings) {
        Intrinsics.checkNotNullParameter(reporterSettings, "reporterSettings");
        C3633o4.d().a(reporterSettings.b(), reporterSettings.d(), reporterSettings.c(), reporterSettings.e(), IronSourceUtils.d(), reporterSettings.a(), reporterSettings.g());
    }

    public final void a(@NotNull EnumC3727te initStatus) {
        Intrinsics.checkNotNullParameter(initStatus, "initStatus");
        C3744ue.f39589a.a(initStatus);
    }

    public final void a() {
        C3760vd.c().a();
    }

    public final void a(@NotNull C3489fe error, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(error, "error");
        JSONObject jSONObjectB = IronSourceUtils.b(false);
        try {
            jSONObjectB.put(IronSourceConstants.EVENTS_ERROR_CODE, error.c());
            jSONObjectB.put("reason", error.d());
            String str3 = "";
            if (!TextUtils.isEmpty(str)) {
                str3 = "request=" + str + ";";
            }
            if (!TextUtils.isEmpty(str2)) {
                str3 = str3 + "body=" + str2;
            }
            if (str3.length() > 0) {
                jSONObjectB.put(IronSourceConstants.EVENTS_EXT1, str3);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.getMessage());
        }
        Ib.f35102s.d().q().a(new C3820z5(A5.TROUBLESHOOTING_SERVER_INIT_FAILED, jSONObjectB));
    }
}
