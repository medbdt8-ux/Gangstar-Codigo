package io.didomi.sdk;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.hc;
import io.didomi.sdk.models.InternalPurpose;
import io.didomi.sdk.purpose.mobile.PurposesFooterView;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class mb extends r2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f66568f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g7 f66569b = new g7();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tc f66570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ok f66571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private y2 f66572e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager, @NotNull InternalPurpose purpose) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(purpose, "purpose");
            if (fragmentManager.findFragmentByTag("PurposeDetailFragment") != null) {
                Log.w$default("Fragment with tag 'PurposeDetailFragment' is already present", null, 2, null);
                return;
            }
            mb mbVar = new mb();
            Bundle bundle = new Bundle();
            bundle.putParcelable("purpose", purpose);
            mbVar.setArguments(bundle);
            mbVar.show(fragmentManager, "PurposeDetailFragment");
        }

        private a() {
        }
    }

    public static final class b implements DidomiToggle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InternalPurpose f66574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DidomiToggle f66575c;

        b(InternalPurpose internalPurpose, DidomiToggle didomiToggle) {
            this.f66574b = internalPurpose;
            this.f66575c = didomiToggle;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            mb.this.c().b(this.f66574b, state);
            mb.this.e();
            DidomiToggle this_apply = this.f66575c;
            Intrinsics.checkNotNullExpressionValue(this_apply, "$this_apply");
            km.b(this_apply, mb.this.c().u0());
        }
    }

    public static final class c implements DidomiToggle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InternalPurpose f66577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DidomiToggle f66578c;

        c(InternalPurpose internalPurpose, DidomiToggle didomiToggle) {
            this.f66577b = internalPurpose;
            this.f66578c = didomiToggle;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            mb.this.c().c(this.f66577b, state);
            DidomiToggle this_apply = this.f66578c;
            Intrinsics.checkNotNullExpressionValue(this_apply, "$this_apply");
            km.b(this_apply, mb.this.c().w0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(mb this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d();
        this$0.dismiss();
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
        d();
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        y2 y2VarA = y2.a(inflater, viewGroup, false);
        this.f66572e = y2VarA;
        ConstraintLayout root = y2VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f66569b.a();
        tc tcVarC = c();
        p9 p9VarA0 = tcVarC.a0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarA0.a(viewLifecycleOwner);
        tcVarC.t0().postValue(null);
        this.f66572e = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        ScrollView scrollView;
        super.onResume();
        y2 y2Var = this.f66572e;
        if (y2Var == null || (scrollView = y2Var.f68499e) == null) {
            return;
        }
        scrollView.scrollTo(0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(@org.jetbrains.annotations.NotNull android.view.View r13, @org.jetbrains.annotations.Nullable android.os.Bundle r14) {
        /*
            Method dump skipped, instruction units count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.mb.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private final void d() {
        c().d1();
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        y2 y2Var = this.f66572e;
        if (y2Var != null) {
            if (c().S0()) {
                View viewPurposeDetailBottomDivider = y2Var.f68503i;
                Intrinsics.checkNotNullExpressionValue(viewPurposeDetailBottomDivider, "viewPurposeDetailBottomDivider");
                viewPurposeDetailBottomDivider.setVisibility(8);
                PurposesFooterView savePurposeDetail = y2Var.f68498d;
                Intrinsics.checkNotNullExpressionValue(savePurposeDetail, "savePurposeDetail");
                savePurposeDetail.setVisibility(8);
                return;
            }
            View viewPurposeDetailBottomDivider2 = y2Var.f68503i;
            Intrinsics.checkNotNullExpressionValue(viewPurposeDetailBottomDivider2, "viewPurposeDetailBottomDivider");
            viewPurposeDetailBottomDivider2.setVisibility(0);
            PurposesFooterView purposesFooterView = y2Var.f68498d;
            Intrinsics.checkNotNull(purposesFooterView);
            purposesFooterView.setVisibility(0);
            if (c().R0()) {
                purposesFooterView.b();
            } else {
                purposesFooterView.a();
            }
        }
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f66571d;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final tc c() {
        tc tcVar = this.f66570c;
        if (tcVar != null) {
            return tcVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mb this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    private final void b(o6 o6Var, final InternalPurpose internalPurpose) {
        DidomiToggle.State state;
        DidomiToggle didomiToggle = o6Var.f67020c;
        Intrinsics.checkNotNull(didomiToggle);
        km.a(didomiToggle, c().w0());
        didomiToggle.setHasMiddleState(false);
        if (c().o(internalPurpose)) {
            state = DidomiToggle.State.ENABLED;
        } else {
            state = DidomiToggle.State.DISABLED;
        }
        didomiToggle.setState(state);
        didomiToggle.setCallback(new c(internalPurpose, didomiToggle));
        TextView textView = o6Var.f67021d;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, a().i().c());
        textView.setText(c().Z());
        Pair<String, io.didomi.sdk.a> pairL = c().l(internalPurpose);
        if (pairL != null) {
            AppCompatButton appCompatButton = o6Var.f67019b;
            Intrinsics.checkNotNull(appCompatButton);
            km.a(appCompatButton, pairL.getSecond());
            nk.a(appCompatButton, a().i().s());
            appCompatButton.setText(pairL.getFirst());
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ip
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mb.b(this.f66212a, internalPurpose, view);
                }
            });
            appCompatButton.setVisibility(0);
        }
        ConstraintLayout root = o6Var.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        View viewPurposeChoiceDivider = o6Var.f67022e;
        Intrinsics.checkNotNullExpressionValue(viewPurposeChoiceDivider, "viewPurposeChoiceDivider");
        lm.a(viewPurposeChoiceDivider, a(), true);
    }

    private final void a(o6 o6Var, final InternalPurpose internalPurpose) {
        DidomiToggle didomiToggle = o6Var.f67020c;
        Intrinsics.checkNotNull(didomiToggle);
        km.a(didomiToggle, c().u0());
        DidomiToggle.State value = c().v0().getValue();
        if (value == null) {
            value = DidomiToggle.State.UNKNOWN;
        } else {
            Intrinsics.checkNotNull(value);
        }
        didomiToggle.setState(value);
        didomiToggle.setCallback(new b(internalPurpose, didomiToggle));
        TextView textView = o6Var.f67021d;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, a().i().c());
        textView.setText(c().H());
        Pair<String, io.didomi.sdk.a> pairK = c().k(internalPurpose);
        if (pairK != null) {
            AppCompatButton appCompatButton = o6Var.f67019b;
            Intrinsics.checkNotNull(appCompatButton);
            km.a(appCompatButton, pairK.getSecond());
            nk.a(appCompatButton, a().i().s());
            appCompatButton.setText(pairK.getFirst());
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.jp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mb.a(this.f66285a, internalPurpose, view);
                }
            });
            appCompatButton.setVisibility(0);
        }
        ConstraintLayout root = o6Var.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        View viewPurposeChoiceDivider = o6Var.f67022e;
        Intrinsics.checkNotNullExpressionValue(viewPurposeChoiceDivider, "viewPurposeChoiceDivider");
        lm.a(viewPurposeChoiceDivider, a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mb this$0, InternalPurpose purpose, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(purpose, "$purpose");
        hc.a aVar = hc.f65975g;
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        aVar.a(parentFragmentManager, purpose, em.f65651c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(mb this$0, InternalPurpose purpose, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(purpose, "$purpose");
        hc.a aVar = hc.f65975g;
        FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        aVar.a(parentFragmentManager, purpose, em.f65652d);
    }
}
