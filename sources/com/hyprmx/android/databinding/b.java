package com.hyprmx.android.databinding;

import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f31297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f31298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageButton f31299c;

    public b(ConstraintLayout constraintLayout, ImageButton imageButton, ImageButton imageButton2) {
        this.f31297a = constraintLayout;
        this.f31298b = imageButton;
        this.f31299c = imageButton2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f31297a;
    }
}
