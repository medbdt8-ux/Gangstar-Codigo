package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes10.dex */
public final class r5 implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final TextView f67479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f67480b;

    private r5(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f67479a = textView;
        this.f67480b = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TextView getRoot() {
        return this.f67479a;
    }

    @NonNull
    public static r5 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.didomi_holder_tv_vendor_detail_disclaimer, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @NonNull
    public static r5 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new r5(textView, textView);
        }
        throw new NullPointerException("rootView");
    }
}
