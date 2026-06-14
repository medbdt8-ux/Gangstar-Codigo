package androidx.compose.runtime.saveable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class MapSaverKt {
    @NotNull
    public static final <T> Saver<T, Object> mapSaver(@NotNull final p pVar, @NotNull final l lVar) {
        return ListSaverKt.listSaver(new p() { // from class: androidx.compose.runtime.saveable.MapSaverKt.mapSaver.1
            {
                super(2);
            }

            @Override // oc.p
            @NotNull
            public final List<Object> invoke(@NotNull SaverScope saverScope, T t10) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((Map) pVar.invoke(saverScope, t10)).entrySet()) {
                    arrayList.add(entry.getKey());
                    arrayList.add(entry.getValue());
                }
                return arrayList;
            }
        }, new l() { // from class: androidx.compose.runtime.saveable.MapSaverKt.mapSaver.2
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object] */
            @Override // oc.l
            @Nullable
            public final T invoke(@NotNull List<? extends Object> list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (list.size() % 2 != 0) {
                    throw new IllegalStateException("non-zero remainder");
                }
                for (int i10 = 0; i10 < list.size(); i10 += 2) {
                    Object obj = list.get(i10);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, list.get(i10 + 1));
                }
                return lVar.invoke(linkedHashMap);
            }
        });
    }
}
