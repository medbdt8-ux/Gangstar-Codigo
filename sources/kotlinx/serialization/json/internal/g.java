package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f79564c = new g();

    private g() {
    }

    public final void release(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        a(array);
    }

    @NotNull
    public final byte[] take() {
        return super.b(8196);
    }
}
