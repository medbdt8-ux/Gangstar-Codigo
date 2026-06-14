package io.didomi.sdk;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.eb;
import io.didomi.sdk.f;
import io.didomi.sdk.mb;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.ob;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.purpose.mobile.PurposesFooterView;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.view.mobile.HeaderView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ib extends r2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f66086h = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66087b = kotlin.g.lazy(new f());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final g7 f66088c = new g7();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final eb.a f66089d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public tc f66090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ok f66091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private b3 f66092g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager, @NotNull PurposeCategory category) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(category, "category");
            if (fragmentManager.findFragmentByTag("PurposeCategoryFragment") != null) {
                Log.w$default("Fragment with tag 'PurposeCategoryFragment' is already present", null, 2, null);
                return;
            }
            ib ibVar = new ib();
            Bundle bundle = new Bundle();
            bundle.putParcelable("purpose_category", category);
            ibVar.setArguments(bundle);
            ibVar.show(fragmentManager, "PurposeCategoryFragment");
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tc f66093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib f66094b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(tc tcVar, ib ibVar) {
            super(1);
            this.f66093a = tcVar;
            this.f66094b = ibVar;
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = this.f66093a.t0().getValue();
            if (value == null || !this.f66093a.t(value) || state == null) {
                return;
            }
            this.f66094b.a(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tc f66095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib f66096b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(tc tcVar, ib ibVar) {
            super(1);
            this.f66095a = tcVar;
            this.f66096b = ibVar;
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = this.f66095a.t0().getValue();
            if (value == null || !this.f66095a.u(value) || state == null) {
                return;
            }
            this.f66096b.b(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    public static final class d implements eb.a {

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f66098a;

            static {
                int[] iArr = new int[ob.a.values().length];
                try {
                    iArr[ob.a.f67031c.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ob.a.f67034f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f66098a = iArr;
            }
        }

        d() {
        }

        @Override // io.didomi.sdk.eb.a
        public void a() {
        }

        @Override // io.didomi.sdk.eb.a
        public void b() {
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull DidomiToggle.State state) throws Throwable {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(state, "state");
            PurposeCategory purposeCategoryD = ib.this.d();
            if (purposeCategoryD == null) {
                throw new Throwable("Category is invalid");
            }
            ib.this.c().a(purposeCategoryD, state);
            b3 b3Var = ib.this.f66092g;
            RecyclerView.Adapter adapter = (b3Var == null || (recyclerView = b3Var.f65336d) == null) ? null : recyclerView.getAdapter();
            eb ebVar = adapter instanceof eb ? (eb) adapter : null;
            if (ebVar != null) {
                ebVar.a(ib.this.c().a(purposeCategoryD, true));
            }
            ib.this.f();
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull ob.a type, @NotNull String id2, @NotNull DidomiToggle.State state) throws Throwable {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            PurposeCategory purposeCategoryD = ib.this.d();
            if (purposeCategoryD != null) {
                InternalPurpose internalPurposeB = ib.this.c().b(id2);
                if (internalPurposeB != null) {
                    ib ibVar = ib.this;
                    ibVar.c().s(internalPurposeB);
                    if (type == ob.a.f67034f) {
                        ibVar.c().e(internalPurposeB, state);
                        b3 b3Var = ibVar.f66092g;
                        RecyclerView.Adapter adapter = (b3Var == null || (recyclerView = b3Var.f65336d) == null) ? null : recyclerView.getAdapter();
                        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
                        if (ebVar != null) {
                            ebVar.b(id2, state, ibVar.c().f(purposeCategoryD), true);
                        }
                    }
                }
                ib.this.f();
                return;
            }
            throw new Throwable("Category is invalid");
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            f.a aVar = io.didomi.sdk.f.f65663g;
            FragmentManager supportFragmentManager = ib.this.requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            aVar.a(supportFragmentManager, dataProcessing);
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull ob.a type, @NotNull String id2) throws Throwable {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id2, "id");
            int i10 = a.f66098a[type.ordinal()];
            if (i10 == 1) {
                Log.e$default("A Purpose Category should not contain other categories.", null, 2, null);
                return;
            }
            if (i10 == 2) {
                InternalPurpose internalPurposeB = ib.this.c().b(id2);
                if (internalPurposeB == null) {
                    return;
                }
                mb.a aVar = mb.f66568f;
                FragmentManager parentFragmentManager = ib.this.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                aVar.a(parentFragmentManager, internalPurposeB);
                return;
            }
            throw new Throwable("Invalid type (" + type + ")");
        }
    }

    static final class e implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f66099a;

        e(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f66099a = function;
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
            return this.f66099a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f66099a.invoke(obj);
        }
    }

    static final class f extends Lambda implements oc.a {
        f() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PurposeCategory invoke() {
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle arguments = ib.this.getArguments();
                if (arguments != null) {
                    return (PurposeCategory) arguments.getParcelable("purpose_category", PurposeCategory.class);
                }
                return null;
            }
            Bundle arguments2 = ib.this.getArguments();
            if (arguments2 != null) {
                return (PurposeCategory) arguments2.getParcelable("purpose_category");
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        b3 b3Var = this.f66092g;
        if (b3Var != null) {
            if (c().a(c().r0().getValue())) {
                b3Var.f65337e.b();
            } else {
                b3Var.f65337e.a();
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        c().j1();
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        e();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(!c().y0());
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "apply(...)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        b3 b3VarA = b3.a(inflater, viewGroup, false);
        this.f66092g = b3VarA;
        ConstraintLayout root = b3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f66088c.a();
        tc tcVarC = c();
        p9 p9VarA0 = tcVarC.a0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarA0.a(viewLifecycleOwner);
        tcVarC.v0().removeObservers(getViewLifecycleOwner());
        tcVarC.x0().removeObservers(getViewLifecycleOwner());
        tcVarC.r0().postValue(null);
        b3 b3Var = this.f66092g;
        if (b3Var != null && (recyclerView = b3Var.f65336d) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f66092g = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final PurposeCategory purposeCategoryD = d();
        if (purposeCategoryD == null) {
            throw new Throwable("Category is invalid");
        }
        c().l(purposeCategoryD);
        b3 b3Var = this.f66092g;
        if (b3Var != null) {
            AppCompatImageButton appCompatImageButton = b3Var.f65334b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, c().C());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.po
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ib.a(this.f67273a, view2);
                }
            });
            HeaderView headerView = b3Var.f65335c;
            if (c().J0()) {
                Intrinsics.checkNotNull(headerView);
                HeaderView.a(headerView, c().e(purposeCategoryD), null, 0, 6, null);
            } else {
                Intrinsics.checkNotNull(headerView);
                p9 p9VarA0 = c().a0();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                HeaderView.a(headerView, p9VarA0, viewLifecycleOwner, c().D0(), null, 8, null);
            }
            headerView.a();
            List<ob> listC = c().c(purposeCategoryD);
            RecyclerView recyclerView = b3Var.f65336d;
            recyclerView.setAdapter(new eb(listC, a(), this.f66089d));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.addItemDecoration(new ac(context, a(), c().m(purposeCategoryD), false, 8, null));
            Intrinsics.checkNotNull(recyclerView);
            bd.a(recyclerView, l9.a(listC, vb.class));
            HeaderView headerPurposesCategory = b3Var.f65335c;
            Intrinsics.checkNotNullExpressionValue(headerPurposesCategory, "headerPurposesCategory");
            bd.a(recyclerView, headerPurposesCategory);
            PurposesFooterView purposesFooterView = b3Var.f65337e;
            purposesFooterView.setDescriptionText(c().m0());
            final Button saveButton$android_release = purposesFooterView.getSaveButton$android_release();
            if (saveButton$android_release != null) {
                km.a(saveButton$android_release, c().o0());
                nk.a(saveButton$android_release, a().i().j());
                saveButton$android_release.setText(c().n0());
                saveButton$android_release.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.qo
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ib.a(this.f67428a, purposeCategoryD, saveButton$android_release, view2);
                    }
                });
            }
            ImageView logoImage$android_release = purposesFooterView.getLogoImage$android_release();
            if (logoImage$android_release != null) {
                logoImage$android_release.setVisibility(c().c(false) ? 8 : 0);
            }
            Intrinsics.checkNotNull(purposesFooterView);
            PurposesFooterView.a(purposesFooterView, true, true, false, null, 8, null);
            View view2 = b3Var.f65338f;
            Intrinsics.checkNotNull(view2);
            lm.a(view2, a());
            view2.setVisibility(c().k(purposeCategoryD) ? 8 : 0);
        }
        tc tcVarC = c();
        tcVarC.v0().observe(getViewLifecycleOwner(), new e(new b(tcVarC, this)));
        tcVarC.x0().observe(getViewLifecycleOwner(), new e(new c(tcVarC, this)));
        tcVarC.a1();
        f();
        this.f66088c.b(this, c().F0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PurposeCategory d() {
        return (PurposeCategory) this.f66087b.getValue();
    }

    private final void e() {
        c().Z0();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalPurpose internalPurpose, DidomiToggle.State state) {
        RecyclerView recyclerView;
        tc tcVarC = c();
        PurposeCategory purposeCategoryD = d();
        Intrinsics.checkNotNull(purposeCategoryD, "null cannot be cast to non-null type io.didomi.sdk.purpose.common.model.PurposeCategory");
        DidomiToggle.State stateF = tcVarC.f(purposeCategoryD);
        b3 b3Var = this.f66092g;
        RecyclerView.Adapter adapter = (b3Var == null || (recyclerView = b3Var.f65336d) == null) ? null : recyclerView.getAdapter();
        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
        if (ebVar != null) {
            eb.b(ebVar, internalPurpose.getId(), state, stateF, false, 8, null);
        }
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ib this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f66091f;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final tc c() {
        tc tcVar = this.f66090e;
        if (tcVar != null) {
            return tcVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ib this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e();
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(final ib this$0, PurposeCategory selectedCategory, Button this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedCategory, "$selectedCategory");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this$0.c().j(selectedCategory);
        this_apply.post(new Runnable() { // from class: io.didomi.sdk.oo
            @Override // java.lang.Runnable
            public final void run() {
                ib.d(this.f67170a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalPurpose internalPurpose, DidomiToggle.State state) {
        RecyclerView recyclerView;
        tc tcVarC = c();
        PurposeCategory purposeCategoryD = d();
        Intrinsics.checkNotNull(purposeCategoryD, "null cannot be cast to non-null type io.didomi.sdk.purpose.common.model.PurposeCategory");
        DidomiToggle.State stateF = tcVarC.f(purposeCategoryD);
        b3 b3Var = this.f66092g;
        RecyclerView.Adapter adapter = (b3Var == null || (recyclerView = b3Var.f65336d) == null) ? null : recyclerView.getAdapter();
        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
        if (ebVar != null) {
            eb.b(ebVar, internalPurpose.getId(), state, stateF, false, 8, null);
        }
        f();
    }
}
