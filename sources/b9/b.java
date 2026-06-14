package b9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.ProtoUtils;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.core.e f4958a = new io.bidmachine.core.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4959b = new EnumMap(TrackEventType.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aa.a f4960c = new aa.a();

    public b(@NonNull Ad ad2) {
        AdExtension adExtensionFindFirstAdExtension = ProtoUtils.findFirstAdExtension(ad2);
        if (adExtensionFindFirstAdExtension != null) {
            c(adExtensionFindFirstAdExtension);
        }
        d(ad2.getExt().getFieldsMap());
    }

    protected void a(TrackEventType trackEventType, String str) {
        ProtoUtils.addEvent(this.f4959b, trackEventType, str);
    }

    protected void b(List list) {
        ProtoUtils.prepareEvents(this.f4959b, list);
    }

    protected void c(AdExtension adExtension) {
        this.f4958a.setTimeThresholdSec(Utils.getOrDefault(adExtension.getViewabilityTimeThreshold(), AdExtension.getDefaultInstance().getViewabilityTimeThreshold(), 1L));
        this.f4958a.setPixelThreshold(Utils.getOrDefault(adExtension.getViewabilityPixelThreshold(), AdExtension.getDefaultInstance().getViewabilityPixelThreshold(), 1.0f));
        this.f4958a.setIgnoreWindowFocus(adExtension.getViewabilityIgnoreWindowFocus());
        this.f4958a.setIgnoreOverlap(adExtension.getViewabilityIgnoreOverlap());
        b(adExtension.getEventList());
        getData().put("viewability_time_threshold_sec", Integer.valueOf(adExtension.getViewabilityTimeThreshold()));
        getData().put("viewability_pixel_threshold", Float.valueOf(adExtension.getViewabilityPixelThreshold()));
        getData().put("viewability_ignore_window_focus", Boolean.valueOf(adExtension.getViewabilityIgnoreWindowFocus()));
        getData().put("viewability_ignore_overlap", Boolean.valueOf(adExtension.getViewabilityIgnoreOverlap()));
        getData().put("useNativeClose", Boolean.valueOf(adExtension.getUseNativeClose()));
        getData().put("cacheControl", adExtension.getCreativeLoadingMethod());
        getData().put("placeholderTimeoutSec", Float.valueOf(adExtension.getPlaceholderTimeout()));
        getData().put("skipOffset", Integer.valueOf(adExtension.getSkipoffset()));
        getData().put("companionSkipOffset", Integer.valueOf(adExtension.getCompanionSkipoffset()));
        getData().put("r1", Boolean.valueOf(adExtension.getR1()));
        getData().put("r2", Boolean.valueOf(adExtension.getR2()));
        getData().put("store_url", adExtension.getStoreUrl());
        getData().put("progress_duration", Integer.valueOf(adExtension.getProgressDuration()));
        AdExtension.ControlAsset closeButton = adExtension.getCloseButton();
        if (closeButton != null && closeButton != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("close_button_control_asset", closeButton);
        }
        AdExtension.ControlAsset countdown = adExtension.getCountdown();
        if (countdown != null && countdown != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("countdown_control_asset", countdown);
        }
        AdExtension.ControlAsset progress = adExtension.getProgress();
        if (progress != null && progress != AdExtension.ControlAsset.getDefaultInstance()) {
            getData().put("progress_control_asset", progress);
        }
        Rendering renderingConfiguration = adExtension.getRenderingConfiguration();
        if (renderingConfiguration == null || renderingConfiguration == Rendering.getDefaultInstance()) {
            return;
        }
        getData().put("rendering_configuration", renderingConfiguration);
    }

    protected void d(Map map) {
        Value value = (Value) map.get("omsdk_enabled");
        if (value != null) {
            getData().put("omsdk_enabled", Boolean.valueOf(value.getBoolValue()));
        }
    }

    @NonNull
    public Map<String, Object> getData() {
        return this.f4960c.getParams();
    }

    public int getHeight() {
        return getMediationParams().getInteger("height");
    }

    @NonNull
    public aa.k getMediationParams() {
        return this.f4960c;
    }

    @Nullable
    public List<String> getTrackUrls(@NonNull TrackEventType trackEventType) {
        return (List) this.f4959b.get(trackEventType);
    }

    @NonNull
    public io.bidmachine.core.e getVisibilityParams() {
        return this.f4958a;
    }

    public int getWidth() {
        return getMediationParams().getInteger("width");
    }

    public abstract boolean isValid();

    public void setHeight(int i10) {
        getData().put("height", Integer.valueOf(i10));
    }

    public void setWidth(int i10) {
        getData().put("width", Integer.valueOf(i10));
    }
}
