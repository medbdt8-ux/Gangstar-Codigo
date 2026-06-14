package io.ktor.websocket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketExtensionHeaderKt {
    @NotNull
    public static final List<n> parseWebSocketExtensions(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List listSplit$default = kotlin.text.j.split$default((CharSequence) value, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = kotlin.text.j.split$default((CharSequence) it.next(), new String[]{";"}, false, 0, 6, (Object) null);
            String string = kotlin.text.j.trim((String) b0.first(listSplit$default2)).toString();
            List listDrop = b0.drop(listSplit$default2, 1);
            ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(listDrop, 10));
            Iterator it2 = listDrop.iterator();
            while (it2.hasNext()) {
                arrayList2.add(kotlin.text.j.trim((String) it2.next()).toString());
            }
            arrayList.add(new n(string, arrayList2));
        }
        return arrayList;
    }
}
