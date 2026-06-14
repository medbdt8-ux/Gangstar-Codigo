package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2809hS implements InterfaceC2304Yh {
    public static String[] A01 = {"8tOzOPKLz5DDIwqC88XBXxH90bmVDotF", "YCktuRbEMhZaz9U821mncTHWO05lwCqY", "Eq7g3criU65KDBPK", "XEHycrxPk7FQv1FkL381pmPNBNbKujpl", "niYnM4G6gzmxtC7fq", "sRQOtQAi", "8G5qrnHnaOtx52JqPPi", "6arHmIfqlBfM2iqNpfy3RxuQJelIt1eI"};
    public final WeakReference<C2125Re> A00;

    public C2809hS(C2125Re c2125Re) {
        this.A00 = new WeakReference<>(c2125Re);
    }

    private void A00(C2125Re c2125Re) {
        C2611eF c2611eFA07 = c2125Re.A07();
        if (c2611eFA07 != null && c2125Re.A04() != null) {
            c2125Re.A04().bringChildToFront(c2611eFA07);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void A44(View view, int i10, RelativeLayout.LayoutParams layoutParams) {
        C2125Re c2125Re = this.A00.get();
        if (c2125Re != null && c2125Re.A04() != null) {
            c2125Re.A04().addView(view, i10, layoutParams);
            A00(c2125Re);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void A45(View view, RelativeLayout.LayoutParams layoutParams) {
        C2125Re c2125Re = this.A00.get();
        if (c2125Re != null && c2125Re.A04() != null) {
            c2125Re.A04().addView(view, layoutParams);
            A00(c2125Re);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void A4j(String str) {
        if (this.A00.get() != null) {
            this.A00.get().A0C(str);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void A4k(String str, UL ul) {
        if (this.A00.get() != null) {
            this.A00.get().A0E(str, ul);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void AAo(String str, C2033Nm c2033Nm) {
        if (this.A00.get() != null) {
            WeakReference<C2125Re> weakReference = this.A00;
            if (A01[4].length() == 0) {
                throw new RuntimeException();
            }
            A01[2] = "IO1gKUYJJG6YtU6JnI8y";
            weakReference.get().A0D(str, c2033Nm);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2304Yh
    public void ADJ(int i10) {
        C2125Re activityApi = this.A00.get();
        if (activityApi != null) {
            activityApi.finish(i10);
        }
    }
}
