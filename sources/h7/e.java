package h7;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.h;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class e extends b implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55036f;

    public e(@NonNull Context context) {
        super(context);
        this.f55036f = "%1.0fs";
    }

    @Override // h7.b, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (TextUtils.isEmpty(getText())) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setProgress(int i10, int i11) {
        setProgress(Math.round((i10 / i11) * 100.0f));
    }

    public void setRemaining(int i10) {
        setText(this.f55036f.replace("%1.0f", String.valueOf(i10)));
    }

    @Override // h7.b, e7.h
    public void setStyle(@NonNull IabElementStyle iabElementStyle) {
        super.setStyle(iabElementStyle);
        String content = iabElementStyle.getContent();
        if (content != null) {
            this.f55036f = content;
        }
    }

    public void setProgress(int i10) {
        setText(this.f55036f.replace("%1.0f", String.valueOf(i10)));
    }

    public e(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55036f = "%1.0fs";
    }
}
