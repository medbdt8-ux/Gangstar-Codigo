package com.hyprmx.android.sdk.footer;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public interface FooterContract {

    @Keep
    public interface NavigationPresenter {
        void didTapBack();

        void didTapForward();

        void didTapIcon(int i10);
    }

    @Keep
    public interface Presenter {
        void didTapBack();

        void didTapForward();

        void didTapIcon(int i10);

        void didTapURL(@NotNull String str);

        void enableBackwardNavigation(boolean z10);

        void enableForwardNavigation(boolean z10);

        void setVisible(boolean z10);
    }

    @Keep
    public interface URLPresenter {
        void didTapURL(@NotNull String str);
    }

    @Keep
    public interface View extends com.hyprmx.android.sdk.mvp.a {
        void enableBackNavigation(boolean z10);

        void enableForwardNavigation(boolean z10);

        void enableNavigation(boolean z10);

        /* synthetic */ Object getPresenter();

        boolean isContextInvalid();

        void setBackgroundColor(int i10);

        void setIcon1(@NotNull Bitmap bitmap, int i10, int i11);

        void setIcon2(@NotNull Bitmap bitmap, int i10, int i11);

        void setMinimumHeight(int i10);

        @Override // com.hyprmx.android.sdk.mvp.a
        /* synthetic */ void setPresenter(Object obj);

        void setText(@NotNull String str);

        void setVisible(boolean z10);
    }
}
