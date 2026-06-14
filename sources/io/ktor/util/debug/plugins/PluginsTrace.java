package io.ktor.util.debug.plugins;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PluginsTrace extends kotlin.coroutines.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f69907f = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f69908e;

    public static final class a implements CoroutineContext.a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PluginsTrace() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PluginsTrace copy$default(PluginsTrace pluginsTrace, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pluginsTrace.f69908e;
        }
        return pluginsTrace.copy(list);
    }

    @NotNull
    public final List<PluginTraceElement> component1() {
        return this.f69908e;
    }

    @NotNull
    public final PluginsTrace copy(@NotNull List<PluginTraceElement> eventOrder) {
        Intrinsics.checkNotNullParameter(eventOrder, "eventOrder");
        return new PluginsTrace(eventOrder);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PluginsTrace) && Intrinsics.areEqual(this.f69908e, ((PluginsTrace) obj).f69908e);
    }

    @NotNull
    public final List<PluginTraceElement> getEventOrder() {
        return this.f69908e;
    }

    public int hashCode() {
        return this.f69908e.hashCode();
    }

    @NotNull
    public String toString() {
        return "PluginsTrace(" + b0.joinToString$default(this.f69908e, null, null, null, 0, null, null, 63, null) + ')';
    }

    public /* synthetic */ PluginsTrace(List list, int i10, l lVar) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginsTrace(@NotNull List<PluginTraceElement> eventOrder) {
        super(f69907f);
        Intrinsics.checkNotNullParameter(eventOrder, "eventOrder");
        this.f69908e = eventOrder;
    }
}
