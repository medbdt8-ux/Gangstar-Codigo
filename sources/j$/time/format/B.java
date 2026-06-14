package j$.time.format;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f77048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f77049b;

    B(Map map) {
        this.f77048a = map;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l10 = (Long) entry2.getKey();
                int i10 = C.f77053d;
                map3.put(str, new AbstractMap.SimpleImmutableEntry(str2, l10));
            }
            ArrayList arrayList2 = new ArrayList(map3.values());
            Collections.sort(arrayList2, C.f77051b);
            map2.put((H) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            map2.put(null, arrayList);
        }
        Collections.sort(arrayList, C.f77051b);
        this.f77049b = map2;
    }

    final String a(long j10, H h10) {
        Map map = (Map) this.f77048a.get(h10);
        if (map != null) {
            return (String) map.get(Long.valueOf(j10));
        }
        return null;
    }

    final Iterator b(H h10) {
        List list = (List) this.f77049b.get(h10);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
