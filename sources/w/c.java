package w;

import java.util.Collections;
import java.util.Map;
import w.e;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f83005a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f83006b = new e.a().build();

    class a implements c {
        a() {
        }

        @Override // w.c
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> getHeaders();
}
