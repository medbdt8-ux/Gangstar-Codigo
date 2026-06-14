package e7;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class f extends i {
    public f(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    public void changePercentage(int i10, int i11) {
        View view = this.f54544b;
        if (!(view instanceof h7.e)) {
            if (view instanceof h7.a) {
                ((h7.a) view).changePercentage(i10, i11);
            }
        } else {
            h7.e eVar = (h7.e) view;
            if (i11 == 0) {
                eVar.setText("");
            } else {
                eVar.setRemaining(i11);
            }
        }
    }

    @Override // e7.i
    View g(Context context, IabElementStyle iabElementStyle) {
        return "text".equals(iabElementStyle.getStyle()) ? new h7.e(context) : new h7.a(context);
    }

    @Override // e7.i
    protected IabElementStyle h(Context context, IabElementStyle iabElementStyle) {
        return (iabElementStyle == null || !"text".equals(iabElementStyle.getStyle())) ? Assets.f56730h : Assets.f56731i;
    }
}
