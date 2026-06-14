package com.bytedance.sdk.openadsdk.core.exu.mzz;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bytedance.sdk.component.jpc.jpc;
import com.bytedance.sdk.component.ud.qdl.wd;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.fs;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.rq;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.to;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.tvp;
import com.bytedance.sdk.openadsdk.utils.fco;
import com.bytedance.sdk.openadsdk.utils.gy;
import n0.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    public static final a qdl = new r0.a();

    /* JADX INFO: Access modifiers changed from: private */
    public static void lnr(lnr lnrVar, ljh ljhVar, AdSlot adSlot) {
        if (qdl(lnrVar)) {
            com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.ud((com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl<tvp>) new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVar, gy.lnr(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(ljhVar, (String) null, -1, lnrVar), new tvp(lnrVar.jtx(), lnrVar.mo())));
        }
    }

    private static boolean qdl(lnr lnrVar) {
        return true;
    }

    private static void ud(lnr lnrVar, ljh ljhVar, AdSlot adSlot) {
        if (qdl(lnrVar)) {
            com.bytedance.sdk.openadsdk.bjy.lnr.qdl("load_video_start", new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVar, gy.lnr(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(ljhVar, (String) null, -1, lnrVar), new rq(lnrVar.jtx(), lnrVar.exu() ? lnrVar.fs() : lnrVar.mo())));
        }
    }

    public static void qdl(final lnr lnrVar, final a.InterfaceC1090a interfaceC1090a) {
        ljh ljhVar;
        AdSlot adSlot;
        if ((lnrVar.mo() > 0 || lnrVar.exu()) && lnrVar.jl() != -2) {
            if (lnrVar.jl() != 1) {
                lnrVar.mzz(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
                lnrVar.mo(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
                lnrVar.wd(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
                boolean z10 = lnrVar.mzz("material_meta") != null && (lnrVar.mzz("material_meta") instanceof ljh);
                boolean z11 = lnrVar.mzz("ad_slot") != null && (lnrVar.mzz("ad_slot") instanceof AdSlot);
                if (z10 && z11) {
                    ljhVar = (ljh) lnrVar.mzz("material_meta");
                    AdSlot adSlot2 = (AdSlot) lnrVar.mzz("ad_slot");
                    ud(lnrVar, ljhVar, adSlot2);
                    adSlot = adSlot2;
                } else {
                    ljhVar = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final ljh ljhVar2 = ljhVar;
                final AdSlot adSlot3 = adSlot;
                final a.InterfaceC1090a interfaceC1090a2 = new a.InterfaceC1090a() { // from class: com.bytedance.sdk.openadsdk.core.exu.mzz.qdl.1
                    @Override // n0.a.InterfaceC1090a
                    public void qdl(lnr lnrVar2, int i10) {
                        a.InterfaceC1090a interfaceC1090a3 = interfaceC1090a;
                        if (interfaceC1090a3 != null) {
                            interfaceC1090a3.qdl(lnrVar2, i10);
                        }
                        if (ljhVar2 == null || adSlot3 == null) {
                            return;
                        }
                        qdl.ud(lnrVar, ljhVar2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // n0.a.InterfaceC1090a
                    public void ud(lnr lnrVar2, int i10) {
                        AdSlot adSlot4;
                        a.InterfaceC1090a interfaceC1090a3 = interfaceC1090a;
                        if (interfaceC1090a3 != null) {
                            interfaceC1090a3.qdl(lnrVar2, i10);
                        }
                        ljh ljhVar3 = ljhVar2;
                        if (ljhVar3 != null && (adSlot4 = adSlot3) != null) {
                            qdl.lnr(lnrVar, ljhVar3, adSlot4);
                        }
                        lnrVar.yt();
                    }

                    @Override // n0.a.InterfaceC1090a
                    public void qdl(lnr lnrVar2, int i10, String str) {
                        a.InterfaceC1090a interfaceC1090a3 = interfaceC1090a;
                        if (interfaceC1090a3 != null) {
                            interfaceC1090a3.qdl(lnrVar2, i10, str);
                        }
                        if (ljhVar2 == null || adSlot3 == null) {
                            return;
                        }
                        qdl.ud(lnrVar, ljhVar2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i10, str);
                    }
                };
                if (!qdl(lnrVar.jtx())) {
                    if (interfaceC1090a != null) {
                        interfaceC1090a.qdl(lnrVar, 404, "unexpected url: " + lnrVar.jtx());
                    }
                    ud(lnrVar, ljhVar, adSlot, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                }
                jpc jpcVar = new jpc("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.exu.mzz.qdl.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            qdl.qdl.qdl(yt.qdl(), lnrVar, interfaceC1090a2);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (fco.mo()) {
                    fco.ud(jpcVar);
                    return;
                } else {
                    jpcVar.run();
                    return;
                }
            }
        }
        if (interfaceC1090a != null) {
            interfaceC1090a.qdl(lnrVar, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ud(lnr lnrVar, ljh ljhVar, AdSlot adSlot, long j10, int i10, String str) {
        if (qdl(lnrVar)) {
            String strLnr = gy.lnr(adSlot.getDurationSlotType());
            JSONObject jSONObjectQdl = com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(ljhVar, (String) null, -1, lnrVar);
            to toVar = new to();
            toVar.qdl(lnrVar.jtx());
            toVar.qdl(lnrVar.mo());
            toVar.ud(j10);
            toVar.qdl(i10);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            toVar.ud(str);
            toVar.lnr("");
            com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl((com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl<to>) new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVar, strLnr, jSONObjectQdl, toVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ud(lnr lnrVar, ljh ljhVar, AdSlot adSlot, long j10) {
        if (qdl(lnrVar)) {
            String strLnr = gy.lnr(adSlot.getDurationSlotType());
            JSONObject jSONObjectQdl = com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(ljhVar, (String) null, -1, lnrVar);
            fs fsVar = new fs();
            fsVar.qdl(lnrVar.jtx());
            fsVar.qdl(lnrVar.mo());
            fsVar.ud(j10);
            if (lnrVar.oth() == 1) {
                fsVar.lnr(1L);
            } else {
                fsVar.lnr(0L);
            }
            com.bytedance.sdk.openadsdk.bjy.lnr.qdl("load_video_success", new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVar, strLnr, jSONObjectQdl, fsVar));
        }
    }

    public static boolean qdl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return wd.lnr(str) != null;
    }
}
