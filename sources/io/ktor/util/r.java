package io.ktor.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f69993a = new r();

    private r() {
    }

    public final int combine(@NotNull Object... objects) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        return kotlin.collections.n.toList(objects).hashCode();
    }
}
