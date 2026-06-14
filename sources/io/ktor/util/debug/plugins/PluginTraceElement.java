package io.ktor.util.debug.plugins;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class PluginTraceElement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PluginEvent f69902c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PluginEvent {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PluginEvent f69903a = new PluginEvent("STARTED", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PluginEvent f69904b = new PluginEvent("FINISHED", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ PluginEvent[] f69905c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a f69906e;

        static {
            PluginEvent[] pluginEventArrD = d();
            f69905c = pluginEventArrD;
            f69906e = EnumEntriesKt.enumEntries(pluginEventArrD);
        }

        private PluginEvent(String str, int i10) {
        }

        private static final /* synthetic */ PluginEvent[] d() {
            return new PluginEvent[]{f69903a, f69904b};
        }

        @NotNull
        public static a getEntries() {
            return f69906e;
        }

        public static PluginEvent valueOf(String str) {
            return (PluginEvent) Enum.valueOf(PluginEvent.class, str);
        }

        public static PluginEvent[] values() {
            return (PluginEvent[]) f69905c.clone();
        }
    }

    public PluginTraceElement(@NotNull String pluginName, @NotNull String handler, @NotNull PluginEvent event) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(event, "event");
        this.f69900a = pluginName;
        this.f69901b = handler;
        this.f69902c = event;
    }

    public static /* synthetic */ PluginTraceElement copy$default(PluginTraceElement pluginTraceElement, String str, String str2, PluginEvent pluginEvent, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pluginTraceElement.f69900a;
        }
        if ((i10 & 2) != 0) {
            str2 = pluginTraceElement.f69901b;
        }
        if ((i10 & 4) != 0) {
            pluginEvent = pluginTraceElement.f69902c;
        }
        return pluginTraceElement.copy(str, str2, pluginEvent);
    }

    @NotNull
    public final String component1() {
        return this.f69900a;
    }

    @NotNull
    public final String component2() {
        return this.f69901b;
    }

    @NotNull
    public final PluginEvent component3() {
        return this.f69902c;
    }

    @NotNull
    public final PluginTraceElement copy(@NotNull String pluginName, @NotNull String handler, @NotNull PluginEvent event) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(event, "event");
        return new PluginTraceElement(pluginName, handler, event);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginTraceElement)) {
            return false;
        }
        PluginTraceElement pluginTraceElement = (PluginTraceElement) obj;
        return Intrinsics.areEqual(this.f69900a, pluginTraceElement.f69900a) && Intrinsics.areEqual(this.f69901b, pluginTraceElement.f69901b) && this.f69902c == pluginTraceElement.f69902c;
    }

    @NotNull
    public final PluginEvent getEvent() {
        return this.f69902c;
    }

    @NotNull
    public final String getHandler() {
        return this.f69901b;
    }

    @NotNull
    public final String getPluginName() {
        return this.f69900a;
    }

    public int hashCode() {
        return (((this.f69900a.hashCode() * 31) + this.f69901b.hashCode()) * 31) + this.f69902c.hashCode();
    }

    @NotNull
    public String toString() {
        return "PluginTraceElement(pluginName=" + this.f69900a + ", handler=" + this.f69901b + ", event=" + this.f69902c + ')';
    }
}
