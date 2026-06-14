package b9;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    @NonNull
    aa.c createUnifiedCallback(@NonNull AdProcessCallback adProcessCallback);

    @Nullable
    Map<String, Object> getCustomParams();

    b getParams();

    void hide();

    void load(@NonNull ContextProvider contextProvider, @NonNull aa.d dVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable;

    void onClicked();

    void onClosed(boolean z10);

    void onDestroy();

    void onExpired();

    void onFinished();

    void onImpression();

    void onShowFailed();

    void onShown();
}
