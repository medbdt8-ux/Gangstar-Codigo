package com.moloco.sdk.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f48995a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.i0
        @Override // oc.a
        public final Object invoke() {
            return q.a();
        }
    });

    public static final Json a() {
        return JsonKt.Json$default(null, new oc.l() { // from class: com.moloco.sdk.internal.j0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return q.a((JsonBuilder) obj);
            }
        }, 1, null);
    }

    @NotNull
    public static final Json b() {
        return c();
    }

    public static final Json c() {
        return (Json) f48995a.getValue();
    }

    public static final kotlin.m a(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setLenient(true);
        Json.setIgnoreUnknownKeys(true);
        return kotlin.m.f77947a;
    }
}
