package io.didomi.sdk.consent.google.gcm;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.didomi.sdk.c9;
import io.didomi.sdk.e0;
import io.didomi.sdk.h1;
import io.didomi.sdk.ua;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class PrivacySignalsMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final c9 f65489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final f f65490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Gson f65491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Type f65492d;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f65493a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(0);
            this.f65493a = context;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return h1.a(this.f65493a, "js/privacy-signals.js");
        }
    }

    @c(c = "io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper", f = "PrivacySignalsMapper.kt", i = {0}, l = {35}, m = "map$suspendImpl", n = {"$this"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f65495b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f65497d;

        b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f65495b = obj;
            this.f65497d |= Integer.MIN_VALUE;
            return PrivacySignalsMapper.a(PrivacySignalsMapper.this, null, null, this);
        }
    }

    public PrivacySignalsMapper(@NotNull Context context, @NotNull c9 javaScriptEngine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(javaScriptEngine, "javaScriptEngine");
        this.f65489a = javaScriptEngine;
        this.f65490b = g.lazy(new a(context));
        this.f65491c = new Gson();
        this.f65492d = new TypeToken<Map<String, ? extends Boolean>>() { // from class: io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper$privacySignalsType$1
        }.getType();
    }

    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull jc.c<? super e0<ua>> cVar) {
        return a(this, str, str2, cVar);
    }

    private String a() {
        return (String) this.f65490b.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object a(io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper r4, java.lang.String r5, java.lang.String r6, jc.c<? super io.didomi.sdk.e0<io.didomi.sdk.ua>> r7) {
        /*
            boolean r0 = r7 instanceof io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper.b
            if (r0 == 0) goto L13
            r0 = r7
            io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper$b r0 = (io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper.b) r0
            int r1 = r0.f65497d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65497d = r1
            goto L18
        L13:
            io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper$b r0 = new io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f65495b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f65497d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f65494a
            io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper r4 = (io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2d
            goto L4b
        L2d:
            r4 = move-exception
            goto L7a
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r5 = r4.a(r5, r6)     // Catch: java.lang.Exception -> L2d
            io.didomi.sdk.c9 r6 = r4.f65489a     // Catch: java.lang.Exception -> L2d
            r0.f65494a = r4     // Catch: java.lang.Exception -> L2d
            r0.f65497d = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r7 = r6.a(r5, r0)     // Catch: java.lang.Exception -> L2d
            if (r7 != r1) goto L4b
            return r1
        L4b:
            io.didomi.sdk.e0 r7 = (io.didomi.sdk.e0) r7     // Catch: java.lang.Exception -> L2d
            boolean r5 = r7.c()     // Catch: java.lang.Exception -> L2d
            if (r5 == 0) goto L5e
            io.didomi.sdk.e0$a r4 = io.didomi.sdk.e0.f65594c     // Catch: java.lang.Exception -> L2d
            java.lang.Throwable r5 = r7.a()     // Catch: java.lang.Exception -> L2d
            io.didomi.sdk.e0 r4 = r4.a(r5)     // Catch: java.lang.Exception -> L2d
            return r4
        L5e:
            com.google.gson.Gson r4 = r4.f65491c     // Catch: java.lang.Exception -> L2d
            java.lang.Object r5 = r7.b()     // Catch: java.lang.Exception -> L2d
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L2d
            java.lang.Class<io.didomi.sdk.ua> r6 = io.didomi.sdk.ua.class
            java.lang.Object r4 = r4.fromJson(r5, r6)     // Catch: java.lang.Exception -> L2d
            java.lang.String r5 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L2d
            io.didomi.sdk.ua r4 = (io.didomi.sdk.ua) r4     // Catch: java.lang.Exception -> L2d
            io.didomi.sdk.e0$a r5 = io.didomi.sdk.e0.f65594c     // Catch: java.lang.Exception -> L2d
            io.didomi.sdk.e0 r4 = r5.a(r4)     // Catch: java.lang.Exception -> L2d
            return r4
        L7a:
            io.didomi.sdk.e0$a r5 = io.didomi.sdk.e0.f65594c
            io.didomi.sdk.e0 r4 = r5.a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper.a(io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper, java.lang.String, java.lang.String, jc.c):java.lang.Object");
    }

    private String a(String str, String str2) {
        return j.trimIndent("\n        " + a() + "\n        var privacySignals = PrivacySignals.compute(" + str + ", " + str2 + ");\n        if (error) {\n            JSON.stringify({ error: error });\n        } else {\n            JSON.stringify(privacySignals);\n        }\n    ");
    }
}
