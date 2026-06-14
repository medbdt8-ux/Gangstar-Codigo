package io.ktor.http.parsing.regex;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import pa.b;
import pa.c;
import pa.d;
import pa.f;
import pa.g;
import pa.h;
import pa.i;
import pa.k;
import pa.m;
import pa.n;
import pa.p;
import pa.q;

/* JADX INFO: loaded from: classes10.dex */
public final class RegexParserGeneratorKt {
    private static final void a(Map map, String str, int i10) {
        if (!map.containsKey(str)) {
            map.put(str, new ArrayList());
        }
        Integer numValueOf = Integer.valueOf(i10);
        Object obj = map.get(str);
        Intrinsics.checkNotNull(obj);
        ((Collection) obj).add(numValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final a b(d dVar, Map map, int i10, boolean z10) {
        char c10;
        if (dVar instanceof q) {
            return new a(Regex.f78249a.escape(((q) dVar).getValue()), 0, false, 6, null);
        }
        if (dVar instanceof n) {
            return new a(((n) dVar).getValue(), 0, false, 6, null);
        }
        if (dVar instanceof h) {
            h hVar = (h) dVar;
            a aVarC = c(hVar.getGrammar(), map, i10 + 1, false, 4, null);
            a(map, hVar.getName(), i10);
            return new a(aVarC.getRegex(), aVarC.getGroupsCount(), true);
        }
        if (dVar instanceof c) {
            StringBuilder sb2 = new StringBuilder();
            int groupsCount = z10 ? i10 + 1 : i10;
            int i11 = 0;
            for (Object obj : ((c) dVar).getGrammars()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    b0.throwIndexOverflow();
                }
                a aVarB = b((d) obj, map, groupsCount, true);
                if (i11 != 0 && (dVar instanceof i)) {
                    sb2.append("|");
                }
                sb2.append(aVarB.getRegex());
                groupsCount += aVarB.getGroupsCount();
                i11 = i12;
            }
            int i13 = groupsCount - i10;
            if (z10) {
                i13--;
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new a(string, i13, z10);
        }
        if (dVar instanceof p) {
            if (dVar instanceof g) {
                c10 = '?';
            } else if (dVar instanceof f) {
                c10 = '*';
            } else {
                if (!(dVar instanceof b)) {
                    throw new IllegalStateException(("Unsupported simple grammar element: " + dVar).toString());
                }
                c10 = '+';
            }
            a aVarB2 = b(((p) dVar).getGrammar(), map, i10, true);
            return new a(aVarB2.getRegex() + c10, aVarB2.getGroupsCount(), false, 4, null);
        }
        if (dVar instanceof pa.a) {
            return new a('[' + Regex.f78249a.escape(((pa.a) dVar).getValue()) + ']', 0, false, 6, null);
        }
        if (!(dVar instanceof m)) {
            throw new IllegalStateException(("Unsupported grammar element: " + dVar).toString());
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append('[');
        m mVar = (m) dVar;
        sb3.append(mVar.getFrom());
        sb3.append('-');
        sb3.append(mVar.getTo());
        sb3.append(']');
        return new a(sb3.toString(), 0, false, 6, null);
    }

    @NotNull
    public static final k buildRegexParser(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new qa.a(new Regex(c(dVar, linkedHashMap, 0, false, 6, null).getRegex()), linkedHashMap);
    }

    static /* synthetic */ a c(d dVar, Map map, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return b(dVar, map, i10, z10);
    }
}
