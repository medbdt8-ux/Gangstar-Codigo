package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.ae;
import io.didomi.sdk.view.mobile.HeaderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f2 extends r2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f65669g = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l2 f65670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ok f65671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public uk f65672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final g7 f65673e = new g7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private x2 f65674f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("DeviceStorageDisclosureFragment") == null) {
                new f2().show(fragmentManager, "DeviceStorageDisclosureFragment");
            } else {
                Log.w$default("Fragment with tag 'DeviceStorageDisclosureFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(f2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c().w();
        this$0.a(true);
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f65671c;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final l2 c() {
        l2 l2Var = this.f65670b;
        if (l2Var != null) {
            return l2Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 s2VarA = o2.a(this);
        if (s2VarA != null) {
            s2VarA.a(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        x2 x2VarA = x2.a(inflater, viewGroup, false);
        this.f65674f = x2VarA;
        ConstraintLayout root = x2VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f65673e.a();
        p9 p9VarH = c().h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarH.a(viewLifecycleOwner);
        this.f65674f = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        x2 x2Var = this.f65674f;
        if (x2Var != null) {
            HeaderView disclosureHeader = x2Var.f68423c;
            Intrinsics.checkNotNullExpressionValue(disclosureHeader, "disclosureHeader");
            p9 p9VarH = c().h();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            HeaderView.a(disclosureHeader, p9VarH, viewLifecycleOwner, c().q(), null, 8, null);
            AppCompatImageButton appCompatImageButton = x2Var.f68422b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, c().b());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.xn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    f2.a(this.f68475a, view2);
                }
            });
            View viewDisclosuresBottomDivider = x2Var.f68427g;
            Intrinsics.checkNotNullExpressionValue(viewDisclosuresBottomDivider, "viewDisclosuresBottomDivider");
            lm.a(viewDisclosuresBottomDivider, a());
            Button button = x2Var.f68425e;
            Intrinsics.checkNotNull(button);
            km.a(button, c().l());
            w.b(button, a().i().i());
            button.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.yn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    f2.b(this.f68549a, view2);
                }
            });
            button.setText(c().m());
            Button button2 = x2Var.f68424d;
            Intrinsics.checkNotNull(button2);
            km.a(button2, c().j());
            w.b(button2, a().i().i());
            button2.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.zn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    f2.c(this.f68630a, view2);
                }
            });
            button2.setText(c().k());
        }
        e();
        getChildFragmentManager().beginTransaction().add(R.id.selected_disclosure_container, ae.a.a(ae.f65210d, false, 1, null), "io.didomi.dialog.DISCLOSURE_CONTENT").commit();
        this.f65673e.b(this, d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(f2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(f2 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c().v();
        this$0.a(false);
    }

    private final void e() {
        x2 x2Var = this.f65674f;
        if (x2Var != null) {
            if (c().u()) {
                Button disclosurePrevious = x2Var.f68425e;
                Intrinsics.checkNotNullExpressionValue(disclosurePrevious, "disclosurePrevious");
                lm.b(disclosurePrevious);
            } else {
                Button disclosurePrevious2 = x2Var.f68425e;
                Intrinsics.checkNotNullExpressionValue(disclosurePrevious2, "disclosurePrevious");
                lm.a(disclosurePrevious2);
            }
            if (c().t()) {
                Button disclosureNext = x2Var.f68424d;
                Intrinsics.checkNotNullExpressionValue(disclosureNext, "disclosureNext");
                lm.b(disclosureNext);
            } else {
                Button disclosureNext2 = x2Var.f68424d;
                Intrinsics.checkNotNullExpressionValue(disclosureNext2, "disclosureNext");
                lm.a(disclosureNext2);
            }
        }
    }

    @NotNull
    public final uk d() {
        uk ukVar = this.f65672d;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    private final void a(boolean z10) {
        if (!c().a()) {
            dismiss();
            return;
        }
        e();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (z10) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.didomi_enter_from_left, R.anim.didomi_exit_to_right);
        } else {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_exit_to_left);
        }
        fragmentTransactionBeginTransaction.replace(R.id.selected_disclosure_container, ae.f65210d.a(true), "io.didomi.dialog.DISCLOSURE_CONTENT");
        fragmentTransactionBeginTransaction.commit();
    }
}
