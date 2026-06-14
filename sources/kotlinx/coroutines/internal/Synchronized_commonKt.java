package kotlinx.coroutines.internal;

import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Synchronized_commonKt {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m8872synchronized(@NotNull Object obj, @NotNull oc.a aVar) {
        T t10;
        synchronized (obj) {
            try {
                t10 = (T) aVar.invoke();
                InlineMarker.finallyStart(1);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        InlineMarker.finallyEnd(1);
        return t10;
    }
}
