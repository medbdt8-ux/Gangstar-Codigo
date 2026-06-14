package io.didomi.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.kg;
import io.didomi.sdk.mg;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.purpose.common.model.PurposeCategory;
import io.didomi.sdk.sf;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sf extends Fragment implements tk {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f67673f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mh f67674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public uk f67675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private i3 f67676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Boolean f67677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final e f67678e = new e();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final sf a(@NotNull PurposeCategory category) {
            Intrinsics.checkNotNullParameter(category, "category");
            sf sfVar = new sf();
            Bundle bundle = new Bundle();
            bundle.putParcelable("category", category);
            sfVar.setArguments(bundle);
            return sfVar;
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {
        b() {
            super(1);
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = sf.this.c().t0().getValue();
            if (value == null) {
                return;
            }
            sf.this.a(value);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.l {
        c() {
            super(1);
        }

        public final void a(@Nullable DidomiToggle.State state) {
            InternalPurpose value = sf.this.c().t0().getValue();
            if (value != null && sf.this.c().u(value)) {
                sf.this.b(value);
            }
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DidomiToggle.State) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f67681a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RecyclerView recyclerView) {
            super(1);
            this.f67681a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f67681a.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.adapter.TVPurposeListAdapter");
            return Boolean.valueOf(((mg) adapter).getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public static final class e implements mg.a {
        e() {
        }

        @Override // io.didomi.sdk.mg.a
        public void a() {
        }

        @Override // io.didomi.sdk.mg.a
        public void a(int i10, @NotNull w1 dataProcessing) {
            Intrinsics.checkNotNullParameter(dataProcessing, "dataProcessing");
        }

        @Override // io.didomi.sdk.mg.a
        public void b() {
        }

        @Override // io.didomi.sdk.mg.a
        public void a(boolean z10) {
            RecyclerView recyclerView;
            sf.this.c().a(sf.this.b(), z10 ? DidomiToggle.State.ENABLED : DidomiToggle.State.DISABLED);
            i3 i3Var = sf.this.f67676c;
            RecyclerView.Adapter adapter = (i3Var == null || (recyclerView = i3Var.f66056b) == null) ? null : recyclerView.getAdapter();
            mg mgVar = adapter instanceof mg ? (mg) adapter : null;
            if (mgVar != null) {
                mgVar.b(sf.this.c().Q1());
            }
            sf.this.d();
        }

        @Override // io.didomi.sdk.mg.a
        public void a(@NotNull kg purposeListItem) {
            Intrinsics.checkNotNullParameter(purposeListItem, "purposeListItem");
            if (purposeListItem instanceof kg.i) {
                sf.this.c(((kg.i) purposeListItem).d());
                return;
            }
            Log.e$default("No click callback for purposeListItem: " + purposeListItem, null, 2, null);
        }

        @Override // io.didomi.sdk.mg.a
        public void a(final int i10) {
            final RecyclerView recyclerView;
            FragmentActivity activity;
            sf.this.c().e(i10);
            i3 i3Var = sf.this.f67676c;
            if (i3Var == null || (recyclerView = i3Var.f66056b) == null) {
                return;
            }
            sf sfVar = sf.this;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                int itemCount = adapter.getItemCount() - 1;
                if (!cd.b(recyclerView) || i10 > 4) {
                    if ((cd.a(recyclerView) && i10 == itemCount) || (activity = sfVar.getActivity()) == null) {
                        return;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.yq
                        @Override // java.lang.Runnable
                        public final void run() {
                            sf.e.a(recyclerView, i10);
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

    static final class f extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f67683a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(RecyclerView recyclerView) {
            super(1);
            this.f67683a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f67683a.getAdapter();
            mg mgVar = adapter instanceof mg ? (mg) adapter : null;
            return Boolean.valueOf(mgVar != null && mgVar.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class g implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f67684a;

        g(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f67684a = function;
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
            return this.f67684a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f67684a.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        RecyclerView recyclerView;
        i3 i3Var = this.f67676c;
        RecyclerView.Adapter adapter = (i3Var == null || (recyclerView = i3Var.f66056b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(c().F1());
        }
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

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(@org.jetbrains.annotations.Nullable android.os.Bundle r2) {
        /*
            r1 = this;
            super.onCreate(r2)
            java.lang.Boolean r2 = r1.f67677d
            if (r2 != 0) goto L1a
            android.content.Context r2 = r1.getContext()
            if (r2 == 0) goto L15
            boolean r2 = io.didomi.sdk.h1.c(r2)
            r0 = 1
            if (r2 != r0) goto L15
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L1a:
            r1.f67677d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.sf.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        i3 i3VarA = i3.a(inflater, viewGroup, false);
        this.f67676c = i3VarA;
        FrameLayout root = i3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        i3 i3Var = this.f67676c;
        if (i3Var != null && (recyclerView = i3Var.f66056b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f67676c = null;
        if (this.f67674a != null) {
            mh mhVarC = c();
            mhVarC.j(b());
            mhVarC.v0().removeObservers(getViewLifecycleOwner());
            mhVarC.x0().removeObservers(getViewLifecycleOwner());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67674a == null) {
            return;
        }
        mh mhVarC = c();
        mhVarC.j1();
        mhVarC.l(b());
        mhVarC.j(b());
        mhVarC.v0().observe(getViewLifecycleOwner(), new g(new b()));
        mhVarC.x0().observe(getViewLifecycleOwner(), new g(new c()));
        i3 i3Var = this.f67676c;
        if (i3Var == null || (recyclerView = i3Var.f66056b) == null) {
            return;
        }
        recyclerView.setAdapter(new mg(this.f67678e, c().U1()));
        recyclerView.setItemAnimator(null);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 1, false));
        recyclerView.addItemDecoration(new r7(recyclerView, false, new d(recyclerView), 2, null));
        bd.a(recyclerView);
        recyclerView.setHasFixedSize(true);
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        i3 i3Var = this.f67676c;
        if (i3Var == null || (recyclerView = i3Var.f66056b) == null) {
            return;
        }
        if (Intrinsics.areEqual(this.f67677d, Boolean.TRUE)) {
            this.f67677d = Boolean.FALSE;
            bd.a(recyclerView, null, new f(recyclerView), 1, null);
        } else {
            recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.xq
                @Override // java.lang.Runnable
                public final void run() {
                    sf.a(recyclerView, this);
                }
            }, 100L);
        }
    }

    @NotNull
    public final mh c() {
        mh mhVar = this.f67674a;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PurposeCategory b() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object parcelable = requireArguments().getParcelable("category", PurposeCategory.class);
            Intrinsics.checkNotNull(parcelable);
            Intrinsics.checkNotNull(parcelable);
            return (PurposeCategory) parcelable;
        }
        Parcelable parcelable2 = requireArguments().getParcelable("category");
        Intrinsics.checkNotNull(parcelable2);
        return (PurposeCategory) parcelable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(InternalPurpose internalPurpose) {
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right).replace(R.id.container_ctv_preferences_secondary, zf.f68596f.a(internalPurpose)).addToBackStack("TVPurposeDetailFragment").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, sf this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(this$0.c().M1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        i3 i3Var = this.f67676c;
        RecyclerView.Adapter adapter = (i3Var == null || (recyclerView = i3Var.f66056b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(c().z(internalPurpose));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InternalPurpose internalPurpose) {
        RecyclerView recyclerView;
        i3 i3Var = this.f67676c;
        RecyclerView.Adapter adapter = (i3Var == null || (recyclerView = i3Var.f66056b) == null) ? null : recyclerView.getAdapter();
        mg mgVar = adapter instanceof mg ? (mg) adapter : null;
        if (mgVar != null) {
            mgVar.a(c().z(internalPurpose));
        }
        d();
    }
}
