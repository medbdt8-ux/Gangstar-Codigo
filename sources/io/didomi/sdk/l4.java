package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class l4 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f66464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f66465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f66466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f66467d;

    private l4(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull TextView textView, @NonNull View view) {
        this.f66464a = linearLayout;
        this.f66465b = button;
        this.f66466c = textView;
        this.f66467d = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f66464a;
    }

    @NonNull
    public static l4 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_holder_tv_purpose_additional_info_vendors_count, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static l4 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.button_ctv_purpose_additional_info_vendors_count;
        Button button = (Button) ViewBindings.findChildViewById(view, i10);
        if (button != null) {
            i10 = R.id.text_ctv_purpose_additional_info_vendors_count_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_purpose_detail_divider))) != null) {
                return new l4((LinearLayout) view, button, textView, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
