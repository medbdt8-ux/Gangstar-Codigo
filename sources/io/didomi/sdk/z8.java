package io.didomi.sdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final z8 f68582a = new z8();

    private z8() {
    }

    public static /* synthetic */ String a(z8 z8Var, List list, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "•";
        }
        return z8Var.a(list, str);
    }

    @NotNull
    public final String a(@NotNull List<String> list, @Nullable String str) {
        List<String> list2;
        Intrinsics.checkNotNullParameter(list, "list");
        if (str != null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(str + " " + ((String) it.next()));
            }
            list2 = arrayList;
        } else {
            list2 = list;
        }
        return kotlin.collections.b0.joinToString$default(list2, "\n", null, null, 0, null, null, 62, null);
    }
}
