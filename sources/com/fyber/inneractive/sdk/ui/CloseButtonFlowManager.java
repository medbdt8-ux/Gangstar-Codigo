package com.fyber.inneractive.sdk.ui;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.util.o;

/* JADX INFO: loaded from: classes5.dex */
public class CloseButtonFlowManager implements com.fyber.inneractive.sdk.flow.storepromo.observer.a, CloseButtonConfigurationChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f18728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f18729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f18730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f18731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f18732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18733f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CloseButtonConfiguration f18734g = new CloseButtonConfiguration(this);

    public CloseButtonFlowManager(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        View viewFindViewById = inneractiveFullscreenAdActivity.findViewById(R.id.ia_fl_close_button);
        this.f18728a = viewFindViewById;
        this.f18729b = (TextView) inneractiveFullscreenAdActivity.findViewById(R.id.ia_tv_close_button);
        View viewFindViewById2 = inneractiveFullscreenAdActivity.findViewById(R.id.ia_clickable_close_button);
        this.f18730c = viewFindViewById2;
        this.f18731d = (ImageView) inneractiveFullscreenAdActivity.findViewById(R.id.ia_iv_close_button);
        this.f18732e = (FrameLayout) inneractiveFullscreenAdActivity.findViewById(R.id.close_button_container);
        viewFindViewById.setVisibility(8);
        viewFindViewById2.setOnClickListener(new a(inneractiveFullscreenAdActivity));
    }

    @Override // com.fyber.inneractive.sdk.ui.CloseButtonConfigurationChangeListener
    public final void a(CloseButtonConfiguration closeButtonConfiguration) {
        int i10;
        int i11;
        if (closeButtonConfiguration.f18726f) {
            this.f18728a.setVisibility(8);
            this.f18729b.setVisibility(8);
            this.f18731d.setVisibility(8);
            this.f18730c.setVisibility(8);
            return;
        }
        CloseButtonConfiguration closeButtonConfiguration2 = this.f18734g;
        if (closeButtonConfiguration2.f18722b) {
            if (!closeButtonConfiguration2.f18723c || this.f18733f) {
                this.f18728a.setAlpha(1.0f);
                this.f18731d.setAlpha(1.0f);
            } else {
                this.f18728a.setAlpha(0.0f);
                this.f18731d.setAlpha(0.0f);
            }
            this.f18729b.setText("");
            this.f18729b.setVisibility(8);
            int i12 = closeButtonConfiguration2.f18724d;
            if (i12 >= 5) {
                int iA = o.a(i12);
                this.f18731d.getLayoutParams().width = iA;
                this.f18731d.getLayoutParams().height = iA;
            }
            int i13 = closeButtonConfiguration2.f18725e;
            if (i13 >= 5) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18731d.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f18728a.getLayoutParams();
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f18730c.getLayoutParams();
                int iA2 = o.a(i13);
                int i14 = layoutParams.width;
                int i15 = iA2 - i14;
                if (iA2 <= i14 || i15 <= (i11 = layoutParams2.rightMargin)) {
                    layoutParams3.width = iA2;
                    layoutParams3.height = iA2;
                    i10 = layoutParams2.rightMargin;
                    if (i15 < i10) {
                        i10 -= i15 / 2;
                    }
                } else {
                    int i16 = (i14 / 2) + (iA2 / 2) + i11;
                    layoutParams3.width = i16;
                    layoutParams3.height = i16;
                    layoutParams2.gravity = 53;
                    i10 = 0;
                }
                layoutParams3.setMargins(i10, i10, i10, i10);
                layoutParams3.gravity = 17;
            }
        }
        this.f18728a.setVisibility((closeButtonConfiguration.f18721a || closeButtonConfiguration.f18722b) ? 0 : 8);
        this.f18729b.setVisibility(closeButtonConfiguration.f18721a ? 0 : 8);
        int i17 = closeButtonConfiguration.f18722b ? 0 : 8;
        this.f18731d.setVisibility(i17);
        this.f18730c.setVisibility(i17);
        this.f18730c.setEnabled(closeButtonConfiguration.f18722b);
    }

    @Override // com.fyber.inneractive.sdk.flow.storepromo.observer.a
    public final void a(com.fyber.inneractive.sdk.flow.storepromo.observer.b bVar) {
        CloseButtonConfiguration closeButtonConfiguration = this.f18734g;
        closeButtonConfiguration.f18726f = bVar.f15902a;
        closeButtonConfiguration.f18727g.a(closeButtonConfiguration);
    }
}
