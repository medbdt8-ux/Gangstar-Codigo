package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class xe extends Fragment implements tk {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f68454e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private f3 f68455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public mh f68456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cf f68457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final View.OnKeyListener f68458d = new View.OnKeyListener() { // from class: io.didomi.sdk.ds
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            return xe.a(this.f65589a, view, i10, keyEvent);
        }
    };

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final xe a(@NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            xe xeVar = new xe();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data_processing", dataProcessing);
            xeVar.setArguments(bundle);
            return xeVar;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(xe this$0, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i10 == 21) {
            if (keyEvent.getAction() == 1) {
                this$0.e();
            }
            return true;
        }
        if (i10 != 22) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            this$0.d();
        }
        return true;
    }

    private final void f() {
        f3 f3Var = this.f68455a;
        if (f3Var != null) {
            int size = c().C0().size();
            if (size > 1) {
                f3Var.f65676b.setVisibility(c().H1() > 0 ? 0 : 4);
                f3Var.f65677c.setVisibility(c().H1() < size - 1 ? 0 : 4);
                return;
            }
            ImageButton buttonCtvDataProcessingDetailLeftArrow = f3Var.f65676b;
            Intrinsics.checkNotNullExpressionValue(buttonCtvDataProcessingDetailLeftArrow, "buttonCtvDataProcessingDetailLeftArrow");
            buttonCtvDataProcessingDetailLeftArrow.setVisibility(4);
            ImageButton buttonCtvDataProcessingDetailRightArrow = f3Var.f65677c;
            Intrinsics.checkNotNullExpressionValue(buttonCtvDataProcessingDetailRightArrow, "buttonCtvDataProcessingDetailRightArrow");
            buttonCtvDataProcessingDetailRightArrow.setVisibility(4);
        }
    }

    private final void g() {
        i();
        f();
        a();
    }

    private final void h() {
        List<w1> listC0 = c().C0();
        int iH1 = c().H1();
        if (iH1 >= 0 && iH1 <= listC0.size()) {
            b().a(listC0.get(iH1));
        }
        g();
    }

    private final void i() {
        TextSwitcher textSwitcher;
        f3 f3Var = this.f68455a;
        if (f3Var == null || (textSwitcher = f3Var.f65679e) == null) {
            return;
        }
        textSwitcher.setText(b().m());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        f3 f3VarA = f3.a(getLayoutInflater(), viewGroup, false);
        this.f68455a = f3VarA;
        ConstraintLayout root = f3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ScrollView scrollView;
        super.onDestroyView();
        f3 f3Var = this.f68455a;
        if (f3Var != null && (scrollView = f3Var.f65678d) != null) {
            scrollView.setOnKeyListener(null);
        }
        this.f68455a = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(@org.jetbrains.annotations.NotNull android.view.View r2, @org.jetbrains.annotations.Nullable android.os.Bundle r3) throws java.lang.Throwable {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            super.onViewCreated(r2, r3)
            io.didomi.sdk.cf r2 = r1.f68457c
            if (r2 != 0) goto Ld
            return
        Ld:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            java.lang.String r0 = "data_processing"
            if (r2 < r3) goto L24
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L31
            java.lang.Class<io.didomi.sdk.w1> r3 = io.didomi.sdk.w1.class
            java.lang.Object r2 = io.didomi.sdk.vn.a(r2, r0, r3)
            io.didomi.sdk.w1 r2 = (io.didomi.sdk.w1) r2
            goto L32
        L24:
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L31
            android.os.Parcelable r2 = r2.getParcelable(r0)
            io.didomi.sdk.w1 r2 = (io.didomi.sdk.w1) r2
            goto L32
        L31:
            r2 = 0
        L32:
            io.didomi.sdk.cf r3 = r1.b()
            if (r2 == 0) goto L91
            r3.a(r2)
            io.didomi.sdk.f3 r2 = r1.f68455a
            if (r2 == 0) goto L8d
            android.widget.ScrollView r3 = r2.f65678d
            android.view.View$OnKeyListener r0 = r1.f68458d
            r3.setOnKeyListener(r0)
            android.widget.ImageButton r3 = r2.f65676b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            io.didomi.sdk.cf r0 = r1.b()
            io.didomi.sdk.a r0 = r0.o()
            io.didomi.sdk.km.a(r3, r0)
            io.didomi.sdk.as r0 = new io.didomi.sdk.as
            r0.<init>()
            r3.setOnClickListener(r0)
            android.widget.ImageButton r3 = r2.f65677c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            io.didomi.sdk.cf r0 = r1.b()
            io.didomi.sdk.a r0 = r0.n()
            io.didomi.sdk.km.a(r3, r0)
            io.didomi.sdk.bs r0 = new io.didomi.sdk.bs
            r0.<init>()
            r3.setOnClickListener(r0)
            android.widget.TextSwitcher r3 = r2.f65679e
            io.didomi.sdk.cs r0 = new io.didomi.sdk.cs
            r0.<init>()
            r3.setFactory(r0)
            android.widget.TextView r2 = r2.f65680f
            io.didomi.sdk.cf r3 = r1.b()
            java.lang.String r3 = r3.l()
            r2.setText(r3)
        L8d:
            r1.g()
            return
        L91:
            java.lang.Throwable r2 = new java.lang.Throwable
            java.lang.String r3 = "DataProcessing is invalid"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.xe.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private final void d() {
        TextSwitcher textSwitcher;
        if (c().e2()) {
            f3 f3Var = this.f68455a;
            if (f3Var != null && (textSwitcher = f3Var.f65679e) != null) {
                textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.didomi_text_enter_from_right_alpha);
                textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.didomi_text_exit_to_left_alpha);
            }
            h();
        }
    }

    private final void e() {
        TextSwitcher textSwitcher;
        if (c().f2()) {
            f3 f3Var = this.f68455a;
            if (f3Var != null && (textSwitcher = f3Var.f65679e) != null) {
                textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.didomi_text_enter_from_left_alpha);
                textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.didomi_text_exit_to_right_alpha);
            }
            h();
        }
    }

    @NotNull
    public final cf b() {
        cf cfVar = this.f68457c;
        if (cfVar != null) {
            return cfVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final mh c() {
        mh mhVar = this.f68456b;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("purposesModel");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(xe this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(xe this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View a(xe this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = new TextView(this$0.getContext());
        textView.setTextAppearance(R.style.DidomiTVTextLarge);
        return textView;
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        ScrollView scrollView;
        f3 f3Var = this.f68455a;
        if (f3Var == null || (scrollView = f3Var.f65678d) == null) {
            return;
        }
        scrollView.scrollTo(0, 0);
        Context context = scrollView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (h1.c(context)) {
            km.a(scrollView, (oc.l) null, 1, (Object) null);
        } else {
            scrollView.requestFocus();
        }
    }
}
