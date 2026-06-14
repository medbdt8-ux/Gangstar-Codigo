package io.didomi.sdk;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.gk;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.zj;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class gk extends AppCompatDialogFragment implements tk {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f65910i = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ik f65912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public uk f65913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private t3 f65914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private jf f65915e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final g f65911a = new g();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f65916f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f65917g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final g7 f65918h = new g7();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65919a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView recyclerView) {
            super(1);
            this.f65919a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f65919a.getAdapter();
            return Boolean.valueOf(adapter != null && adapter.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class c extends Lambda implements oc.l {
        c() {
            super(1);
        }

        public final void a(DidomiToggle.State state) {
            InternalVendor value;
            if (gk.this.b().C() || (value = gk.this.b().J().getValue()) == null || !gk.this.b().F(value) || state == null) {
                return;
            }
            gk.this.a(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.l {
        d() {
            super(1);
        }

        public final void a(DidomiToggle.State state) {
            InternalVendor value;
            if (gk.this.b().C() || (value = gk.this.b().J().getValue()) == null || !gk.this.b().G(value) || state == null) {
                return;
            }
            gk.this.b(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65922a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(RecyclerView recyclerView) {
            super(1);
            this.f65922a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f65922a.getAdapter();
            zj zjVar = adapter instanceof zj ? (zj) adapter : null;
            return Boolean.valueOf(zjVar != null && zjVar.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class f implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f65923a;

        f(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f65923a = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof kotlin.jvm.internal.m)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.m
        @NotNull
        public final kotlin.d getFunctionDelegate() {
            return this.f65923a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f65923a.invoke(obj);
        }
    }

    public static final class g implements zj.a {
        g() {
        }

        @Override // io.didomi.sdk.zj.a
        public void a(boolean z10) {
            RecyclerView recyclerView;
            gk.this.b().c(z10);
            t3 t3Var = gk.this.f65914d;
            RecyclerView.Adapter adapter = (t3Var == null || (recyclerView = t3Var.f67792b) == null) ? null : recyclerView.getAdapter();
            zj zjVar = adapter instanceof zj ? (zj) adapter : null;
            if (zjVar != null) {
                zjVar.a(gk.this.b().D0());
            }
            gk.this.f();
        }

        @Override // io.didomi.sdk.zj.a
        public void b() {
            gk.this.e();
        }

        @Override // io.didomi.sdk.zj.a
        public void a(@NotNull InternalVendor vendor) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            ik ikVarB = gk.this.b();
            ikVarB.C(vendor);
            ikVarB.A(vendor);
            gk.this.d();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
        @Override // io.didomi.sdk.zj.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                r3 = this;
                io.didomi.sdk.gk r0 = io.didomi.sdk.gk.this
                android.content.Context r1 = r0.getContext()
                if (r1 == 0) goto L10
                boolean r1 = io.didomi.sdk.h1.c(r1)
                r2 = 1
                if (r1 != r2) goto L10
                goto L11
            L10:
                r2 = 0
            L11:
                io.didomi.sdk.gk.a(r0, r2)
                io.didomi.sdk.gk r0 = io.didomi.sdk.gk.this
                io.didomi.sdk.jf r0 = io.didomi.sdk.gk.b(r0)
                if (r0 == 0) goto L1f
                r0.b()
            L1f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.gk.g.a():void");
        }

        @Override // io.didomi.sdk.zj.a
        public void a(final int i10) {
            final RecyclerView recyclerView;
            FragmentActivity activity;
            if (gk.this.f65917g) {
                return;
            }
            gk.this.b().e(i10);
            t3 t3Var = gk.this.f65914d;
            if (t3Var == null || (recyclerView = t3Var.f67792b) == null) {
                return;
            }
            gk gkVar = gk.this;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int itemCount = adapter.getItemCount() - 1;
                if (!cd.b(recyclerView) || i10 > 4) {
                    if ((cd.a(recyclerView) && i10 == itemCount) || (activity = gkVar.getActivity()) == null) {
                        return;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.io
                        @Override // java.lang.Runnable
                        public final void run() {
                            gk.g.a(recyclerView, i10);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(RecyclerView this_apply, int i10) {
            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
            this_apply.smoothScrollToPosition(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        RecyclerView recyclerView;
        t3 t3Var = this.f65914d;
        RecyclerView.Adapter adapter = (t3Var == null || (recyclerView = t3Var.f67792b) == null) ? null : recyclerView.getAdapter();
        zj zjVar = adapter instanceof zj ? (zj) adapter : null;
        if (zjVar != null) {
            zjVar.a(b().E0());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        jf jfVar = this.f65915e;
        if (jfVar != null) {
            jfVar.c();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.Didomi_Theme_TVDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
        super.onAttach(context);
        KeyEventDispatcher.Component activity = getActivity();
        this.f65915e = activity instanceof jf ? (jf) activity : null;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), 0, 0, 0, 0));
        }
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "apply(...)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        t3 t3VarA = t3.a(inflater, viewGroup, false);
        this.f65914d = t3VarA;
        FrameLayout root = t3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f65918h.a();
        t3 t3Var = this.f65914d;
        if (t3Var != null && (recyclerView = t3Var.f67792b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f65914d = null;
        if (this.f65912b != null) {
            ik ikVarB = b();
            ikVarB.L().removeObservers(getViewLifecycleOwner());
            ikVarB.O().removeObservers(getViewLifecycleOwner());
            ikVarB.d(0);
            ikVarB.e(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f65915e = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f65912b == null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f65916f = h1.c(context);
        t3 t3Var = this.f65914d;
        if (t3Var != null && (recyclerView = t3Var.f67792b) != null) {
            recyclerView.setAdapter(new zj(this.f65911a, b().L0()));
            recyclerView.setItemAnimator(null);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView.setLayoutManager(new CenterLayoutManager(context2, 1, false));
            recyclerView.addItemDecoration(new r7(recyclerView, false, new b(recyclerView), 2, null));
            bd.a(recyclerView);
            recyclerView.setHasFixedSize(true);
        }
        ik ikVarB = b();
        b().V0();
        ikVarB.L().observe(getViewLifecycleOwner(), new f(new c()));
        ikVarB.O().observe(getViewLifecycleOwner(), new f(new d()));
        this.f65918h.b(this, c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        this.f65917g = true;
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, wh.f68353c.a()).addToBackStack("TVUserInformationFragment").commit();
    }

    @NotNull
    public final uk c() {
        uk ukVar = this.f65913c;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    public final void d() {
        this.f65917g = true;
        requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, new fj()).addToBackStack("TVVendorDetailFragment").commit();
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        t3 t3Var = this.f65914d;
        if (t3Var == null || (recyclerView = t3Var.f67792b) == null) {
            return;
        }
        if (this.f65916f) {
            this.f65916f = false;
            bd.a(recyclerView, null, new e(recyclerView), 1, null);
            this.f65917g = false;
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.ho
            @Override // java.lang.Runnable
            public final void run() {
                gk.a(recyclerView, this);
            }
        }, 100L);
    }

    @NotNull
    public final ik b() {
        ik ikVar = this.f65912b;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalVendor internalVendor, DidomiToggle.State state) {
        RecyclerView recyclerView;
        b().b(internalVendor, state);
        t3 t3Var = this.f65914d;
        RecyclerView.Adapter adapter = (t3Var == null || (recyclerView = t3Var.f67792b) == null) ? null : recyclerView.getAdapter();
        zj zjVar = adapter instanceof zj ? (zj) adapter : null;
        if (zjVar != null) {
            zjVar.a(b().a(-1, internalVendor));
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, gk this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        zj zjVar = adapter instanceof zj ? (zj) adapter : null;
        if (zjVar != null) {
            zjVar.a(this$0.b().j0());
        }
        this$0.f65917g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalVendor internalVendor, DidomiToggle.State state) {
        RecyclerView recyclerView;
        b().a(internalVendor, state);
        t3 t3Var = this.f65914d;
        RecyclerView.Adapter adapter = (t3Var == null || (recyclerView = t3Var.f67792b) == null) ? null : recyclerView.getAdapter();
        zj zjVar = adapter instanceof zj ? (zj) adapter : null;
        if (zjVar != null) {
            zjVar.a(b().a(-1, internalVendor));
        }
        f();
    }
}
