package c9;

import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    void onAdAppeared(Object obj);

    void onAdClicked(Object obj);

    void onAdDisappeared(Object obj);

    void onAdExpired(Object obj);

    void onAdFailToLoad(Object obj, @NotNull Error error);

    void onAdFailToShow(Object obj, @NotNull Error error);

    void onAdFinished(Object obj);

    void onAdLoaded(Object obj);

    void onAdShown(Object obj);

    void onBrokenCreativeEvent(Object obj, @NotNull BrokenCreativeEvent brokenCreativeEvent);

    void onOpenPrivacySheet(Object obj, @NotNull PrivacySheetParams privacySheetParams);
}
