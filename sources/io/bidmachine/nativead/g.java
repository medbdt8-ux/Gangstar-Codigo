package io.bidmachine.nativead;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.MediaAssetType;
import io.bidmachine.utils.ProtoUtils;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g extends AdRequestParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f63398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f63399b;

    public g(@NonNull AdPlacementConfig adPlacementConfig) {
        super(adPlacementConfig);
        this.f63399b = true;
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        if (adFormat instanceof AdFormat.Native) {
            this.f63398a = ((AdFormat.Native) adFormat).getMediaAssetTypes();
        } else {
            this.f63398a = MediaAssetType.DEFAULT;
        }
    }

    private boolean a(g gVar) {
        return MediaAssetType.isAll(gVar.f63398a) || gVar.f63398a.containsAll(this.f63398a);
    }

    void b(boolean z10) {
        this.f63399b = z10;
    }

    public boolean containsAssetType(@NonNull MediaAssetType mediaAssetType) {
        return this.f63398a.isEmpty() || this.f63398a.contains(mediaAssetType) || this.f63398a.contains(MediaAssetType.All);
    }

    @NonNull
    public List<MediaAssetType> getMediaAssetTypes() {
        return this.f63398a;
    }

    @Override // io.bidmachine.AdRequestParameters
    public boolean isParametersMatched(@NonNull AdRequestParameters adRequestParameters) {
        return super.isParametersMatched(adRequestParameters) && (adRequestParameters instanceof g) && a((g) adRequestParameters);
    }

    @Override // io.bidmachine.AdRequestParameters
    public boolean isPlacementObjectValid(@NonNull Placement placement) throws Throwable {
        return ProtoUtils.isNativePlacement(placement);
    }

    public boolean isValidateAssets() {
        return this.f63399b;
    }

    public g(@NonNull List<MediaAssetType> list) {
        super(AdPlacementConfig.nativeBuilder(list).build());
        this.f63399b = true;
        this.f63398a = list;
    }
}
