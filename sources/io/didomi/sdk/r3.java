package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.view.ctv.KeyInterceptFrameLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class r3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final KeyInterceptFrameLayout f67474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f67475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final KeyInterceptFrameLayout f67476c;

    private r3(@NonNull KeyInterceptFrameLayout keyInterceptFrameLayout, @NonNull RecyclerView recyclerView, @NonNull KeyInterceptFrameLayout keyInterceptFrameLayout2) {
        this.f67474a = keyInterceptFrameLayout;
        this.f67475b = recyclerView;
        this.f67476c = keyInterceptFrameLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public KeyInterceptFrameLayout getRoot() {
        return this.f67474a;
    }

    @NonNull
    public static r3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_tv_vendor_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static r3 a(@NonNull View view) {
        int i10 = R.id.list_ctv_vendor_detail;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i10);
        if (recyclerView != null) {
            KeyInterceptFrameLayout keyInterceptFrameLayout = (KeyInterceptFrameLayout) view;
            return new r3(keyInterceptFrameLayout, recyclerView, keyInterceptFrameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
