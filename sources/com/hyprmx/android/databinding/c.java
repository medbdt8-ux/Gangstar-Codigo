package com.hyprmx.android.databinding;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f31300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f31301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageButton f31302c;

    public c(ConstraintLayout constraintLayout, TextView textView, ImageButton imageButton) {
        this.f31300a = constraintLayout;
        this.f31301b = textView;
        this.f31302c = imageButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f31300a;
    }
}
