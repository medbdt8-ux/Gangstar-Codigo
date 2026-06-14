package f7;

import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.processor.VastAd;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    void onError(@NonNull VastRequest vastRequest, @NonNull IabError iabError);

    void onSuccess(@NonNull VastRequest vastRequest, @NonNull VastAd vastAd);
}
