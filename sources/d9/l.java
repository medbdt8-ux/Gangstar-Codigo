package d9;

import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface l extends c9.a {
    @Override // c9.a
    /* synthetic */ void onAdAppeared(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdClicked(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdDisappeared(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdExpired(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdFailToLoad(Object obj, @NotNull Error error);

    @Override // c9.a
    /* synthetic */ void onAdFailToShow(Object obj, @NotNull Error error);

    @Override // c9.a
    /* synthetic */ void onAdFinished(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdLoaded(Object obj);

    @Override // c9.a
    /* synthetic */ void onAdShown(Object obj);

    @Override // c9.a
    /* synthetic */ void onBrokenCreativeEvent(Object obj, @NotNull BrokenCreativeEvent brokenCreativeEvent);

    @Override // c9.a
    /* synthetic */ void onOpenPrivacySheet(Object obj, @NotNull PrivacySheetParams privacySheetParams);
}
