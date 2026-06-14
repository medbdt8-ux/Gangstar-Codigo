package io.ktor.http;

import io.ktor.util.StringValues;
import io.ktor.util.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import na.h0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class UrlDecodedParametersBuilderKt {
    private static final void a(d0 d0Var, d0 d0Var2) {
        for (String str : d0Var2.names()) {
            List<String> all = d0Var2.getAll(str);
            if (all == null) {
                all = b0.emptyList();
            }
            String strDecodeURLQueryComponent$default = CodecsKt.decodeURLQueryComponent$default(str, 0, 0, false, null, 15, null);
            List<String> list = all;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.decodeURLQueryComponent$default((String) it.next(), 0, 0, true, null, 11, null));
            }
            d0Var.appendAll(strDecodeURLQueryComponent$default, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(d0 d0Var, StringValues stringValues) {
        for (String str : stringValues.names()) {
            List<String> all = stringValues.getAll(str);
            if (all == null) {
                all = b0.emptyList();
            }
            String strEncodeURLParameter$default = CodecsKt.encodeURLParameter$default(str, false, 1, null);
            List<String> list = all;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.encodeURLParameterValue((String) it.next()));
            }
            d0Var.appendAll(strEncodeURLParameter$default, arrayList);
        }
    }

    @NotNull
    public static final Parameters decodeParameters(@NotNull d0 parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        a(h0VarParametersBuilder$default, parameters);
        return h0VarParametersBuilder$default.build();
    }

    @NotNull
    public static final h0 encodeParameters(@NotNull StringValues parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        b(h0VarParametersBuilder$default, parameters);
        return h0VarParametersBuilder$default;
    }
}
