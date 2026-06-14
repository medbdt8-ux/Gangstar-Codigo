package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import io.didomi.sdk.view.mobile.HeaderView;

/* JADX INFO: loaded from: classes10.dex */
public final class x2 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f68421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageButton f68422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HeaderView f68423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f68424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f68425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f68426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f68427g;

    private x2(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull HeaderView headerView, @NonNull Button button, @NonNull Button button2, @NonNull FrameLayout frameLayout, @NonNull View view) {
        this.f68421a = constraintLayout;
        this.f68422b = appCompatImageButton;
        this.f68423c = headerView;
        this.f68424d = button;
        this.f68425e = button2;
        this.f68426f = frameLayout;
        this.f68427g = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f68421a;
    }

    @NonNull
    public static x2 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_fragment_device_storage_disclosure, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static x2 a(@NonNull View view) {
        View viewFindChildViewById;
        int i10 = R.id.button_disclosure_header_close;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ViewBindings.findChildViewById(view, i10);
        if (appCompatImageButton != null) {
            i10 = R.id.disclosure_header;
            HeaderView headerView = (HeaderView) ViewBindings.findChildViewById(view, i10);
            if (headerView != null) {
                i10 = R.id.disclosure_next;
                Button button = (Button) ViewBindings.findChildViewById(view, i10);
                if (button != null) {
                    i10 = R.id.disclosure_previous;
                    Button button2 = (Button) ViewBindings.findChildViewById(view, i10);
                    if (button2 != null) {
                        i10 = R.id.selected_disclosure_container;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i10);
                        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i10 = R.id.view_disclosures_bottom_divider))) != null) {
                            return new x2((ConstraintLayout) view, appCompatImageButton, headerView, button, button2, frameLayout, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
