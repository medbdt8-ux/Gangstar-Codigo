package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class u5 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f67962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f67963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f67964c;

    private u5(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull View view) {
        this.f67962a = linearLayout;
        this.f67963b = textView;
        this.f67964c = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f67962a;
    }

    @NonNull
    public static u5 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_holder_tv_vendor_detail_section_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static u5 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.text_ctv_vendor_detail_section_title;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
        if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_vendor_detail_section_title_divider))) != null) {
            return new u5((LinearLayout) view, textView, viewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
