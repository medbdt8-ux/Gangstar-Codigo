package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.fj;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import io.didomi.sdk.view.ctv.KeyInterceptFrameLayout;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class fj extends Fragment implements tk {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f65757f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final g f65758a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private r3 f65759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Boolean f65760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ik f65761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ef f65762e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {
        b() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
        @Override // oc.l
        @org.jetbrains.annotations.NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull android.view.KeyEvent r4) {
            /*
                r3 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                io.didomi.sdk.fj r0 = io.didomi.sdk.fj.this
                io.didomi.sdk.r3 r0 = io.didomi.sdk.fj.a(r0)
                if (r0 == 0) goto L10
                androidx.recyclerview.widget.RecyclerView r0 = r0.f67475b
                goto L11
            L10:
                r0 = 0
            L11:
                if (r0 == 0) goto L32
                androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()
                android.view.View r2 = r0.getFocusedChild()
                if (r1 == 0) goto L32
                if (r2 == 0) goto L32
                int r1 = r0.getChildAdapterPosition(r2)
                int r4 = r4.getKeyCode()
                r2 = 19
                if (r4 != r2) goto L32
                r4 = 1
                if (r1 > r4) goto L32
                r0.smoothScrollToPosition(r1)
                goto L33
            L32:
                r4 = 0
            L33:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.fj.b.invoke(android.view.KeyEvent):java.lang.Boolean");
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65764a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView recyclerView) {
            super(1);
            this.f65764a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f65764a.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.adapter.TVVendorDetailAdapter");
            return Boolean.valueOf(((wi) adapter).getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* synthetic */ class d extends FunctionReferenceImpl implements oc.l {
        d(Object obj) {
            super(1, obj, fj.class, "handleDeviceStorageDisclosures", "handleDeviceStorageDisclosures(Ljava/lang/Boolean;)V", 0);
        }

        public final void a(@Nullable Boolean bool) {
            ((fj) this.receiver).a(bool);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65765a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(RecyclerView recyclerView) {
            super(1);
            this.f65765a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f65765a.getAdapter();
            wi wiVar = adapter instanceof wi ? (wi) adapter : null;
            return Boolean.valueOf(wiVar != null && wiVar.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class f implements Observer, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ oc.l f65766a;

        f(oc.l function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f65766a = function;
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
            return this.f65766a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f65766a.invoke(obj);
        }
    }

    public static final class g implements wi.a {
        g() {
        }

        @Override // io.didomi.sdk.wi.a
        public void a() {
            fj.this.i();
        }

        @Override // io.didomi.sdk.wi.a
        public void c() {
            fj.this.d();
        }

        @Override // io.didomi.sdk.wi.a
        public void d() {
            fj.this.e();
        }

        @Override // io.didomi.sdk.wi.a
        public void e() {
            fj.this.j();
        }

        @Override // io.didomi.sdk.wi.a
        public void f() {
            fj.this.k();
        }

        @Override // io.didomi.sdk.wi.a
        public void g() {
            fj.this.g();
        }

        @Override // io.didomi.sdk.wi.a
        public void a(@NotNull String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            fj.this.requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right_alpha).replace(R.id.container_ctv_preferences_secondary, ri.f67540c.a(id2)).addToBackStack("TVVendorDataCategoryFragment").commit();
        }

        @Override // io.didomi.sdk.wi.a
        public void b() {
            fj.this.h();
        }

        @Override // io.didomi.sdk.wi.a
        public void b(int i10) {
            fj.this.b().b(i10);
            fj.this.f();
        }

        @Override // io.didomi.sdk.wi.a
        public void a(final int i10) {
            fj.this.c().d(i10);
            FragmentActivity activity = fj.this.getActivity();
            if (activity != null) {
                final fj fjVar = fj.this;
                activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.co
                    @Override // java.lang.Runnable
                    public final void run() {
                        fj.g.a(fjVar, i10);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(fj this$0, int i10) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            r3 r3Var = this$0.f65759b;
            if (r3Var == null || (recyclerView = r3Var.f67475b) == null) {
                return;
            }
            recyclerView.smoothScrollToPosition(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        a(new pj(), "TVVendorEssentialDataFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        a(new bk(), "TVVendorPrivacyFragment");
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
            java.lang.Boolean r2 = r1.f65760c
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
            r1.f65760c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.fj.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r3 r3VarA = r3.a(inflater, viewGroup, false);
        this.f65759b = r3VarA;
        KeyInterceptFrameLayout root = r3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        if (this.f65761d != null) {
            c().M().removeObservers(getViewLifecycleOwner());
        }
        r3 r3Var = this.f65759b;
        if (r3Var != null && (recyclerView = r3Var.f67475b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f65759b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f65761d == null) {
            return;
        }
        r3 r3Var = this.f65759b;
        KeyInterceptFrameLayout root = r3Var != null ? r3Var.getRoot() : null;
        if (root != null) {
            root.setOnKeyInterceptListener(new b());
        }
        r3 r3Var2 = this.f65759b;
        if (r3Var2 != null && (recyclerView = r3Var2.f67475b) != null) {
            recyclerView.setAdapter(new wi(this.f65758a, c().x0()));
            recyclerView.setItemAnimator(null);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setLayoutManager(new CenterLayoutManager(context, 1, false));
            recyclerView.addItemDecoration(new r7(recyclerView, false, new c(recyclerView), 2, null));
            bd.a(recyclerView);
            recyclerView.setHasFixedSize(true);
        }
        ik ikVarC = c();
        if (ikVarC.a0()) {
            a(Boolean.TRUE);
            return;
        }
        ikVarC.M().observe(getViewLifecycleOwner(), new f(new d(this)));
        InternalVendor value = ikVarC.J().getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type io.didomi.sdk.models.InternalVendor");
        ikVarC.B(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        a(new fi(), "TVVendorAdditionalDataFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        a(new qi(), "TVVendorConsentDataFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        a(new nj(), "io.didomi.dialog.VENDOR_DISCLOSURES_DETAIL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        a(new sj(), "TVVendorIabFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        a(new wj(), "TVVendorLegIntClaimFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        a(new yj(), "TVVendorLegIntDataFragment");
    }

    @NotNull
    public final ik c() {
        ik ikVar = this.f65761d;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        r3 r3Var = this.f65759b;
        if (r3Var == null || (recyclerView = r3Var.f67475b) == null) {
            return;
        }
        if (Intrinsics.areEqual(this.f65760c, Boolean.TRUE)) {
            this.f65760c = Boolean.FALSE;
            bd.a(recyclerView, null, new e(recyclerView), 1, null);
        } else {
            recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.bo
                @Override // java.lang.Runnable
                public final void run() {
                    fj.a(recyclerView, this);
                }
            }, 100L);
        }
    }

    @NotNull
    public final ef b() {
        ef efVar = this.f65762e;
        if (efVar != null) {
            return efVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("disclosuresModel");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, fj this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        wi wiVar = adapter instanceof wi ? (wi) adapter : null;
        if (wiVar != null) {
            wiVar.a(this$0.c().h0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Boolean bool) {
        InternalVendor value;
        DeviceStorageDisclosures deviceStorageDisclosures;
        RecyclerView recyclerView;
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || (value = c().J().getValue()) == null || (deviceStorageDisclosures = value.getDeviceStorageDisclosures()) == null) {
            return;
        }
        b().a(value.getName(), deviceStorageDisclosures);
        r3 r3Var = this.f65759b;
        RecyclerView.Adapter adapter = (r3Var == null || (recyclerView = r3Var.f67475b) == null) ? null : recyclerView.getAdapter();
        wi wiVar = adapter instanceof wi ? (wi) adapter : null;
        if (wiVar != null) {
            wiVar.a(b().a(c().s(), y8.i(value)));
        }
    }

    private final void a(Fragment fragment, String str) {
        requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right_alpha).replace(R.id.container_ctv_preferences_secondary, fragment, str).addToBackStack(str).commit();
    }
}
