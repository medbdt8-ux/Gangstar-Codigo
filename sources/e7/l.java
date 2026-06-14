package e7;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class l extends i {
    public l(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public void changePercentage(float f10, int i10, int i11) {
        IabElementStyle iabElementStyle = this.f54545c;
        if (iabElementStyle == null) {
            return;
        }
        boolean z10 = iabElementStyle.getStyle() != null && this.f54545c.getStyle().endsWith("reverse");
        View view = this.f54544b;
        if (view instanceof h7.e) {
            h7.e eVar = (h7.e) view;
            if (i11 == 0) {
                eVar.setText("");
                return;
            }
            if (z10) {
                i10 = i11 - i10;
            }
            eVar.setRemaining(Math.max(1, i10));
            return;
        }
        if (view instanceof h7.a) {
            h7.a aVar = (h7.a) view;
            if (z10) {
                aVar.changePercentage(f10, i11 != 0 ? Math.max(1, i11 - i10) : 0);
                return;
            } else {
                aVar.changePercentage(100.0f - f10, i10);
                return;
            }
        }
        if (view instanceof h7.d) {
            h7.d dVar = (h7.d) view;
            if (z10) {
                f10 = 100.0f - f10;
            }
            dVar.changePercentage(f10);
        }
    }

    @Override // e7.i
    View g(Context context, IabElementStyle iabElementStyle) {
        return ("text".equals(iabElementStyle.getStyle()) || "text-reverse".equals(iabElementStyle.getStyle())) ? new h7.e(context) : ("circular".equals(iabElementStyle.getStyle()) || "circular-reverse".equals(iabElementStyle.getStyle())) ? new h7.a(context) : new h7.d(context);
    }

    @Override // e7.i
    protected IabElementStyle h(Context context, IabElementStyle iabElementStyle) {
        if (iabElementStyle != null) {
            if ("text".equals(iabElementStyle.getStyle()) || "text-reverse".equals(iabElementStyle.getStyle())) {
                return Assets.f56735m;
            }
            if ("circular".equals(iabElementStyle.getStyle()) || "circular-reverse".equals(iabElementStyle.getStyle())) {
                return Assets.f56737o;
            }
        }
        return Assets.f56736n;
    }
}
