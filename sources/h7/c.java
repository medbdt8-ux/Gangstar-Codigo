package h7;

import android.content.Context;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class c extends TextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55030b;

    public c(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int defaultSize = View.getDefaultSize(this.f55029a, i10);
        int defaultSize2 = View.getDefaultSize(this.f55030b, i11);
        if (this.f55029a > 0 && this.f55030b > 0) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i13 = this.f55029a;
                int i14 = i13 * size2;
                int i15 = this.f55030b;
                int i16 = size * i15;
                if (i14 < i16) {
                    defaultSize = i14 / i15;
                    defaultSize2 = size2;
                } else {
                    if (i14 > i16) {
                        defaultSize2 = i16 / i13;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                }
            } else if (mode == 1073741824) {
                int i17 = (this.f55030b * size) / this.f55029a;
                if (mode2 != Integer.MIN_VALUE || i17 <= size2) {
                    defaultSize2 = i17;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i12 = (this.f55029a * size2) / this.f55030b;
                    if (mode == Integer.MIN_VALUE && i12 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i18 = this.f55029a;
                    int i19 = this.f55030b;
                    if (mode2 != Integer.MIN_VALUE || i19 <= size2) {
                        i12 = i18;
                        size2 = i19;
                    } else {
                        i12 = (size2 * i18) / i19;
                    }
                    if (mode == Integer.MIN_VALUE && i12 > size) {
                        defaultSize2 = (i19 * size) / i18;
                        defaultSize = size;
                    }
                }
                defaultSize = i12;
                defaultSize2 = size2;
            }
        }
        Log.e("Size", defaultSize + "/" + defaultSize2);
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public void setVideoSize(int i10, int i11) {
        this.f55029a = i10;
        this.f55030b = i11;
        requestLayout();
    }
}
