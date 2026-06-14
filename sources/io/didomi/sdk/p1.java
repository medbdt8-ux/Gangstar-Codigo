package io.didomi.sdk;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final c9 f67184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67185b;

    static final class a extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f67186a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(0);
            this.f67186a = context;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return h1.a(this.f67186a, "js/dcs-encoder.js");
        }
    }

    public p1(@NotNull Context context, @NotNull c9 javaScriptEngine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(javaScriptEngine, "javaScriptEngine");
        this.f67184a = javaScriptEngine;
        this.f67185b = kotlin.g.lazy(new a(context));
    }

    private final String a() {
        return (String) this.f67185b.getValue();
    }

    @Nullable
    public final Object a(@NotNull String str, int i10, @NotNull jc.c<? super e0<String>> cVar) {
        return this.f67184a.a(kotlin.text.j.trimIndent("\n            " + a() + "\n            var dcs = DcsEncoder.encodeDCS(" + i10 + ", " + str + ");\n            if (error) {\n                JSON.stringify({ error: error });\n            } else {\n                dcs;\n            }\n        "), cVar);
    }
}
