package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ScrollView;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class f3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f65675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageButton f65676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageButton f65677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ScrollView f65678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextSwitcher f65679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f65680f;

    private f3(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2, @NonNull ScrollView scrollView, @NonNull TextSwitcher textSwitcher, @NonNull TextView textView) {
        this.f65675a = constraintLayout;
        this.f65676b = imageButton;
        this.f65677c = imageButton2;
        this.f65678d = scrollView;
        this.f65679e = textSwitcher;
        this.f65680f = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f65675a;
    }

    @NonNull
    public static f3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_tv_data_processing_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static f3 a(@NonNull View view) {
        int i10 = R.id.button_ctv_data_processing_detail_left_arrow;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i10);
        if (imageButton != null) {
            i10 = R.id.button_ctv_data_processing_detail_right_arrow;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i10);
            if (imageButton2 != null) {
                i10 = R.id.scroll_ctv_data_processing_detail;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i10);
                if (scrollView != null) {
                    i10 = R.id.switcher_ctv_data_processing_detail_description;
                    TextSwitcher textSwitcher = (TextSwitcher) ViewBindings.findChildViewById(view, i10);
                    if (textSwitcher != null) {
                        i10 = R.id.text_ctv_data_processing_detail_title;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                        if (textView != null) {
                            return new f3((ConstraintLayout) view, imageButton, imageButton2, scrollView, textSwitcher, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
