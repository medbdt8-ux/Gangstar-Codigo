package com.gameloft.layout;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.Button;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class DataDownloaderButton extends Button {
    public DataDownloaderButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a();
    }

    private void a() {
        if (isInEditMode()) {
            return;
        }
        try {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), getContext().getString(R.string.K1)));
        } catch (Exception unused) {
        }
    }

    public DataDownloaderButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public DataDownloaderButton(Context context) {
        super(context);
        a();
    }
}
