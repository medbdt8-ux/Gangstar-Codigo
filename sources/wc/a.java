package wc;

import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.ThreadContextElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.MDC;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends kotlin.coroutines.a implements ThreadContextElement {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1129a f83170f = new C1129a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f83171e;

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    public static final class C1129a implements CoroutineContext.a {
        public /* synthetic */ C1129a(l lVar) {
            this();
        }

        private C1129a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void a(Map map) {
        if (map == null) {
            MDC.clear();
        } else {
            MDC.setContextMap(map);
        }
    }

    @Nullable
    public final Map<String, String> getContextMap() {
        return this.f83171e;
    }

    public /* synthetic */ a(Map map, int i10, l lVar) {
        this((i10 & 1) != 0 ? MDC.getCopyOfContextMap() : map);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public void restoreThreadContext(@NotNull CoroutineContext coroutineContext, @Nullable Map<String, String> map) {
        a(map);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    @Nullable
    public Map<String, String> updateThreadContext(@NotNull CoroutineContext coroutineContext) {
        Map<String, String> copyOfContextMap = MDC.getCopyOfContextMap();
        a(this.f83171e);
        return copyOfContextMap;
    }

    public a(@Nullable Map<String, String> map) {
        super(f83170f);
        this.f83171e = map;
    }
}
