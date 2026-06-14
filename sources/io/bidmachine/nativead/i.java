package io.bidmachine.nativead;

import androidx.annotation.Nullable;
import io.bidmachine.ImageData;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;

/* JADX INFO: loaded from: classes9.dex */
public interface i extends o {
    @Nullable
    LabelData getAdLabelData();

    @Override // io.bidmachine.nativead.o
    /* synthetic */ String getCallToAction();

    @Nullable
    String getClickUrl();

    @Override // io.bidmachine.nativead.o
    /* synthetic */ String getDescription();

    @Override // io.bidmachine.nativead.o
    @Nullable
    /* synthetic */ ImageData getIcon();

    @Override // io.bidmachine.nativead.o
    @Nullable
    /* synthetic */ ImageData getMainImage();

    @Nullable
    PrivacySheetData getPrivacySheetData();

    @Override // io.bidmachine.nativead.o
    /* synthetic */ float getRating();

    @Override // io.bidmachine.nativead.o
    /* synthetic */ String getTitle();

    @Nullable
    String getVideoAdm();

    @Nullable
    String getVideoUrl();

    @Override // io.bidmachine.nativead.o
    /* synthetic */ boolean hasVideo();
}
