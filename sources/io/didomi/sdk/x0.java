package io.didomi.sdk;

import android.content.res.ColorStateList;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.a1;
import io.didomi.sdk.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final FragmentActivity f68404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final v2 f68405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final a1 f68406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final ok f68407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final ba f68408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final ViewTreeObserver.OnScrollChangedListener f68409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j6 f68410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i6 f68411h;

    static final class a extends Lambda implements oc.l {
        a() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull String url) {
            boolean z10;
            Intrinsics.checkNotNullParameter(url, "url");
            if (x0.this.f68406c.a(url)) {
                x0.this.f();
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x0.this.f68409f.onScrollChanged();
        }
    }

    public x0(@Nullable FragmentActivity fragmentActivity, @NotNull v2 binding, @NotNull a1 model, @NotNull ok themeProvider, @NotNull ba navigationManager, @NotNull LifecycleOwner lifecycleOwner) {
        ViewStub viewStub;
        ViewStub viewStub2;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(navigationManager, "navigationManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f68404a = fragmentActivity;
        this.f68405b = binding;
        this.f68406c = model;
        this.f68407d = themeProvider;
        this.f68408e = navigationManager;
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: io.didomi.sdk.tr
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                x0.d(this.f67919a);
            }
        };
        this.f68409f = onScrollChangedListener;
        if (themeProvider.h().n()) {
            viewStub = binding.f68153h;
            Intrinsics.checkNotNull(viewStub);
        } else {
            viewStub = binding.f68152g;
            Intrinsics.checkNotNull(viewStub);
        }
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: io.didomi.sdk.ur
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                x0.a(this.f68119a, viewStub3, view);
            }
        });
        viewStub.inflate();
        if (themeProvider.h().n()) {
            binding.f68154i.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
            viewStub2 = binding.f68151f;
            Intrinsics.checkNotNull(viewStub2);
        } else {
            viewStub2 = binding.f68150e;
            Intrinsics.checkNotNull(viewStub2);
        }
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: io.didomi.sdk.vr
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                x0.b(this.f68286a, viewStub3, view);
            }
        });
        viewStub2.inflate();
        ImageView imageNoticeLogo = binding.f68148c;
        Intrinsics.checkNotNullExpressionValue(imageNoticeLogo, "imageNoticeLogo");
        k8.a(imageNoticeLogo, lifecycleOwner, model.m());
        n();
        l();
        k();
        c();
        m();
        if (model.w() && model.z()) {
            d().f66066e.setMaxElementsWrap(2);
        }
        if (!themeProvider.u()) {
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            lm.a(root, 0, R.dimen.didomi_bottom_sheet_top_margin, 0, 0);
        } else if (themeProvider.h().n()) {
            LinearLayout root2 = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            root2.postDelayed(new b(), 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(x0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ScrollView scrollNotice = this$0.f68405b.f68149d;
        Intrinsics.checkNotNullExpressionValue(scrollNotice, "scrollNotice");
        TextView textNoticeContent = this$0.f68405b.f68154i;
        Intrinsics.checkNotNullExpressionValue(textNoticeContent, "textNoticeContent");
        if (td.a(scrollNotice, textNoticeContent)) {
            i6 i6VarD = this$0.d();
            AppCompatButton buttonNoticeFooterAgree = i6VarD.f66063b;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeFooterAgree, "buttonNoticeFooterAgree");
            lm.b(buttonNoticeFooterAgree);
            AppCompatButton buttonNoticeFooterDisagree = i6VarD.f66064c;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeFooterDisagree, "buttonNoticeFooterDisagree");
            lm.b(buttonNoticeFooterDisagree);
            AppCompatButton buttonNoticeFooterLearnMore = i6VarD.f66065d;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeFooterLearnMore, "buttonNoticeFooterLearnMore");
            lm.b(buttonNoticeFooterLearnMore);
            j6 j6VarE = this$0.e();
            AppCompatImageButton buttonNoticeHeaderDisagreeCross = j6VarE.f66230b;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeCross, "buttonNoticeHeaderDisagreeCross");
            lm.b(buttonNoticeHeaderDisagreeCross);
            AppCompatButton buttonNoticeHeaderDisagreeLink = j6VarE.f66231c;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeLink, "buttonNoticeHeaderDisagreeLink");
            lm.b(buttonNoticeHeaderDisagreeLink);
            this$0.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f68406c.B();
    }

    @NotNull
    public final j6 e() {
        j6 j6Var = this.f68410g;
        if (j6Var != null) {
            return j6Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerBinding");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(x0 this$0, ViewStub viewStub, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        i6 i6VarA = i6.a(view);
        Intrinsics.checkNotNullExpressionValue(i6VarA, "bind(...)");
        this$0.a(i6VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f68406c.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        this.f68406c.E();
        this.f68408e.a(this.f68404a, ke.f66331a);
    }

    private final void g() {
        AppCompatButton buttonNoticeFooterDisagree = d().f66064c;
        Intrinsics.checkNotNullExpressionValue(buttonNoticeFooterDisagree, "buttonNoticeFooterDisagree");
        buttonNoticeFooterDisagree.setVisibility(8);
    }

    private final void h() {
        this.f68406c.D();
        ba.a(this.f68408e, this.f68404a, null, 2, null);
    }

    private final void j() {
        ImageView imageNoticeLogo = this.f68405b.f68148c;
        Intrinsics.checkNotNullExpressionValue(imageNoticeLogo, "imageNoticeLogo");
        if (imageNoticeLogo.getVisibility() == 0) {
            ImageView imageNoticeLogo2 = this.f68405b.f68148c;
            Intrinsics.checkNotNullExpressionValue(imageNoticeLogo2, "imageNoticeLogo");
            imageNoticeLogo2.setPadding(0, 0, 0, 0);
            return;
        }
        TextView textNoticeTitle = this.f68405b.f68155j;
        Intrinsics.checkNotNullExpressionValue(textNoticeTitle, "textNoticeTitle");
        if (textNoticeTitle.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = this.f68405b.f68155j.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = 0;
            return;
        }
        TextView textNoticeContent = this.f68405b.f68154i;
        Intrinsics.checkNotNullExpressionValue(textNoticeContent, "textNoticeContent");
        if (textNoticeContent.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams2 = this.f68405b.f68154i.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = 0;
        }
    }

    private final void k() {
        AppCompatButton appCompatButton = d().f66063b;
        if (this.f68406c.x()) {
            Intrinsics.checkNotNull(appCompatButton);
            appCompatButton.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(appCompatButton);
        km.a(appCompatButton, this.f68406c.a());
        nk.a(appCompatButton, this.f68407d.h().h());
        if (this.f68407d.h().n()) {
            lm.a(appCompatButton);
        }
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.yr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.f(this.f68555a, view);
            }
        });
        appCompatButton.setText(this.f68406c.b());
    }

    private final void l() {
        if (this.f68406c.x()) {
            TextView textView = this.f68405b.f68154i;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, u2.f67942a, this.f68407d);
            Spannable spannableA = de.a(he.p(this.f68406c.u()), this.f68407d.h().e());
            ColorStateList linkTextColors = textView.getLinkTextColors();
            Intrinsics.checkNotNullExpressionValue(linkTextColors, "getLinkTextColors(...)");
            textView.setText(de.a(spannableA, textView, linkTextColors));
            return;
        }
        a1.b bVarP = this.f68406c.p();
        MovementMethod yVar = bVarP.c() ? new y(new a()) : null;
        a(bVarP.b());
        TextView textView2 = this.f68405b.f68154i;
        Intrinsics.checkNotNull(textView2);
        nk.a(textView2, u2.f67942a, this.f68407d);
        if (yVar == null) {
            yVar = LinkMovementMethod.getInstance();
        }
        textView2.setMovementMethod(yVar);
        Spannable spannableA2 = de.a(he.p(bVarP.a()), this.f68407d.h().e());
        ColorStateList linkTextColors2 = textView2.getLinkTextColors();
        Intrinsics.checkNotNullExpressionValue(linkTextColors2, "getLinkTextColors(...)");
        textView2.setText(de.a(spannableA2, textView2, linkTextColors2));
    }

    private final void m() {
        if (this.f68406c.x()) {
            a(n.h.a.f66821c);
            return;
        }
        if (this.f68406c.e() == n.h.a.f66823e) {
            g();
        } else {
            a(this.f68406c.e());
        }
        if (this.f68406c.f()) {
            a();
            j();
        } else {
            AppCompatImageButton buttonNoticeHeaderDisagreeCross = e().f66230b;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeCross, "buttonNoticeHeaderDisagreeCross");
            buttonNoticeHeaderDisagreeCross.setVisibility(8);
        }
        if (this.f68406c.g()) {
            b();
            j();
        } else {
            AppCompatButton buttonNoticeHeaderDisagreeLink = e().f66231c;
            Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeLink, "buttonNoticeHeaderDisagreeLink");
            buttonNoticeHeaderDisagreeLink.setVisibility(8);
        }
    }

    private final void n() {
        String strR = this.f68406c.r();
        TextView textView = this.f68405b.f68155j;
        if (kotlin.text.j.isBlank(strR)) {
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(8);
        } else {
            Intrinsics.checkNotNull(textView);
            nk.a(textView, u2.f67943b, this.f68407d);
            textView.setText(strR);
        }
    }

    public final void a(@NotNull j6 j6Var) {
        Intrinsics.checkNotNullParameter(j6Var, "<set-?>");
        this.f68410g = j6Var;
    }

    public final void i() {
        this.f68405b.f68154i.getViewTreeObserver().removeOnScrollChangedListener(this.f68409f);
    }

    private final void b() {
        AppCompatButton appCompatButton = e().f66231c;
        Intrinsics.checkNotNull(appCompatButton);
        km.a(appCompatButton, this.f68406c.a(true));
        nk.a(appCompatButton, this.f68407d.h().g());
        if (this.f68407d.h().n()) {
            lm.a(appCompatButton);
        }
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.wr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.c(this.f68402a, view);
            }
        });
        w.a(appCompatButton, 0, 1, null);
        appCompatButton.setText(this.f68406c.b(true));
        appCompatButton.setVisibility(0);
    }

    private final void c() {
        AppCompatButton appCompatButton = d().f66065d;
        if (this.f68406c.x()) {
            Intrinsics.checkNotNull(appCompatButton);
            appCompatButton.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(appCompatButton);
        km.a(appCompatButton, this.f68406c.j());
        if (this.f68407d.h().n()) {
            lm.a(appCompatButton);
        }
        nk.a(appCompatButton, this.f68407d.h().i());
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.sr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.d(this.f67710a, view);
            }
        });
        appCompatButton.setText(this.f68406c.k());
        appCompatButton.setVisibility(0);
    }

    public final void a(@NotNull i6 i6Var) {
        Intrinsics.checkNotNullParameter(i6Var, "<set-?>");
        this.f68411h = i6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(x0 this$0, ViewStub viewStub, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        j6 j6VarA = j6.a(view);
        Intrinsics.checkNotNullExpressionValue(j6VarA, "bind(...)");
        this$0.a(j6VarA);
    }

    private final void a(String str) {
        if (str != null && !kotlin.text.j.isBlank(str)) {
            AppCompatButton appCompatButton = this.f68405b.f68147b;
            Intrinsics.checkNotNull(appCompatButton);
            km.a(appCompatButton, str, this.f68406c.n(), null, false, null, 0, null, null, 252, null);
            nk.a(appCompatButton, this.f68407d.h().f());
            w.a(appCompatButton, 0, 1, null);
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            appCompatButton.setText(spannableString);
            appCompatButton.setVisibility(0);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.zr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    x0.e(this.f68633a, view);
                }
            });
            return;
        }
        AppCompatButton buttonNoticeVendorLink = this.f68405b.f68147b;
        Intrinsics.checkNotNullExpressionValue(buttonNoticeVendorLink, "buttonNoticeVendorLink");
        buttonNoticeVendorLink.setVisibility(8);
    }

    @NotNull
    public final i6 d() {
        i6 i6Var = this.f68411h;
        if (i6Var != null) {
            return i6Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("footerBinding");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f68406c.C();
    }

    private final void a(n.h.a aVar) {
        AppCompatImageButton buttonNoticeHeaderDisagreeCross = e().f66230b;
        Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeCross, "buttonNoticeHeaderDisagreeCross");
        buttonNoticeHeaderDisagreeCross.setVisibility(8);
        AppCompatButton buttonNoticeHeaderDisagreeLink = e().f66231c;
        Intrinsics.checkNotNullExpressionValue(buttonNoticeHeaderDisagreeLink, "buttonNoticeHeaderDisagreeLink");
        buttonNoticeHeaderDisagreeLink.setVisibility(8);
        AppCompatButton appCompatButton = d().f66064c;
        Intrinsics.checkNotNull(appCompatButton);
        km.a(appCompatButton, this.f68406c.a(false));
        nk.a(appCompatButton, this.f68407d.h().a(aVar));
        if (this.f68407d.h().n()) {
            lm.a(appCompatButton);
        }
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.xr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.a(this.f68481a, view);
            }
        });
        appCompatButton.setText(this.f68406c.b(false));
        appCompatButton.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(x0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f68406c.C();
    }

    private final void a() {
        AppCompatImageButton appCompatImageButton = e().f66230b;
        Intrinsics.checkNotNull(appCompatImageButton);
        km.a(appCompatImageButton, this.f68406c.c());
        if (this.f68407d.h().n()) {
            lm.a(appCompatImageButton);
        }
        l8.a(appCompatImageButton, this.f68407d.j());
        appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.rr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.b(this.f67575a, view);
            }
        });
        appCompatImageButton.setVisibility(0);
    }
}
