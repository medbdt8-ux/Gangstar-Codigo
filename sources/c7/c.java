package c7;

import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.PrivacySheetParamsParser;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5078a;

    public c(@NotNull a labelDataMapper) {
        Intrinsics.checkNotNullParameter(labelDataMapper, "labelDataMapper");
        this.f5078a = labelDataMapper;
    }

    @Nullable
    public final PrivacySheetData map(@NotNull Ad.Display.Native.Asset data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String value = data.getData().getValue();
            Intrinsics.checkNotNullExpressionValue(value, "data.data.value");
            PrivacySheetParams json = PrivacySheetParamsParser.parseJson(value);
            if (json == null) {
                return null;
            }
            a aVar = this.f5078a;
            Ad.Display.Native.Asset.LabelAsset label = data.getLabel();
            Intrinsics.checkNotNullExpressionValue(label, "data.label");
            LabelData map = aVar.map(label);
            if (map == null) {
                return null;
            }
            return new PrivacySheetData(map, json);
        } catch (Throwable unused) {
            return null;
        }
    }
}
