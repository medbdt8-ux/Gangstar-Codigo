package f7;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.activity.VastView;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    void onClick(@NonNull VastView vastView, @NonNull VastRequest vastRequest, @NonNull e7.d dVar, @NonNull String str);

    void onComplete(@NonNull VastView vastView, @NonNull VastRequest vastRequest);

    void onFinish(@NonNull VastView vastView, @NonNull VastRequest vastRequest, boolean z10);

    void onOrientationRequested(@NonNull VastView vastView, @NonNull VastRequest vastRequest, int i10);

    void onShowFailed(@NonNull VastView vastView, @Nullable VastRequest vastRequest, @NonNull IabError iabError);

    void onShown(@NonNull VastView vastView, @NonNull VastRequest vastRequest);
}
