package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f68852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f68853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AttributeKey f68854c;

    public e(@NotNull String name, @NotNull oc.a createConfiguration, @NotNull oc.l body) {
        KType kTypeTypeOf;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createConfiguration, "createConfiguration");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f68852a = createConfiguration;
        this.f68853b = body;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(g.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            KTypeParameter kTypeParameterTypeParameter = Reflection.typeParameter(Reflection.getOrCreateKotlinClass(e.class), "PluginConfigT", KVariance.INVARIANT, false);
            Reflection.setUpperBounds(kTypeParameterTypeParameter, Reflection.typeOf(Object.class));
            kTypeTypeOf = Reflection.typeOf(g.class, companion.invariant(Reflection.typeOf(kTypeParameterTypeParameter)));
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        this.f68854c = new AttributeKey(name, new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    @Override // io.ktor.client.plugins.api.b, io.ktor.client.plugins.HttpClientPlugin
    @NotNull
    public AttributeKey<g> getKey() {
        return this.f68854c;
    }

    @Override // io.ktor.client.plugins.api.b, io.ktor.client.plugins.HttpClientPlugin
    public void install(@NotNull g plugin, @NotNull HttpClient scope) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(scope, "scope");
        plugin.install(scope);
    }

    @Override // io.ktor.client.plugins.api.b, io.ktor.client.plugins.HttpClientPlugin
    @NotNull
    public g prepare(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Object objInvoke = this.f68852a.invoke();
        block.invoke(objInvoke);
        return new g(getKey(), objInvoke, this.f68853b);
    }
}
