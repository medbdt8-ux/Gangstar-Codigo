package com.ironsource;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.ironsource.C3621n9;
import com.ironsource.Ee;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3724tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3655p9 f39522a = new C3655p9(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: com.ironsource.tb$a */
    public static final class a extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f39523b;

        a(Runnable runnable) {
            this.f39523b = runnable;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f39523b.run();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.tb$b */
    public static final class b extends AbstractRunnableC3403ae {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.a f39524b;

        b(oc.a aVar) {
            this.f39524b = aVar;
        }

        @Override // com.ironsource.AbstractRunnableC3403ae
        public void a() {
            this.f39524b.invoke();
        }
    }

    public final void a(@NotNull AbstractRunnableC3403ae safeRunnable) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        a(this, safeRunnable, 0L, 2, (Object) null);
    }

    public final void e(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3724tb this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        this$0.f39522a.b(runnable);
    }

    public final void b(@NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        a(this, new Runnable() { // from class: com.ironsource.im
            @Override // java.lang.Runnable
            public final void run() {
                C3724tb.a(this.f37420a, runnable);
            }
        }, 0L, 2, (Object) null);
    }

    public final void c(@NotNull final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        a(this, new Runnable() { // from class: com.ironsource.jm
            @Override // java.lang.Runnable
            public final void run() {
                C3724tb.b(this.f37468a, runnable);
            }
        }, 0L, 2, (Object) null);
    }

    public final void d(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f39522a.b(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C3724tb this$0, Runnable runnable, long j10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        this$0.b(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(final C3724tb this$0, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.ironsource.hm
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                C3724tb.a(this.f37331a, runnable, j10);
            }
        });
    }

    public static /* synthetic */ void a(C3724tb c3724tb, Runnable runnable, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3724tb.a(runnable, j10);
    }

    public final void b(@NotNull AbstractRunnableC3403ae safeRunnable) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        this.f39522a.a(safeRunnable);
    }

    public final void a(@NotNull Runnable runnable, long j10) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(runnable), j10);
    }

    @NotNull
    public final C3489fe b(@NotNull C3489fe error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return error.c() == 2080 ? new C3489fe(error.c(), "serverResponseIsNotValid") : error;
    }

    public final void a(@NotNull Runnable callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f39522a.a(callback);
    }

    public final void a(@NotNull AbstractRunnableC3403ae safeRunnable, long j10) {
        Intrinsics.checkNotNullParameter(safeRunnable, "safeRunnable");
        this.f39522a.a(safeRunnable, j10);
    }

    public final void b(@NotNull String adUnitId, int i10, @Nullable String str) throws JSONException {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("mediationAdUnitId", adUnitId);
        jSONObject.put("isMultipleAdUnits", 1);
        C3627nf.a(A5.TROUBLESHOOTING_AD_UNIT_REWARD_PARSE_ERROR, jSONObject);
    }

    public static /* synthetic */ void a(C3724tb c3724tb, AbstractRunnableC3403ae abstractRunnableC3403ae, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3724tb.a(abstractRunnableC3403ae, j10);
    }

    public static /* synthetic */ void a(C3724tb c3724tb, oc.a aVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        c3724tb.a(aVar, j10);
    }

    public final void a(@NotNull oc.a action, long j10) {
        Intrinsics.checkNotNullParameter(action, "action");
        a((AbstractRunnableC3403ae) new b(action), j10);
    }

    @NotNull
    public final Handler a() {
        return this.f39522a.a();
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C3621n9.a aVar = C3621n9.f38492a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        aVar.a(applicationContext);
    }

    @NotNull
    public final IronSource.a[] a(@NotNull LevelPlay.AdFormat... adFormats) {
        Intrinsics.checkNotNullParameter(adFormats, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (LevelPlay.AdFormat adFormat : adFormats) {
            arrayList.add(a(adFormat));
        }
        return (IronSource.a[]) arrayList.toArray(new IronSource.a[0]);
    }

    @NotNull
    public final IronSource.a a(@NotNull LevelPlay.AdFormat adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        return com.unity3d.mediation.a.a(adFormat);
    }

    public final boolean a(@NotNull AdapterBaseInterface networkAdapter, @NotNull IronSource.a adFormat, @NotNull String providerName) {
        Intrinsics.checkNotNullParameter(networkAdapter, "networkAdapter");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        return C3627nf.a(networkAdapter, adFormat, providerName);
    }

    public static /* synthetic */ void a(C3724tb c3724tb, long j10, Ee.a aVar, long j11, JSONObject jSONObject, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInitSuccessEvent");
        }
        if ((i10 & 8) != 0) {
            jSONObject = new JSONObject();
        }
        c3724tb.a(j10, aVar, j11, jSONObject);
    }

    public final void a(long j10, @NotNull Ee.a responseOrigin, long j11, @NotNull JSONObject data) {
        Intrinsics.checkNotNullParameter(responseOrigin, "responseOrigin");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            data.put("isMultipleAdUnits", 1);
            data.put("duration", j10);
            String strB = responseOrigin.b();
            Intrinsics.checkNotNullExpressionValue(strB, "responseOrigin.value");
            data.put(IronSourceConstants.EVENTS_EXT1, a(strB, j11));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        C3627nf.a(A5.SDK_INIT_SUCCESS, data);
    }

    @NotNull
    public final C3489fe a(@NotNull C3489fe error) {
        C3489fe c3489fe;
        Intrinsics.checkNotNullParameter(error, "error");
        int iC = error.c();
        if (iC == 2070) {
            c3489fe = new C3489fe(error.c(), "noServerResponse");
        } else {
            if (iC != 2110) {
                return error;
            }
            c3489fe = new C3489fe(error.c(), IronSourceConstants.FALSE_AVAILABILITY_REASON_BAD_REQUEST);
        }
        return c3489fe;
    }

    private final String a(String str, long j10) {
        return "responseOrigin=" + str + ";delayTimeAfterInitProcess=" + j10;
    }

    public static /* synthetic */ void a(C3724tb c3724tb, C3489fe c3489fe, long j10, JSONObject jSONObject, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendInitFailedEvent");
        }
        if ((i10 & 4) != 0) {
            jSONObject = new JSONObject();
        }
        c3724tb.a(c3489fe, j10, jSONObject);
    }

    public final void a(@NotNull C3489fe error, long j10, @NotNull JSONObject data) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            data.put(IronSourceConstants.EVENTS_ERROR_CODE, error.c());
            data.put("reason", error.d());
            data.put("isMultipleAdUnits", 1);
            data.put("duration", j10);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        C3627nf.a(A5.SDK_INIT_FAILED, data);
    }

    public final void a(@NotNull String placementName, @NotNull LevelPlay.AdFormat adFormat, int i10, @Nullable String str) throws JSONException {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("placement", placementName);
        jSONObject.put(Ya.f36174f, adFormat.getValue());
        jSONObject.put("adf", C3627nf.c(com.unity3d.mediation.a.a(adFormat)));
        jSONObject.put("isMultipleAdUnits", 1);
        C3627nf.a(A5.TROUBLESHOOTING_PLACEMENT_CAPPING_PARSE_ERROR, jSONObject);
    }

    public final void a(@NotNull String adUnitId, int i10, @Nullable String str) throws JSONException {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("mediationAdUnitId", adUnitId);
        jSONObject.put("isMultipleAdUnits", 1);
        C3627nf.a(A5.TROUBLESHOOTING_AD_UNIT_CAPPING_PARSE_ERROR, jSONObject);
    }
}
