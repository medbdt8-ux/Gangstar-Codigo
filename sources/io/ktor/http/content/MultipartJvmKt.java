package io.ktor.http.content;

import io.ktor.http.content.o;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MultipartJvmKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream b(o.c cVar) {
        return BlockingKt.toInputStream$default((ByteReadChannel) cVar.getProvider().invoke(), null, 1, null);
    }

    @NotNull
    public static final oc.a getStreamProvider(@NotNull final o.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new oc.a() { // from class: io.ktor.http.content.j
            @Override // oc.a
            public final Object invoke() {
                return MultipartJvmKt.b(cVar);
            }
        };
    }

    public static /* synthetic */ void getStreamProvider$annotations(o.c cVar) {
    }
}
