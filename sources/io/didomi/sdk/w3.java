package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class w3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f68297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f68298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final w6 f68299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final HeaderView f68300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f68301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f68302f;

    private w3(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull w6 w6Var, @NonNull HeaderView headerView, @NonNull RecyclerView recyclerView, @NonNull View view) {
        this.f68297a = constraintLayout;
        this.f68298b = appCompatImageButton;
        this.f68299c = w6Var;
        this.f68300d = headerView;
        this.f68301e = recyclerView;
        this.f68302f = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68297a;
    }

    @NonNull
    public static w3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_vendors, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static w3 a(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R.id.button_vendors_header_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.vendors_footer))) != null) {
            w6 w6VarA = w6.a(viewFindChildViewById);
            i10 = R.id.vendors_header;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
            if (headerView != null) {
                i10 = R.id.vendors_recycler_view;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i10);
                if (recyclerView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i10 = R.id.view_vendors_bottom_divider))) != null) {
                    return new w3((ConstraintLayout) view, appCompatImageButton, w6VarA, headerView, recyclerView, viewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
