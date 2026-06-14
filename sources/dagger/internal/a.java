package dagger.internal;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f54377a;

    /* JADX INFO: renamed from: dagger.internal.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0766a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final LinkedHashMap f54378a;

        AbstractC0766a(int i10) {
            this.f54378a = DaggerCollections.newLinkedHashMapWithExpectedSize(i10);
        }

        AbstractC0766a put(Object obj, c cVar) {
            this.f54378a.put(Preconditions.checkNotNull(obj, "key"), (c) Preconditions.checkNotNull(cVar, IronSourceConstants.EVENTS_PROVIDER));
            return this;
        }

        AbstractC0766a putAll(c cVar) {
            if (cVar instanceof DelegateFactory) {
                return putAll(((DelegateFactory) cVar).a());
            }
            this.f54378a.putAll(((a) cVar).f54377a);
            return this;
        }
    }

    a(Map map) {
        this.f54377a = Collections.unmodifiableMap(map);
    }

    final Map b() {
        return this.f54377a;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public abstract /* synthetic */ Object get();
}
