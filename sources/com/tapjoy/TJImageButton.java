package com.tapjoy;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ImageButton;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TJImageButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53035b;

    public TJImageButton(@Nullable Context context) {
        super(context);
    }

    public final void setDisabledColor(int i10) {
        this.f53035b = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        int i10 = this.f53034a;
        if (i10 > 0 && z10) {
            setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            return;
        }
        int i11 = this.f53035b;
        if (i11 <= 0 || z10) {
            return;
        }
        setColorFilter(i11, PorterDuff.Mode.SRC_IN);
    }

    public final void setEnabledColor(int i10) {
        this.f53034a = i10;
    }

    public TJImageButton(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TJImageButton(@Nullable Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
