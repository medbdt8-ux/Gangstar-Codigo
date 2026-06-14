package com.mbridge.msdk.config.component.cal;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.nori.NoriCpt;
import com.mbridge.msdk.config.manager.callback.b;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class CalCpt extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.cal.model.a f40515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MBridgeIds f40516i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f40517j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f40518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f40519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f40520m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f40521n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f40522o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f40523p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f40524q;

    private void a(boolean z10, String str, String str2) {
        HashMap map = new HashMap();
        map.put("result", z10 ? "1" : "2");
        if (!z10) {
            map.put("code", str);
            map.put("reason", str2);
        }
        a(a("910002", map));
    }

    private String h() {
        Map<String, Object> mapF = this.f40515h.f();
        this.f40517j = String.valueOf(mapF.get("userId"));
        this.f40518k = String.valueOf(mapF.get("cbType"));
        this.f40519l = String.valueOf(mapF.get(IronSourceConstants.EVENTS_REWARD_NAME));
        this.f40520m = String.valueOf(mapF.get(IronSourceConstants.EVENTS_REWARD_AMOUNT));
        this.f40521n = String.valueOf(mapF.get("unitId"));
        this.f40522o = String.valueOf(mapF.get("clickId"));
        this.f40523p = String.valueOf(mapF.get("extra"));
        Object objB = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) this.f40507d.b("adModel")).b("host");
        StringBuilder sb2 = new StringBuilder();
        if (objB instanceof String) {
            sb2.append(objB);
            sb2.append("/addReward?");
            sb2.append("user_id=");
            sb2.append(this.f40517j);
            sb2.append("&cb_type=");
            sb2.append(this.f40518k);
            sb2.append("&reward_name=");
            sb2.append(this.f40519l);
            sb2.append("&reward_amount=");
            sb2.append(this.f40520m);
            sb2.append("&unit_id=");
            sb2.append(this.f40521n);
            sb2.append("&click_id=");
            sb2.append(this.f40522o);
            sb2.append("&extra=");
            sb2.append(this.f40523p);
        }
        return sb2.toString();
    }

    private void i() {
        Map<String, Object> mapF = this.f40515h.f();
        this.f40519l = String.valueOf(mapF.get(IronSourceConstants.EVENTS_REWARD_NAME));
        this.f40520m = String.valueOf(mapF.get(IronSourceConstants.EVENTS_REWARD_AMOUNT));
        RewardInfo rewardInfo = new RewardInfo(mapF.get("converted").equals("1"), 1);
        rewardInfo.setRewardName(this.f40519l);
        rewardInfo.setRewardAmount(this.f40520m);
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onAdClose(this.f40516i, rewardInfo);
        }
    }

    private void j() {
        if (this.f40524q instanceof com.mbridge.msdk.config.manager.callback.a) {
            HashMap map = new HashMap();
            map.put("buyer_id", this.f40515h.a());
            ((com.mbridge.msdk.config.manager.callback.a) this.f40524q).a(map);
        }
    }

    private void k() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onEndCardShow(this.f40516i);
        }
    }

    private void l() {
        if (this.f40524q instanceof com.mbridge.msdk.config.manager.callback.a) {
            HashMap map = new HashMap();
            map.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f40515h.g());
            map.put("ready_state", Boolean.valueOf(this.f40515h.e() == 1));
            ((com.mbridge.msdk.config.manager.callback.a) this.f40524q).a(map);
        }
    }

    private void m() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onVideoLoadFail(this.f40516i, this.f40515h.c() == null ? "" : this.f40515h.c());
        }
    }

    private void n() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onLoadSuccess(this.f40516i);
        }
    }

    private void o() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onVideoLoadSuccess(this.f40516i);
        }
    }

    private void p() {
        if (this.f40524q instanceof com.mbridge.msdk.config.manager.callback.a) {
            HashMap map = new HashMap();
            map.put("init_status", Integer.valueOf(this.f40515h.d()));
            map.put("reason", this.f40515h.c());
            ((com.mbridge.msdk.config.manager.callback.a) this.f40524q).a(map);
        }
    }

    private void q() {
        String strH = h();
        NoriCpt noriCpt = new NoriCpt();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("URLs", strH);
        map2.put("scheme", "HTTP");
        map2.put("method", "GET");
        map.put("componentConfig", map2);
        noriCpt.a(map, this.f40507d, "");
        noriCpt.d();
    }

    private void r() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onShowFail(this.f40516i, this.f40515h.c() == null ? "" : this.f40515h.c());
        }
    }

    private void s() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onAdShow(this.f40516i);
        }
    }

    private void t() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onVideoAdClicked(this.f40516i);
        }
    }

    private void u() {
        Object obj = this.f40524q;
        if (obj instanceof b) {
            ((b) obj).onVideoComplete(this.f40516i);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        this.f40509f = "910001";
        this.f40515h = new com.mbridge.msdk.config.component.cal.model.a(map);
        MBridgeIds mBridgeIds = new MBridgeIds();
        this.f40516i = mBridgeIds;
        mBridgeIds.setUnitId(this.f40515h.g());
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.f40507d;
            if (aVar != null && aVar.a((Object) "sdk_context")) {
                Object objB = this.f40507d.b("sdk_context");
                if (objB instanceof Map) {
                    this.f40524q = ((Map) objB).get("callback");
                }
            }
            if (this.f40524q == null) {
                a(false, "", "Callback Listener is NULL");
            }
        } catch (Throwable th) {
            q0.b("CallbackComponent", th.getMessage(), th);
        }
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.config.component.cal.CalCpt.g():void");
    }
}
