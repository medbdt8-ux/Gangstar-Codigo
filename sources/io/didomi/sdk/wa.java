package io.didomi.sdk;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f68321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final PrivacySignalsMapper f68322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Gson f68323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f68324d;

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.consent.google.gcm.PrivacySignalsRepository", f = "PrivacySignalsRepository.kt", i = {}, l = {36}, m = "getPrivacySignals", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f68325a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f68327c;

        a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f68325a = obj;
            this.f68327c |= Integer.MIN_VALUE;
            return wa.this.a(null, this);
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
            JsonObject jsonObjectA = wa.this.f68321a.b().c().b().a().a();
            String json = jsonObjectA != null ? wa.this.f68323c.toJson((JsonElement) jsonObjectA) : null;
            return json == null ? "{\"analytics\":{\"type\":\"vendors\",\"ids\":[\"googleana-4TXnJigR\"]},\"ad\":{\"type\":\"vendors\",\"ids\":[\"google\"]},\"ad_user_data\":{\"type\":\"vendors\",\"ids\":[\"google\"]},\"ad_personalization\":{\"type\":\"vendors\",\"ids\":[\"google\"]},\"personalization\":{\"type\":\"vendors\",\"ids\":[\"google\"]},\"functionality\":{\"type\":\"vendors\",\"ids\":[\"google\"]},\"security\":{\"type\":\"static\",\"value\":true}}" : json;
        }
    }

    public wa(@NotNull n0 configurationRepository, @NotNull PrivacySignalsMapper privacySignalsMapper) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(privacySignalsMapper, "privacySignalsMapper");
        this.f68321a = configurationRepository;
        this.f68322b = privacySignalsMapper;
        this.f68323c = new Gson();
        this.f68324d = kotlin.g.lazy(new b());
    }

    private final String a() {
        return (String) this.f68324d.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull io.didomi.sdk.models.b r5, @org.jetbrains.annotations.NotNull jc.c<? super io.didomi.sdk.ua> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.didomi.sdk.wa.a
            if (r0 == 0) goto L13
            r0 = r6
            io.didomi.sdk.wa$a r0 = (io.didomi.sdk.wa.a) r0
            int r1 = r0.f68327c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f68327c = r1
            goto L18
        L13:
            io.didomi.sdk.wa$a r0 = new io.didomi.sdk.wa$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f68325a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f68327c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.google.gson.Gson r6 = r4.f68323c
            java.lang.String r5 = r6.toJson(r5)
            io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper r6 = r4.f68322b
            java.lang.String r2 = r4.a()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.f68327c = r3
            java.lang.Object r6 = r6.a(r2, r5, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            io.didomi.sdk.e0 r6 = (io.didomi.sdk.e0) r6
            boolean r5 = r6.c()
            r0 = 0
            if (r5 == 0) goto L81
            java.lang.Throwable r5 = r6.a()
            java.lang.String r5 = r5.getMessage()
            if (r5 == 0) goto L77
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Impossible to retrieve Privacy signals ("
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = "), check your configuration"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            if (r5 != 0) goto L79
        L77:
            java.lang.String r5 = "Impossible to retrieve Privacy signals, check your configuration"
        L79:
            java.lang.Throwable r6 = r6.a()
            io.didomi.sdk.Log.e(r5, r6)
            return r0
        L81:
            java.lang.Object r5 = r6.b()     // Catch: java.lang.Exception -> L86
            return r5
        L86:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()
            if (r6 != 0) goto L8f
            java.lang.String r6 = "Unknown error while getting Privacy Signals"
        L8f:
            io.didomi.sdk.Log.e(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.wa.a(io.didomi.sdk.models.b, jc.c):java.lang.Object");
    }
}
