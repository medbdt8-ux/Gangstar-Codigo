package io.didomi.sdk.notice.ctv;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.Log;
import io.didomi.sdk.R;
import io.didomi.sdk.a1;
import io.didomi.sdk.ba;
import io.didomi.sdk.bf;
import io.didomi.sdk.e3;
import io.didomi.sdk.g7;
import io.didomi.sdk.h1;
import io.didomi.sdk.he;
import io.didomi.sdk.k8;
import io.didomi.sdk.ke;
import io.didomi.sdk.km;
import io.didomi.sdk.p9;
import io.didomi.sdk.s2;
import io.didomi.sdk.uk;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends DialogFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final b f66972k = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bf f66973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public uk f66974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ba f66975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private e3 f66976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final g7 f66977e = new g7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f66978f = new View.OnClickListener() { // from class: io.didomi.sdk.notice.ctv.j
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.a(this.f67000a, view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f66979g = new View.OnClickListener() { // from class: io.didomi.sdk.notice.ctv.k
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.b(this.f67001a, view);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f66980h = new View.OnClickListener() { // from class: io.didomi.sdk.notice.ctv.l
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.c(this.f67002a, view);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f66981i = new View.OnClickListener() { // from class: io.didomi.sdk.notice.ctv.m
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.e(this.f67003a, view);
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f66982j = new View.OnClickListener() { // from class: io.didomi.sdk.notice.ctv.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.d(this.f66995a, view);
        }
    };

    /* JADX INFO: renamed from: io.didomi.sdk.notice.ctv.a$a, reason: collision with other inner class name */
    public interface InterfaceC0918a {
        void a();

        void e();
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.notice.ctv.TVConsentNoticeFragment$onViewCreated$3", f = "TVConsentNoticeFragment.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f66983a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AccessibilityManager f66985c;

        /* JADX INFO: renamed from: io.didomi.sdk.notice.ctv.a$c$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.notice.ctv.TVConsentNoticeFragment$onViewCreated$3$1", f = "TVConsentNoticeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0919a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f66986a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f66987b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AccessibilityManager f66988c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f66989d;

            /* JADX INFO: renamed from: io.didomi.sdk.notice.ctv.a$c$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "io.didomi.sdk.notice.ctv.TVConsentNoticeFragment$onViewCreated$3$1$1", f = "TVConsentNoticeFragment.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
            static final class C0920a extends SuspendLambda implements p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f66990a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ AccessibilityManager f66991b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f66992c;

                /* JADX INFO: renamed from: io.didomi.sdk.notice.ctv.a$c$a$a$a, reason: collision with other inner class name */
                /* synthetic */ class C0921a implements kotlinx.coroutines.flow.f, kotlin.jvm.internal.m {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ a f66993a;

                    C0921a(a aVar) {
                        this.f66993a = aVar;
                    }

                    @Nullable
                    public final Object a(boolean z10, @NotNull jc.c<? super kotlin.m> cVar) {
                        Object objB = C0920a.b(this.f66993a, z10, cVar);
                        return objB == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objB : kotlin.m.f77947a;
                    }

                    @Override // kotlinx.coroutines.flow.f
                    public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                        return a(((Boolean) obj).booleanValue(), cVar);
                    }

                    public final boolean equals(@Nullable Object obj) {
                        if ((obj instanceof kotlinx.coroutines.flow.f) && (obj instanceof kotlin.jvm.internal.m)) {
                            return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.m) obj).getFunctionDelegate());
                        }
                        return false;
                    }

                    @Override // kotlin.jvm.internal.m
                    @NotNull
                    public final kotlin.d getFunctionDelegate() {
                        return new AdaptedFunctionReference(2, this.f66993a, a.class, "handleTouchExplorationStateChange", "handleTouchExplorationStateChange(Z)V", 4);
                    }

                    public final int hashCode() {
                        return getFunctionDelegate().hashCode();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0920a(AccessibilityManager accessibilityManager, a aVar, jc.c<? super C0920a> cVar) {
                    super(2, cVar);
                    this.f66991b = accessibilityManager;
                    this.f66992c = aVar;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final /* synthetic */ Object b(a aVar, boolean z10, jc.c cVar) {
                    aVar.a(z10);
                    return kotlin.m.f77947a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                    return new C0920a(this.f66991b, this.f66992c, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    int i10 = this.f66990a;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.flow.e eVarA = io.didomi.sdk.c.a(this.f66991b);
                        C0921a c0921a = new C0921a(this.f66992c);
                        this.f66990a = 1;
                        if (eVarA.collect(c0921a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return kotlin.m.f77947a;
                }

                @Override // oc.p
                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                    return ((C0920a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0919a(AccessibilityManager accessibilityManager, a aVar, jc.c<? super C0919a> cVar) {
                super(2, cVar);
                this.f66988c = accessibilityManager;
                this.f66989d = aVar;
            }

            @Override // oc.p
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
                return ((C0919a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                C0919a c0919a = new C0919a(this.f66988c, this.f66989d, cVar);
                c0919a.f66987b = obj;
                return c0919a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f66986a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt__Builders_commonKt.launch$default((s) this.f66987b, null, null, new C0920a(this.f66988c, this.f66989d, null), 3, null);
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AccessibilityManager accessibilityManager, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f66985c = accessibilityManager;
        }

        @Override // oc.p
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return a.this.new c(this.f66985c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f66983a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleOwner viewLifecycleOwner = a.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                Lifecycle.State state = Lifecycle.State.STARTED;
                C0919a c0919a = new C0919a(this.f66985c, a.this, null);
                this.f66983a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, c0919a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a().E();
        this$0.b().a(this$0.getActivity(), ke.f66331a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(a this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a().Q();
        KeyEventDispatcher.Component activity = this$0.getActivity();
        InterfaceC0918a interfaceC0918a = activity instanceof InterfaceC0918a ? (InterfaceC0918a) activity : null;
        if (interfaceC0918a != null) {
            interfaceC0918a.a();
        }
    }

    @NotNull
    public final uk c() {
        uk ukVar = this.f66974b;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        KeyEventDispatcher.Component activity = getActivity();
        InterfaceC0918a interfaceC0918a = activity instanceof InterfaceC0918a ? (InterfaceC0918a) activity : null;
        if (interfaceC0918a != null) {
            interfaceC0918a.e();
        }
        if (this.f66973a != null) {
            a().P();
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
    }

    @Override // androidx.fragment.app.DialogFragment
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
        e3 e3VarA = e3.a(inflater, viewGroup, false);
        this.f66976d = e3VarA;
        ConstraintLayout root = e3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f66977e.a();
        if (this.f66973a != null) {
            p9 p9VarM = a().m();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            p9VarM.a(viewLifecycleOwner);
        }
        this.f66976d = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f66973a == null) {
            Log.w$default("Didomi SDK is not correctly initialized, notice cannot be displayed", null, 2, null);
            dismiss();
            return;
        }
        i();
        f();
        e();
        g();
        h();
        a1.b bVarP = a().p();
        b(bVarP.a());
        a(bVarP.b());
        e3 e3Var = this.f66976d;
        if (e3Var != null) {
            e3Var.f65608j.setVisibility((a().N() || a().M()) ? 0 : 8);
            ImageView imageCtvNoticeLogo = e3Var.f65605g;
            Intrinsics.checkNotNullExpressionValue(imageCtvNoticeLogo, "imageCtvNoticeLogo");
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            k8.a(imageCtvNoticeLogo, viewLifecycleOwner, a().m());
        }
        this.f66977e.a(this, c());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        AccessibilityManager accessibilityManagerA = h1.a(contextRequireContext);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new c(accessibilityManagerA, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a().D();
        ba.a(this$0.b(), this$0.getActivity(), null, 2, null);
    }

    private final void f() {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65601c) == null) {
            return;
        }
        if (!a().K()) {
            button.setVisibility(8);
            return;
        }
        km.a(button, a().a(false));
        button.setOnClickListener(this.f66979g);
        button.setText(a().b(false));
        button.setVisibility(0);
    }

    private final void g() {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65602d) == null) {
            return;
        }
        if (!a().L()) {
            button.setVisibility(8);
            return;
        }
        km.a(button, a().j());
        button.setOnClickListener(this.f66980h);
        button.setText(a().k());
        button.setVisibility(0);
    }

    private final void h() {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65604f) == null) {
            return;
        }
        if (!a().N()) {
            button.setVisibility(8);
            return;
        }
        km.a(button, a().H());
        button.setOnClickListener(this.f66981i);
        button.setText(a().s());
        button.setVisibility(0);
    }

    private final void i() {
        TextView textView;
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (textView = e3Var.f65607i) == null) {
            return;
        }
        if (a().O()) {
            textView.setVisibility(0);
            textView.setClickable(false);
            textView.setLongClickable(false);
            if (Build.VERSION.SDK_INT >= 26) {
                textView.setFocusedByDefault(true);
            }
            textView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.notice.ctv.f
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    a.a(view, z10);
                }
            });
            textView.setText(a().I());
            return;
        }
        textView.setVisibility(8);
        e3 e3Var2 = this.f66976d;
        if (e3Var2 == null || (button = e3Var2.f65600b) == null) {
            return;
        }
        button.setFocusable(true);
        button.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            button.setFocusedByDefault(true);
        }
    }

    @NotNull
    public final bf a() {
        bf bfVar = this.f66973a;
        if (bfVar != null) {
            return bfVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final ba b() {
        ba baVar = this.f66975c;
        if (baVar != null) {
            return baVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationManager");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(a this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a().B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(a this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a().C();
    }

    private final void e() {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65600b) == null) {
            return;
        }
        if (a().J()) {
            km.a(button, a().a());
            button.setOnClickListener(this.f66978f);
            button.setText(a().b());
            button.setVisibility(0);
            return;
        }
        button.setVisibility(8);
    }

    @Nullable
    public final Boolean d() {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65604f) == null) {
            return null;
        }
        return Boolean.valueOf(button.requestFocus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final boolean z10) {
        final e3 e3Var = this.f66976d;
        if (e3Var != null) {
            if (a().O()) {
                e3Var.f65607i.setEnabled(true);
                e3Var.f65607i.setFocusable(true);
                TextView textCtvNoticeSelect = e3Var.f65607i;
                Intrinsics.checkNotNullExpressionValue(textCtvNoticeSelect, "textCtvNoticeSelect");
                textCtvNoticeSelect.setVisibility(0);
                e3Var.f65607i.post(new Runnable() { // from class: io.didomi.sdk.notice.ctv.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.a(z10, e3Var);
                    }
                });
                return;
            }
            if (z10) {
                TextView textCtvNoticeSelect2 = e3Var.f65607i;
                Intrinsics.checkNotNullExpressionValue(textCtvNoticeSelect2, "textCtvNoticeSelect");
                textCtvNoticeSelect2.setVisibility(8);
                ConstraintLayout root = e3Var.getRoot();
                final ConstraintLayout root2 = e3Var.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                root.post(new Runnable() { // from class: io.didomi.sdk.notice.ctv.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        root2.requestFocus();
                    }
                });
                return;
            }
            TextView textCtvNoticeSelect3 = e3Var.f65607i;
            Intrinsics.checkNotNullExpressionValue(textCtvNoticeSelect3, "textCtvNoticeSelect");
            textCtvNoticeSelect3.setVisibility(8);
            final Button buttonCtvNoticeAgree = e3Var.f65600b;
            Intrinsics.checkNotNullExpressionValue(buttonCtvNoticeAgree, "buttonCtvNoticeAgree");
            buttonCtvNoticeAgree.post(new Runnable() { // from class: io.didomi.sdk.notice.ctv.i
                @Override // java.lang.Runnable
                public final void run() {
                    buttonCtvNoticeAgree.requestFocus();
                }
            });
        }
    }

    private final void b(String str) {
        TextView textView;
        String strA = he.a(kotlin.text.j.trim(he.n(str)).toString());
        e3 e3Var = this.f66976d;
        if (e3Var != null && (textView = e3Var.f65606h) != null) {
            textView.setMaxHeight(textView.getResources().getDisplayMetrics().heightPixels - ((int) (300 * textView.getResources().getDisplayMetrics().density)));
            textView.setText(strA);
            TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, 3, 14, 1, 2);
        }
        e3 e3Var2 = this.f66976d;
        TextView textView2 = e3Var2 != null ? e3Var2.f65607i : null;
        if (textView2 == null) {
            return;
        }
        textView2.setContentDescription(strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(boolean z10, e3 this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (z10) {
            TextView textCtvNoticeSelect = this_apply.f65607i;
            Intrinsics.checkNotNullExpressionValue(textCtvNoticeSelect, "textCtvNoticeSelect");
            km.a(textCtvNoticeSelect, (oc.l) null, 1, (Object) null);
            return;
        }
        this_apply.f65607i.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View view, boolean z10) {
        if (z10) {
            return;
        }
        view.setEnabled(false);
        view.setFocusable(false);
        view.setImportantForAccessibility(2);
    }

    private final void a(String str) {
        Button button;
        e3 e3Var = this.f66976d;
        if (e3Var == null || (button = e3Var.f65603e) == null) {
            return;
        }
        if (a().M()) {
            km.a(button, str, a().n(), null, false, null, 0, null, null, 252, null);
            button.setOnClickListener(this.f66982j);
            button.setText(str);
            button.setVisibility(0);
            return;
        }
        button.setVisibility(8);
    }
}
