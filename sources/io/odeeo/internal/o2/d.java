package io.odeeo.internal.o2;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageView;
import io.odeeo.internal.o2.f;

/* JADX INFO: loaded from: classes10.dex */
public class d extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f73619a;

    public d(Context context) {
        super(context);
    }

    public final void a(f.a aVar) {
        this.f73619a = aVar.f73624a;
        int i10 = aVar.f73622c;
        if (i10 > 0) {
            super.setImageResource(i10);
        }
        int i11 = aVar.f73623d;
        if (i11 > 0) {
            super.setBackgroundResource(i11);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof pl.droidsonroids.gif.b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        pl.droidsonroids.gif.b bVar = (pl.droidsonroids.gif.b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        bVar.a(getDrawable(), 0);
        bVar.a(getBackground(), 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new pl.droidsonroids.gif.b(super.onSaveInstanceState(), this.f73619a ? getDrawable() : null, this.f73619a ? getBackground() : null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        if (f.a(this, false, i10)) {
            return;
        }
        super.setBackgroundResource(i10);
    }

    public void setFreezesAnimation(boolean z10) {
        this.f73619a = z10;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        if (f.a(this, true, i10)) {
            return;
        }
        super.setImageResource(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (f.a(this, uri)) {
            return;
        }
        super.setImageURI(uri);
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(f.a(this, attributeSet, 0, 0));
    }

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(f.a(this, attributeSet, i10, 0));
    }

    public d(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(f.a(this, attributeSet, i10, i11));
    }
}
