package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f11234b;

    public b(int i10, boolean z10) {
        this.f11233a = i10;
        this.f11234b = z10;
    }

    @Override // com.bumptech.glide.request.transition.c
    public boolean transition(Drawable drawable, c.a aVar) {
        Drawable currentDrawable = aVar.getCurrentDrawable();
        if (currentDrawable == null) {
            currentDrawable = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{currentDrawable, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f11234b);
        transitionDrawable.startTransition(this.f11233a);
        aVar.setDrawable(transitionDrawable);
        return true;
    }
}
