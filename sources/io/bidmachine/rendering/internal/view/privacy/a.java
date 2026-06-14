package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import com.google.android.material.navigation.NavigationBarView;
import io.bidmachine.rendering.R$color;
import io.bidmachine.rendering.R$drawable;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends Button {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setAllCaps(false);
        setMinHeight(UtilsKt.dpToPx(context, 40.0f));
        setMinWidth(0);
        setGravity(NavigationBarView.ITEM_GRAVITY_START_CENTER);
        setIncludeFontPadding(false);
        setElevation(0.0f);
        setStateListAnimator(null);
        int iDpToPx = UtilsKt.dpToPx(context, 24.0f);
        int iDpToPx2 = UtilsKt.dpToPx(context, 10.0f);
        int iDpToPx3 = UtilsKt.dpToPx(context, 8.0f);
        setPadding(iDpToPx, iDpToPx2, iDpToPx, iDpToPx2);
        setCompoundDrawablePadding(iDpToPx3);
        setBackgroundResource(R$drawable.f63538a);
        setTextColor(UtilsKt.getColorCompat(context, R$color.f63537b));
    }

    private final Drawable a(Drawable drawable) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int iDpToPx = UtilsKt.dpToPx(context, 24.0f);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == iDpToPx && height == iDpToPx) {
            return drawable;
        }
        float f10 = iDpToPx;
        float f11 = width;
        float f12 = height;
        float fMin = Math.min(f10 / f11, f10 / f12);
        return new BitmapDrawable(getContext().getResources(), Bitmap.createScaledBitmap(bitmap, (int) (f11 * fMin), (int) (f12 * fMin), true));
    }

    public final void setActionIcon(@Nullable Drawable drawable) {
        Drawable drawableMutate;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int colorCompat = UtilsKt.getColorCompat(context, R$color.f63536a);
        if (drawable != null) {
            drawableMutate = a(drawable).mutate();
            drawableMutate.setTint(colorCompat);
        } else {
            drawableMutate = null;
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableMutate, (Drawable) null);
    }
}
