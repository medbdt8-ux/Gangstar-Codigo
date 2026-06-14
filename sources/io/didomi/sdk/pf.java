package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.ch;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.pf;
import io.didomi.sdk.view.ctv.CenterLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class pf extends Fragment implements tk {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f67248f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final b f67249a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public mh f67250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private h3 f67251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private em f67252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Boolean f67253e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements ch.a {
        b() {
        }

        @Override // io.didomi.sdk.ch.a
        public void a(@NotNull em listType) {
            Intrinsics.checkNotNullParameter(listType, "listType");
            pf.this.a(listType);
        }

        @Override // io.didomi.sdk.ch.a
        public void a(final int i10) {
            FragmentActivity activity = pf.this.getActivity();
            if (activity != null) {
                final pf pfVar = pf.this;
                activity.runOnUiThread(new Runnable() { // from class: io.didomi.sdk.jq
                    @Override // java.lang.Runnable
                    public final void run() {
                        pf.b.a(pfVar, i10);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(pf this$0, int i10) {
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            h3 h3Var = this$0.f67251c;
            if (h3Var == null || (recyclerView = h3Var.f65951b) == null) {
                return;
            }
            recyclerView.smoothScrollToPosition(i10);
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f67255a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView recyclerView) {
            super(1);
            this.f67255a = recyclerView;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean a(int r2) {
            /*
                r1 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r1.f67255a
                androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                if (r0 == 0) goto L10
                int r2 = r0.getItemViewType(r2)
                r0 = 1
                if (r2 != r0) goto L10
                goto L11
            L10:
                r0 = 0
            L11:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.pf.c.a(int):java.lang.Boolean");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    static final class d extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f67256a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RecyclerView recyclerView) {
            super(1);
            this.f67256a = recyclerView;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
        @org.jetbrains.annotations.NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean a(int r3) {
            /*
                r2 = this;
                androidx.recyclerview.widget.RecyclerView r0 = r2.f67256a
                androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                boolean r1 = r0 instanceof io.didomi.sdk.ch
                if (r1 == 0) goto Ld
                io.didomi.sdk.ch r0 = (io.didomi.sdk.ch) r0
                goto Le
            Ld:
                r0 = 0
            Le:
                if (r0 == 0) goto L18
                int r3 = r0.getItemViewType(r3)
                r0 = 1
                if (r3 != r0) goto L18
                goto L19
            L18:
                r0 = 0
            L19:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.pf.d.a(int):java.lang.Boolean");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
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
            java.lang.Boolean r2 = r1.f67253e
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
            r1.f67253e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.pf.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        h3 h3VarA = h3.a(inflater, viewGroup, false);
        this.f67251c = h3VarA;
        FrameLayout root = h3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        h3 h3Var = this.f67251c;
        if (h3Var != null && (recyclerView = h3Var.f65951b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
            recyclerView.setOnKeyListener(null);
        }
        this.f67251c = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        h3 h3Var;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67250b == null || (h3Var = this.f67251c) == null || (recyclerView = h3Var.f65951b) == null) {
            return;
        }
        recyclerView.setAdapter(new ch(this.f67249a, b().D1()));
        recyclerView.setItemAnimator(null);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new CenterLayoutManager(context, 1, false));
        recyclerView.addItemDecoration(new r7(recyclerView, false, new c(recyclerView), 2, null));
        bd.a(recyclerView);
        recyclerView.setHasFixedSize(true);
    }

    @NotNull
    public final mh b() {
        mh mhVar = this.f67250b;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @Override // io.didomi.sdk.tk
    public void a() {
        final RecyclerView recyclerView;
        h3 h3Var = this.f67251c;
        if (h3Var == null || (recyclerView = h3Var.f65951b) == null) {
            return;
        }
        if (Intrinsics.areEqual(this.f67253e, Boolean.TRUE)) {
            this.f67253e = Boolean.FALSE;
            bd.a(recyclerView, null, new d(recyclerView), 1, null);
        } else {
            recyclerView.postDelayed(new Runnable() { // from class: io.didomi.sdk.iq
                @Override // java.lang.Runnable
                public final void run() {
                    pf.a(recyclerView, this);
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(RecyclerView this_apply, pf this$0) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = this_apply.getAdapter();
        ch chVar = adapter instanceof ch ? (ch) adapter : null;
        if (chVar != null) {
            chVar.a(this$0.f67252d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(em emVar) {
        InternalPurpose value = b().t0().getValue();
        if (value == null) {
            return;
        }
        this.f67252d = emVar;
        requireActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.didomi_enter_from_right, R.anim.didomi_fade_out, R.anim.didomi_fade_in, R.anim.didomi_exit_to_right_alpha).replace(R.id.container_ctv_preferences_secondary, ug.f68071c.a(value, emVar)).addToBackStack("io.didomi.dialog.TV_PURPOSE_VENDORS_FRAGMENT").commit();
    }
}
