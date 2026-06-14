package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpClientPluginKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f68778a;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Attributes.class);
        try {
            kTypeTypeOf = Reflection.typeOf(Attributes.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68778a = new AttributeKey("ApplicationPluginRegistry", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    @NotNull
    public static final AttributeKey<Attributes> getPLUGIN_INSTALLED_LIST() {
        return f68778a;
    }

    @NotNull
    public static final <B, F> F plugin(@NotNull HttpClient httpClient, @NotNull HttpClientPlugin plugin) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        F f10 = (F) pluginOrNull(httpClient, plugin);
        if (f10 != null) {
            return f10;
        }
        throw new IllegalStateException("Plugin " + plugin + " is not installed. Consider using `install(" + plugin.getKey() + ")` in client config first.");
    }

    @Nullable
    public static final <B, F> F pluginOrNull(@NotNull HttpClient httpClient, @NotNull HttpClientPlugin plugin) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Attributes attributes = (Attributes) httpClient.getAttributes().getOrNull(f68778a);
        if (attributes != null) {
            return (F) attributes.getOrNull(plugin.getKey());
        }
        return null;
    }
}
