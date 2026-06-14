package io.didomi.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ph extends Fragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f67258c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public rh f67259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private n3 f67260b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ph a() {
            return new ph();
        }

        private a() {
        }
    }

    @NotNull
    public final rh a() {
        rh rhVar = this.f67259a;
        if (rhVar != null) {
            return rhVar;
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
        n3 n3VarA = n3.a(inflater, viewGroup, false);
        this.f67260b = n3VarA;
        ConstraintLayout root = n3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f67260b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        TextView textView;
        super.onResume();
        n3 n3Var = this.f67260b;
        if (n3Var == null || (textView = n3Var.f66895e) == null) {
            return;
        }
        km.a(textView, (oc.l) null, 1, (Object) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        n3 n3Var;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67259a == null || (n3Var = this.f67260b) == null) {
            return;
        }
        n3Var.f66895e.setText(a().h());
        n3Var.f66893c.setText(a().c());
        n3Var.f66894d.setText(a().i());
    }
}
