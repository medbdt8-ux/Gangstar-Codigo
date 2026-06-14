package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.view.mobile.DidomiToggle;

/* JADX INFO: loaded from: classes10.dex */
public final class o6 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f67018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatButton f67019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DidomiToggle f67020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f67021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f67022e;

    private o6(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatButton appCompatButton, @NonNull DidomiToggle didomiToggle, @NonNull TextView textView, @NonNull View view) {
        this.f67018a = constraintLayout;
        this.f67019b = appCompatButton;
        this.f67020c = didomiToggle;
        this.f67021d = textView;
        this.f67022e = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f67018a;
    }

    @NonNull
    public static o6 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.button_purpose_choice_vendors_count;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatButton != null) {
            i10 = R.id.switch_purpose_choice;
            DidomiToggle didomiToggle = (DidomiToggle) ViewBindings.findChildViewById(view, i10);
            if (didomiToggle != null) {
                i10 = R.id.text_purpose_choice;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_purpose_choice_divider))) != null) {
                    return new o6((ConstraintLayout) view, appCompatButton, didomiToggle, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
