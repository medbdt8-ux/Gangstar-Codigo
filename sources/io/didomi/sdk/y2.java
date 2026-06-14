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
public final class y2 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f68495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f68496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HeaderView f68497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PurposesFooterView f68498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollView f68499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f68500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f68501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f68502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f68503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final o6 f68504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final p6 f68505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final o6 f68506l;

    private y2(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull HeaderView headerView, @NonNull PurposesFooterView purposesFooterView, @NonNull ScrollView scrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view, @NonNull o6 o6Var, @NonNull p6 p6Var, @NonNull o6 o6Var2) {
        this.f68495a = constraintLayout;
        this.f68496b = appCompatImageButton;
        this.f68497c = headerView;
        this.f68498d = purposesFooterView;
        this.f68499e = scrollView;
        this.f68500f = textView;
        this.f68501g = textView2;
        this.f68502h = textView3;
        this.f68503i = view;
        this.f68504j = o6Var;
        this.f68505k = p6Var;
        this.f68506l = o6Var2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68495a;
    }

    @NonNull
    public static y2 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_purpose_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static y2 a(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i10 = R.id.button_purpose_detail_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null) {
            i10 = R.id.header_purpose_detail;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
            if (headerView != null) {
                i10 = R.id.save_purpose_detail;
                PurposesFooterView purposesFooterView = (PurposesFooterView) ViewBindings.findChildViewById(view, i10);
                if (purposesFooterView != null) {
                    i10 = R.id.scroll_purpose_detail;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i10);
                    if (scrollView != null) {
                        i10 = R.id.text_purpose_detail_description;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                        if (textView != null) {
                            i10 = R.id.text_purpose_detail_description_legal;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i10);
                            if (textView2 != null) {
                                i10 = R.id.text_purpose_detail_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i10);
                                if (textView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_purpose_detail_bottom_divider))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i10 = R.id.view_purpose_detail_consent))) != null) {
                                    o6 o6VarA = o6.a(viewFindChildViewById2);
                                    i10 = R.id.view_purpose_detail_illustrations;
                                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i10);
                                    if (viewFindChildViewById3 != null) {
                                        p6 p6VarA = p6.a(viewFindChildViewById3);
                                        i10 = R.id.view_purpose_detail_legitimate_interest;
                                        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i10);
                                        if (viewFindChildViewById4 != null) {
                                            return new y2((ConstraintLayout) view, appCompatImageButton, headerView, purposesFooterView, scrollView, textView, textView2, textView3, viewFindChildViewById, o6VarA, p6VarA, o6.a(viewFindChildViewById4));
                                        }
                                    }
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
