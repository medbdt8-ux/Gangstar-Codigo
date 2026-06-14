package com.audiomob.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.ui.PlayerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.audiomob.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityPlayerBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final PlayerView videoView;

    private ActivityPlayerBinding(@NonNull FrameLayout frameLayout, @NonNull PlayerView playerView) {
        this.rootView = frameLayout;
        this.videoView = playerView;
    }

    @NonNull
    public static ActivityPlayerBinding bind(@NonNull View view) {
        int i10 = R.id.video_view;
        PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(view, i10);
        if (playerView != null) {
            return new ActivityPlayerBinding((FrameLayout) view, playerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ActivityPlayerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityPlayerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_player, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
