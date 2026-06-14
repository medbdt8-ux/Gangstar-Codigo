package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: loaded from: classes.dex */
public class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11240a;

    interface a {
        Animation build(Context context);
    }

    g(a aVar) {
        this.f11240a = aVar;
    }

    @Override // com.bumptech.glide.request.transition.c
    public boolean transition(Object obj, c.a aVar) {
        View view = aVar.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.f11240a.build(view.getContext()));
        return false;
    }
}
