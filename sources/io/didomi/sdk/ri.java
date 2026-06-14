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
public final class ri extends Fragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f67540c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ik f67541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private q3 f67542b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final ri a(@NotNull String dataCategoryId) {
            Intrinsics.checkNotNullParameter(dataCategoryId, "dataCategoryId");
            ri riVar = new ri();
            Bundle bundle = new Bundle();
            bundle.putString("data_category", dataCategoryId);
            riVar.setArguments(bundle);
            return riVar;
        }

        private a() {
        }
    }

    @NotNull
    public final ik a() {
        ik ikVar = this.f67541a;
        if (ikVar != null) {
            return ikVar;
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
        q3 q3VarA = q3.a(inflater, viewGroup, false);
        this.f67542b = q3VarA;
        ConstraintLayout root = q3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f67542b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        TextView textView;
        super.onResume();
        q3 q3Var = this.f67542b;
        if (q3Var == null || (textView = q3Var.f67337e) == null) {
            return;
        }
        km.a(textView, (oc.l) null, 1, (Object) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f67541a == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("data_category")) == null) {
            throw new IllegalArgumentException("Missing data_category parameter");
        }
        a().b(string);
        q3 q3Var = this.f67542b;
        if (q3Var != null) {
            q3Var.f67337e.setText(a().v0());
            q3Var.f67336d.setText(a().k0());
            q3Var.f67335c.setText(a().u0());
        }
    }
}
