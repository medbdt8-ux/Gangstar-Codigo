package io.ktor.client.engine;

import io.ktor.client.plugins.k0;
import io.ktor.util.AttributeKey;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientEngineCapabilityKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f68687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f68688b;

    static {
        KType kTypeMutableCollectionType;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            kTypeMutableCollectionType = Reflection.mutableCollectionType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(e.class, companion.getSTAR())), companion.invariant(Reflection.typeOf(Object.class))));
        } catch (Throwable unused) {
            kTypeMutableCollectionType = null;
        }
        f68687a = new AttributeKey("EngineCapabilities", new ua.a(orCreateKotlinClass, kTypeMutableCollectionType));
        f68688b = s0.setOf(k0.f68977a);
    }

    @NotNull
    public static final Set<e> getDEFAULT_CAPABILITIES() {
        return f68688b;
    }

    @NotNull
    public static final AttributeKey<Map<e, Object>> getENGINE_CAPABILITIES_KEY() {
        return f68687a;
    }
}
