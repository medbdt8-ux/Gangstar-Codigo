package b6;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4912a = new ConcurrentHashMap();

    public Object getQueryInfo(String str) {
        return this.f4912a.get(str);
    }

    public void put(String str, Object obj) {
        this.f4912a.put(str, obj);
    }
}
