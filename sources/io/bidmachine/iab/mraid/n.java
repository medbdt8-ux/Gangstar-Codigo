package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.rendering.model.PrivacySheetParams;

/* JADX INFO: loaded from: classes9.dex */
public interface n {
    void onCalendarEvent(@NonNull m mVar, @NonNull String str, @NonNull e7.d dVar);

    void onClose(@NonNull m mVar);

    void onExpand(@NonNull m mVar);

    void onExpired(@NonNull m mVar, @NonNull IabError iabError);

    void onLoadFailed(@NonNull m mVar, @NonNull IabError iabError);

    void onLoaded(@NonNull m mVar);

    void onOpenPrivacySheet(@NonNull m mVar, @NonNull PrivacySheetParams privacySheetParams);

    void onOpenUrl(@NonNull m mVar, @NonNull String str, @NonNull e7.d dVar);

    void onPlayVideo(@NonNull m mVar, @NonNull String str);

    void onShowFailed(@NonNull m mVar, @NonNull IabError iabError);

    void onShown(@NonNull m mVar);

    void onStorePicture(@NonNull m mVar, @NonNull String str, @NonNull e7.d dVar);
}
