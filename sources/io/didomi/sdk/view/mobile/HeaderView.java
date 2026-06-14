package io.didomi.sdk.view.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.R;
import io.didomi.sdk.n6;
import io.didomi.sdk.nk;
import io.didomi.sdk.od;
import io.didomi.sdk.ok;
import io.didomi.sdk.p9;
import io.didomi.sdk.s2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HeaderView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n6 f68238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ok f68239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public od f68240c;

    /* synthetic */ class a extends FunctionReferenceImpl implements l {
        a(Object obj) {
            super(1, obj, HeaderView.class, "onBitmapLogo", "onBitmapLogo(Landroid/graphics/Bitmap;)V", 0);
        }

        public final void a(@Nullable Bitmap bitmap) {
            ((HeaderView) this.receiver).a(bitmap);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Bitmap) obj);
            return m.f77947a;
        }
    }

    /* synthetic */ class b extends FunctionReferenceImpl implements l {
        b(Object obj) {
            super(1, obj, HeaderView.class, "onResourceLogo", "onResourceLogo(I)V", 0);
        }

        public final void a(int i10) {
            ((HeaderView) this.receiver).a(i10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Number) obj).intValue());
            return m.f77947a;
        }
    }

    /* synthetic */ class c extends FunctionReferenceImpl implements oc.a {
        c(Object obj) {
            super(0, obj, HeaderView.class, "onLogoAbsent", "onLogoAbsent()V", 0);
        }

        public final void a() {
            ((HeaderView) this.receiver).b();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return m.f77947a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        TextView textHeaderTitle = this.f68238a.f66900c;
        Intrinsics.checkNotNullExpressionValue(textHeaderTitle, "textHeaderTitle");
        textHeaderTitle.setVisibility(0);
    }

    @NotNull
    public final od getResourcesHelper() {
        od odVar = this.f68240c;
        if (odVar != null) {
            return odVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resourcesHelper");
        return null;
    }

    @NotNull
    public final ok getThemeProvider() {
        ok okVar = this.f68239b;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    public final void setResourcesHelper(@NotNull od odVar) {
        Intrinsics.checkNotNullParameter(odVar, "<set-?>");
        this.f68240c = odVar;
    }

    public final void setThemeProvider(@NotNull ok okVar) {
        Intrinsics.checkNotNullParameter(okVar, "<set-?>");
        this.f68239b = okVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeaderView(Context context, AttributeSet attributeSet, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        s2 component$android_release;
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        n6 n6VarA = n6.a(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(n6VarA, "inflate(...)");
        this.f68238a = n6VarA;
        if (isInEditMode() || (component$android_release = Didomi.Companion.getInstance().getComponent$android_release()) == null) {
            return;
        }
        component$android_release.a(this);
    }

    public static /* synthetic */ void a(HeaderView headerView, p9 p9Var, LifecycleOwner lifecycleOwner, String str, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        headerView.a(p9Var, lifecycleOwner, str, str2);
    }

    public final void a(@NotNull p9 logoProvider, @NotNull LifecycleOwner lifecycleOwner, @NotNull String title, @Nullable String str) {
        Intrinsics.checkNotNullParameter(logoProvider, "logoProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.f68239b == null) {
            return;
        }
        TextView textView = this.f68238a.f66900c;
        textView.setText(title);
        if (j.isBlank(title) || str == null || j.isBlank(str)) {
            str = null;
        }
        textView.setHint(str);
        Intrinsics.checkNotNull(textView);
        nk.a(textView, getThemeProvider().i().n());
        ImageView imageView = this.f68238a.f66899b;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(8);
        logoProvider.a(lifecycleOwner, new a(this), new b(this), new c(this));
    }

    public static /* synthetic */ void a(HeaderView headerView, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 17;
        }
        headerView.a(str, str2, i10);
    }

    public final void a(@NotNull String title, @Nullable String str, int i10) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.f68239b == null) {
            return;
        }
        ImageView imageHeaderLogo = this.f68238a.f66899b;
        Intrinsics.checkNotNullExpressionValue(imageHeaderLogo, "imageHeaderLogo");
        imageHeaderLogo.setVisibility(8);
        TextView textView = this.f68238a.f66900c;
        textView.setText(title);
        if (j.isBlank(title) || str == null || j.isBlank(str)) {
            str = null;
        }
        textView.setHint(str);
        Intrinsics.checkNotNull(textView);
        nk.a(textView, getThemeProvider().i().n());
        textView.setGravity(i10);
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Bitmap bitmap) {
        TextView textHeaderTitle = this.f68238a.f66900c;
        Intrinsics.checkNotNullExpressionValue(textHeaderTitle, "textHeaderTitle");
        textHeaderTitle.setVisibility(8);
        ImageView imageView = this.f68238a.f66899b;
        imageView.setImageBitmap(bitmap);
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i10) {
        TextView textHeaderTitle = this.f68238a.f66900c;
        Intrinsics.checkNotNullExpressionValue(textHeaderTitle, "textHeaderTitle");
        textHeaderTitle.setVisibility(8);
        ImageView imageView = this.f68238a.f66899b;
        imageView.setImageResource(i10);
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
    }

    public final void a() {
        if (this.f68239b == null || getResourcesHelper().b()) {
            return;
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.didomi_title_horizontal_padding_with_cross);
        if (this.f68238a.f66900c.getGravity() == 17) {
            setPadding(dimensionPixelOffset, getPaddingTop(), dimensionPixelOffset, getPaddingBottom());
        } else {
            setPadding(getPaddingStart(), getPaddingTop(), dimensionPixelOffset, getPaddingBottom());
        }
    }
}
