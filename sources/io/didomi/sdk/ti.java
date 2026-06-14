package io.didomi.sdk;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import io.didomi.sdk.vendors.ctv.model.TVDataProcessingLegalType;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ti extends Fragment implements tk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ik f67886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private p3 f67887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private t6 f67888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private t6 f67889d;

    private final void g() {
        requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right_alpha).replace(R.id.container_ctv_preferences_secondary, ji.f66258c.a(e())).addToBackStack("io.didomi.dialog.TV_VENDOR_ADDITIONAL_INFO_FRAGMENT").commit();
    }

    private final void i() {
        p3 p3Var = this.f67887b;
        TextView textView = p3Var != null ? p3Var.f67196f : null;
        if (textView == null) {
            return;
        }
        textView.setVisibility(f().y0() ? 0 : 8);
    }

    private final void k() {
        Button button;
        p3 p3Var = this.f67887b;
        if (p3Var == null || (button = p3Var.f67192b) == null) {
            return;
        }
        if (f().C0()) {
            button.setVisibility(8);
            return;
        }
        button.setText(f().O0());
        button.setVisibility(0);
        button.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.br
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ti.a(this.f65406a, view);
            }
        });
    }

    private final void m() {
        TextView textView;
        String strA0;
        p3 p3Var = this.f67887b;
        if (p3Var == null || (textView = p3Var.f67199i) == null) {
            return;
        }
        textView.setText(f().A0());
        if (f().y0()) {
            r rVar = r.f77944a;
            strA0 = String.format("%s, %s", Arrays.copyOf(new Object[]{f().A0(), getString(R.string.didomi_iab_tag)}, 2));
            Intrinsics.checkNotNullExpressionValue(strA0, "format(...)");
        } else {
            strA0 = f().A0();
        }
        textView.setContentDescription(strA0);
    }

    protected final void a(@Nullable t6 t6Var) {
        this.f67888c = t6Var;
    }

    @Nullable
    protected final t6 d() {
        return this.f67889d;
    }

    @NotNull
    public abstract TVDataProcessingLegalType e();

    @NotNull
    public final ik f() {
        ik ikVar = this.f67886a;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public abstract void h();

    public abstract void j();

    public abstract void l();

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p3 p3VarA = p3.a(inflater, viewGroup, false);
        this.f67887b = p3VarA;
        ConstraintLayout root = p3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f67887b = null;
        this.f67888c = null;
        this.f67889d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67886a == null) {
            return;
        }
        m();
        i();
        l();
        j();
        k();
        h();
    }

    public void a() {
        TextView textView;
        p3 p3Var = this.f67887b;
        if (p3Var == null || (textView = p3Var.f67199i) == null) {
            return;
        }
        km.a(textView, (oc.l) null, 1, (Object) null);
    }

    @Nullable
    protected final p3 b() {
        return this.f67887b;
    }

    @Nullable
    protected final t6 c() {
        return this.f67888c;
    }

    protected final void a(@NotNull final View consentView) {
        Intrinsics.checkNotNullParameter(consentView, "consentView");
        final p3 p3Var = this.f67887b;
        if (p3Var != null) {
            Button buttonCtvVendorDataReadMore = p3Var.f67192b;
            Intrinsics.checkNotNullExpressionValue(buttonCtvVendorDataReadMore, "buttonCtvVendorDataReadMore");
            if (buttonCtvVendorDataReadMore.getVisibility() == 8) {
                return;
            }
            p3Var.getRoot().post(new Runnable() { // from class: io.didomi.sdk.ar
                @Override // java.lang.Runnable
                public final void run() {
                    ti.a(consentView, p3Var);
                }
            });
        }
    }

    protected final void b(@Nullable t6 t6Var) {
        this.f67889d = t6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View consentView, p3 this_apply) {
        Intrinsics.checkNotNullParameter(consentView, "$consentView");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        ViewGroup.LayoutParams layoutParams = consentView.getLayoutParams();
        layoutParams.width = this_apply.f67193c.getMeasuredWidth() / 2;
        consentView.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this_apply.f67192b.getLayoutParams();
        layoutParams2.width = layoutParams.width;
        this_apply.f67192b.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ti this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.g();
    }
}
