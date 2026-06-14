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
import io.didomi.sdk.view.mobile.DidomiToggle;

/* JADX INFO: loaded from: classes10.dex */
public final class z3 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f68571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DidomiToggle f68572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f68573c;

    private z3(@NonNull LinearLayout linearLayout, @NonNull DidomiToggle didomiToggle, @NonNull TextView textView) {
        this.f68571a = linearLayout;
        this.f68572b = didomiToggle;
        this.f68573c = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f68571a;
    }

    @NonNull
    public static z3 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_holder_purpose_bulk_action, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static z3 a(@NonNull View view) {
        int i10 = R.id.switch_holder_purpose_bulk;
        DidomiToggle didomiToggle = (DidomiToggle) ViewBindings.findChildViewById(view, i10);
        if (didomiToggle != null) {
            i10 = R.id.text_holder_purpose_bulk_label;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i10);
            if (textView != null) {
                return new z3((LinearLayout) view, didomiToggle, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
