package io.ktor.http.parsing;

import io.ktor.http.parsing.ParserDslKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import pa.a;
import pa.b;
import pa.c;
import pa.d;
import pa.e;
import pa.f;
import pa.g;
import pa.h;
import pa.i;
import pa.m;
import pa.o;
import pa.q;

/* JADX INFO: loaded from: classes10.dex */
public final class ParserDslKt {
    @NotNull
    public static final d anyOf(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new a(value);
    }

    @NotNull
    public static final d atLeastOne(@NotNull d grammar) {
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return new b(grammar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d b(l lVar) {
        e eVar = new e();
        lVar.invoke(eVar);
        return maybe(eVar.build());
    }

    public static final /* synthetic */ <T extends c> List<d> flatten(List<? extends d> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (obj instanceof c) {
                b0.addAll(arrayList, ((c) obj).getGrammars());
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final d many(@NotNull d grammar) {
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return new f(grammar);
    }

    @NotNull
    public static final d maybe(@NotNull d grammar) {
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return new g(grammar);
    }

    @NotNull
    public static final d named(@NotNull d dVar, @NotNull String name) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return new h(name, dVar);
    }

    @NotNull
    public static final d or(@NotNull d dVar, @NotNull d grammar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return new i(b0.listOf((Object[]) new d[]{dVar, grammar}));
    }

    @NotNull
    public static final d then(@NotNull String str, @NotNull d grammar) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return then(new q(str), grammar);
    }

    @NotNull
    public static final d to(char c10, char c11) {
        return new m(c10, c11);
    }

    @NotNull
    public static final d maybe(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new g(new q(value));
    }

    @NotNull
    public static final d or(@NotNull d dVar, @NotNull String value) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return or(dVar, new q(value));
    }

    @NotNull
    public static final d then(@NotNull d dVar, @NotNull d grammar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return new o(b0.listOf((Object[]) new d[]{dVar, grammar}));
    }

    @NotNull
    public static final oc.a maybe(@NotNull final l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new oc.a() { // from class: pa.l
            @Override // oc.a
            public final Object invoke() {
                return ParserDslKt.b(block);
            }
        };
    }

    @NotNull
    public static final d or(@NotNull String str, @NotNull d grammar) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(grammar, "grammar");
        return or(new q(str), grammar);
    }

    @NotNull
    public static final d then(@NotNull d dVar, @NotNull String value) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return then(dVar, new q(value));
    }
}
