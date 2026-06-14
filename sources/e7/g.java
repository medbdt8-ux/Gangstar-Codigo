package e7;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.Assets;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: loaded from: classes9.dex */
public class g extends i {
    public g(@Nullable View.OnClickListener onClickListener) {
        super(onClickListener);
    }

    @Override // e7.i
    protected IabElementStyle h(Context context, IabElementStyle iabElementStyle) {
        return Assets.f56732j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // e7.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void c(Context context, h7.b bVar, IabElementStyle iabElementStyle) {
        super.c(context, bVar, iabElementStyle);
        bVar.setText(!TextUtils.isEmpty(iabElementStyle.getContent()) ? iabElementStyle.getContent() : "Learn more");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // e7.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public h7.b g(Context context, IabElementStyle iabElementStyle) {
        return new h7.b(context);
    }
}
