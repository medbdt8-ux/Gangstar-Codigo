package io.didomi.sdk;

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
public abstract class oh extends Fragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f67103b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private m3 f67104a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    @Nullable
    protected final m3 a() {
        return this.f67104a;
    }

    public abstract boolean b();

    public abstract void c();

    public abstract void d();

    public abstract void e();

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        m3 m3VarA = m3.a(inflater, viewGroup, false);
        this.f67104a = m3VarA;
        ConstraintLayout root = m3VarA.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f67104a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        TextView textView;
        super.onResume();
        m3 m3Var = this.f67104a;
        if (m3Var == null || (textView = m3Var.f66548e) == null) {
            return;
        }
        km.a(textView, (oc.l) null, 1, (Object) null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!b()) {
            Log.w$default("Didomi SDK is not correctly initialized, QR code cannot be displayed", null, 2, null);
            return;
        }
        e();
        d();
        c();
    }
}
