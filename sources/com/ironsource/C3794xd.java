package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.OutcomeReceiver;
import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3794xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C7 f39843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final oc.a f39844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final I7 f39845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Executor f39846d;

    /* JADX INFO: renamed from: com.ironsource.xd$a */
    /* synthetic */ class a extends FunctionReferenceImpl implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f39847a = new a();

        a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.xd$b */
    public static final class b implements OutcomeReceiver {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(@NotNull Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C3794xd.this.a(error.getMessage());
        }

        public void onResult(@Nullable Object obj) {
            C3794xd.this.c();
        }
    }

    public C3794xd() {
        this(null, null, null, null, 15, null);
    }

    private final boolean b(Context context) {
        return IronSourceUtils.c(context);
    }

    private final void d() {
        this.f39843a.a(new C3820z5(A5.REGISTER_TRIGGER, (JSONObject) null));
    }

    @SuppressLint({"NewApi"})
    public final void c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        d();
        try {
            MeasurementManager measurementManagerA = C3542j0.a(context);
            if (measurementManagerA == null) {
                a("could not obtain measurement manager");
            } else {
                measurementManagerA.registerTrigger(a(context), this.f39846d, a());
            }
        } catch (Exception e10) {
            a(e10.getMessage());
            C3633o4.d().a(e10);
        }
    }

    public C3794xd(@NotNull C7 eventManager, @NotNull oc.a getTimeFunction, @NotNull I7 serviceProvider, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(getTimeFunction, "getTimeFunction");
        Intrinsics.checkNotNullParameter(serviceProvider, "serviceProvider");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f39843a = eventManager;
        this.f39844b = getTimeFunction;
        this.f39845c = serviceProvider;
        this.f39846d = executor;
    }

    private final String b() {
        ConcurrentHashMap<String, List<String>> concurrentHashMapC = C3603ma.b().c();
        List<String> list = concurrentHashMapC != null ? concurrentHashMapC.get(com.ironsource.mediationsdk.metadata.a.f38140b) : null;
        String str = list != null ? (String) kotlin.collections.b0.first((List) list) : null;
        return str == null ? "" : str;
    }

    private final Uri a(Context context) {
        InterfaceC3805y7 interfaceC3805y7I = this.f39845c.i();
        String strA = IronSourceUtils.a(context);
        Uri uriBuild = new Uri.Builder().scheme("https").authority("android-att.ironsrc.mobi").path("register_trigger").appendQueryParameter("osVersion", Build.VERSION.RELEASE).appendQueryParameter("apiLevel", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("deviceModel", Build.MODEL).appendQueryParameter("sdkVersion", LevelPlay.getSdkVersion()).appendQueryParameter("bundleID", context.getPackageName()).appendQueryParameter(N6.V0, interfaceC3805y7I.I(context)).appendQueryParameter("asid", interfaceC3805y7I.y(context)).appendQueryParameter("auid", interfaceC3805y7I.d(context)).appendQueryParameter("isFirstSession", String.valueOf(b(context))).appendQueryParameter("coppa", b()).appendQueryParameter(N6.f35407j0, String.valueOf(C3542j0.a())).appendQueryParameter("origin", "1").appendQueryParameter("timestamp", String.valueOf(((Number) this.f39844b.invoke()).longValue())).appendQueryParameter(C3411b4.j.f36736x, interfaceC3805y7I.c(context)).appendQueryParameter("deviceCarrier", interfaceC3805y7I.u(context)).appendQueryParameter("connectionType", strA).appendQueryParameter("wifi", String.valueOf(kotlin.text.j.equals(strA, "wifi", true))).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "Builder()\n        .schem…arameter\n        .build()");
        return uriBuild;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C3794xd(C7 c72, oc.a aVar, I7 i72, Executor executor, int i10, kotlin.jvm.internal.l lVar) {
        c72 = (i10 & 1) != 0 ? Ib.f35102s.d().q() : c72;
        aVar = (i10 & 2) != 0 ? a.f39847a : aVar;
        i72 = (i10 & 4) != 0 ? Ib.f35102s.d() : i72;
        if ((i10 & 8) != 0) {
            executor = Executors.newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executor, "newSingleThreadExecutor()");
        }
        this(c72, aVar, i72, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.f39843a.a(new C3820z5(A5.REGISTER_TRIGGER_SUCCESS, (JSONObject) null));
    }

    @SuppressLint({"NewApi"})
    private final OutcomeReceiver a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.f39843a.a(new C3820z5(A5.REGISTER_TRIGGER_FAIL, new JSONObject().put("reason", str)));
    }
}
