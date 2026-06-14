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
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import io.didomi.sdk.models.DeviceStorageDisclosure;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class nj extends Fragment implements tk {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f66935e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private g3 f66936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ik f66937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ef f66938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final View.OnKeyListener f66939d = new View.OnKeyListener() { // from class: io.didomi.sdk.yp
        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            return nj.a(this.f68552a, view, i10, keyEvent);
        }
    };

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(nj this$0, View view, int i10, KeyEvent keyEvent) {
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

    private final void g() {
        h();
        f();
        a();
    }

    private final void h() {
        TextSwitcher textSwitcher;
        g3 g3Var = this.f66936a;
        if (g3Var == null || (textSwitcher = g3Var.f65824e) == null) {
            return;
        }
        textSwitcher.setText(b().x());
    }

    @NotNull
    public final ef b() {
        ef efVar = this.f66938c;
        if (efVar != null) {
            return efVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disclosuresModel");
        return null;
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
        g3 g3VarA = g3.a(getLayoutInflater(), viewGroup, false);
        this.f66936a = g3VarA;
        ConstraintLayout root = g3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ScrollView scrollView;
        super.onDestroyView();
        g3 g3Var = this.f66936a;
        if (g3Var != null && (scrollView = g3Var.f65823d) != null) {
            scrollView.setOnKeyListener(null);
        }
        this.f66936a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f66937b == null) {
            return;
        }
        g3 g3Var = this.f66936a;
        if (g3Var != null) {
            g3Var.f65823d.setOnKeyListener(this.f66939d);
            ImageButton imageButton = g3Var.f65821b;
            Intrinsics.checkNotNull(imageButton);
            km.a(imageButton, b().l());
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.vp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    nj.a(this.f68284a, view2);
                }
            });
            ImageButton imageButton2 = g3Var.f65822c;
            Intrinsics.checkNotNull(imageButton2);
            km.a(imageButton2, b().j());
            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.wp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    nj.b(this.f68399a, view2);
                }
            });
            g3Var.f65824e.setFactory(new ViewSwitcher.ViewFactory() { // from class: io.didomi.sdk.xp
                @Override // android.widget.ViewSwitcher.ViewFactory
                public final View makeView() {
                    return nj.a(this.f68478a);
                }
            });
            g3Var.f65825f.setText(b().s());
        }
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(nj this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d();
    }

    private final void d() {
        TextSwitcher textSwitcher;
        if (b().y() != null) {
            if (b().p() < r0.size() - 1) {
                b().v();
                ik ikVarC = c();
                ikVarC.d(ikVarC.h0() + 1);
                g3 g3Var = this.f66936a;
                if (g3Var != null && (textSwitcher = g3Var.f65824e) != null) {
                    textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.didomi_text_enter_from_right_alpha);
                    textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.didomi_text_exit_to_left_alpha);
                }
                g();
            }
        }
    }

    private final void e() {
        TextSwitcher textSwitcher;
        if (b().p() > 0) {
            b().w();
            c().d(r0.h0() - 1);
            g3 g3Var = this.f66936a;
            if (g3Var != null && (textSwitcher = g3Var.f65824e) != null) {
                textSwitcher.setInAnimation(textSwitcher.getContext(), R.anim.didomi_text_enter_from_left_alpha);
                textSwitcher.setOutAnimation(textSwitcher.getContext(), R.anim.didomi_text_exit_to_right_alpha);
            }
            g();
        }
    }

    private final void f() {
        g3 g3Var = this.f66936a;
        if (g3Var != null) {
            List<DeviceStorageDisclosure> listY = b().y();
            int size = listY != null ? listY.size() : 0;
            if (size > 1) {
                g3Var.f65821b.setVisibility(b().p() > 0 ? 0 : 4);
                g3Var.f65822c.setVisibility(b().p() >= size - 1 ? 4 : 0);
                return;
            }
            ImageButton buttonCtvDeviceStorageDisclosureDetailLeftArrow = g3Var.f65821b;
            Intrinsics.checkNotNullExpressionValue(buttonCtvDeviceStorageDisclosureDetailLeftArrow, "buttonCtvDeviceStorageDisclosureDetailLeftArrow");
            buttonCtvDeviceStorageDisclosureDetailLeftArrow.setVisibility(4);
            ImageButton buttonCtvDeviceStorageDisclosureDetailRightArrow = g3Var.f65822c;
            Intrinsics.checkNotNullExpressionValue(buttonCtvDeviceStorageDisclosureDetailRightArrow, "buttonCtvDeviceStorageDisclosureDetailRightArrow");
            buttonCtvDeviceStorageDisclosureDetailRightArrow.setVisibility(4);
        }
    }

    @NotNull
    public final ik c() {
        ik ikVar = this.f66937b;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(nj this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View a(nj this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = new TextView(this$0.getContext());
        textView.setTextAppearance(R.style.DidomiTVTextLarge);
        return textView;
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        ScrollView scrollView;
        g3 g3Var = this.f66936a;
        if (g3Var == null || (scrollView = g3Var.f65823d) == null) {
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
