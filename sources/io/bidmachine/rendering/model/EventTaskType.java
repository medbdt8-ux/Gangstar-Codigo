package io.bidmachine.rendering.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.j;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public enum EventTaskType implements j {
    Track("track"),
    Open("open"),
    NotifyOpen("notify_open"),
    Skip("skip"),
    Close("close"),
    Mute(CampaignEx.JSON_NATIVE_VIDEO_MUTE),
    UnMute(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE),
    Repeat("repeat"),
    Show("show"),
    Hide("hide"),
    Progress("progress"),
    Schedule("schedule"),
    Start("start"),
    LockVisibility("lock_visibility"),
    UnlockVisibility("unlock_visibility"),
    SimulateClick("simulate_click"),
    OpenPrivacySheet("open_privacy_sheet"),
    ToggleStateGroups("toggle_state_groups"),
    Expand("expand"),
    Collapse("collapse");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f64560b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64582a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @Nullable
        public final EventTaskType get(@Nullable String str) {
            return (EventTaskType) UtilsKt.find(EventTaskType.values(), str);
        }

        private a() {
        }
    }

    EventTaskType(String str) {
        this.f64582a = str;
    }

    @Nullable
    public static final EventTaskType get(@Nullable String str) {
        return f64560b.get(str);
    }

    @Override // io.bidmachine.util.j
    @NotNull
    public String getKey() {
        return this.f64582a;
    }
}
