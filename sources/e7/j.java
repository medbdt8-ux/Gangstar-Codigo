package e7;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class j extends i {
    public j(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    @Override // e7.i
    protected IabElementStyle h(Context context, IabElementStyle iabElementStyle) {
        return Assets.f56738p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e7.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b g(Context context, IabElementStyle iabElementStyle) {
        return new b(context);
    }
}
