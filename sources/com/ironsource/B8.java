package com.ironsource;

import android.app.Activity;
import com.ironsource.C3411b4;
import com.ironsource.C3671q8;
import com.ironsource.F8;
import com.ironsource.G8;
import com.ironsource.Rb;
import com.ironsource.Xd;
import com.ironsource.sdk.IronSourceNetwork;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class B8 implements F8 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f34445j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f34446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Rb f34447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3721t8 f34448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private D8 f34449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f34450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private String f34451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Long f34452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private F8.a f34453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private G8 f34454i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final B8 a() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            com.ironsource.sdk.controller.e controllerManager = IronSourceNetwork.getControllerManager();
            Intrinsics.checkNotNullExpressionValue(controllerManager, "controllerManager");
            return new B8(string, new Qb(string, controllerManager, null, null, 12, null), new C3738u8());
        }

        private a() {
        }
    }

    public B8(@NotNull String id2, @NotNull Rb controller, @NotNull InterfaceC3721t8 eventTracker) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.f34446a = id2;
        this.f34447b = controller;
        this.f34448c = eventTracker;
        controller.a(f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3704s8 d() {
        C3704s8 c3704s8A = new C3704s8().a(D5.f34591x, this.f34451f).a(D5.f34589v, this.f34450e).a(D5.f34590w, C3671q8.e.NativeAd.toString()).a(D5.I, Long.valueOf(j()));
        Intrinsics.checkNotNullExpressionValue(c3704s8A, "ISNEventParams()\n       …CUSTOM_C, loadDuration())");
        return c3704s8A;
    }

    @NotNull
    public static final B8 e() {
        return f34445j.a();
    }

    private final b f() {
        return new b();
    }

    private final c g() {
        return new c();
    }

    private final long j() {
        Long l10 = this.f34452g;
        if (l10 == null) {
            return -1L;
        }
        return Calendar.getInstance().getTimeInMillis() - l10.longValue();
    }

    @Nullable
    public final String h() {
        return this.f34450e;
    }

    @Nullable
    public final String i() {
        return this.f34451f;
    }

    @Override // com.ironsource.F8
    @Nullable
    public F8.a b() {
        return this.f34453h;
    }

    @Override // com.ironsource.F8
    @Nullable
    public D8 c() {
        return this.f34449d;
    }

    public static final class b implements Rb.a {
        b() {
        }

        @Override // com.ironsource.Rb.a
        public void a(@NotNull D8 adData) {
            Intrinsics.checkNotNullParameter(adData, "adData");
            B8.this.f34449d = adData;
            InterfaceC3721t8 interfaceC3721t8 = B8.this.f34448c;
            Xd.a loadAdSuccess = Xd.f36092l;
            Intrinsics.checkNotNullExpressionValue(loadAdSuccess, "loadAdSuccess");
            HashMap<String, Object> mapA = B8.this.d().a();
            Intrinsics.checkNotNullExpressionValue(mapA, "baseEventParams().data");
            interfaceC3721t8.a(loadAdSuccess, mapA);
            F8.a aVarB = B8.this.b();
            if (aVarB != null) {
                aVarB.onNativeAdLoadSuccess(adData);
            }
        }

        @Override // com.ironsource.Rb.a
        public void e() {
            F8.a aVarB = B8.this.b();
            if (aVarB != null) {
                aVarB.onNativeAdClicked();
            }
        }

        @Override // com.ironsource.Rb.a
        public void a(@NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            C3704s8 c3704s8A = B8.this.d().a(D5.A, reason);
            InterfaceC3721t8 interfaceC3721t8 = B8.this.f34448c;
            Xd.a loadAdFailed = Xd.f36087g;
            Intrinsics.checkNotNullExpressionValue(loadAdFailed, "loadAdFailed");
            HashMap<String, Object> mapA = c3704s8A.a();
            Intrinsics.checkNotNullExpressionValue(mapA, "eventParams.data");
            interfaceC3721t8.a(loadAdFailed, mapA);
            F8.a aVarB = B8.this.b();
            if (aVarB != null) {
                aVarB.onNativeAdLoadFailed(reason);
            }
        }

        @Override // com.ironsource.Rb.a
        public void a() {
            F8.a aVarB = B8.this.b();
            if (aVarB != null) {
                aVarB.onNativeAdShown();
            }
        }
    }

    @Override // com.ironsource.F8
    public void a(@Nullable F8.a aVar) {
        this.f34453h = aVar;
    }

    public static final class c implements G8.a {

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f34457a;

            static {
                int[] iArr = new int[G8.b.values().length];
                try {
                    iArr[G8.b.PrivacyIcon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f34457a = iArr;
            }
        }

        c() {
        }

        @Override // com.ironsource.G8.a
        public void a(@NotNull G8.b viewName) throws JSONException {
            Intrinsics.checkNotNullParameter(viewName, "viewName");
            if (a.f34457a[viewName.ordinal()] == 1) {
                B8.this.f34447b.c();
                return;
            }
            JSONObject clickParams = new JSONObject().put("viewName", viewName.b());
            Rb rb2 = B8.this.f34447b;
            Intrinsics.checkNotNullExpressionValue(clickParams, "clickParams");
            rb2.a(clickParams);
        }

        @Override // com.ironsource.G8.a
        public void a(@NotNull gg viewVisibilityParams) {
            Intrinsics.checkNotNullParameter(viewVisibilityParams, "viewVisibilityParams");
            B8.this.f34447b.a(viewVisibilityParams);
        }
    }

    @Override // com.ironsource.F8
    public void a(@NotNull Activity activity, @NotNull JSONObject loadParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        this.f34452g = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.f34450e = loadParams.optString("demandSourceName");
        this.f34451f = loadParams.optString("inAppBidding");
        InterfaceC3721t8 interfaceC3721t8 = this.f34448c;
        Xd.a loadAd = Xd.f36086f;
        Intrinsics.checkNotNullExpressionValue(loadAd, "loadAd");
        HashMap<String, Object> mapA = d().a();
        Intrinsics.checkNotNullExpressionValue(mapA, "baseEventParams().data");
        interfaceC3721t8.a(loadAd, mapA);
        JSONObject jSONObject = new JSONObject(loadParams.toString());
        jSONObject.put(C3411b4.i.f36691y0, String.valueOf(this.f34452g));
        this.f34447b.a(activity, jSONObject);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ B8(String str, Rb rb2, InterfaceC3721t8 interfaceC3721t8, int i10, kotlin.jvm.internal.l lVar) {
        if ((i10 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "randomUUID().toString()");
        }
        this(str, rb2, interfaceC3721t8);
    }

    @Override // com.ironsource.F8
    public void a(@NotNull G8 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> mapA = d().a();
        Intrinsics.checkNotNullExpressionValue(mapA, "baseEventParams().data");
        linkedHashMap.putAll(mapA);
        String string = viewHolder.t().toString();
        Intrinsics.checkNotNullExpressionValue(string, "viewHolder.viewsStatus().toString()");
        linkedHashMap.put(D5.f34592y, string);
        InterfaceC3721t8 interfaceC3721t8 = this.f34448c;
        Xd.a registerAd = Xd.f36094n;
        Intrinsics.checkNotNullExpressionValue(registerAd, "registerAd");
        interfaceC3721t8.a(registerAd, linkedHashMap);
        this.f34454i = viewHolder;
        viewHolder.a(g());
        this.f34447b.a(viewHolder);
    }

    @Override // com.ironsource.F8
    public void a() {
        G8 g82 = this.f34454i;
        if (g82 != null) {
            g82.a((G8.a) null);
        }
        this.f34447b.a();
    }
}
