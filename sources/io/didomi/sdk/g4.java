package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes10.dex */
public final class g4 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f65826a;

    private g4(@NonNull View view) {
        this.f65826a = view;
    }

    @NonNull
    public static g4 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_holder_tv_footer, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.f65826a;
    }

    @NonNull
    public static g4 a(@NonNull View view) {
        if (view != null) {
            return new g4(view);
        }
        throw new NullPointerException("rootView");
    }
}
