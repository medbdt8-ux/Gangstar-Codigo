package io.didomi.sdk;

import io.didomi.sdk.models.InternalPurpose;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class rd {
    @NotNull
    public static final List<String> a(@NotNull qd qdVar, @Nullable List<String> list) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(qdVar, "<this>");
        a(qdVar);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (qdVar.d().containsKey((String) obj)) {
                    arrayList.add(obj);
                }
            }
            listEmptyList = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                String str = qdVar.d().get((String) obj2);
                if (str != null) {
                    listEmptyList.add(str);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = kotlin.collections.b0.emptyList();
        }
        return kotlin.collections.b0.toMutableList((Collection) listEmptyList);
    }

    private static final void a(qd qdVar) {
        if (qdVar.d().isEmpty() && qdVar.e().isEmpty()) {
            List<InternalPurpose> listC = qdVar.c();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                String iabId = ((InternalPurpose) obj).getIabId();
                if (iabId != null && !kotlin.text.j.isBlank(iabId)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                InternalPurpose internalPurpose = (InternalPurpose) obj2;
                Map<String, String> mapD = qdVar.d();
                String iabId2 = internalPurpose.getIabId();
                Intrinsics.checkNotNull(iabId2, "null cannot be cast to non-null type kotlin.String");
                mapD.put(iabId2, internalPurpose.getId());
                qdVar.e().put(internalPurpose.getId(), internalPurpose.getIabId());
            }
        }
    }
}
