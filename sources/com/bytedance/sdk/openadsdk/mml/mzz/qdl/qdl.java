package com.bytedance.sdk.openadsdk.mml.mzz.qdl;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.b;
import com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr;
import com.bytedance.sdk.component.utils.aaj;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ljh;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.exu;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.jpc;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.mml;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.mo;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.mzz;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.rdp;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.to;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.tvp;
import com.bytedance.sdk.openadsdk.mml.mzz.ud.ud;
import com.bytedance.sdk.openadsdk.mml.wd;
import com.bytedance.sdk.openadsdk.utils.gy;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p0.a;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    private static final Map<a, bjy> qdl = Collections.synchronizedMap(new WeakHashMap());

    public static void lnr(a aVar, bjy.qdl qdlVar) {
        bjy bjyVar;
        if (aVar == null || qdlVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        rdp rdpVar = new rdp(qdlVar.exu());
        rdpVar.qdl(qdlVar.lnr());
        rdpVar.ud(jMml);
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, rdpVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "play_error", jSONObject);
        } catch (JSONException e11) {
            aaj.qdl("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void mml(a aVar, bjy.qdl qdlVar) {
        bjy bjyVar;
        if (aVar == null || qdlVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        ud udVar = new ud();
        udVar.qdl(qdlVar.lnr());
        udVar.ud(jMml);
        udVar.qdl(qdlVar.mzz());
        udVar.ud(qdlVar.mo());
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml), udVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "endcard_skip", jSONObject);
        } catch (JSONException e10) {
            aaj.qdl("TTAD.VideoEventManager", "", e10);
        }
        qdl.remove(aVar);
    }

    public static void mzz(a aVar, bjy.qdl qdlVar) {
        bjy bjyVar;
        if (aVar == null || qdlVar == null || qdlVar.to() <= 0 || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jMml = qdlVar.mml();
        exu exuVar = new exu();
        exuVar.qdl(qdlVar.lnr());
        exuVar.ud(jMml);
        exuVar.qdl(qdlVar.to());
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, exuVar);
        qdlVar2.qdl(qdlVar.rq());
        qdl(qdlVar2, "play_buffer");
    }

    public static JSONObject qdl(ljh ljhVar, String str, int i10, lnr lnrVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, str);
            }
            if (i10 > 0) {
                jSONObject.put("play_type", String.valueOf(i10));
            }
            if (ljhVar != null) {
                b bVarTdy = ljhVar.tdy();
                if (bVarTdy != null) {
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, bVarTdy.tvp());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(bVarTdy.mzz()));
                    jSONObject.put("video_url", bVarTdy.rq());
                    jSONObject.put("player_type", lnrVar.jl());
                    jSONObject.put("video_encode_type", lnrVar.rdp() ? 1 : 0);
                }
                if (lnrVar.qdl()) {
                    jSONObject.put("pag_json_data", new JSONObject(lnrVar.lnr().toString()).toString());
                }
                jSONObject.put("dp_creative_type", ljhVar.ikv());
            }
        } catch (JSONException e10) {
            aaj.qdl("TTAD.VideoEventManager", "", e10);
        }
        return jSONObject;
    }

    public static void ud(com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl<tvp> qdlVar) {
        com.bytedance.sdk.openadsdk.bjy.lnr.qdl("load_video_cancel", qdlVar);
    }

    public static void ud(a aVar, bjy.qdl qdlVar) {
        bjy bjyVar;
        if (aVar == null || qdlVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        if (jMml <= 0 || jUd <= 0) {
            return;
        }
        mzz mzzVar = new mzz();
        mzzVar.qdl(qdlVar.lnr());
        mzzVar.ud(jMml);
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, mzzVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "feed_continue", jSONObject);
        } catch (JSONException e11) {
            aaj.qdl("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void qdl(com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl<to> qdlVar) {
        com.bytedance.sdk.openadsdk.bjy.lnr.qdl("load_video_error", qdlVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:6|(1:8)(2:10|(10:12|14|29|15|(1:17)|20|23|(1:26)|27|28)(1:13))|9|14|29|15|(0)|20|23|(0)|27|28) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        com.bytedance.sdk.component.utils.aaj.qdl("TTAD.VideoEventManager", "", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[Catch: JSONException -> 0x004e, TryCatch #0 {JSONException -> 0x004e, blocks: (B:15:0x0044, B:17:0x0048, B:20:0x0050), top: B:29:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void qdl(com.bytedance.sdk.openadsdk.core.model.ljh r11, p0.a r12, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr r13) {
        /*
            if (r11 == 0) goto L78
            if (r12 == 0) goto L78
            if (r13 != 0) goto L8
            goto L78
        L8:
            java.lang.String r7 = com.bytedance.sdk.openadsdk.utils.uw.qdl()
            boolean r0 = r13.uw()
            r8 = 1
            if (r0 == 0) goto L16
            r0 = 3
        L14:
            r9 = r0
            goto L28
        L16:
            int r0 = r11.lhl()
            o0.b r0 = com.bytedance.sdk.openadsdk.CacheDirFactory.getICacheDir(r0)
            boolean r0 = r0.qdl(r13)
            if (r0 == 0) goto L26
            r9 = r8
            goto L28
        L26:
            r0 = 2
            goto L14
        L28:
            com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy r10 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0 = r10
            r3 = r7
            r4 = r9
            r5 = r13
            r6 = r11
            r0.<init>(r1, r3, r4, r5, r6)
            java.util.Map<p0.a, com.bytedance.sdk.openadsdk.mml.mzz.ud.bjy> r0 = com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl
            r0.put(r12, r10)
            org.json.JSONObject r12 = qdl(r11, r7, r9, r13)
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.gy.qdl(r11)
            r1 = 0
            int r2 = r13.mzz     // Catch: org.json.JSONException -> L4e
            if (r2 <= 0) goto L50
            java.lang.String r3 = "play_time"
            r12.put(r3, r2)     // Catch: org.json.JSONException -> L4e
            goto L50
        L4e:
            r2 = move-exception
            goto L5a
        L50:
            java.lang.String r2 = "is_mute"
            boolean r3 = r13.rq()     // Catch: org.json.JSONException -> L4e
            r12.put(r2, r3)     // Catch: org.json.JSONException -> L4e
            goto L61
        L5a:
            java.lang.String r3 = "TTAD.VideoEventManager"
            java.lang.String r4 = ""
            com.bytedance.sdk.component.utils.aaj.qdl(r3, r4, r2)
        L61:
            com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl r2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl
            r3 = 0
            r2.<init>(r11, r0, r12, r3)
            int r11 = r13.jl()
            r12 = -1
            if (r11 != r12) goto L6f
            goto L70
        L6f:
            r8 = r1
        L70:
            r2.qdl(r8)
            java.lang.String r11 = "play_start"
            qdl(r2, r11)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.qdl(com.bytedance.sdk.openadsdk.core.model.ljh, p0.a, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long lnr(lnr lnrVar) {
        if (lnrVar == null) {
            return 0L;
        }
        b bVarBch = lnrVar.rdp() ? lnrVar.bch() : lnrVar.ljh();
        if (bVarBch != null) {
            return Double.valueOf(bVarBch.mo() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String mml(lnr lnrVar) {
        return new File(lnrVar.mzz(), lnrVar.yt()).getAbsolutePath();
    }

    public static void ud(a aVar, bjy.qdl qdlVar, wd wdVar) {
        if (aVar == null || qdlVar == null) {
            return;
        }
        mzz(aVar, qdlVar);
        bjy bjyVar = qdl.get(aVar);
        if (bjyVar == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        mo moVar = new mo();
        moVar.ud(qdlVar.lnr());
        moVar.qdl(jMml);
        moVar.qdl(qdlVar.tvp());
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        qdl(qdlVar, ljhVarMzz, jSONObjectQdl);
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, moVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "feed_over", jSONObject, wdVar);
        } catch (JSONException e11) {
            aaj.qdl("TTAD.VideoEventManager", "", e11);
        }
        qdl.remove(aVar);
    }

    public static void qdl(Context context, a aVar, bjy.qdl qdlVar, wd wdVar) {
        bjy bjyVar;
        if (context == null || aVar == null || qdlVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        if (!qdlVar.rq()) {
            qdl(ljhVarMzz, lnrVarMml, qdlVar);
        }
        jpc jpcVar = new jpc();
        jpcVar.qdl(qdlVar.fs() ? 1 : 0);
        jpcVar.ud(CacheDirFactory.getICacheDir(ljhVarMzz.lhl()).ud(lnrVarMml));
        jpcVar.qdl(SystemClock.elapsedRealtime() - bjyVar.qdl());
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, jpcVar);
        qdlVar2.qdl(qdlVar.rq());
        qdl(qdlVar2, "feed_play", wdVar);
    }

    public static void qdl(a aVar, bjy.qdl qdlVar) {
        bjy bjyVar;
        if (aVar == null || qdlVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        if (jMml <= 0 || jUd <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.mml.mzz.ud.wd wdVar = new com.bytedance.sdk.openadsdk.mml.mzz.ud.wd();
        wdVar.qdl(qdlVar.lnr());
        wdVar.ud(jMml);
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (Throwable th) {
                aaj.qdl("TTAD.VideoEventManager", "", th);
            }
        }
        qdl(qdlVar, ljhVarMzz, jSONObjectQdl);
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, wdVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "feed_pause", jSONObject);
        } catch (JSONException e10) {
            aaj.qdl("TTAD.VideoEventManager", "", e10);
        }
    }

    private static void qdl(bjy.qdl qdlVar, ljh ljhVar, JSONObject jSONObject) {
        if (ljhVar != null) {
            try {
                if (ljhVar.eu() != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("speed_type", ljhVar.eu().ud());
                    jSONObject2.put("speed", ljhVar.eu().qdl());
                    jSONObject2.put("speed_duration", qdlVar.qdl());
                    jSONObject.put("pag_json_data", jSONObject2.toString());
                }
            } catch (Throwable th) {
                aaj.qdl("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void qdl(a aVar, bjy.qdl qdlVar, wd wdVar) {
        if (aVar == null || qdlVar == null) {
            return;
        }
        mzz(aVar, qdlVar);
        bjy bjyVar = qdl.get(aVar);
        if (bjyVar == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        long jUd = qdlVar.ud();
        long jMml = qdlVar.mml();
        mml mmlVar = new mml();
        mmlVar.ud(qdlVar.lnr());
        mmlVar.qdl(jMml);
        mmlVar.qdl(qdlVar.jpc());
        mmlVar.ud(qdlVar.tvp());
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        int i10 = lnrVarMml.mzz;
        if (i10 > 0) {
            try {
                jSONObjectQdl.put("play_time", i10);
            } catch (JSONException e10) {
                aaj.qdl("TTAD.VideoEventManager", "", e10);
            }
        }
        qdl(qdlVar, ljhVarMzz, jSONObjectQdl);
        com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar2 = new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, mmlVar);
        qdlVar2.qdl(qdlVar.rq());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jUd);
            jSONObject.put("percent", qdlVar.wd());
            qdl(qdlVar2, "feed_break", jSONObject, wdVar);
        } catch (JSONException e11) {
            aaj.qdl("TTAD.VideoEventManager", "", e11);
        }
    }

    public static void qdl(a aVar, boolean z10, String str) {
        bjy bjyVar;
        if (aVar == null || (bjyVar = qdl.get(aVar)) == null) {
            return;
        }
        lnr lnrVarMml = bjyVar.mml();
        ljh ljhVarMzz = bjyVar.mzz();
        if (lnrVarMml == null || ljhVarMzz == null) {
            return;
        }
        JSONObject jSONObjectQdl = qdl(ljhVarMzz, bjyVar.ud(), bjyVar.lnr(), lnrVarMml);
        try {
            int i10 = lnrVarMml.mzz;
            if (i10 > 0) {
                jSONObjectQdl.put("play_time", i10);
            }
            jSONObjectQdl.put("is_mute", z10 ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TypedValues.TransitionType.S_FROM, str);
            jSONObjectQdl.put("pag_json_data", jSONObject);
        } catch (JSONException e10) {
            aaj.qdl("TTAD.VideoEventManager", "", e10);
        }
        qdl(new com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl(ljhVarMzz, gy.qdl(ljhVarMzz), jSONObjectQdl, null), "mute_state_change");
    }

    private static void qdl(com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar, String str) {
        qdl(qdlVar, str, (JSONObject) null, (wd) null);
    }

    private static void qdl(com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar, String str, JSONObject jSONObject) {
        qdl(qdlVar, str, jSONObject, (wd) null);
    }

    private static void qdl(com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar, String str, wd wdVar) {
        qdl(qdlVar, str, (JSONObject) null, wdVar);
    }

    private static void qdl(final com.bytedance.sdk.openadsdk.mml.mzz.ud.qdl qdlVar, String str, final JSONObject jSONObject, final wd wdVar) {
        if (qdlVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (qdlVar.mzz() && !TextUtils.isEmpty(qdlVar.ud())) {
            String strUd = qdlVar.ud();
            strUd.hashCode();
            if (strUd.equals("stream") || strUd.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.mml.lnr.qdl(System.currentTimeMillis(), qdlVar.qdl(), qdlVar.ud(), str2, new com.bytedance.sdk.openadsdk.bjy.lnr.qdl() { // from class: com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.1
            @Override // com.bytedance.sdk.openadsdk.bjy.lnr.qdl, com.bytedance.sdk.openadsdk.bjy.lnr.ud
            public JSONObject lnr() {
                wd wdVar2;
                try {
                    JSONObject jSONObjectLnr = qdlVar.lnr();
                    if (qdlVar.mml() != null) {
                        qdlVar.mml().qdl(jSONObjectLnr);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (wdVar2 = wdVar) != null) {
                        wdVar2.qdl(jSONObjectLnr);
                    }
                    return jSONObjectLnr;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.bjy.lnr.qdl, com.bytedance.sdk.openadsdk.bjy.lnr.ud
            public JSONObject ud() {
                return jSONObject;
            }
        });
    }

    private static void qdl(final ljh ljhVar, final lnr lnrVar, final bjy.qdl qdlVar) {
        com.bytedance.sdk.openadsdk.bjy.lnr.qdl();
        com.bytedance.sdk.openadsdk.bjy.lnr.qdl("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.bjy.ud() { // from class: com.bytedance.sdk.openadsdk.mml.mzz.qdl.qdl.2
            @Override // com.bytedance.sdk.openadsdk.bjy.ud
            public com.bytedance.sdk.openadsdk.bjy.qdl.lnr getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", qdl.lnr(lnrVar));
                jSONObject.put("player_duration", qdlVar.mml());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", lnrVar.jtx());
                jSONObject.put("path", qdl.mml(lnrVar));
                jSONObject.put("player_type", lnrVar.jl());
                com.bytedance.sdk.openadsdk.bjy.qdl.mml mmlVarQdl = com.bytedance.sdk.openadsdk.bjy.qdl.mml.ud().qdl("pangle_video_play_state");
                ljh ljhVar2 = ljhVar;
                return mmlVarQdl.qdl(ljhVar2 != null ? ljhVar2.vz() : 0).ud(jSONObject.toString());
            }
        });
    }
}
