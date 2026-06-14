package io.didomi.sdk;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
import io.didomi.sdk.kg;
import io.didomi.sdk.kh;
import io.didomi.sdk.mg;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class kh extends AppCompatDialogFragment implements tk {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f66386i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mh f66387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public uk f66388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private l3 f66389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private ia f66390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f66391e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f66392f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final g7 f66393g = new g7();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final f f66394h = new f();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f66395a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView recyclerView) {
            super(1);
            this.f66395a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f66395a.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.adapter.TVPurposeListAdapter");
            return Boolean.valueOf(((mg) adapter).getItemViewType(i10) == 2);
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

        public final void a(@Nullable DidomiToggle.State state) {
            PurposeCategory value = kh.this.b().r0().getValue();
            if (value == null) {
                return;
            }
            kh.this.a(value);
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

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = kh.this.b().t0().getValue();
            if (value == null) {
                return;
            }
            kh.this.a(value);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.l {
        e() {
            super(1);
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = kh.this.b().t0().getValue();
            if (value != null && kh.this.b().u(value)) {
                kh.this.b(value);
            }
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class f implements mg.a {
        f() {
        }

        @Override // io.didomi.sdk.mg.a
        public void a(boolean z10) {
            RecyclerView recyclerView;
            kh.this.b().g(z10);
            l3 l3Var = kh.this.f66389c;
            RecyclerView.Adapter adapter = (l3Var == null || (recyclerView = l3Var.f66463b) == null) ? null : recyclerView.getAdapter();
            mg mgVar = adapter instanceof mg ? (mg) adapter : null;
            if (mgVar != null) {
                kh khVar = kh.this;
                mgVar.a(khVar.b().G1());
                mgVar.b(khVar.b().P1());
                khVar.e();
            }
        }

        @Override // io.didomi.sdk.mg.a
        public void b() {
            kh.this.d();
        }

        @Override // io.didomi.sdk.mg.a
        public void a(@NotNull kg purposeListItem) {
            Intrinsics.checkNotNullParameter(purposeListItem, "purposeListItem");
            if (purposeListItem instanceof kg.d) {
                kh.this.b(((kg.d) purposeListItem).d());
                return;
            }
            if (purposeListItem instanceof kg.i) {
                kh.this.c(((kg.i) purposeListItem).d());
                return;
            }
            Log.e$default("No click callback for purposeListItem: " + purposeListItem, null, 2, null);
        }

        @Override // io.didomi.sdk.mg.a
        public void a(int i10, @NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            kh.this.b().b(i10);
            kh.this.a(dataProcessing);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
        @Override // io.didomi.sdk.mg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                r3 = this;
                io.didomi.sdk.kh r0 = io.didomi.sdk.kh.this
                android.content.Context r1 = r0.getContext()
                if (r1 == 0) goto L10
                boolean r1 = io.didomi.sdk.h1.c(r1)
                r2 = 1
                if (r1 != r2) goto L10
                goto L11
            L10:
                r2 = 0
            L11:
                io.didomi.sdk.kh.a(r0, r2)
                io.didomi.sdk.kh r0 = io.didomi.sdk.kh.this
                io.didomi.sdk.ia r0 = io.didomi.sdk.kh.b(r0)
                if (r0 == 0) goto L1f
                r0.d()
            L1f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.kh.f.a():void");
        }

        @Override // io.didomi.sdk.mg.a
        public void a(final int i10) {
            final RecyclerView recyclerView;
            FragmentActivity activity;
            if (kh.this.f66392f) {
                return;
            }
            kh.this.b().d(i10);
            l3 l3Var = kh.this.f66389c;
            if (l3Var == null || (recyclerView = l3Var.f66463b) == null) {
                return;
            }
            kh khVar = kh.this;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int itemCount = adapter.getItemCount() - 1;
                if (!cd.b(recyclerView) || i10 > 4) {
                    if ((cd.a(recyclerView) && i10 == itemCount) || (activity = khVar.getActivity()) == null) {
                        return;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.yo
                        @Override // java.lang.Runnable
                        public final void run() {
                            kh.f.a(recyclerView, i10);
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

    static final class g extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f66400a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(RecyclerView recyclerView) {
            super(1);
            this.f66400a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f66400a.getAdapter();
            mg mgVar = adapter instanceof mg ? (mg) adapter : null;
            return Boolean.valueOf(mgVar != null && mgVar.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class h implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f66401a;

        h(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f66401a = function;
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
            return this.f66401a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f66401a.invoke(obj);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        ia iaVar = this.f66390d;
        if (iaVar != null) {
            iaVar.f();
        }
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
        this.f66390d = activity instanceof ia ? (ia) activity : null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        if (this.f66387a != null) {
            b().i1();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), R.style.Didomi_Theme_TVDialog);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), 0, 0, 0, 0));
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        l3 l3VarA = l3.a(inflater, viewGroup, false);
        this.f66389c = l3VarA;
        FrameLayout root = l3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f66393g.a();
        l3 l3Var = this.f66389c;
        if (l3Var != null && (recyclerView = l3Var.f66463b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f66389c = null;
        mh mhVarB = b();
        mhVarB.s0().removeObservers(getViewLifecycleOwner());
        mhVarB.v0().removeObservers(getViewLifecycleOwner());
        mhVarB.x0().removeObservers(getViewLifecycleOwner());
        mhVarB.b(-1);
        mhVarB.d(0);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f66390d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f66387a == null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f66391e = h1.c(context);
        l3 l3Var = this.f66389c;
        if (l3Var != null) {
            RecyclerView recyclerView = l3Var.f66463b;
            recyclerView.setAdapter(new mg(this.f66394h, b().T1()));
            recyclerView.setItemAnimator(null);
            Context context2 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView.setLayoutManager(new CenterLayoutManager(context2, 1, false));
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.addItemDecoration(new r7(recyclerView, false, new b(recyclerView), 2, null));
            bd.a(recyclerView);
            recyclerView.setHasFixedSize(true);
        }
        mh mhVarB = b();
        mhVarB.j1();
        mhVarB.s0().observe(getViewLifecycleOwner(), new h(new c()));
        mhVarB.v0().observe(getViewLifecycleOwner(), new h(new d()));
        mhVarB.x0().observe(getViewLifecycleOwner(), new h(new e()));
        this.f66393g.b(this, c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        this.f66392f = true;
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, ph.f67258c.a()).addToBackStack("TVSdkStorageDisclosureFragment").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        RecyclerView recyclerView;
        l3 l3Var = this.f66389c;
        RecyclerView.Adapter adapter = (l3Var == null || (recyclerView = l3Var.f66463b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(b().O1());
        }
    }

    @NotNull
    public final uk c() {
        uk ukVar = this.f66388b;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(InternalPurpose internalPurpose) {
        this.f66392f = true;
        b().j1();
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, zf.f68596f.a(internalPurpose)).addToBackStack("TVPurposeDetailFragment").commit();
    }

    @NotNull
    public final mh b() {
        mh mhVar = this.f66387a;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(PurposeCategory purposeCategory) {
        b().e(0);
        this.f66392f = true;
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, sf.f67673f.a(purposeCategory)).addToBackStack("TVPurposeCategoryFragment").commit();
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        l3 l3Var = this.f66389c;
        if (l3Var == null || (recyclerView = l3Var.f66463b) == null) {
            return;
        }
        if (this.f66391e) {
            this.f66391e = false;
            bd.a(recyclerView, null, new g(recyclerView), 1, null);
            this.f66392f = false;
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.xo
            @Override // java.lang.Runnable
            public final void run() {
                kh.a(recyclerView, this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, kh this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(this$0.b().L1());
        }
        this$0.f66392f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        l3 l3Var = this.f66389c;
        RecyclerView.Adapter adapter = (l3Var == null || (recyclerView = l3Var.f66463b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(b().z(internalPurpose));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(w1 w1Var) {
        this.f66392f = true;
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).add(R.id.container_ctv_preferences_secondary, xe.f68454e.a(w1Var)).addToBackStack("io.didomi.dialog.ADDITIONAL_DATA_PROCESSING_DETAIL").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PurposeCategory purposeCategory) {
        RecyclerView recyclerView;
        l3 l3Var = this.f66389c;
        RecyclerView.Adapter adapter = (l3Var == null || (recyclerView = l3Var.f66463b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(b().n(purposeCategory));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        l3 l3Var = this.f66389c;
        RecyclerView.Adapter adapter = (l3Var == null || (recyclerView = l3Var.f66463b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(b().z(internalPurpose));
        }
        e();
    }
}
