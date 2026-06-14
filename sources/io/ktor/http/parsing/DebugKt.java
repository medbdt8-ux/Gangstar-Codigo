package io.ktor.http.parsing;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import pa.a;
import pa.b;
import pa.d;
import pa.f;
import pa.g;
import pa.h;
import pa.i;
import pa.m;
import pa.n;
import pa.o;
import pa.q;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugKt {
    private static final void a(int i10, Object obj) {
        System.out.println((Object) (j.repeat(" ", i10) + (i10 / 2) + ": " + obj));
    }

    public static final void printDebug(@NotNull d dVar, int i10) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar instanceof q) {
            a(i10, "STRING[" + Regex.f78249a.escape(((q) dVar).getValue()) + ']');
            return;
        }
        if (dVar instanceof n) {
            a(i10, "STRING[" + ((n) dVar).getValue() + ']');
            return;
        }
        if (dVar instanceof h) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NAMED[");
            h hVar = (h) dVar;
            sb2.append(hVar.getName());
            sb2.append(']');
            a(i10, sb2.toString());
            printDebug(hVar.getGrammar(), i10 + 2);
            return;
        }
        if (dVar instanceof o) {
            a(i10, "SEQUENCE");
            Iterator<T> it = ((o) dVar).getGrammars().iterator();
            while (it.hasNext()) {
                printDebug((d) it.next(), i10 + 2);
            }
            return;
        }
        if (dVar instanceof i) {
            a(i10, "OR");
            Iterator<T> it2 = ((i) dVar).getGrammars().iterator();
            while (it2.hasNext()) {
                printDebug((d) it2.next(), i10 + 2);
            }
            return;
        }
        if (dVar instanceof g) {
            a(i10, "MAYBE");
            printDebug(((g) dVar).getGrammar(), i10 + 2);
            return;
        }
        if (dVar instanceof f) {
            a(i10, "MANY");
            printDebug(((f) dVar).getGrammar(), i10 + 2);
            return;
        }
        if (dVar instanceof b) {
            a(i10, "MANY_NOT_EMPTY");
            printDebug(((b) dVar).getGrammar(), i10 + 2);
            return;
        }
        if (dVar instanceof a) {
            a(i10, "ANY_OF[" + Regex.f78249a.escape(((a) dVar).getValue()) + ']');
            return;
        }
        if (!(dVar instanceof m)) {
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("RANGE[");
        m mVar = (m) dVar;
        sb3.append(mVar.getFrom());
        sb3.append('-');
        sb3.append(mVar.getTo());
        sb3.append(']');
        a(i10, sb3.toString());
    }

    public static /* synthetic */ void printDebug$default(d dVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        printDebug(dVar, i10);
    }
}
