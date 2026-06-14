package kotlinx.coroutines.debug.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.u;

/* JADX INFO: loaded from: classes10.dex */
public final class ConcurrentWeakMapKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f78579a = new u("REHASH");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f78580b = new j(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f78581c = new j(Boolean.TRUE);

    /* JADX INFO: Access modifiers changed from: private */
    public static final j a(Object obj) {
        return obj == null ? f78580b : Intrinsics.areEqual(obj, Boolean.TRUE) ? f78581c : new j(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b() {
        throw new UnsupportedOperationException("not implemented");
    }
}
