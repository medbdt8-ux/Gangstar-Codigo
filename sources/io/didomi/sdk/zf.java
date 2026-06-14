package io.didomi.sdk;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.vf;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import io.didomi.sdk.view.ctv.KeyInterceptFrameLayout;
import io.didomi.sdk.zf;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zf extends Fragment implements tk {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f68596f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vf f68597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public mh f68598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private j3 f68599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Boolean f68600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final d f68601e = new d();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final zf a(@NotNull InternalPurpose purpose) {
            Intrinsics.checkNotNullParameter(purpose, "purpose");
            zf zfVar = new zf();
            Bundle bundle = new Bundle();
            bundle.putParcelable("purpose", purpose);
            zfVar.setArguments(bundle);
            return zfVar;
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
                io.didomi.sdk.zf r0 = io.didomi.sdk.zf.this
                io.didomi.sdk.j3 r0 = io.didomi.sdk.zf.a(r0)
                if (r0 == 0) goto L10
                androidx.recyclerview.widget.RecyclerView r0 = r0.f66224b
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
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.zf.b.invoke(android.view.KeyEvent):java.lang.Boolean");
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f68603a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView recyclerView) {
            super(1);
            this.f68603a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f68603a.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.adapter.TVPurposeDetailAdapter");
            return Boolean.valueOf(((vf) adapter).getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public static final class d implements vf.a {
        d() {
        }

        @Override // io.didomi.sdk.vf.a
        public void a() {
            zf.this.d();
        }

        @Override // io.didomi.sdk.vf.a
        public void a(boolean z10) {
            zf.this.b().h(z10);
            vf vfVar = zf.this.f68597a;
            if (vfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeDetailsAdapter");
                vfVar = null;
            }
            vfVar.a(zf.this.b().e(true));
        }

        @Override // io.didomi.sdk.vf.a
        public void b(boolean z10) {
            zf.this.b().i(z10);
            vf vfVar = zf.this.f68597a;
            if (vfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeDetailsAdapter");
                vfVar = null;
            }
            vfVar.a(zf.this.b().f(true));
        }

        @Override // io.didomi.sdk.vf.a
        public void a(final int i10) {
            zf.this.b().c(i10);
            FragmentActivity activity = zf.this.getActivity();
            if (activity != null) {
                final zf zfVar = zf.this;
                activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.ns
                    @Override // java.lang.Runnable
                    public final void run() {
                        zf.d.a(zfVar, i10);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(zf this$0, int i10) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            j3 j3Var = this$0.f68599c;
            if (j3Var == null || (recyclerView = j3Var.f66224b) == null) {
                return;
            }
            recyclerView.smoothScrollToPosition(i10);
        }
    }

    static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f68605a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(RecyclerView recyclerView) {
            super(1);
            this.f68605a = recyclerView;
        }

        @NotNull
        public final Boolean a(int i10) {
            RecyclerView.Adapter adapter = this.f68605a.getAdapter();
            vf vfVar = adapter instanceof vf ? (vf) adapter : null;
            return Boolean.valueOf(vfVar != null && vfVar.getItemViewType(i10) == 2);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        getParentFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right_alpha).replace(R.id.container_ctv_preferences_secondary, new pf()).addToBackStack("io.didomi.dialog.TV_PURPOSE_ADDITIONAL_INFO_FRAGMENT").commit();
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
            java.lang.Boolean r2 = r1.f68600d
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
            r1.f68600d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.zf.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        j3 j3VarA = j3.a(inflater, viewGroup, false);
        this.f68599c = j3VarA;
        KeyInterceptFrameLayout root = j3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        j3 j3Var = this.f68599c;
        if (j3Var != null && (recyclerView = j3Var.f66224b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
        }
        this.f68599c = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f68598b == null) {
            return;
        }
        mh mhVarB = b();
        mhVarB.s(c());
        mhVarB.m(c());
        j3 j3Var = this.f68599c;
        KeyInterceptFrameLayout root = j3Var != null ? j3Var.getRoot() : null;
        if (root != null) {
            root.setOnKeyInterceptListener(new b());
        }
        vf vfVar = new vf(this.f68601e, b().b2());
        this.f68597a = vfVar;
        j3 j3Var2 = this.f68599c;
        if (j3Var2 == null || (recyclerView = j3Var2.f66224b) == null) {
            return;
        }
        recyclerView.setAdapter(vfVar);
        recyclerView.setItemAnimator(null);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 1, false));
        recyclerView.addItemDecoration(new r7(recyclerView, false, new c(recyclerView), 2, null));
        bd.a(recyclerView);
        recyclerView.setHasFixedSize(true);
    }

    private final InternalPurpose c() {
        if (Build.VERSION.SDK_INT < 33) {
            Parcelable parcelable = requireArguments().getParcelable("purpose");
            Intrinsics.checkNotNull(parcelable);
            return (InternalPurpose) parcelable;
        }
        Object parcelable2 = requireArguments().getParcelable("purpose", InternalPurpose.class);
        Intrinsics.checkNotNull(parcelable2);
        Intrinsics.checkNotNull(parcelable2);
        return (InternalPurpose) parcelable2;
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        j3 j3Var = this.f68599c;
        if (j3Var == null || (recyclerView = j3Var.f66224b) == null) {
            return;
        }
        if (!Intrinsics.areEqual(this.f68600d, Boolean.TRUE)) {
            recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.ms
                @Override // java.lang.Runnable
                public final void run() {
                    zf.a(recyclerView, this);
                }
            }, 100L);
        } else {
            this.f68600d = Boolean.FALSE;
            bd.a(recyclerView, null, new e(recyclerView), 1, null);
        }
    }

    @NotNull
    public final mh b() {
        mh mhVar = this.f68598b;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, zf this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        vf vfVar = adapter instanceof vf ? (vf) adapter : null;
        if (vfVar != null) {
            vfVar.a(this$0.b().K1());
        }
    }
}
