package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.models.InternalPurpose;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ug extends Fragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f68071c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f68072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private k3 f68073b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ug a(@NotNull InternalPurpose purpose, @NotNull em listType) {
            Intrinsics.checkNotNullParameter(purpose, "purpose");
            Intrinsics.checkNotNullParameter(listType, "listType");
            ug ugVar = new ug();
            Bundle bundle = new Bundle();
            bundle.putParcelable("purpose", purpose);
            bundle.putInt("info_type", listType.ordinal());
            ugVar.setArguments(bundle);
            return ugVar;
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f68074a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView recyclerView) {
            super(1);
            this.f68074a = recyclerView;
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
                androidx.recyclerview.widget.RecyclerView r0 = r1.f68074a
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
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.ug.b.a(int):java.lang.Boolean");
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    @NotNull
    public final ah a() {
        ah ahVar = this.f68072a;
        if (ahVar != null) {
            return ahVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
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

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        k3 k3VarA = k3.a(inflater, viewGroup, false);
        this.f68073b = k3VarA;
        FrameLayout root = k3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        k3 k3Var = this.f68073b;
        if (k3Var != null && (recyclerView = k3Var.f66295b) != null) {
            recyclerView.setAdapter(null);
            recyclerView.setLayoutManager(null);
            recyclerView.setOnKeyListener(null);
        }
        this.f68073b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(@org.jetbrains.annotations.NotNull android.view.View r10, @org.jetbrains.annotations.Nullable android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onViewCreated(r10, r11)
            io.didomi.sdk.ah r10 = r9.f68072a
            if (r10 != 0) goto Le
            goto Lb0
        Le:
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 33
            java.lang.String r0 = "purpose"
            r1 = 0
            if (r10 < r11) goto L26
            android.os.Bundle r10 = r9.getArguments()
            if (r10 == 0) goto L33
            java.lang.Class<io.didomi.sdk.models.InternalPurpose> r11 = io.didomi.sdk.models.InternalPurpose.class
            java.lang.Object r10 = io.didomi.sdk.vn.a(r10, r0, r11)
            io.didomi.sdk.models.InternalPurpose r10 = (io.didomi.sdk.models.InternalPurpose) r10
            goto L34
        L26:
            android.os.Bundle r10 = r9.getArguments()
            if (r10 == 0) goto L33
            android.os.Parcelable r10 = r10.getParcelable(r0)
            io.didomi.sdk.models.InternalPurpose r10 = (io.didomi.sdk.models.InternalPurpose) r10
            goto L34
        L33:
            r10 = r1
        L34:
            android.os.Bundle r11 = r9.getArguments()
            if (r11 == 0) goto L55
            java.lang.String r0 = "info_type"
            int r11 = r11.getInt(r0)
            kc.a r0 = io.didomi.sdk.em.b()
            int r0 = r0.size()
            if (r11 >= r0) goto L55
            kc.a r0 = io.didomi.sdk.em.b()
            java.lang.Object r11 = r0.get(r11)
            io.didomi.sdk.em r11 = (io.didomi.sdk.em) r11
            goto L56
        L55:
            r11 = r1
        L56:
            if (r10 == 0) goto Lb1
            if (r11 == 0) goto Lb1
            io.didomi.sdk.ah r0 = r9.a()
            r0.a(r10, r11)
            io.didomi.sdk.k3 r10 = r9.f68073b
            if (r10 == 0) goto Lb0
            androidx.recyclerview.widget.RecyclerView r10 = r10.f66295b
            if (r10 == 0) goto Lb0
            io.didomi.sdk.rg r11 = new io.didomi.sdk.rg
            io.didomi.sdk.ah r0 = r9.a()
            android.content.Context r2 = r10.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.util.List r0 = r0.b(r2)
            r11.<init>(r0)
            r10.setAdapter(r11)
            r10.setItemAnimator(r1)
            androidx.recyclerview.widget.LinearLayoutManager r11 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r0 = r10.getContext()
            r1 = 0
            r8 = 1
            r11.<init>(r0, r8, r1)
            r10.setLayoutManager(r11)
            io.didomi.sdk.r7 r11 = new io.didomi.sdk.r7
            io.didomi.sdk.ug$b r5 = new io.didomi.sdk.ug$b
            r5.<init>(r10)
            r6 = 2
            r7 = 0
            r4 = 0
            r2 = r11
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r10.addItemDecoration(r11)
            r10.setHasFixedSize(r8)
            io.didomi.sdk.dr r11 = new io.didomi.sdk.dr
            r11.<init>()
            r10.setOnKeyListener(r11)
        Lb0:
            return
        Lb1:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Missing purpose or info_type parameter"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.ug.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(RecyclerView this_apply, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        int dimensionPixelSize = this_apply.getResources().getDimensionPixelSize(R.dimen.didomi_tv_preferences_delta_scroll);
        if (keyEvent.getAction() != 1) {
            return false;
        }
        if (i10 == 19) {
            this_apply.smoothScrollBy(0, -dimensionPixelSize);
            return true;
        }
        if (i10 != 20) {
            return false;
        }
        this_apply.smoothScrollBy(0, dimensionPixelSize);
        return true;
    }
}
