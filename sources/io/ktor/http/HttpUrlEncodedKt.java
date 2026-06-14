package io.ktor.http;

import com.ironsource.C3411b4;
import com.ironsource.D5;
import io.ktor.http.HttpUrlEncodedKt;
import io.ktor.http.Parameters;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import na.h0;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpUrlEncodedKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String strEncodeURLParameter = CodecsKt.encodeURLParameter((String) it.getFirst(), true);
        if (it.getSecond() == null) {
            return strEncodeURLParameter;
        }
        return strEncodeURLParameter + D5.T + CodecsKt.encodeURLParameterValue(String.valueOf(it.getSecond()));
    }

    @NotNull
    public static final String formUrlEncode(@NotNull List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb2 = new StringBuilder();
        formUrlEncodeTo(list, sb2);
        return sb2.toString();
    }

    public static final void formUrlEncodeTo(@NotNull List<Pair<String, String>> list, @NotNull Appendable out) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        b0.joinTo(list, out, (124 & 2) != 0 ? ", " : C3411b4.j.f36698c, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new l() { // from class: na.e0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return HttpUrlEncodedKt.b((Pair) obj);
            }
        });
    }

    @NotNull
    public static final Parameters parseUrlEncodedParameters(@NotNull String str, @NotNull Charset defaultEncoding, int i10) {
        Object next;
        String name;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(defaultEncoding, "defaultEncoding");
        List<String> listSplit$default = j.split$default((CharSequence) str, new String[]{C3411b4.j.f36698c}, false, i10, 2, (Object) null);
        ArrayList<Pair> arrayList = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
        for (String str2 : listSplit$default) {
            arrayList.add(TuplesKt.to(j.substringBefore$default(str2, C3411b4.j.f36696b, (String) null, 2, (Object) null), j.substringAfter(str2, C3411b4.j.f36696b, "")));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Pair) next).getFirst(), "_charset_")) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null || (name = (String) pair.getSecond()) == null) {
            name = CharsetJVMKt.getName(defaultEncoding);
        }
        Charset charsetForName = CharsetJVMKt.forName(kotlin.text.c.f78270a, name);
        Parameters.a aVar = Parameters.f69480b;
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        for (Pair pair2 : arrayList) {
            h0VarParametersBuilder$default.append(CodecsKt.decodeURLQueryComponent$default((String) pair2.component1(), 0, 0, false, charsetForName, 7, null), CodecsKt.decodeURLQueryComponent$default((String) pair2.component2(), 0, 0, false, charsetForName, 7, null));
        }
        return h0VarParametersBuilder$default.build();
    }

    public static /* synthetic */ Parameters parseUrlEncodedParameters$default(String str, Charset charset, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = kotlin.text.c.f78271b;
        }
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        return parseUrlEncodedParameters(str, charset, i10);
    }

    @NotNull
    public static final String formUrlEncode(@NotNull Parameters parameters) {
        Intrinsics.checkNotNullParameter(parameters, "<this>");
        Set<Map.Entry> setEntries = parameters.entries();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntries) {
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(TuplesKt.to(entry.getKey(), (String) it.next()));
            }
            b0.addAll(arrayList, arrayList2);
        }
        return formUrlEncode(arrayList);
    }

    public static final void formUrlEncodeTo(@NotNull Parameters parameters, @NotNull Appendable out) {
        Intrinsics.checkNotNullParameter(parameters, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        formUrlEncodeTo((Set<? extends Map.Entry<String, ? extends List<String>>>) parameters.entries(), out);
    }

    public static final void formUrlEncodeTo(@NotNull h0 h0Var, @NotNull Appendable out) {
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        formUrlEncodeTo((Set<? extends Map.Entry<String, ? extends List<String>>>) h0Var.entries(), out);
    }

    public static final void formUrlEncodeTo(@NotNull Set<? extends Map.Entry<String, ? extends List<String>>> set, @NotNull Appendable out) {
        List listListOf;
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listListOf = b0.listOf(TuplesKt.to(str, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(TuplesKt.to(str, (String) it2.next()));
                }
                listListOf = arrayList2;
            }
            b0.addAll(arrayList, listListOf);
        }
        formUrlEncodeTo(arrayList, out);
    }
}
