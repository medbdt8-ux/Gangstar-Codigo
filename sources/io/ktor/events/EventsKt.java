package io.ktor.events;

import kotlin.jvm.internal.Intrinsics;
import ma.a;
import ma.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class EventsKt {
    public static final <T> void raiseCatching(@NotNull c cVar, @NotNull a definition, T t10, @Nullable vd.c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(definition, "definition");
        try {
            cVar.raise(definition, t10);
        } catch (Throwable th) {
            if (cVar2 != null) {
                cVar2.error("Some handlers have thrown an exception", th);
            }
        }
    }

    public static /* synthetic */ void raiseCatching$default(c cVar, a aVar, Object obj, vd.c cVar2, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            cVar2 = null;
        }
        raiseCatching(cVar, aVar, obj, cVar2);
    }
}
