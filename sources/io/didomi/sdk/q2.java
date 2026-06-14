package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class q2 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f67328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f67329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f67330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final u6 f67331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f67332e;

    private q2(@NonNull ConstraintLayout constraintLayout, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull u6 u6Var, @NonNull View view) {
        this.f67328a = constraintLayout;
        this.f67329b = frameLayout;
        this.f67330c = frameLayout2;
        this.f67331d = u6Var;
        this.f67332e = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f67328a;
    }

    @NonNull
    public static q2 a(@NonNull LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    @NonNull
    public static q2 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_activity_tv_preferences_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static q2 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.container_ctv_preferences_primary;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i10);
        if (frameLayout != null) {
            i10 = R.id.container_ctv_preferences_secondary;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i10);
            if (frameLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.include_ctv_preferences_menu))) != null) {
                u6 u6VarA = u6.a(viewFindChildViewById);
                i10 = R.id.view_ctv_preferences_background;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i10);
                if (viewFindChildViewById2 != null) {
                    return new q2((ConstraintLayout) view, frameLayout, frameLayout2, u6VarA, viewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
