package aa;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.utils.BMError;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface m extends c {
    @Override // aa.c
    /* synthetic */ void onAdClicked();

    @Override // aa.c
    /* synthetic */ void onAdExpired();

    @Override // aa.c
    /* synthetic */ void onAdLoadFailed(@NonNull BMError bMError);

    void onAdLoaded(@NonNull io.bidmachine.nativead.n nVar);

    @Override // aa.c
    /* synthetic */ void onAdShowFailed(@NonNull BMError bMError);

    @Override // aa.c
    /* synthetic */ void onAdShown();

    @Override // aa.c
    /* synthetic */ void onBrokenCreativeEvent(@Nullable Map map);

    @Override // aa.c
    /* synthetic */ void setVisibilitySource(@NonNull VisibilitySource visibilitySource);
}
