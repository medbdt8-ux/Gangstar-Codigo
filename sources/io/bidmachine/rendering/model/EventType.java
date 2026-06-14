package io.bidmachine.rendering.model;

import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum EventType implements j {
    OnImpression("on_impression"),
    OnClick("on_click"),
    OnMute("on_mute"),
    OnUnMute("on_unmute"),
    OnPause("on_pause"),
    OnResume("on_resume"),
    OnSkip("on_skip"),
    OnClose("on_close"),
    OnStart("on_start"),
    OnFirstQuartile("on_first_quartile"),
    OnMidpoint("on_midpoint"),
    OnThirdQuartile("on_third_quartile"),
    OnComplete("on_complete"),
    OnProgress("on_progress"),
    OnUseCustomClose("on_use_custom_close"),
    OnScheduled("on_scheduled"),
    OnNavigate("on_navigate"),
    OnExpand("on_expand"),
    OnCollapse("on_collapse");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64583b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64604a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final EventType get(@Nullable String str) {
            return (EventType) UtilsKt.find(EventType.values(), str);
        }

        private a() {
        }
    }

    EventType(String str) {
        this.f64604a = str;
    }

    @Nullable
    public static final EventType get(@Nullable String str) {
        return f64583b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64604a;
    }
}
