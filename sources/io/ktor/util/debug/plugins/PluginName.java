package io.ktor.util.debug.plugins;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PluginName extends kotlin.coroutines.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f69898f = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69899e;

    public static final class a implements CoroutineContext.a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginName(@NotNull String pluginName) {
        super(f69898f);
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        this.f69899e = pluginName;
    }

    public static /* synthetic */ PluginName copy$default(PluginName pluginName, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pluginName.f69899e;
        }
        return pluginName.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f69899e;
    }

    @NotNull
    public final PluginName copy(@NotNull String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return new PluginName(pluginName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PluginName) && Intrinsics.areEqual(this.f69899e, ((PluginName) obj).f69899e);
    }

    @NotNull
    public final String getPluginName() {
        return this.f69899e;
    }

    public int hashCode() {
        return this.f69899e.hashCode();
    }

    @NotNull
    public String toString() {
        return "PluginName(" + this.f69899e + ')';
    }
}
