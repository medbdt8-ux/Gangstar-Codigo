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
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.eb;
import io.didomi.sdk.events.PreferencesClickViewVendorsEvent;
import io.didomi.sdk.f;
import io.didomi.sdk.ib;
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
public final class oc extends r2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final a f67039k = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public tc f67040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ok f67041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ba f67042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private a3 f67043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67044f = kotlin.g.lazy(new i());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final g7 f67045g = new g7();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67046h = kotlin.g.lazy(new b());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final eb.a f67047i = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final h f67048j = new h();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager, @NotNull ke subScreenType) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
            if (fragmentManager.findFragmentByTag("PurposesFragment") != null) {
                Log.w$default("Fragment with tag 'PurposesFragment' is already present", null, 2, null);
                return;
            }
            oc ocVar = new oc();
            Bundle bundle = new Bundle();
            bundle.putSerializable("OPEN_SUBSCREEN", subScreenType);
            ocVar.setArguments(bundle);
            ocVar.show(fragmentManager, "PurposesFragment");
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(oc.this.d().p1());
        }
    }

    static final class c extends Lambda implements oc.l {
        c() {
            super(1);
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = oc.this.d().t0().getValue();
            if (value == null) {
                return;
            }
            oc.this.a(value);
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
            InternalPurpose value = oc.this.d().t0().getValue();
            if (value != null && oc.this.d().u(value)) {
                oc.this.b(value);
            }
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
            PurposeCategory value = oc.this.d().r0().getValue();
            if (value == null) {
                return;
            }
            oc.this.a(value);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class g implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f67055a;

        g(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f67055a = function;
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
            return this.f67055a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f67055a.invoke(obj);
        }
    }

    public static final class h extends RecyclerView.OnScrollListener {
        h() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (oc.this.d().q1() && i10 == 0) {
                oc.this.i();
            }
        }
    }

    static final class i extends Lambda implements oc.a {
        i() {
            super(0);
        }

        @Override // oc.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ke invoke() {
            if (Build.VERSION.SDK_INT < 33) {
                Bundle arguments = oc.this.getArguments();
                return (ke) (arguments != null ? arguments.get("OPEN_SUBSCREEN") : null);
            }
            Bundle arguments2 = oc.this.getArguments();
            if (arguments2 != null) {
                return (ke) arguments2.getSerializable("OPEN_SUBSCREEN", ke.class);
            }
            return null;
        }
    }

    private final void j() {
        PurposesFooterView purposesFooterView;
        a3 a3Var = this.f67043e;
        if (a3Var == null || (purposesFooterView = a3Var.f65185e) == null) {
            return;
        }
        purposesFooterView.a(d().A0(), d().Q0(), true, Boolean.TRUE);
    }

    private final void k() {
        PurposesFooterView purposesFooterView;
        a3 a3Var = this.f67043e;
        if (a3Var == null || (purposesFooterView = a3Var.f65185e) == null) {
            return;
        }
        purposesFooterView.a(true, d().Q0(), d().A0(), Boolean.valueOf(!d().q1()));
    }

    private final void l() {
        PurposesFooterView purposesFooterView;
        a3 a3Var = this.f67043e;
        if (a3Var == null || (purposesFooterView = a3Var.f65185e) == null) {
            return;
        }
        purposesFooterView.a(d().A0(), d().Q0(), true, Boolean.FALSE);
    }

    @NotNull
    public final tc d() {
        tc tcVar = this.f67040b;
        if (tcVar != null) {
            return tcVar;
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        d().i1();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCancelable(!d().y0());
        if (bundle == null && f() == ke.f66331a) {
            ba baVarE = e();
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            baVarE.b(parentFragmentManager);
        }
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "apply(...)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        a3 a3VarA = a3.a(inflater, viewGroup, false);
        this.f67043e = a3VarA;
        ConstraintLayout root = a3VarA.getRoot();
        if (bundle == null && f() != null) {
            Intrinsics.checkNotNull(root);
            root.setVisibility(8);
        }
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        this.f67045g.a();
        tc tcVarD = d();
        tcVarD.v0().removeObservers(getViewLifecycleOwner());
        tcVarD.x0().removeObservers(getViewLifecycleOwner());
        tcVarD.s0().removeObservers(getViewLifecycleOwner());
        p9 p9VarA0 = tcVarD.a0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarA0.a(viewLifecycleOwner);
        a3 a3Var = this.f67043e;
        if (a3Var != null && (recyclerView = a3Var.f65184d) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
            recyclerView.removeOnScrollListener(this.f67048j);
        }
        this.f67043e = null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        tc tcVarD = d();
        tcVarD.w1();
        tcVarD.g1();
        tcVarD.V0();
        tcVarD.O0();
        a3 a3Var = this.f67043e;
        if (a3Var != null) {
            AppCompatImageButton appCompatImageButton = a3Var.f65182b;
            if (c()) {
                Intrinsics.checkNotNull(appCompatImageButton);
                km.a(appCompatImageButton, d().E());
                l8.a(appCompatImageButton, a().j());
                appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.bq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        oc.d(this.f65405a, view2);
                    }
                });
            } else {
                Intrinsics.checkNotNull(appCompatImageButton);
                appCompatImageButton.setVisibility(8);
            }
            HeaderView headerView = a3Var.f65183c;
            p9 p9VarA0 = d().a0();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            headerView.a(p9VarA0, viewLifecycleOwner, d().D0(), d().s());
            if (c()) {
                headerView.a();
            }
            View viewPurposesBottomDivider = a3Var.f65187g;
            Intrinsics.checkNotNullExpressionValue(viewPurposesBottomDivider, "viewPurposesBottomDivider");
            lm.a(viewPurposesBottomDivider, a());
            RecyclerView recyclerView = a3Var.f65184d;
            List<ob> listE = d().e();
            recyclerView.setAdapter(new eb(listE, a(), this.f67047i));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.addItemDecoration(new ac(context, a(), false, d().u1(), 4, null));
            recyclerView.addOnScrollListener(this.f67048j);
            int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R.dimen.didomi_content_max_width);
            int i10 = recyclerView.getResources().getDisplayMetrics().widthPixels;
            if (i10 > dimensionPixelSize) {
                int i11 = (i10 - dimensionPixelSize) / 2;
                recyclerView.setPadding(i11, 0, i11, recyclerView.getResources().getDimensionPixelSize(R.dimen.didomi_purpose_list_padding_bottom));
            }
            Intrinsics.checkNotNull(recyclerView);
            bd.a(recyclerView, l9.a(listE, vb.class));
            HeaderView headerPurposes = a3Var.f65183c;
            Intrinsics.checkNotNullExpressionValue(headerPurposes, "headerPurposes");
            bd.a(recyclerView, headerPurposes);
            PurposesFooterView purposesFooterView = a3Var.f65185e;
            purposesFooterView.setDescriptionText(d().m0());
            Button saveButton$android_release = purposesFooterView.getSaveButton$android_release();
            if (saveButton$android_release != null) {
                nk.a(saveButton$android_release, a().i().j());
                km.a(saveButton$android_release, d().p0());
                saveButton$android_release.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.cq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        oc.c(this.f65510a, view2);
                    }
                });
                saveButton$android_release.setText(d().l0());
            }
            Button agreeToAllButton$android_release = purposesFooterView.getAgreeToAllButton$android_release();
            if (agreeToAllButton$android_release != null) {
                nk.a(agreeToAllButton$android_release, a().i().j());
                agreeToAllButton$android_release.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.dq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        oc.a(this.f65587a, view2);
                    }
                });
                String strZ = d().z();
                agreeToAllButton$android_release.setText(strZ);
                km.a(agreeToAllButton$android_release, strZ, d().q(), null, false, null, 0, null, null, 252, null);
            }
            Button disagreeToAllButton$android_release = purposesFooterView.getDisagreeToAllButton$android_release();
            if (disagreeToAllButton$android_release != null) {
                nk.a(disagreeToAllButton$android_release, a().i().k());
                disagreeToAllButton$android_release.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.eq
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        oc.b(this.f65658a, view2);
                    }
                });
                String strO = d().O();
                disagreeToAllButton$android_release.setText(strO);
                km.a(disagreeToAllButton$android_release, strO, d().N(), null, false, null, 0, null, null, 252, null);
            }
            ImageView logoImage$android_release = purposesFooterView.getLogoImage$android_release();
            if (logoImage$android_release != null) {
                logoImage$android_release.setVisibility(d().c(true) ? 8 : 0);
            }
            TextView textView = a3Var.f65186f;
            textView.setTextColor(a().j());
            textView.setText(d().q0());
            d().v0().observe(getViewLifecycleOwner(), new g(new c()));
            d().x0().observe(getViewLifecycleOwner(), new g(new d()));
            d().s0().observe(getViewLifecycleOwner(), new g(new e()));
        }
        if (!c()) {
            setCancelable(false);
        }
        view.post(new Runnable() { // from class: io.didomi.sdk.fq
            @Override // java.lang.Runnable
            public final void run() {
                oc.d(this.f65802a);
            }
        });
        if (view.getVisibility() != 0) {
            view.postDelayed(new Runnable() { // from class: io.didomi.sdk.gq
                @Override // java.lang.Runnable
                public final void run() {
                    oc.a(view);
                }
            }, 300L);
        }
        this.f67045g.b(this, d().F0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(oc this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d().c1();
    }

    private final ke f() {
        return (ke) this.f67044f.getValue();
    }

    private final void g() {
        a3 a3Var;
        TextView textView;
        if (d().z0() && d().I()) {
            if (d().v1() || (a3Var = this.f67043e) == null || (textView = a3Var.f65186f) == null) {
                return;
            }
            lm.a(textView, 1000L, 0, null, 6, null);
            return;
        }
        a3 a3Var2 = this.f67043e;
        TextView textView2 = a3Var2 != null ? a3Var2.f65186f : null;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        g();
        if (d().U()) {
            k();
            return;
        }
        if (d().v1()) {
            l();
        } else if (d().X0()) {
            j();
        } else {
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        RecyclerView recyclerView;
        a3 a3Var = this.f67043e;
        if (a3Var == null || (recyclerView = a3Var.f65184d) == null) {
            return;
        }
        tc tcVarD = d();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        tcVarD.b(Intrinsics.areEqual(linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition()) : null, recyclerView.getAdapter() != null ? Integer.valueOf(r0.getItemCount() - 1) : null));
        h();
    }

    @NotNull
    public final ba e() {
        ba baVar = this.f67042d;
        if (baVar != null) {
            return baVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationManager");
        return null;
    }

    public static final class f implements eb.a {

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f67054a;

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
                f67054a = iArr;
            }
        }

        f() {
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull DidomiToggle.State state) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(state, "state");
            oc.this.d().a(state);
            a3 a3Var = oc.this.f67043e;
            RecyclerView.Adapter adapter = (a3Var == null || (recyclerView = a3Var.f65184d) == null) ? null : recyclerView.getAdapter();
            eb ebVar = adapter instanceof eb ? (eb) adapter : null;
            if (ebVar != null) {
                ebVar.a(oc.this.d().d(true));
            }
            oc.this.h();
        }

        @Override // io.didomi.sdk.eb.a
        public void b() {
            ba baVarE = oc.this.e();
            FragmentManager parentFragmentManager = oc.this.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            baVarE.a(parentFragmentManager);
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull ob.a type, @NotNull String id2, @NotNull DidomiToggle.State state) {
            PurposeCategory purposeCategoryA;
            RecyclerView recyclerView;
            RecyclerView recyclerView2;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            InternalPurpose internalPurposeB = oc.this.d().b(id2);
            if (internalPurposeB != null) {
                oc ocVar = oc.this;
                ocVar.d().s(internalPurposeB);
                if (type == ob.a.f67034f) {
                    ocVar.d().e(internalPurposeB, state);
                    a3 a3Var = ocVar.f67043e;
                    RecyclerView.Adapter adapter = (a3Var == null || (recyclerView2 = a3Var.f65184d) == null) ? null : recyclerView2.getAdapter();
                    eb ebVar = adapter instanceof eb ? (eb) adapter : null;
                    if (ebVar != null) {
                        ebVar.b(id2, state, ocVar.d().B(), true);
                    }
                }
            }
            if (type == ob.a.f67031c && (purposeCategoryA = oc.this.d().a(id2)) != null) {
                oc ocVar2 = oc.this;
                ocVar2.d().a(purposeCategoryA, state);
                DidomiToggle.State stateF = ocVar2.d().f(purposeCategoryA);
                a3 a3Var2 = ocVar2.f67043e;
                RecyclerView.Adapter adapter2 = (a3Var2 == null || (recyclerView = a3Var2.f65184d) == null) ? null : recyclerView.getAdapter();
                eb ebVar2 = adapter2 instanceof eb ? (eb) adapter2 : null;
                if (ebVar2 != null) {
                    ebVar2.a(id2, stateF, ocVar2.d().B(), true);
                }
            }
            oc.this.h();
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
            f.a aVar = io.didomi.sdk.f.f65663g;
            FragmentManager supportFragmentManager = oc.this.requireActivity().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            aVar.a(supportFragmentManager, dataProcessing);
        }

        @Override // io.didomi.sdk.eb.a
        public void a(@NotNull ob.a type, @NotNull String id2) throws Throwable {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id2, "id");
            int i10 = a.f67054a[type.ordinal()];
            if (i10 == 1) {
                PurposeCategory purposeCategoryA = oc.this.d().a(id2);
                if (purposeCategoryA == null) {
                    return;
                }
                ib.a aVar = ib.f66086h;
                FragmentManager parentFragmentManager = oc.this.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
                aVar.a(parentFragmentManager, purposeCategoryA);
                return;
            }
            if (i10 == 2) {
                InternalPurpose internalPurposeB = oc.this.d().b(id2);
                if (internalPurposeB == null) {
                    return;
                }
                mb.a aVar2 = mb.f66568f;
                FragmentManager parentFragmentManager2 = oc.this.getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager2, "getParentFragmentManager(...)");
                aVar2.a(parentFragmentManager2, internalPurposeB);
                return;
            }
            throw new Throwable("Invalid type (" + type + ")");
        }

        @Override // io.didomi.sdk.eb.a
        public void a() {
            oc.this.d().a(new PreferencesClickViewVendorsEvent());
            ba baVarE = oc.this.e();
            FragmentManager parentFragmentManager = oc.this.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            baVarE.b(parentFragmentManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(oc this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d().b1();
    }

    private final boolean c() {
        return ((Boolean) this.f67046h.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(oc this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        a3 a3Var = this.f67043e;
        RecyclerView.Adapter adapter = (a3Var == null || (recyclerView = a3Var.f65184d) == null) ? null : recyclerView.getAdapter();
        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
        if (ebVar != null) {
            eb.b(ebVar, internalPurpose.getId(), d().j(internalPurpose), d().B(), false, 8, null);
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(oc this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d().h1();
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f67041c;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(oc this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d().Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        a3 a3Var = this.f67043e;
        RecyclerView.Adapter adapter = (a3Var == null || (recyclerView = a3Var.f65184d) == null) ? null : recyclerView.getAdapter();
        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
        if (ebVar != null) {
            eb.b(ebVar, internalPurpose.getId(), d().j(internalPurpose), d().B(), false, 8, null);
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PurposeCategory purposeCategory) {
        RecyclerView recyclerView;
        a3 a3Var = this.f67043e;
        RecyclerView.Adapter adapter = (a3Var == null || (recyclerView = a3Var.f65184d) == null) ? null : recyclerView.getAdapter();
        eb ebVar = adapter instanceof eb ? (eb) adapter : null;
        if (ebVar != null) {
            eb.a(ebVar, purposeCategory.getId(), d().f(purposeCategory), d().B(), false, 8, null);
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "$view");
        view.setVisibility(0);
    }
}
