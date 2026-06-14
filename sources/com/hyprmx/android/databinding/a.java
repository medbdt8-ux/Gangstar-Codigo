package com.hyprmx.android.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f31294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f31295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f31296c;

    public a(ConstraintLayout constraintLayout, b bVar, c cVar) {
        this.f31294a = constraintLayout;
        this.f31295b = bVar;
        this.f31296c = cVar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f31294a;
    }
}
