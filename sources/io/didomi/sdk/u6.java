package io.didomi.sdk;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: classes10.dex */
public final class u6 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f67965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f67966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f67967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f67968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f67969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f67970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f67971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final View f67972h;

    private u6(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull Button button3, @NonNull Button button4, @NonNull Button button5, @NonNull ImageView imageView, @NonNull View view) {
        this.f67965a = constraintLayout;
        this.f67966b = button;
        this.f67967c = button2;
        this.f67968d = button3;
        this.f67969e = button4;
        this.f67970f = button5;
        this.f67971g = imageView;
        this.f67972h = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f67965a;
    }

    @NonNull
    public static u6 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.button_ctv_preferences_agree;
        Button button = (Button) ViewBindings.findChildViewById(view, i10);
        if (button != null) {
            i10 = R.id.button_ctv_preferences_disagree;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i10);
            if (button2 != null) {
                i10 = R.id.button_ctv_preferences_save;
                Button button3 = (Button) ViewBindings.findChildViewById(view, i10);
                if (button3 != null) {
                    i10 = R.id.button_ctv_preferences_tab_purpose;
                    Button button4 = (Button) ViewBindings.findChildViewById(view, i10);
                    if (button4 != null) {
                        i10 = R.id.button_ctv_preferences_tab_vendor;
                        Button button5 = (Button) ViewBindings.findChildViewById(view, i10);
                        if (button5 != null) {
                            i10 = R.id.image_ctv_preferences_logo;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i10);
                            if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_ctv_preferences_divider))) != null) {
                                return new u6((ConstraintLayout) view, button, button2, button3, button4, button5, imageView, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
