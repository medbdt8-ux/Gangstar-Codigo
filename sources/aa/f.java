package aa;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface f extends c {
    @Override // aa.c
    /* synthetic */ void onAdClicked();

    @Override // aa.c
    /* synthetic */ void onAdExpired();

    @Override // aa.c
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    void onAdLoaded(@Nullable View view);

    @Override // aa.c
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // aa.c
    /* synthetic */ void onAdShown();

    @Override // aa.c
    /* synthetic */ void onBrokenCreativeEvent(@Nullable Map map);

    @Override // aa.c
    /* synthetic */ void setVisibilitySource(@NonNull VisibilitySource visibilitySource);
}
