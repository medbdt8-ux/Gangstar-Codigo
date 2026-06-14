package aa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void onAdClicked();

    void onAdExpired();

    void onAdLoadFailed(@NonNull BMError bMError);

    void onAdShowFailed(@NonNull BMError bMError);

    void onAdShown();

    void onBrokenCreativeEvent(@Nullable Map<String, Object> map);

    void setVisibilitySource(@NonNull VisibilitySource visibilitySource);
}
