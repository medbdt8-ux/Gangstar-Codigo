package com.instagram.common.viewpoint.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class K3 implements InterfaceC2419b8 {
    public final /* synthetic */ C1926Ji A00;

    public K3(C1926Ji c1926Ji) {
        this.A00 = c1926Ji;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2419b8
    public final void AE7(C2418b7 c2418b7) {
        if (this.A00.A02 != null && c2418b7.A00() != null) {
            this.A00.A02.setImageBitmap(c2418b7.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
