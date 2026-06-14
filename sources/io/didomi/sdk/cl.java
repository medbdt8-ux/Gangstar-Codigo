package io.didomi.sdk;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import io.didomi.sdk.view.mobile.HeaderView;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class cl extends r2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f65470f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private u3 f65471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Timer f65472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public fl f65473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ok f65474e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final void a(@NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            if (fragmentManager.findFragmentByTag("UserInfoFragment") == null) {
                new cl().show(fragmentManager, "UserInfoFragment");
            } else {
                Log.w$default("Fragment with tag 'UserInfoFragment' is already present", null, 2, null);
            }
        }

        private a() {
        }
    }

    public static final class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            cl.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(cl this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.c();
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
        u3 u3VarA = u3.a(inflater, viewGroup, false);
        this.f65471b = u3VarA;
        ConstraintLayout root = u3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        p9 p9VarG = d().g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p9VarG.a(viewLifecycleOwner);
        this.f65471b = null;
        Timer timer = this.f65472c;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // io.didomi.sdk.r2, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        u3 u3Var = this.f65471b;
        if (u3Var != null) {
            HeaderView userInfoHeader = u3Var.f67956g;
            Intrinsics.checkNotNullExpressionValue(userInfoHeader, "userInfoHeader");
            p9 p9VarG = d().g();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            HeaderView.a(userInfoHeader, p9VarG, viewLifecycleOwner, d().j(), null, 8, null);
            AppCompatImageButton appCompatImageButton = u3Var.f67951b;
            Intrinsics.checkNotNull(appCompatImageButton);
            km.a(appCompatImageButton, d().a());
            l8.a(appCompatImageButton, a().j());
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.in
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    cl.a(this.f66209a, view2);
                }
            });
            TextView textView = u3Var.f67958i;
            Intrinsics.checkNotNull(textView);
            nk.a(textView, a().i().n());
            textView.setText(d().d());
            LinearLayout linearLayout = u3Var.f67952c;
            for (el elVar : d().b()) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                hl hlVar = new hl(context, null, 0, 6, null);
                hlVar.a(elVar, a().i().d());
                linearLayout.addView(hlVar);
            }
            FrameLayout frameLayout = u3Var.f67953d;
            Intrinsics.checkNotNull(frameLayout);
            h7.a(frameLayout, a().r());
            AppCompatImageButton appCompatImageButton2 = u3Var.f67954e;
            Intrinsics.checkNotNull(appCompatImageButton2);
            km.a(appCompatImageButton2, d().q());
            l8.a(appCompatImageButton2, a().j());
            appCompatImageButton2.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.jn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    cl.b(this.f66283a, view2);
                }
            });
            TextView textView2 = u3Var.f67955f;
            Intrinsics.checkNotNull(textView2);
            nk.a(textView2, a().i().c());
            textView2.setText(d().e());
            textView2.setVisibility(4);
        }
    }

    private final void c() {
        u3 u3Var = this.f65471b;
        if (u3Var != null) {
            AppCompatImageButton userInfoCopiedImage = u3Var.f67954e;
            Intrinsics.checkNotNullExpressionValue(userInfoCopiedImage, "userInfoCopiedImage");
            lm.a(userInfoCopiedImage, 50L, 4, null, 4, null);
            final TextView textView = u3Var.f67955f;
            Intrinsics.checkNotNull(textView);
            lm.a(textView, 50L, (oc.a) null, 2, (Object) null);
            textView.post(new Runnable() { // from class: io.didomi.sdk.ln
                @Override // java.lang.Runnable
                public final void run() {
                    cl.a(textView);
                }
            });
        }
        ClipboardManager clipboardManager = (ClipboardManager) ContextCompat.getSystemService(requireContext(), ClipboardManager.class);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(d().d(), d().c()));
        }
        Timer timer = this.f65472c;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        timer2.schedule(new b(), 2000L);
        this.f65472c = timer2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        final u3 u3Var = this.f65471b;
        if (u3Var != null) {
            requireActivity().runOnUiThread(new Runnable() { // from class: io.didomi.sdk.mn
                @Override // java.lang.Runnable
                public final void run() {
                    cl.a(u3Var);
                }
            });
        }
    }

    @Override // io.didomi.sdk.r2
    @NotNull
    public ok a() {
        ok okVar = this.f65474e;
        if (okVar != null) {
            return okVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeProvider");
        return null;
    }

    @NotNull
    public final fl d() {
        fl flVar = this.f65473d;
        if (flVar != null) {
            return flVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(cl this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TextView this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(u3 this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        TextView userInfoCopiedText = this_apply.f67955f;
        Intrinsics.checkNotNullExpressionValue(userInfoCopiedText, "userInfoCopiedText");
        lm.a(userInfoCopiedText, 50L, 4, null, 4, null);
        final AppCompatImageButton appCompatImageButton = this_apply.f67954e;
        Intrinsics.checkNotNull(appCompatImageButton);
        lm.a(appCompatImageButton, 50L, (oc.a) null, 2, (Object) null);
        appCompatImageButton.post(new Runnable() { // from class: io.didomi.sdk.kn
            @Override // java.lang.Runnable
            public final void run() {
                cl.a(appCompatImageButton);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(AppCompatImageButton this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }
}
