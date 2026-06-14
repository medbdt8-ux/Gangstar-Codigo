package com.mbridge.msdk.mbbid.common.middle;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f43335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f43336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f43337c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BidListennning f43339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BidResponsedEx f43340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f43341g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f43343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f43344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f43345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f43346l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f43342h = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f43338d = com.mbridge.msdk.foundation.controller.c.n().d();

    public b(String str, String str2, String str3) {
        this.f43335a = str;
        this.f43336b = str2;
        this.f43337c = str3;
    }

    public void b(boolean z10) {
        this.f43345k = z10;
    }

    public void b(int i10) {
        this.f43346l = i10;
    }

    class a extends com.mbridge.msdk.mbbid.common.middle.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43347b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, String str3) {
            super(str, str2);
            this.f43347b = str3;
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(BidResponsedEx bidResponsedEx) {
            b.this.f43342h = false;
            b.this.f43340f = bidResponsedEx;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.f43338d, b.this.f43336b, bidResponsedEx.getBidId(), this.f43347b, bidResponsedEx.getBidToken());
            b.this.a(bidResponsedEx);
        }

        @Override // com.mbridge.msdk.mbbid.common.net.c
        public void a(int i10, String str) {
            b.this.f43342h = false;
            com.mbridge.msdk.mbbid.common.report.a.a(b.this.f43338d, b.this.f43336b, str, this.f43347b);
            b.this.a(str);
        }
    }

    public void b(long j10) {
        this.f43344j = j10;
    }

    public void a(int i10) {
        this.f43341g = i10;
    }

    public void a(long j10) {
        this.f43343i = j10;
    }

    public void a(boolean z10) {
        try {
            if (!this.f43342h) {
                this.f43342h = true;
                if (this.f43338d == null) {
                    a("context is null");
                }
                com.mbridge.msdk.mbbid.common.net.a aVar = new com.mbridge.msdk.mbbid.common.net.a(this.f43338d);
                e eVar = new e();
                String strB = com.mbridge.msdk.foundation.controller.c.n().b();
                eVar.a("app_id", strB);
                eVar.a("sign", SameMD5.getMD5(strB + com.mbridge.msdk.foundation.controller.c.n().c()));
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f43336b);
                if (TextUtils.isEmpty(this.f43335a)) {
                    this.f43335a = "";
                }
                eVar.a("placement_id", this.f43335a);
                if (com.mbridge.msdk.util.b.a()) {
                    eVar.a("install_ids", c.a());
                }
                eVar.a("bid_floor", this.f43337c);
                eVar.a(e.f42625h, v0.a(this.f43338d, this.f43336b));
                eVar.a(e.f42624g, com.mbridge.msdk.foundation.same.buffer.b.a(this.f43336b, ""));
                String str = "1";
                eVar.a("req_type", this.f43345k ? "1" : "2");
                eVar.a("orientation", m0.F(this.f43338d) + "");
                int i10 = this.f43341g;
                if (i10 == 296) {
                    if (this.f43343i > 0 && this.f43344j > 0) {
                        eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.f43344j + "x" + this.f43343i);
                        try {
                            int i11 = BannerUtils.f43281a;
                            Method method = BannerUtils.class.getMethod("getCloseIds", String.class);
                            if (method.invoke(null, this.f43336b) instanceof String) {
                                eVar.a("close_id", method.invoke(null, this.f43336b).toString());
                            }
                        } catch (Exception unused) {
                            a("banner module is miss");
                            return;
                        }
                    } else {
                        a("bid required param is missing or error");
                        return;
                    }
                } else if (i10 == 297) {
                    if (this.f43343i > 0 && this.f43344j > 0) {
                        eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.f43344j + "x" + this.f43343i);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.f43346l);
                        sb2.append("");
                        eVar.a("orientation", sb2.toString());
                    } else {
                        a("ad display area is too small");
                        return;
                    }
                } else if (i10 != 298) {
                    if (!z10) {
                        str = "0";
                    }
                    eVar.a("rw_plus", str);
                } else if (this.f43343i > 0 && this.f43344j > 0) {
                    eVar.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_UNIT_SIZE, this.f43344j + "x" + this.f43343i);
                } else {
                    a("bid required param is missing or error");
                    return;
                }
                String md5 = SameMD5.getMD5(v0.d());
                eVar.a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
                a aVar2 = new a(this.f43335a, this.f43336b, md5);
                aVar2.setUnitId(this.f43336b);
                aVar2.setPlacementId(this.f43335a);
                aVar.get(1, d.h().a(false, ""), eVar, aVar2, "bid_request", WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
                return;
            }
            a("current unit is biding");
        } catch (Throwable th) {
            a(th.getMessage());
        }
    }

    public void a(BidListennning bidListennning) {
        this.f43339e = bidListennning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        BidListennning bidListennning = this.f43339e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BidResponsed bidResponsed) {
        BidListennning bidListennning = this.f43339e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }
}
