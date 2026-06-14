package io.ktor.serialization;

import io.ktor.websocket.Frame;
import java.nio.charset.Charset;
import jc.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface WebsocketContentConverter {

    public static final class DefaultImpls {
        @Nullable
        public static Object serialize(@NotNull WebsocketContentConverter websocketContentConverter, @NotNull Charset charset, @NotNull ua.a aVar, @Nullable Object obj, @NotNull c<? super Frame> cVar) {
            Intrinsics.checkNotNull(obj);
            return websocketContentConverter.a(charset, aVar, obj, cVar);
        }
    }

    Object a(Charset charset, ua.a aVar, Object obj, c cVar);

    boolean b(Frame frame);

    Object c(Charset charset, ua.a aVar, Frame frame, c cVar);
}
