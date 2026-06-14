package com.bytedance.sdk.component.adexpress.dynamic.animation.qdl;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends mml {
    public qdl(View view, com.bytedance.sdk.component.adexpress.dynamic.mml.qdl qdlVar) {
        super(view, qdlVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.qdl.mml
    List<ObjectAnimator> qdl() {
        float fJl = this.f11944ud.jl() / 100.0f;
        float fExc = this.f11944ud.exc() / 100.0f;
        if ("reverse".equals(this.f11944ud.jtx()) && this.f11944ud.rdp() <= 0.0d) {
            fExc = fJl;
            fJl = fExc;
        }
        this.lnr.setAlpha(fJl);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.lnr, "alpha", fJl, fExc).setDuration((int) (this.f11944ud.to() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(qdl(duration));
        return arrayList;
    }
}
