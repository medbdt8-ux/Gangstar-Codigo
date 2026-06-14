package io.didomi.sdk;

import com.google.gson.Gson;
import com.vungle.ads.internal.protos.Sdk;
import io.didomi.sdk.config.app.SyncConfiguration;
import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.sync.model.ResponseUser;
import io.didomi.sdk.user.sync.model.SyncError;
import io.didomi.sdk.user.sync.model.SyncResponse;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class qe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g1 f67385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final z7 f67386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Gson f67387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67390g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f67391c = new a("NOT_NEEDED", 0, null, null, 3, null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f67392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f67393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f67394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f67395g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f67396h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ a[] f67397i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ kc.a f67398j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private ResponseUser f67399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f67400b;

        /* JADX WARN: Multi-variable type inference failed */
        static {
            int i10 = 3;
            kotlin.jvm.internal.l lVar = null;
            ResponseUser responseUser = null;
            String str = null;
            f67392d = new a("NEW_USER", 1, responseUser, str, i10, lVar);
            int i11 = 3;
            kotlin.jvm.internal.l lVar2 = null;
            String str2 = null;
            f67393e = new a("ALREADY_SYNCED", 2, 0 == true ? 1 : 0, str2, i11, lVar2);
            f67394f = new a("TOKEN_EXPIRED", 3, responseUser, str, i10, lVar);
            f67395g = new a("SUCCESS", 4, 0 == true ? 1 : 0, str2, i11, lVar2);
            f67396h = new a("ERROR", 5, responseUser, str, i10, lVar);
            a[] aVarArrA = a();
            f67397i = aVarArrA;
            f67398j = EnumEntriesKt.enumEntries(aVarArrA);
        }

        private a(String str, int i10, ResponseUser responseUser, String str2) {
            this.f67399a = responseUser;
            this.f67400b = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f67391c, f67392d, f67393e, f67394f, f67395g, f67396h};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f67397i.clone();
        }

        @Nullable
        public final String b() {
            return this.f67400b;
        }

        @Nullable
        public final ResponseUser c() {
            return this.f67399a;
        }

        /* synthetic */ a(String str, int i10, ResponseUser responseUser, String str2, int i11, kotlin.jvm.internal.l lVar) {
            this(str, i10, (i11 & 1) != 0 ? null : responseUser, (i11 & 2) != 0 ? null : str2);
        }

        public final void a(@Nullable String str) {
            this.f67400b = str;
        }

        public final void a(@Nullable ResponseUser responseUser) {
            this.f67399a = responseUser;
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
            return qe.this.f67385b.a() + "sync";
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.user.sync.SyncRepository", f = "SyncRepository.kt", i = {0}, l = {Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m = "doSync$android_release", n = {"this"}, s = {"L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f67402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f67403b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f67405d;

        c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f67403b = obj;
            this.f67405d |= Integer.MIN_VALUE;
            return qe.this.a(null, this);
        }
    }

    public static final class d implements c8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jc.c<e0<SyncResponse>> f67407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oe f67408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f67409d;

        /* JADX WARN: Multi-variable type inference failed */
        d(jc.c<? super e0<SyncResponse>> cVar, oe oeVar, String str) {
            this.f67407b = cVar;
            this.f67408c = oeVar;
            this.f67409d = str;
        }

        @Override // io.didomi.sdk.c8
        public void a(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                SyncResponse syncResponse = (SyncResponse) qe.this.f67387d.fromJson(response, SyncResponse.class);
                if (syncResponse == null) {
                    Log.e$default("Error syncing data from server. empty response", null, 2, null);
                    jc.c<e0<SyncResponse>> cVar = this.f67407b;
                    Result.a aVar = Result.f77513a;
                    cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Empty response")));
                    return;
                }
                UserAuth userAuthU = this.f67408c.u();
                Log.d$default("Syncing data from server. Existing user for " + (userAuthU != null ? userAuthU.getId() : null), null, 2, null);
                jc.c<e0<SyncResponse>> cVar2 = this.f67407b;
                Result.a aVar2 = Result.f77513a;
                cVar2.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(syncResponse)));
            } catch (Exception e10) {
                Log.e("Error parsing the sync response from the server.", e10);
                jc.c<e0<SyncResponse>> cVar3 = this.f67407b;
                Result.a aVar3 = Result.f77513a;
                cVar3.resumeWith(Result.m8231constructorimpl(e0.f65594c.a((Throwable) new pa(e10))));
            }
        }

        @Override // io.didomi.sdk.c8
        public void b(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                SyncError syncError = (SyncError) qe.this.f67387d.fromJson(response, SyncError.class);
                if (syncError.getCode() != 404 || !Intrinsics.areEqual(syncError.getName(), "NotFound")) {
                    Log.e$default("Error syncing data from server: " + syncError.getMessage(), null, 2, null);
                    jc.c<e0<SyncResponse>> cVar = this.f67407b;
                    Result.a aVar = Result.f77513a;
                    cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(syncError.getMessage())));
                    return;
                }
                UserAuth userAuthU = this.f67408c.u();
                Log.d$default("Syncing data from server. New user for " + (userAuthU != null ? userAuthU.getId() : null), null, 2, null);
                jc.c<e0<SyncResponse>> cVar2 = this.f67407b;
                Result.a aVar2 = Result.f77513a;
                cVar2.resumeWith(Result.m8231constructorimpl(e0.f65594c.a((Throwable) new ve())));
            } catch (Exception e10) {
                Log.e("Error parsing the sync response from the server.", e10);
                jc.c<e0<SyncResponse>> cVar3 = this.f67407b;
                Result.a aVar3 = Result.f77513a;
                cVar3.resumeWith(Result.m8231constructorimpl(e0.f65594c.a((Throwable) new pa(e10))));
            }
        }
    }

    static final class e extends Lambda implements oc.a {
        e() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return qe.this.f67384a.h().getValue();
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SyncConfiguration invoke() {
            return qe.this.f67384a.b().h();
        }
    }

    public qe(@NotNull n0 configurationRepository, @NotNull g1 contextHelper, @NotNull z7 httpRequestHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        this.f67384a = configurationRepository;
        this.f67385b = contextHelper;
        this.f67386c = httpRequestHelper;
        this.f67387d = new Gson();
        this.f67388e = kotlin.g.lazy(new b());
        this.f67389f = kotlin.g.lazy(new e());
        this.f67390g = kotlin.g.lazy(new f());
    }

    private final String a() {
        return (String) this.f67388e.getValue();
    }

    private final String b() {
        return (String) this.f67389f.getValue();
    }

    private final SyncConfiguration c() {
        return (SyncConfiguration) this.f67390g.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull io.didomi.sdk.oe r5, @org.jetbrains.annotations.NotNull jc.c<? super io.didomi.sdk.qe.a> r6) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.qe.a(io.didomi.sdk.oe, jc.c):java.lang.Object");
    }

    @Nullable
    public final Object b(@NotNull oe oeVar, @NotNull jc.c<? super e0<SyncResponse>> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        String json = this.f67387d.toJson(pe.b(oeVar, b()));
        d dVar = new d(eVar, oeVar, json);
        z7 z7Var = this.f67386c;
        String strA = a();
        Intrinsics.checkNotNull(json);
        z7Var.a(strA, json, dVar, c().getTimeout());
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }
}
