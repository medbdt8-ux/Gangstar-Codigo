package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.activity.ComponentDialog;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class om extends r2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final a f67157j = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public tm f67158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public uk f67159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private qm f67160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final g7 f67161e = new g7();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67162f = kotlin.g.lazy(new c());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f67163g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final b f67164h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ok f67165i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("WebViewUIFragment") != null) {
                Log.w$default("Fragment with tag 'WebViewUIFragment' is already present", null, 2, null);
                return;
            }
            om omVar = new om();
            if (num != null) {
                int iIntValue = num.intValue();
                Bundle bundle = new Bundle();
                bundle.putInt("deeplink", iIntValue);
                omVar.setArguments(bundle);
            }
            omVar.show(fragmentManager, "WebViewUIFragment");
        }

        private a() {
        }

        public static /* synthetic */ void a(a aVar, FragmentManager fragmentManager, Integer num, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            aVar.a(fragmentManager, num);
        }
    }

    public static final class b extends OnBackPressedCallback {
        b() {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            om.this.d().e();
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d9 invoke() {
            return new d9(om.this.d());
        }
    }

    public om() {
        setCancelable(false);
    }

    private final d9 c() {
        return (d9) this.f67162f.getValue();
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f67165i;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @Override // io.didomi.sdk.r2
    public boolean b() {
        return this.f67163g;
    }

    @NotNull
    public final tm d() {
        tm tmVar = this.f67158b;
        if (tmVar != null) {
            return tmVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    @NotNull
    public final uk e() {
        uk ukVar = this.f67159c;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.Didomi_Theme_BottomSheetDialog_WebViewUI;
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        ComponentDialog componentDialog = dialogOnCreateDialog instanceof ComponentDialog ? (ComponentDialog) dialogOnCreateDialog : null;
        if (componentDialog != null) {
            componentDialog.getOnBackPressedDispatcher().addCallback(componentDialog, this.f67164h);
        }
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "also(...)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.didomi_fragment_webview_ui, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("deeplink")) {
            this.f67161e.a(this, e());
        } else {
            this.f67161e.b(this, e());
        }
        viewInflate.setBackgroundColor(0);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        qm qmVar;
        if (d().i()) {
            qm qmVar2 = this.f67160d;
            if (qmVar2 != null) {
                qmVar2.c();
            }
        } else if (getActivity() != null && (qmVar = this.f67160d) != null) {
            qmVar.b();
        }
        super.onDestroyView();
        this.f67160d = null;
        uk ukVarE = e();
        sm smVar = ukVarE instanceof sm ? (sm) ukVarE : null;
        if (smVar != null) {
            smVar.a((tm) null);
        }
        this.f67164h.remove();
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67159c == null) {
            Log.e$default("UI provider was not initialized when creating the WebViewUIFragment, closing the Didomi notice", null, 2, null);
            dismiss();
            return;
        }
        uk ukVarE = e();
        sm smVar = ukVarE instanceof sm ? (sm) ukVarE : null;
        if (smVar != null) {
            smVar.a(d());
        }
        WebView webView = (WebView) view.findViewById(R.id.didomi_webview);
        if (webView != null) {
            webView.setBackgroundColor(0);
            this.f67160d = new qm(webView, d());
        }
        qm qmVar = this.f67160d;
        if (qmVar != null) {
            d9 d9VarC = c();
            Bundle arguments = getArguments();
            qmVar.a(d9VarC, arguments != null ? Integer.valueOf(arguments.getInt("deeplink")) : null);
        }
    }
}
