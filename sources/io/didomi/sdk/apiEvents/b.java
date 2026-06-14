package io.didomi.sdk.apiEvents;

import com.google.gson.Gson;
import io.didomi.sdk.Log;
import io.didomi.sdk.a8;
import io.didomi.sdk.apiEvents.ConsentGivenApiEventParameters;
import io.didomi.sdk.g1;
import io.didomi.sdk.i;
import io.didomi.sdk.j;
import io.didomi.sdk.n0;
import io.didomi.sdk.nd;
import io.didomi.sdk.o;
import io.didomi.sdk.p0;
import io.didomi.sdk.q0;
import io.didomi.sdk.r1;
import io.didomi.sdk.wl;
import io.didomi.sdk.z7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final io.didomi.sdk.apiEvents.a f65261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final n0 f65262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final p0 f65263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final g1 f65264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final r1 f65265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final wl f65266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final z7 f65267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final CoroutineDispatcher f65268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Gson f65269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f65270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArrayList<i> f65271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final a f65272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final C0893b f65273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final f f65274n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final f f65275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArrayList<i> f65276p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArraySet<ApiEventType> f65277q;

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return o.d(b.this.f65262b.b().e()).b();
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nd invoke() {
            return b.this.f65266f.h();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.apiEvents.ApiEventsRepository$sendEvents$1", f = "ApiEventsRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65282a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i[] f65285d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, i[] iVarArr, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f65284c = str;
            this.f65285d = iVarArr;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return b.this.new e(this.f65284c, this.f65285d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f65282a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z7 z7Var = b.this.f65267g;
            String str = b.this.f65264d.a() + "events";
            String content = this.f65284c;
            Intrinsics.checkNotNullExpressionValue(content, "$content");
            b bVar = b.this;
            i[] iVarArr = this.f65285d;
            z7.a(z7Var, str, content, bVar.a((i[]) Arrays.copyOf(iVarArr, iVarArr.length)), 0, 8, null);
            return m.f77947a;
        }
    }

    public b(@NotNull io.didomi.sdk.apiEvents.a apiEventsFactory, @NotNull n0 configurationRepository, @NotNull p0 connectivityHelper, @NotNull g1 contextHelper, @NotNull r1 dcsRepository, @NotNull wl vendorRepository, @NotNull z7 httpRequestHelper, @NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(apiEventsFactory, "apiEventsFactory");
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(connectivityHelper, "connectivityHelper");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(dcsRepository, "dcsRepository");
        Intrinsics.checkNotNullParameter(vendorRepository, "vendorRepository");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f65261a = apiEventsFactory;
        this.f65262b = configurationRepository;
        this.f65263c = connectivityHelper;
        this.f65264d = contextHelper;
        this.f65265e = dcsRepository;
        this.f65266f = vendorRepository;
        this.f65267g = httpRequestHelper;
        this.f65268h = coroutineDispatcher;
        this.f65269i = new Gson();
        this.f65271k = new CopyOnWriteArrayList<>();
        this.f65272l = new a();
        this.f65273m = new C0893b();
        this.f65274n = g.lazy(new d());
        this.f65275o = g.lazy(new c());
        this.f65276p = new CopyOnWriteArrayList<>();
        this.f65277q = new CopyOnWriteArraySet<>();
        connectivityHelper.a(this);
    }

    public final void j() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.UI_ACTION_PURPOSE_CATEGORY_CHANGED;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final void k() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.UI_ACTION_PURPOSE_CHANGED;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final void l() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.UI_ACTION_SHOWN_PURPOSES;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final void m() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.UI_ACTION_SHOWN_VENDORS;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final void n() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.UI_ACTION_VENDOR_CHANGED;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public static final class a implements a8 {
        a() {
        }

        @Override // io.didomi.sdk.a8
        public synchronized void a(@NotNull JSONObject... jsonObjects) {
            Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
            b.this.f65265e.a((JSONObject[]) Arrays.copyOf(jsonObjects, jsonObjects.length));
            b.this.f65273m.a((JSONObject[]) Arrays.copyOf(jsonObjects, jsonObjects.length));
        }

        @Override // io.didomi.sdk.a8
        public synchronized void a(@Nullable JSONObject jSONObject) {
            b.this.f65265e.e();
            b.this.f65273m.a(jSONObject);
        }
    }

    private final nd c() {
        return (nd) this.f65274n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        if (this.f65271k.isEmpty()) {
            return;
        }
        this.f65276p.addAll(this.f65271k);
        this.f65271k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (this.f65276p.isEmpty()) {
            return;
        }
        this.f65276p.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        List list = b0.toList(this.f65276p);
        if (list.isEmpty()) {
            return;
        }
        this.f65270j = true;
        i[] iVarArr = (i[]) list.toArray(new i[0]);
        c((i[]) Arrays.copyOf(iVarArr, iVarArr.length));
    }

    @NotNull
    public final String b() {
        return (String) this.f65275o.getValue();
    }

    public final void g() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.CONSENT_ASKED;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, new ConsentAskedApiEventParameters(c().a(), c().c(), c().b(), c().d(), b()), null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final void h() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.PAGE_VIEW;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return;
        }
        b(io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null));
        this.f65277q.add(apiEventType);
    }

    public final boolean i() {
        CopyOnWriteArraySet<ApiEventType> copyOnWriteArraySet = this.f65277q;
        ApiEventType apiEventType = ApiEventType.SYNC_ACKNOWLEDGED;
        if (copyOnWriteArraySet.contains(apiEventType)) {
            return false;
        }
        i iVarA = io.didomi.sdk.apiEvents.a.a(this.f65261a, apiEventType, null, null, false, 12, null);
        this.f65277q.add(apiEventType);
        return b(iVarA);
    }

    private final synchronized boolean b(i... iVarArr) {
        try {
            ArrayList arrayList = new ArrayList();
            for (i iVar : iVarArr) {
                if (!j.a(iVar)) {
                    arrayList.add(iVar);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            if (this.f65270j) {
                this.f65271k.addAll(arrayList);
                return false;
            }
            this.f65276p.addAll(arrayList);
            if (!this.f65263c.c()) {
                a((i[]) Arrays.copyOf(iVarArr, iVarArr.length)).a((JSONObject) null);
                return false;
            }
            this.f65270j = true;
            i[] iVarArr2 = (i[]) this.f65276p.toArray(new i[0]);
            c((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(@NotNull i... apiEvents) {
        String json;
        Intrinsics.checkNotNullParameter(apiEvents, "apiEvents");
        if (apiEvents.length == 0) {
            return;
        }
        if (apiEvents.length == 1) {
            json = this.f65269i.toJson(apiEvents[0]);
        } else {
            json = this.f65269i.toJson(apiEvents);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.f65268h), null, null, new e(json, apiEvents, null), 3, null);
    }

    @Override // io.didomi.sdk.q0
    public synchronized void a() {
        if (this.f65270j) {
            return;
        }
        d();
        f();
    }

    /* JADX INFO: renamed from: io.didomi.sdk.apiEvents.b$b, reason: collision with other inner class name */
    public static final class C0893b implements a8 {
        C0893b() {
        }

        @Override // io.didomi.sdk.a8
        public synchronized void a(@NotNull JSONObject... jsonObjects) {
            Intrinsics.checkNotNullParameter(jsonObjects, "jsonObjects");
            b.this.f65270j = false;
            Log.i$default("API events sent", null, 2, null);
            b.this.e();
            b.this.d();
            b.this.f();
        }

        @Override // io.didomi.sdk.a8
        public synchronized void a(@Nullable JSONObject jSONObject) {
            b.this.f65270j = false;
            Log.i$default("API events queued because previous sending failed", null, 2, null);
            b.this.d();
        }
    }

    public final void a(@NotNull Set<String> enabledPurposeIds, @NotNull Set<String> disabledPurposeIds, @NotNull Set<String> enabledLegitimatePurposeIds, @NotNull Set<String> disabledLegitimatePurposeIds, @NotNull Set<String> enabledVendorIds, @NotNull Set<String> disabledVendorIds, @NotNull Set<String> enabledLegIntVendorIds, @NotNull Set<String> disabledLegIntVendorIds, @NotNull Set<String> previousEnabledPurposeIds, @NotNull Set<String> previousDisabledPurposeIds, @NotNull Set<String> previousEnabledLegitimatePurposeIds, @NotNull Set<String> previousDisabledLegitimatePurposeIds, @NotNull Set<String> previousEnabledVendorIds, @NotNull Set<String> previousDisabledVendorIds, @NotNull Set<String> previousEnabledLegIntVendorIds, @NotNull Set<String> previousDisabledLegIntVendorIds, @Nullable String str) {
        Intrinsics.checkNotNullParameter(enabledPurposeIds, "enabledPurposeIds");
        Intrinsics.checkNotNullParameter(disabledPurposeIds, "disabledPurposeIds");
        Intrinsics.checkNotNullParameter(enabledLegitimatePurposeIds, "enabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(disabledLegitimatePurposeIds, "disabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(enabledVendorIds, "enabledVendorIds");
        Intrinsics.checkNotNullParameter(disabledVendorIds, "disabledVendorIds");
        Intrinsics.checkNotNullParameter(enabledLegIntVendorIds, "enabledLegIntVendorIds");
        Intrinsics.checkNotNullParameter(disabledLegIntVendorIds, "disabledLegIntVendorIds");
        Intrinsics.checkNotNullParameter(previousEnabledPurposeIds, "previousEnabledPurposeIds");
        Intrinsics.checkNotNullParameter(previousDisabledPurposeIds, "previousDisabledPurposeIds");
        Intrinsics.checkNotNullParameter(previousEnabledLegitimatePurposeIds, "previousEnabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(previousDisabledLegitimatePurposeIds, "previousDisabledLegitimatePurposeIds");
        Intrinsics.checkNotNullParameter(previousEnabledVendorIds, "previousEnabledVendorIds");
        Intrinsics.checkNotNullParameter(previousDisabledVendorIds, "previousDisabledVendorIds");
        Intrinsics.checkNotNullParameter(previousEnabledLegIntVendorIds, "previousEnabledLegIntVendorIds");
        Intrinsics.checkNotNullParameter(previousDisabledLegIntVendorIds, "previousDisabledLegIntVendorIds");
        i[] iVarArr = (i[]) this.f65261a.a(new ConsentGivenApiEventParameters(new ConsentGivenApiEventParameters.ConsentStatus(disabledPurposeIds, enabledPurposeIds), new ConsentGivenApiEventParameters.ConsentStatus(disabledLegitimatePurposeIds, enabledLegitimatePurposeIds), new ConsentGivenApiEventParameters.ConsentStatus(previousDisabledPurposeIds, previousEnabledPurposeIds), new ConsentGivenApiEventParameters.ConsentStatus(previousDisabledLegitimatePurposeIds, previousEnabledLegitimatePurposeIds), new ConsentGivenApiEventParameters.ConsentStatus(disabledVendorIds, enabledVendorIds), new ConsentGivenApiEventParameters.ConsentStatus(disabledLegIntVendorIds, enabledLegIntVendorIds), new ConsentGivenApiEventParameters.ConsentStatus(previousDisabledVendorIds, previousEnabledVendorIds), new ConsentGivenApiEventParameters.ConsentStatus(previousDisabledLegIntVendorIds, previousEnabledLegIntVendorIds), str)).toArray(new i[0]);
        b((i[]) Arrays.copyOf(iVarArr, iVarArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a8 a(i... iVarArr) {
        if (this.f65265e.f()) {
            for (i iVar : iVarArr) {
                String dcs = iVar.getUser().getDcs();
                if (dcs != null && !kotlin.text.j.isBlank(dcs) && iVar.getUser().getDcsUser() != null) {
                    return this.f65272l;
                }
            }
        }
        return this.f65273m;
    }
}
