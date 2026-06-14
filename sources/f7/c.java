package f7;

import androidx.annotation.NonNull;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void onVastLoadFailed(@NonNull VastRequest vastRequest, @NonNull IabError iabError);

    void onVastLoaded(@NonNull VastRequest vastRequest);
}
