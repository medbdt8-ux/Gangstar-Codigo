package aa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface i extends c {
    @Override // aa.c
    /* synthetic */ void onAdClicked();

    void onAdClosed();

    @Override // aa.c
    /* synthetic */ void onAdExpired();

    void onAdFinished();

    @Override // aa.c
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    void onAdLoaded();

    @Override // aa.c
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // aa.c
    /* synthetic */ void onAdShown();

    @Override // aa.c
    /* synthetic */ void onBrokenCreativeEvent(@Nullable Map map);

    @Override // aa.c
    /* synthetic */ void setVisibilitySource(@NonNull VisibilitySource visibilitySource);
}
