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
public final class j3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final KeyInterceptFrameLayout f66223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f66224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final KeyInterceptFrameLayout f66225c;

    private j3(@NonNull KeyInterceptFrameLayout keyInterceptFrameLayout, @NonNull RecyclerView recyclerView, @NonNull KeyInterceptFrameLayout keyInterceptFrameLayout2) {
        this.f66223a = keyInterceptFrameLayout;
        this.f66224b = recyclerView;
        this.f66225c = keyInterceptFrameLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public KeyInterceptFrameLayout getRoot() {
        return this.f66223a;
    }

    @NonNull
    public static j3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_tv_purpose_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static j3 a(@NonNull View view) {
        int i10 = R.id.list_ctv_purpose_detail;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i10);
        if (recyclerView != null) {
            KeyInterceptFrameLayout keyInterceptFrameLayout = (KeyInterceptFrameLayout) view;
            return new j3(keyInterceptFrameLayout, recyclerView, keyInterceptFrameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
