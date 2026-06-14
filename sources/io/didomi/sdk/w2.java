package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.purpose.mobile.PurposesFooterView;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class w2 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f68287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f68288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HeaderView f68289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PurposesFooterView f68290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollView f68291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f68292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f68293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f68294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f68295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final p6 f68296j;

    private w2(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull HeaderView headerView, @NonNull PurposesFooterView purposesFooterView, @NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view, @NonNull p6 p6Var) {
        this.f68287a = constraintLayout;
        this.f68288b = appCompatImageButton;
        this.f68289c = headerView;
        this.f68290d = purposesFooterView;
        this.f68291e = scrollView;
        this.f68292f = textView;
        this.f68293g = textView2;
        this.f68294h = textView3;
        this.f68295i = view;
        this.f68296j = p6Var;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68287a;
    }

    @NonNull
    public static w2 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_data_processing_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static w2 a(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R.id.button_data_processing_detail_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null) {
            i10 = R.id.header_data_processing_detail;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
            if (headerView != null) {
                i10 = R.id.save_data_processing_detail;
                PurposesFooterView purposesFooterView = (PurposesFooterView) ViewBindings.findChildViewById(view, i10);
                if (purposesFooterView != null) {
                    i10 = R.id.scroll_data_processing_detail;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i10);
                    if (scrollView != null) {
                        i10 = R.id.text_data_processing_detail_description;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R.id.text_data_processing_detail_description_legal;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R.id.text_data_processing_detail_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i10);
                                if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_data_processing_detail_bottom_divider))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i10 = R.id.view_data_processing_detail_illustrations))) != null) {
                                    return new w2((ConstraintLayout) view, appCompatImageButton, headerView, purposesFooterView, scrollView, textView, textView2, textView3, viewFindChildViewById, p6.a(viewFindChildViewById2));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
