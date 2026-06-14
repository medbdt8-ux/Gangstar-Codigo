package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
abstract class HideViewOnScrollDelegate {
    HideViewOnScrollDelegate() {
    }

    abstract <V extends View> int getSize(@NonNull V v10, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams);

    abstract int getTargetTranslation();

    abstract int getViewEdge();

    abstract <V extends View> ViewPropertyAnimator getViewTranslationAnimator(@NonNull V v10, int i10);

    abstract <V extends View> void setAdditionalHiddenOffset(@NonNull V v10, int i10, int i11);

    abstract <V extends View> void setViewTranslation(@NonNull V v10, int i10);
}
