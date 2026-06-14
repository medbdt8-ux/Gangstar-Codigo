package io.didomi.sdk;

import com.google.gson.Gson;
import io.didomi.sdk.config.app.SyncConfiguration;
import io.didomi.sdk.user.sync.model.BatchSyncResponse;
import io.didomi.sdk.user.sync.model.SyncError;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f68522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g1 f68523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final z7 f68524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Gson f68525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68528g;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return y9.this.f68523b.a() + "consents/users/batch-load";
        }
    }

    public static final class b implements c8 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jc.c<e0<BatchSyncResponse>> f68531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f68532c;

        /* JADX WARN: Multi-variable type inference failed */
        b(jc.c<? super e0<BatchSyncResponse>> cVar, String str) {
            this.f68531b = cVar;
            this.f68532c = str;
        }

        @Override // io.didomi.sdk.c8
        public void a(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                BatchSyncResponse batchSyncResponse = (BatchSyncResponse) y9.this.f68525d.fromJson(response, BatchSyncResponse.class);
                if (batchSyncResponse != null) {
                    jc.c<e0<BatchSyncResponse>> cVar = this.f68531b;
                    Result.a aVar = Result.f77513a;
                    cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(batchSyncResponse)));
                } else {
                    Log.e$default("Error syncing data from server: empty response", null, 2, null);
                    jc.c<e0<BatchSyncResponse>> cVar2 = this.f68531b;
                    Result.a aVar2 = Result.f77513a;
                    cVar2.resumeWith(Result.m8231constructorimpl(e0.f65594c.a("Empty response")));
                }
            } catch (Exception e10) {
                Log.e("Error parsing the sync response from the server.", e10);
                jc.c<e0<BatchSyncResponse>> cVar3 = this.f68531b;
                Result.a aVar3 = Result.f77513a;
                cVar3.resumeWith(Result.m8231constructorimpl(e0.f65594c.a((Throwable) new pa(e10))));
            }
        }

        @Override // io.didomi.sdk.c8
        public void b(@NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                SyncError syncError = (SyncError) y9.this.f68525d.fromJson(response, SyncError.class);
                Log.e$default("Error syncing data from server: " + syncError.getMessage(), null, 2, null);
                jc.c<e0<BatchSyncResponse>> cVar = this.f68531b;
                Result.a aVar = Result.f77513a;
                cVar.resumeWith(Result.m8231constructorimpl(e0.f65594c.a(syncError.getMessage())));
            } catch (Exception e10) {
                Log.e("Error parsing the sync response from the server.", e10);
                jc.c<e0<BatchSyncResponse>> cVar2 = this.f68531b;
                Result.a aVar2 = Result.f77513a;
                cVar2.resumeWith(Result.m8231constructorimpl(e0.f65594c.a((Throwable) new pa(e10))));
            }
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return y9.this.f68522a.h().getValue();
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SyncConfiguration invoke() {
            return y9.this.f68522a.b().h();
        }
    }

    public y9(@NotNull n0 configurationRepository, @NotNull g1 contextHelper, @NotNull z7 httpRequestHelper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(httpRequestHelper, "httpRequestHelper");
        this.f68522a = configurationRepository;
        this.f68523b = contextHelper;
        this.f68524c = httpRequestHelper;
        this.f68525d = new Gson();
        this.f68526e = kotlin.g.lazy(new a());
        this.f68527f = kotlin.g.lazy(new c());
        this.f68528g = kotlin.g.lazy(new d());
    }

    private final String a() {
        return (String) this.f68526e.getValue();
    }

    private final String b() {
        return (String) this.f68527f.getValue();
    }

    private final SyncConfiguration c() {
        return (SyncConfiguration) this.f68528g.getValue();
    }

    @Nullable
    public final Object a(@NotNull w9 w9Var, @NotNull jc.c<? super e0<BatchSyncResponse>> cVar) {
        jc.e eVar = new jc.e(kotlin.coroutines.intrinsics.a.intercepted(cVar));
        String json = this.f68525d.toJson(x9.a(w9Var, b()));
        b bVar = new b(eVar, json);
        z7 z7Var = this.f68524c;
        String strA = a();
        Intrinsics.checkNotNull(json);
        z7Var.a(strA, json, bVar, c().getTimeout());
        Object orThrow = eVar.getOrThrow();
        if (orThrow == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return orThrow;
    }
}
