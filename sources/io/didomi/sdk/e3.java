package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class e3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f65599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f65600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f65601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f65602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f65603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f65604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f65605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextView f65606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f65607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final View f65608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f65609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final View f65610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final View f65611m;

    private e3(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull Button button4, @NonNull Button button5, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4) {
        this.f65599a = constraintLayout;
        this.f65600b = button;
        this.f65601c = button2;
        this.f65602d = button3;
        this.f65603e = button4;
        this.f65604f = button5;
        this.f65605g = imageView;
        this.f65606h = textView;
        this.f65607i = textView2;
        this.f65608j = view;
        this.f65609k = view2;
        this.f65610l = view3;
        this.f65611m = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f65599a;
    }

    @NonNull
    public static e3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_tv_consent_notice, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static e3 a(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i10 = R.id.button_ctv_notice_agree;
        Button button = (Button) ViewBindings.findChildViewById(view, i10);
        if (button != null) {
            i10 = R.id.button_ctv_notice_disagree;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i10);
            if (button2 != null) {
                i10 = R.id.button_ctv_notice_learn_more;
                Button button3 = (Button) ViewBindings.findChildViewById(view, i10);
                if (button3 != null) {
                    i10 = R.id.button_ctv_notice_partners;
                    Button button4 = (Button) ViewBindings.findChildViewById(view, i10);
                    if (button4 != null) {
                        i10 = R.id.button_ctv_notice_privacy;
                        Button button5 = (Button) ViewBindings.findChildViewById(view, i10);
                        if (button5 != null) {
                            i10 = R.id.image_ctv_notice_logo;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i10);
                            if (imageView != null) {
                                i10 = R.id.text_ctv_notice_content;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                                if (textView != null) {
                                    i10 = R.id.text_ctv_notice_select;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i10);
                                    if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_notice_divider))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_notice_side_end))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_notice_side_main))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_notice_side_main_shadow))) != null) {
                                        return new e3((ConstraintLayout) view, button, button2, button3, button4, button5, imageView, textView, textView2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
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
