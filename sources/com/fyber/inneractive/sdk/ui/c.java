package com.fyber.inneractive.sdk.ui;

import android.view.View;
import com.fyber.inneractive.sdk.ui.IFyberAdIdentifier;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FyberAdIdentifierLocal f18761a;

    public c(FyberAdIdentifierLocal fyberAdIdentifierLocal) {
        this.f18761a = fyberAdIdentifierLocal;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f18761a.f18739q = this.f18761a.f18736n.getWidth() + r1.f18736n.getWidth();
        FyberAdIdentifierLocal fyberAdIdentifierLocal = this.f18761a;
        IFyberAdIdentifier.Corner corner = fyberAdIdentifierLocal.f18757k;
        if (corner == IFyberAdIdentifier.Corner.TOP_LEFT || corner == IFyberAdIdentifier.Corner.BOTTOM_LEFT) {
            fyberAdIdentifierLocal.f18739q *= -1.0f;
        }
        fyberAdIdentifierLocal.f18736n.setTranslationX(fyberAdIdentifierLocal.f18739q);
        FyberAdIdentifierLocal fyberAdIdentifierLocal2 = this.f18761a;
        if (fyberAdIdentifierLocal2.f18737o) {
            fyberAdIdentifierLocal2.a();
        }
    }
}
