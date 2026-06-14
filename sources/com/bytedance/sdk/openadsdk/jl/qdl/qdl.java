package com.bytedance.sdk.openadsdk.jl.qdl;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.mzz.jpc;
import com.bytedance.sdk.component.mzz.jtx;
import com.bytedance.sdk.component.mzz.rq;
import com.bytedance.sdk.component.mzz.to;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.tvp.mml;
import com.bytedance.sdk.openadsdk.utils.ax;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.jl.qdl.qdl$qdl, reason: collision with other inner class name */
    public interface InterfaceC0252qdl {
        void qdl(int i10, String str, Throwable th);

        void qdl(String str, ud udVar);
    }

    public void qdl(com.bytedance.sdk.openadsdk.jl.qdl qdlVar, final InterfaceC0252qdl interfaceC0252qdl, int i10, int i11, ImageView.ScaleType scaleType, String str, final int i12, ljh ljhVar) {
        to toVarQdl = mml.qdl(qdlVar.qdl).qdl(qdlVar.f13203ud).qdl(i10).ud(i11).mzz(ax.mzz(yt.qdl())).mml(ax.lnr(yt.qdl())).ud(str).qdl(scaleType).qdl(!TextUtils.isEmpty(str));
        if (i12 <= 0 || Build.VERSION.SDK_INT < 26) {
            toVarQdl.lnr(1);
        } else {
            toVarQdl.lnr(2).qdl(new jpc() { // from class: com.bytedance.sdk.openadsdk.jl.qdl.qdl.1
                @Override // com.bytedance.sdk.component.mzz.jpc
                public Bitmap qdl(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.mml.qdl.qdl(yt.qdl(), bitmap, i12);
                }
            });
        }
        toVarQdl.qdl(new com.bytedance.sdk.openadsdk.tvp.ud(ljhVar, qdlVar.qdl, new jtx() { // from class: com.bytedance.sdk.openadsdk.jl.qdl.qdl.2
            @Override // com.bytedance.sdk.component.mzz.jtx
            public void qdl(rq rqVar) {
                qdl.this.qdl(rqVar, interfaceC0252qdl);
            }

            @Override // com.bytedance.sdk.component.mzz.jtx
            public void qdl(int i13, String str2, Throwable th) {
                qdl.this.qdl(i13, str2, th, interfaceC0252qdl);
            }
        }));
    }

    protected void qdl(rq rqVar, InterfaceC0252qdl interfaceC0252qdl) {
        if (interfaceC0252qdl != null) {
            Object objUd = rqVar.ud();
            int iQdl = qdl(rqVar);
            if (objUd instanceof Drawable) {
                interfaceC0252qdl.qdl(rqVar.qdl(), new ud((Drawable) objUd, iQdl));
                return;
            }
            if (objUd instanceof byte[]) {
                interfaceC0252qdl.qdl(rqVar.qdl(), new ud((byte[]) objUd, iQdl));
                return;
            }
            if (objUd instanceof Bitmap) {
                interfaceC0252qdl.qdl(rqVar.qdl(), new ud((Bitmap) objUd, rqVar.lnr() instanceof Bitmap ? (Bitmap) rqVar.lnr() : null, iQdl));
            } else {
                interfaceC0252qdl.qdl(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int qdl(rq rqVar) {
        Object obj;
        Map<String, String> mapMml = rqVar.mml();
        if (mapMml == null || (obj = mapMml.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(obj instanceof Integer)) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }

    protected void qdl(int i10, String str, Throwable th, InterfaceC0252qdl interfaceC0252qdl) {
        if (interfaceC0252qdl != null) {
            interfaceC0252qdl.qdl(i10, str, th);
        }
    }
}
