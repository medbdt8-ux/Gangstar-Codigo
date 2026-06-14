package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.cl;
import io.didomi.sdk.events.PreferencesClickVendorSaveChoicesEvent;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.rl;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.view.mobile.HeaderView;
import io.didomi.sdk.vl;
import io.didomi.sdk.zl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class bm extends r2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f65383j = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public im f65384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ok f65385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public uk f65386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private w3 f65387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private w6 f65388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f65389g = new View.OnClickListener() { // from class: io.didomi.sdk.dn
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            bm.b(this.f65582a, view);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final e f65390h = new e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final g7 f65391i = new g7();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("VendorsFragment") == null) {
                new bm().show(fragmentManager, "VendorsFragment");
            } else {
                Log.w$default("Fragment with tag 'VendorsFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ im f65392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ bm f65393b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(im imVar, bm bmVar) {
            super(1);
            this.f65392a = imVar;
            this.f65393b = bmVar;
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalVendor value;
            if (state == null || this.f65392a.C() || (value = this.f65392a.J().getValue()) == null || !this.f65392a.F(value)) {
                return;
            }
            this.f65393b.a(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ im f65394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ bm f65395b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(im imVar, bm bmVar) {
            super(1);
            this.f65394a = imVar;
            this.f65395b = bmVar;
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalVendor value;
            if (state == null || this.f65394a.C() || (value = this.f65394a.J().getValue()) == null || !this.f65394a.G(value)) {
                return;
            }
            this.f65395b.b(value, state);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class d implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f65396a;

        d(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f65396a = function;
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
            return this.f65396a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f65396a.invoke(obj);
        }
    }

    public static final class e implements zl.a {
        e() {
        }

        @Override // io.didomi.sdk.zl.a
        public void a() {
            cl.a aVar = cl.f65470f;
            FragmentManager childFragmentManager = bm.this.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            aVar.a(childFragmentManager);
        }

        @Override // io.didomi.sdk.zl.a
        public void b(@NotNull InternalVendor vendor) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            bm.this.c().C(vendor);
            bm.this.c().A(vendor);
            rl.a aVar = rl.f67552k;
            FragmentManager childFragmentManager = bm.this.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            aVar.a(childFragmentManager);
        }

        @Override // io.didomi.sdk.zl.a
        public void a(@Nullable DidomiToggle.State state) {
            RecyclerView recyclerView;
            if (state == null) {
                state = bm.this.c().b() ? DidomiToggle.State.DISABLED : bm.this.c().a() ? DidomiToggle.State.UNKNOWN : DidomiToggle.State.ENABLED;
            }
            bm.this.c().d(state);
            bm.this.c().a(state);
            w3 w3Var = bm.this.f65387e;
            RecyclerView.Adapter adapter = (w3Var == null || (recyclerView = w3Var.f68301e) == null) ? null : recyclerView.getAdapter();
            zl zlVar = adapter instanceof zl ? (zl) adapter : null;
            if (zlVar != null) {
                zlVar.a(bm.this.c().X());
            }
        }

        @Override // io.didomi.sdk.zl.a
        @NotNull
        public vl.e.b a(@NotNull InternalVendor vendor) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            return bm.this.c().u(vendor);
        }

        @Override // io.didomi.sdk.zl.a
        public void a(@NotNull InternalVendor vendor, @NotNull DidomiToggle.State state) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            Intrinsics.checkNotNullParameter(state, "state");
            bm.this.c().c(vendor, state);
            bm.this.c().d0();
            w3 w3Var = bm.this.f65387e;
            RecyclerView.Adapter adapter = (w3Var == null || (recyclerView = w3Var.f68301e) == null) ? null : recyclerView.getAdapter();
            zl zlVar = adapter instanceof zl ? (zl) adapter : null;
            if (zlVar != null) {
                zlVar.a(bm.this.c().t(vendor), bm.this.c().W());
            }
        }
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
        w3 w3VarA = w3.a(inflater, viewGroup, false);
        this.f65387e = w3VarA;
        this.f65388f = w6.a(w3VarA.f68299c.getRoot());
        ConstraintLayout root = w3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f65391i.a();
        im imVarC = c();
        imVarC.L().removeObservers(getViewLifecycleOwner());
        imVarC.O().removeObservers(getViewLifecycleOwner());
        p9 p9VarE = imVarC.E();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarE.a(viewLifecycleOwner);
        w3 w3Var = this.f65387e;
        if (w3Var != null && (recyclerView = w3Var.f68301e) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f65387e = null;
        this.f65388f = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        c().e0();
        w3 w3Var = this.f65387e;
        int i10 = 0;
        if (w3Var != null) {
            HeaderView vendorsHeader = w3Var.f68300d;
            Intrinsics.checkNotNullExpressionValue(vendorsHeader, "vendorsHeader");
            p9 p9VarE = c().E();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            HeaderView.a(vendorsHeader, p9VarE, viewLifecycleOwner, c().m(), null, 8, null);
            AppCompatImageButton appCompatImageButton = w3Var.f68298b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, c().p());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.en
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    bm.a(this.f65655a, view2);
                }
            });
            RecyclerView recyclerView = w3Var.f68301e;
            List<vl> listX = c().X();
            recyclerView.setAdapter(new zl(listX, a(), this.f65390h));
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R.dimen.didomi_content_max_width);
            int i11 = recyclerView.getResources().getDisplayMetrics().widthPixels;
            if (i11 > dimensionPixelSize) {
                int i12 = (i11 - dimensionPixelSize) / 2;
                recyclerView.setPadding(i12, 0, i12, 0);
            }
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.addItemDecoration(new fm(recyclerView, c().P(), a()));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listX) {
                vl vlVar = (vl) obj;
                if ((vlVar instanceof vl.e) || (vlVar instanceof vl.c)) {
                    arrayList.add(obj);
                }
            }
            bd.a(recyclerView, arrayList.size());
            HeaderView vendorsHeader2 = w3Var.f68300d;
            Intrinsics.checkNotNullExpressionValue(vendorsHeader2, "vendorsHeader");
            bd.a(recyclerView, vendorsHeader2);
            recyclerView.setHasFixedSize(true);
            View viewVendorsBottomDivider = w3Var.f68302f;
            Intrinsics.checkNotNullExpressionValue(viewVendorsBottomDivider, "viewVendorsBottomDivider");
            lm.a(viewVendorsBottomDivider, a());
        }
        w6 w6Var = this.f65388f;
        if (w6Var != null) {
            TextView textView = w6Var.f68308d;
            textView.setTextColor(a().j());
            textView.setText(c().w());
            Spanned spannedW = c().w();
            textView.setVisibility((spannedW == null || kotlin.text.j.isBlank(spannedW)) ? 8 : 0);
            Button button = w6Var.f68306b;
            Intrinsics.checkNotNull(button);
            km.a(button, c().H());
            nk.a(button, a().i().j());
            button.setText(c().I());
            button.setOnClickListener(this.f65389g);
            AppCompatImageView appCompatImageView = w6Var.f68307c;
            if (c().Q()) {
                i10 = 8;
            } else {
                Intrinsics.checkNotNull(appCompatImageView);
                l8.a(appCompatImageView, a().g());
            }
            appCompatImageView.setVisibility(i10);
        }
        im imVarC = c();
        imVarC.L().observe(getViewLifecycleOwner(), new d(new b(imVarC, this)));
        imVarC.O().observe(getViewLifecycleOwner(), new d(new c(imVarC, this)));
        this.f65391i.b(this, d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(bm this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c().a(new PreferencesClickVendorSaveChoicesEvent());
        this$0.dismiss();
    }

    @NotNull
    public final im c() {
        im imVar = this.f65384b;
        if (imVar != null) {
            return imVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final uk d() {
        uk ukVar = this.f65386d;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f65385c;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(bm this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalVendor internalVendor, DidomiToggle.State state) {
        RecyclerView recyclerView;
        c().b(internalVendor, state);
        w3 w3Var = this.f65387e;
        RecyclerView.Adapter adapter = (w3Var == null || (recyclerView = w3Var.f68301e) == null) ? null : recyclerView.getAdapter();
        zl zlVar = adapter instanceof zl ? (zl) adapter : null;
        if (zlVar != null) {
            zlVar.a(c().t(internalVendor), c().W());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalVendor internalVendor, DidomiToggle.State state) {
        RecyclerView recyclerView;
        c().a(internalVendor, state);
        w3 w3Var = this.f65387e;
        RecyclerView.Adapter adapter = (w3Var == null || (recyclerView = w3Var.f68301e) == null) ? null : recyclerView.getAdapter();
        zl zlVar = adapter instanceof zl ? (zl) adapter : null;
        if (zlVar != null) {
            zlVar.a(c().t(internalVendor), c().W());
        }
    }
}
