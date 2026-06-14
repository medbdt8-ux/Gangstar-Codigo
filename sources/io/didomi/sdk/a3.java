package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.purpose.mobile.PurposesFooterView;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class a3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f65181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f65182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HeaderView f65183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f65184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PurposesFooterView f65185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f65186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f65187g;

    private a3(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull HeaderView headerView, @NonNull RecyclerView recyclerView, @NonNull PurposesFooterView purposesFooterView, @NonNull TextView textView, @NonNull View view) {
        this.f65181a = constraintLayout;
        this.f65182b = appCompatImageButton;
        this.f65183c = headerView;
        this.f65184d = recyclerView;
        this.f65185e = purposesFooterView;
        this.f65186f = textView;
        this.f65187g = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f65181a;
    }

    @NonNull
    public static a3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_purposes, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static a3 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.button_purposes_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null) {
            i10 = R.id.header_purposes;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
            if (headerView != null) {
                i10 = R.id.list_purposes;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i10);
                if (recyclerView != null) {
                    i10 = R.id.save_purposes;
                    PurposesFooterView purposesFooterView = (PurposesFooterView) ViewBindings.findChildViewById(view, i10);
                    if (purposesFooterView != null) {
                        i10 = R.id.text_purposes_scroll_indicator;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                        if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_purposes_bottom_divider))) != null) {
                            return new a3((ConstraintLayout) view, appCompatImageButton, headerView, recyclerView, purposesFooterView, textView, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
