package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.tools.i0;

/* JADX INFO: loaded from: classes7.dex */
public class BaseView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected RelativeLayout f43828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected RelativeLayout f43829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected RelativeLayout f43830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ImageView f43831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextView f43832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ProgressBar f43833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected FrameLayout f43834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected LinearLayout f43835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected RelativeLayout f43836i;
    public a style;

    public enum a {
        FULL_TOP_VIEW,
        FULL_MIDDLE_VIEW
    }

    public BaseView(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(getContext()).inflate(i0.a(getContext(), "mbridge_nativex_fullbasescreen", "layout"), this);
        this.f43836i = (RelativeLayout) viewInflate;
        if (viewInflate != null) {
            this.f43828a = (RelativeLayout) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            this.f43829b = (RelativeLayout) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_player_parent", "id"));
            this.f43830c = (RelativeLayout) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_rl_close", "id"));
            this.f43831d = (ImageView) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_iv_close", "id"));
            this.f43832e = (TextView) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_tv_install", "id"));
            this.f43833f = (ProgressBar) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_pb_loading", "id"));
            this.f43834g = (FrameLayout) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_animation_content", "id"));
            this.f43835h = (LinearLayout) viewInflate.findViewById(i0.a(getContext(), "mbridge_full_animation_player", "id"));
            viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    public RelativeLayout getMBridgeFullClose() {
        return this.f43830c;
    }

    public ImageView getMBridgeFullIvClose() {
        return this.f43831d;
    }

    public ProgressBar getMBridgeFullPb() {
        return this.f43833f;
    }

    public RelativeLayout getMBridgeFullPlayContainer() {
        return this.f43828a;
    }

    public RelativeLayout getMBridgeFullPlayerParent() {
        return this.f43829b;
    }

    public TextView getMBridgeFullTvInstall() {
        return this.f43832e;
    }

    public a getStytle() {
        return this.style;
    }

    public FrameLayout getmAnimationContent() {
        return this.f43834g;
    }

    public LinearLayout getmAnimationPlayer() {
        return this.f43835h;
    }

    public void setStytle(a aVar) {
        this.style = aVar;
    }
}
