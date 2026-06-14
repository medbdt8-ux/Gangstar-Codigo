package io.ktor.client.plugins.websocket;

import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final vd.c f69085b;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            kTypeTypeOf = Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(io.ktor.websocket.k.class, companion.getSTAR())));
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69084a = new AttributeKey("Websocket extensions", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        f69085b = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.websocket.WebSockets");
    }

    @NotNull
    public static final vd.c getLOGGER() {
        return f69085b;
    }
}
