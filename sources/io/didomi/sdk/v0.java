package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class v0 extends r2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f68137i = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public uk f68138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a1 f68139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ba f68140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ok f68141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private v2 f68142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private x0 f68143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final g7 f68144h = new g7();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("ConsentNoticeBottomFragment") == null) {
                new v0().show(fragmentManager, "ConsentNoticeBottomFragment");
            } else {
                Log.w$default("Fragment with tag 'ConsentNoticeBottomFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    public v0() {
        setCancelable(false);
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f68141e;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final a1 c() {
        a1 a1Var = this.f68139c;
        if (a1Var != null) {
            return a1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final ba d() {
        ba baVar = this.f68140d;
        if (baVar != null) {
            return baVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationManager");
        return null;
    }

    @NotNull
    public final uk e() {
        uk ukVar = this.f68138b;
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
        v2 v2VarA = v2.a(inflater, viewGroup, false);
        this.f68142f = v2VarA;
        LinearLayout root = v2VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f68144h.a();
        if (this.f68139c != null) {
            p9 p9VarM = c().m();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            p9VarM.a(viewLifecycleOwner);
        }
        x0 x0Var = this.f68143g;
        if (x0Var != null) {
            x0Var.i();
        }
        this.f68143g = null;
        this.f68142f = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f68141e == null) {
            Log.e$default("Theme provider is not initialized when creating the ConsentNoticeBottomFragment", null, 2, null);
            dismiss();
        }
        FragmentActivity activity = getActivity();
        v2 v2Var = this.f68142f;
        Intrinsics.checkNotNull(v2Var, "null cannot be cast to non-null type io.didomi.sdk.databinding.DidomiFragmentConsentNoticeBinding");
        a1 a1VarC = c();
        ok okVarA = a();
        ba baVarD = d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f68143g = new x0(activity, v2Var, a1VarC, okVarA, baVarD, viewLifecycleOwner);
        this.f68144h.a(this, e());
    }
}
