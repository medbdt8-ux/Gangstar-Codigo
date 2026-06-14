package com.fyber.inneractive.sdk.player.ui;

import android.view.TextureView;
import android.view.View;
import com.fyber.inneractive.sdk.util.v;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f18296a;

    public g(s sVar) {
        super(sVar.getContext());
        this.f18296a = new WeakReference(sVar);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        s sVar = (s) v.a(this.f18296a);
        if (sVar instanceof i) {
            sVar = ((i) sVar).f18297y;
        }
        if (sVar != null) {
            i10 = View.MeasureSpec.makeMeasureSpec(sVar.f18352t.f18804a, 1073741824);
            i11 = View.MeasureSpec.makeMeasureSpec(sVar.f18352t.f18805b, 1073741824);
        }
        super.onMeasure(i10, i11);
    }
}
