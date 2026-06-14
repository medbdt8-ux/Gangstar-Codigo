package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.view.mobile.HeaderView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ud extends r2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f68064g = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g7 f68065b = new g7();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xd f68066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ok f68067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public uk f68068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private c3 f68069f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("SdkStorageDisclosureFragment") == null) {
                new ud().show(fragmentManager, "SdkStorageDisclosureFragment");
            } else {
                Log.w$default("Fragment with tag 'SdkStorageDisclosureFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f68067d;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final uk d() {
        uk ukVar = this.f68068e;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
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
        c3 c3VarA = c3.a(inflater, viewGroup, false);
        this.f68069f = c3VarA;
        ConstraintLayout root = c3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f68065b.a();
        p9 p9VarG = c().g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarG.a(viewLifecycleOwner);
        this.f68069f = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        c3 c3Var = this.f68069f;
        if (c3Var != null) {
            AppCompatImageButton appCompatImageButton = c3Var.f65415b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, c().a());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.cr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ud.a(this.f65511a, view2);
                }
            });
            HeaderView headerView = c3Var.f65416c;
            Intrinsics.checkNotNull(headerView);
            p9 p9VarG = c().g();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            HeaderView.a(headerView, p9VarG, viewLifecycleOwner, c().h(), null, 8, null);
            headerView.a();
            TextView textView = c3Var.f65418e;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(c().h());
            TextView textView2 = c3Var.f65417d;
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, a().i().c());
            textView2.setText(c().c());
            LinearLayout linearLayout = c3Var.f65419f;
            int i10 = 0;
            for (Object obj : c().f()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                wd wdVar = new wd(context, null, 0, 6, null);
                wdVar.a(i10, str, str2);
                linearLayout.addView(wdVar);
                i10 = i11;
            }
            Intrinsics.checkNotNull(linearLayout);
            k9.a(linearLayout);
        }
        this.f68065b.b(this, d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ud this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    @NotNull
    public final xd c() {
        xd xdVar = this.f68066c;
        if (xdVar != null) {
            return xdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }
}
