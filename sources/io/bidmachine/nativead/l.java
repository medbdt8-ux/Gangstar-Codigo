package io.bidmachine.nativead;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import io.bidmachine.iab.vast.VastRequest;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface l extends m {
    @Override // io.bidmachine.nativead.m
    @Nullable
    /* synthetic */ Drawable getIconDrawable();

    @Override // io.bidmachine.nativead.m
    @Nullable
    /* synthetic */ Uri getIconUri();

    @Override // io.bidmachine.nativead.m
    @Nullable
    /* synthetic */ Drawable getImageDrawable();

    @Override // io.bidmachine.nativead.m
    @Nullable
    /* synthetic */ Uri getImageUri();

    @Nullable
    VastRequest getVastRequest();

    @Override // io.bidmachine.nativead.m
    @Nullable
    /* synthetic */ Uri getVideoUri();

    void setIconBitmap(@Nullable Bitmap bitmap);

    void setIconUri(@Nullable Uri uri);

    void setImageBitmap(@Nullable Bitmap bitmap);

    void setImageUri(@Nullable Uri uri);

    void setVastRequest(@Nullable VastRequest vastRequest);

    void setVideoUri(@Nullable Uri uri);
}
