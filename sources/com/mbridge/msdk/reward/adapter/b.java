package com.mbridge.msdk.reward.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.ironsource.C3445d4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.videocommon.a;
import io.didomi.sdk.user.model.UserAuth;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConcurrentHashMap<String, f> f43940g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f43941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f43944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f43945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile List<WindVaneWebView> f43946f;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f43947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f43949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f43951e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f43952f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f43953g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ n f43954h;

        a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i10, String str2, String str3, String str4, n nVar) {
            this.f43947a = copyOnWriteArrayList;
            this.f43948b = context;
            this.f43949c = str;
            this.f43950d = i10;
            this.f43951e = str2;
            this.f43952f = str3;
            this.f43953g = str4;
            this.f43954h = nVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:156:0x0272 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:184:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01ea  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x02d2  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1001
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a.run():void");
        }
    }

    class c implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f43961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CampaignEx f43962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n f43963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f43964f;

        c(String str, String str2, String str3, CampaignEx campaignEx, n nVar, Context context) {
            this.f43959a = str;
            this.f43960b = str2;
            this.f43961c = str3;
            this.f43962d = campaignEx;
            this.f43963e = nVar;
            this.f43964f = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onFailed(java.lang.String r23, java.lang.String r24) {
            /*
                Method dump skipped, instruction units count: 370
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.c.onFailed(java.lang.String, java.lang.String):void");
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z10) {
            String str3;
            String str4;
            String str5;
            try {
                q0.a("RewardCampaignsResourceManager", "zip btl template download success");
                ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f43959a);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f43960b);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f43961c);
                bundle.putString("key", this.f43959a + "_" + this.f43961c + "_" + this.f43962d.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                b.this.f43941a.sendMessage(messageObtain);
                n nVar = this.f43963e;
                if (nVar != null) {
                    nVar.a(this.f43960b, this.f43959a, this.f43961c, str);
                }
                if (z10) {
                    return;
                }
                str3 = "RewardCampaignsResourceManager";
                str4 = "_";
                try {
                    b.this.a(this.f43964f, 1, this.f43962d, str, "", this.f43959a, str2);
                    return;
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Exception e11) {
                e = e11;
                str3 = "RewardCampaignsResourceManager";
                str4 = "_";
            }
            Exception exc = e;
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 205;
            Bundle bundle2 = new Bundle();
            bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f43959a);
            bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f43960b);
            bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f43961c);
            bundle2.putString("key", this.f43959a + str4 + this.f43961c + str4 + this.f43962d.getSecondRequestIndex());
            bundle2.putString("url", str);
            messageObtain2.setData(bundle2);
            b.this.f43941a.sendMessage(messageObtain2);
            if (this.f43963e != null) {
                try {
                    this.f43963e.a(str, this.f43961c, b.b(880005, new MBridgeIds(this.f43960b, this.f43959a, this.f43961c), "", exc, null));
                    str5 = str3;
                } catch (Exception e12) {
                    str5 = str3;
                    q0.b(str5, e12.getMessage());
                }
            } else {
                str5 = str3;
            }
            b.this.a(this.f43964f, 3, this.f43962d, str, exc.getLocalizedMessage(), this.f43959a, str2);
            if (MBridgeConstans.DEBUG) {
                q0.b(str5, exc.getLocalizedMessage());
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f43966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f43967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f43968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f43969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f43970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f43971f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f43972g;

        d(CampaignEx campaignEx, Context context, int i10, String str, String str2, String str3, String str4) {
            this.f43966a = campaignEx;
            this.f43967b = context;
            this.f43968c = i10;
            this.f43969d = str;
            this.f43970e = str2;
            this.f43971f = str3;
            this.f43972g = str4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f43966a == null || this.f43967b == null) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                nVar.j("m_download_end");
                Context context = this.f43967b;
                if (context != null) {
                    nVar.c(m0.s(context.getApplicationContext()));
                }
                nVar.d(this.f43968c);
                CampaignEx campaignEx = this.f43966a;
                if (campaignEx != null) {
                    nVar.b(campaignEx.getId());
                    nVar.n(this.f43966a.getRequestId());
                    nVar.k(this.f43966a.getCurrentLocalRid());
                    nVar.o(this.f43966a.getRequestIdNotice());
                }
                nVar.b("url", this.f43969d);
                nVar.t(this.f43969d);
                nVar.m(this.f43970e);
                nVar.u(this.f43971f);
                if (!TextUtils.isEmpty(this.f43972g)) {
                    nVar.q(this.f43972g);
                }
                nVar.e(1);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f43966a);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                }
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f43974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WindVaneWebView f43975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CampaignEx f43976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CopyOnWriteArrayList f43977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f43978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.videocommon.setting.c f43979f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f43980g;

        e(boolean z10, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, String str, com.mbridge.msdk.videocommon.setting.c cVar, String str2) {
            this.f43974a = z10;
            this.f43975b = windVaneWebView;
            this.f43976c = campaignEx;
            this.f43977d = copyOnWriteArrayList;
            this.f43978e = str;
            this.f43979f = cVar;
            this.f43980g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f43974a, this.f43975b, this.f43976c.getRewardTemplateMode().j(), 0, this.f43976c, (CopyOnWriteArrayList<CampaignEx>) this.f43977d, H5DownLoadManager.getInstance().getH5ResAddress(this.f43976c.getRewardTemplateMode().j()), this.f43978e, this.f43979f, this.f43980g, b.this.f43942b);
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f43982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f43983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f43984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f43985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f43986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f43987f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f43988g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f43989h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        CopyOnWriteArrayList<CampaignEx> f43990i;

        public f(boolean z10, boolean z11, int i10, int i11, String str, String str2, int i12, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f43982a = z10;
            this.f43983b = z11;
            this.f43984c = i10;
            this.f43985d = i11;
            this.f43986e = str;
            this.f43987f = str2;
            this.f43988g = i12;
            this.f43989h = copyOnWriteArrayList;
            this.f43990i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    public interface h {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar);
    }

    private static final class i implements H5DownLoadManager.IH5SourceDownloadListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f44013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f44014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f44015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f44016f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private n f44017g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f44018h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f44019i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f44011a = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f44020j = System.currentTimeMillis();

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f44021a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f44022b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44023c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44024d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44025e;

            a(int i10, long j10, String str, String str2, String str3) {
                this.f44021a = i10;
                this.f44022b = j10;
                this.f44023c = str;
                this.f44024d = str2;
                this.f44025e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (i.this.f44016f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f44021a, this.f44022b + "", this.f44023c, i.this.f44016f.getId(), i.this.f44014d, this.f44024d, "2");
                    nVar.n(i.this.f44016f.getRequestId());
                    nVar.k(i.this.f44016f.getCurrentLocalRid());
                    nVar.o(i.this.f44016f.getRequestIdNotice());
                    nVar.b(i.this.f44016f.getId());
                    nVar.a(i.this.f44016f.getAdSpaceT());
                    nVar.b("scenes", "1");
                    nVar.b("url", this.f44023c);
                    if (i.this.f44016f.getAdType() == 287) {
                        nVar.a(ExifInterface.GPS_MEASUREMENT_3D);
                    } else if (i.this.f44016f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    if (!TextUtils.isEmpty(this.f44025e)) {
                        nVar.q(this.f44025e);
                    }
                    b.b(nVar, i.this.f44016f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, i.this.f44014d, i.this.f44016f);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                    }
                }
            }
        }

        public i(int i10, String str, String str2, String str3, CampaignEx campaignEx, n nVar, Handler handler, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f44012b = i10;
            this.f44013c = str;
            this.f44014d = str2;
            this.f44015e = str3;
            this.f44016f = campaignEx;
            this.f44017g = nVar;
            this.f44018h = handler;
            this.f44019i = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, false);
            int i10 = this.f44012b;
            if (i10 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
                bundle.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
                bundle.putString("url", str);
                bundle.putString("message", str2);
                messageObtain.setData(bundle);
                this.f44018h.sendMessage(messageObtain);
                return;
            }
            if (i10 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
                bundle2.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                messageObtain2.setData(bundle2);
                this.f44018h.sendMessage(messageObtain2);
                if (this.f44011a) {
                    a(3, System.currentTimeMillis() - this.f44020j, str, "url download failed", "");
                    return;
                }
                return;
            }
            if (i10 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 205;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
            bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
            bundle3.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
            bundle3.putString("message", str2);
            messageObtain3.setData(bundle3);
            this.f44018h.sendMessage(messageObtain3);
            if (this.f44017g != null) {
                try {
                    this.f44017g.a(str, this.f44015e, b.b(880006, new MBridgeIds(this.f44013c, this.f44014d, this.f44015e), str2, null, null));
                } catch (Exception e10) {
                    q0.b("RewardCampaignsResourceManager", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z10) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            int i10 = this.f44012b;
            if (i10 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
                bundle.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f44018h.sendMessage(messageObtain);
                return;
            }
            if (i10 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
                bundle2.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f44018h.sendMessage(messageObtain2);
                if (this.f44011a) {
                    a(1, System.currentTimeMillis() - this.f44020j, str, "", str2);
                    return;
                }
                return;
            }
            if (i10 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44014d);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f44013c);
            bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44015e);
            bundle3.putString("key", this.f44014d + "_" + this.f44015e + "_" + this.f44016f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.f44018h.sendMessage(messageObtain3);
            n nVar = this.f44017g;
            if (nVar != null) {
                nVar.a(this.f44013c, this.f44014d, this.f44015e, str);
            }
        }

        public void a(boolean z10) {
            this.f44011a = z10;
        }

        private void a(int i10, long j10, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i10, j10, str, str2, str3));
        }
    }

    private static final class j implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f44027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f44031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f44032f;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f44033a;

            a(String str) {
                this.f44033a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.this.f44032f != null) {
                    try {
                        com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()));
                        q0.a("RewardCampaignsResourceManager", "campaign is null");
                        com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                        nVar.j("2000044");
                        nVar.c(m0.s(com.mbridge.msdk.foundation.controller.c.n().d()));
                        nVar.b(j.this.f44032f.getId());
                        nVar.i(j.this.f44032f.getImageUrl());
                        nVar.n(j.this.f44032f.getRequestId());
                        nVar.k(j.this.f44032f.getCurrentLocalRid());
                        nVar.o(j.this.f44032f.getRequestIdNotice());
                        nVar.u(j.this.f44029c);
                        nVar.m(this.f44033a);
                        nVar.b("scenes", "1");
                        nVarA.a(nVar);
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                        }
                    }
                }
            }
        }

        public j(Handler handler, int i10, String str, String str2, String str3, CampaignEx campaignEx) {
            this.f44027a = handler;
            this.f44028b = i10;
            this.f44030d = str;
            this.f44029c = str2;
            this.f44031e = str3;
            this.f44032f = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f44028b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44029c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44030d);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44031e);
            bundle.putString("key", this.f44029c + "_" + this.f44031e + "_" + this.f44032f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f44027a.sendMessage(messageObtain);
            a aVar = new a(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
            } else {
                aVar.run();
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            ResDownloadCheckManager.getInstance().setImageDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f44028b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44029c);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44030d);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44031e);
            bundle.putString("key", this.f44029c + "_" + this.f44031e + "_" + this.f44032f.getSecondRequestIndex());
            messageObtain.setData(bundle);
            this.f44027a.sendMessage(messageObtain);
        }
    }

    private static final class l implements H5DownLoadManager.ZipDownloadListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f44041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f44042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f44043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f44044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f44045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f44046g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Handler f44047h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private n f44048i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f44049j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f44040a = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f44050k = System.currentTimeMillis();

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f44051a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f44052b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44053c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44054d;

            a(int i10, String str, String str2, String str3) {
                this.f44051a = i10;
                this.f44052b = str;
                this.f44053c = str2;
                this.f44054d = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f44045f == null || l.this.f44041b == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                    nVar.j("m_download_end");
                    if (l.this.f44041b != null) {
                        nVar.c(m0.s(l.this.f44041b.getApplicationContext()));
                    }
                    nVar.d(this.f44051a);
                    if (l.this.f44045f != null) {
                        nVar.b(l.this.f44045f.getId());
                        nVar.n(l.this.f44045f.getRequestId());
                        nVar.k(l.this.f44045f.getCurrentLocalRid());
                        nVar.o(l.this.f44045f.getRequestIdNotice());
                    }
                    nVar.t(this.f44052b);
                    nVar.m(this.f44053c);
                    nVar.u(l.this.f44042c);
                    if (!TextUtils.isEmpty(this.f44054d)) {
                        nVar.q(this.f44054d);
                    }
                    nVar.e(2);
                    nVar.b("scenes", "1");
                    nVar.b("url", this.f44052b);
                    b.b(nVar, l.this.f44045f);
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, l.this.f44045f);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$l$b, reason: collision with other inner class name */
        class RunnableC0532b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f44056a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f44057b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44058c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44059d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44060e;

            RunnableC0532b(int i10, long j10, String str, String str2, String str3) {
                this.f44056a = i10;
                this.f44057b = j10;
                this.f44058c = str;
                this.f44059d = str2;
                this.f44060e = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.f44045f == null) {
                    return;
                }
                try {
                    com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n("m_download_end", this.f44056a, this.f44057b + "", this.f44058c, l.this.f44045f.getId(), l.this.f44042c, this.f44059d, "1");
                    nVar.n(l.this.f44045f.getRequestId());
                    nVar.k(l.this.f44045f.getCurrentLocalRid());
                    nVar.o(l.this.f44045f.getRequestIdNotice());
                    nVar.b(l.this.f44045f.getId());
                    nVar.a(l.this.f44045f.getAdSpaceT());
                    nVar.q(this.f44060e);
                    nVar.b("scenes", "1");
                    if (l.this.f44045f.getAdType() == 287) {
                        nVar.a(ExifInterface.GPS_MEASUREMENT_3D);
                    } else if (l.this.f44045f.getAdType() == 94) {
                        nVar.a("1");
                    }
                    nVar.b("url", this.f44058c);
                    nVar.e(3);
                    b.b(nVar, l.this.f44045f);
                    com.mbridge.msdk.foundation.same.report.g.a(nVar, l.this.f44042c, l.this.f44045f);
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                    }
                }
            }
        }

        public l(Context context, String str, String str2, String str3, CampaignEx campaignEx, int i10, Handler handler, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f44041b = context;
            this.f44043d = str;
            this.f44042c = str2;
            this.f44044e = str3;
            this.f44045f = campaignEx;
            this.f44046g = i10;
            this.f44047h = handler;
            this.f44048i = nVar;
            this.f44049j = copyOnWriteArrayList;
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onFailed(String str, String str2) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str2, false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f44050k;
            int i10 = this.f44046g;
            if (i10 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
                bundle.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
                bundle.putString("url", str2);
                bundle.putString("message", str);
                messageObtain.setData(bundle);
                this.f44047h.sendMessage(messageObtain);
                return;
            }
            if (i10 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
                bundle2.putString("url", str2);
                bundle2.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
                bundle2.putString("message", str);
                messageObtain2.setData(bundle2);
                this.f44047h.sendMessage(messageObtain2);
                if (this.f44040a) {
                    a(3, jCurrentTimeMillis, str2, "zip download failed", "");
                    return;
                }
                return;
            }
            if (i10 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 203;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
            bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
            bundle3.putString("url", str2);
            bundle3.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
            bundle3.putString("message", str);
            messageObtain3.setData(bundle3);
            this.f44047h.sendMessage(messageObtain3);
            if (this.f44048i != null) {
                try {
                    this.f44048i.a(str2, this.f44044e, b.b(880006, new MBridgeIds(this.f44043d, this.f44042c, this.f44044e), "", null, null));
                } catch (Exception e10) {
                    q0.b("RewardCampaignsResourceManager", e10.getMessage());
                }
            }
            a(3, str2, str, "");
        }

        @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.H5ResDownloadListerInter
        public void onSuccess(String str, String str2, boolean z10) {
            ResDownloadCheckManager.getInstance().setZipDownloadDone(str, true);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f44050k;
            int i10 = this.f44046g;
            if (i10 == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
                bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
                bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
                bundle.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.f44047h.sendMessage(messageObtain);
                return;
            }
            if (i10 == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
                bundle2.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
                bundle2.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
                bundle2.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.f44047h.sendMessage(messageObtain2);
                if (this.f44040a) {
                    a(1, jCurrentTimeMillis, str, "", str2);
                    return;
                }
                return;
            }
            if (i10 != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44042c);
            bundle3.putString(MBridgeConstans.PLACEMENT_ID, this.f44043d);
            bundle3.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44044e);
            bundle3.putString("key", this.f44042c + "_" + this.f44044e + "_" + this.f44045f.getSecondRequestIndex());
            messageObtain3.setData(bundle3);
            this.f44047h.sendMessage(messageObtain3);
            n nVar = this.f44048i;
            if (nVar != null) {
                nVar.a(this.f44043d, this.f44042c, this.f44044e, str);
            }
            if (z10) {
                return;
            }
            a(1, str, "", str2);
        }

        public void a(boolean z10) {
            this.f44040a = z10;
        }

        private void a(int i10, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new a(i10, str, str2, str3));
        }

        private void a(int i10, long j10, String str, String str2, String str3) {
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new RunnableC0532b(i10, j10, str, str2, str3));
        }
    }

    private static final class m extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f44062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ConcurrentHashMap<String, h> f44063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f44064c;

        public m(Looper looper) {
            super(looper);
            this.f44063b = new ConcurrentHashMap<>();
            this.f44064c = new ConcurrentHashMap<>();
        }

        public void a(String str, h hVar) {
            this.f44063b.put(str, hVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0368 A[Catch: Exception -> 0x0356, TRY_LEAVE, TryCatch #7 {Exception -> 0x0356, blocks: (B:165:0x033c, B:175:0x0368), top: B:246:0x00a3 }] */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v26 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v28 */
        /* JADX WARN: Type inference failed for: r10v33 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v38 */
        /* JADX WARN: Type inference failed for: r10v39 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v44 */
        /* JADX WARN: Type inference failed for: r10v5, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r12v1, types: [int] */
        /* JADX WARN: Type inference failed for: r12v11 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v7 */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r15v10 */
        /* JADX WARN: Type inference failed for: r15v14 */
        /* JADX WARN: Type inference failed for: r15v15 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v6 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r15v9 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v4 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6, types: [int] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /* JADX WARN: Type inference failed for: r6v9 */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r30) {
            /*
                Method dump skipped, instruction units count: 1202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.m.handleMessage(android.os.Message):void");
        }

        public void a(Context context) {
            this.f44062a = context;
        }

        public void a(String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            this.f44064c.put(str, copyOnWriteArrayList);
        }
    }

    public interface n {
        void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4);
    }

    public interface o {
        void a(String str, String str2, String str3, a.C0583a c0583a, com.mbridge.msdk.foundation.error.b bVar);

        void a(String str, String str2, String str3, String str4, String str5, a.C0583a c0583a);
    }

    private static class p extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f44065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Runnable f44066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f44067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f44068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f44069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final o f44070f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final WindVaneWebView f44071g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f44072h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f44073i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f44074j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final a.C0583a f44075k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final CampaignEx f44076l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f44077m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f44078n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f44079o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f44080p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Runnable f44081q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Runnable f44082r;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f44083a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a.C0583a f44084b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44085c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44086d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44087e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f44088f;

            a(o oVar, a.C0583a c0583a, String str, String str2, String str3, String str4) {
                this.f44083a = oVar;
                this.f44084b = c0583a;
                this.f44085c = str;
                this.f44086d = str2;
                this.f44087e = str3;
                this.f44088f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0583a c0583a;
                if (this.f44083a != null && (c0583a = this.f44084b) != null) {
                    c0583a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44085c + "_" + this.f44086d + "_" + this.f44087e, true);
                    o oVar = this.f44083a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f44085c);
                    sb2.append("_");
                    sb2.append(this.f44087e);
                    oVar.a(sb2.toString(), this.f44088f, this.f44085c, this.f44086d, this.f44087e, this.f44084b);
                }
                a.C0583a c0583a2 = this.f44084b;
                if (c0583a2 == null || (windVaneWebViewB = c0583a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e10.getMessage());
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$p$b, reason: collision with other inner class name */
        class RunnableC0533b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f44090a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a.C0583a f44091b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f44092c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f44093d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f44094e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f44095f;

            RunnableC0533b(o oVar, a.C0583a c0583a, String str, String str2, String str3, String str4) {
                this.f44090a = oVar;
                this.f44091b = c0583a;
                this.f44092c = str;
                this.f44093d = str2;
                this.f44094e = str3;
                this.f44095f = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0583a c0583a;
                if (this.f44090a != null && (c0583a = this.f44091b) != null) {
                    c0583a.a(true);
                    ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44092c + "_" + this.f44093d + "_" + this.f44094e, true);
                    o oVar = this.f44090a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f44092c);
                    sb2.append("_");
                    sb2.append(this.f44094e);
                    oVar.a(sb2.toString(), this.f44095f, this.f44092c, this.f44093d, this.f44094e, this.f44091b);
                }
                a.C0583a c0583a2 = this.f44091b;
                if (c0583a2 == null || (windVaneWebViewB = c0583a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e10.getMessage());
                    }
                }
            }
        }

        public p(Handler handler, Runnable runnable, boolean z10, boolean z11, String str, o oVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, a.C0583a c0583a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, long j10) {
            this.f44065a = handler;
            this.f44066b = runnable;
            this.f44067c = z10;
            this.f44068d = z11;
            this.f44069e = str;
            this.f44070f = oVar;
            this.f44071g = windVaneWebView;
            this.f44072h = str2;
            this.f44073i = str4;
            this.f44074j = str3;
            this.f44075k = c0583a;
            this.f44076l = campaignEx;
            this.f44077m = copyOnWriteArrayList;
            this.f44078n = j10;
            a aVar = new a(oVar, c0583a, str4, str, str2, str3);
            this.f44082r = aVar;
            this.f44081q = new RunnableC0533b(oVar, c0583a, str4, str, str2, str3);
            if (handler != null) {
                handler.postDelayed(aVar, 5000L);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i10) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.a(webView, i10);
            Handler handler2 = this.f44065a;
            if (handler2 != null && (runnable2 = this.f44081q) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.f44065a;
            if (handler3 != null && (runnable = this.f44082r) != null) {
                handler3.removeCallbacks(runnable);
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i10));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.f44076l, eVar);
            } catch (Throwable th) {
                q0.b("WindVaneWebView", th.getMessage());
            }
            if (this.f44080p) {
                return;
            }
            String str = this.f44073i + "_" + this.f44072h;
            if (i10 == 1) {
                Runnable runnable3 = this.f44066b;
                if (runnable3 != null && (handler = this.f44065a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44073i + "_" + this.f44069e + "_" + this.f44072h, true);
                a.C0583a c0583a = this.f44075k;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                if (this.f44067c) {
                    if (this.f44068d) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f44076l.getRequestIdNotice(), this.f44075k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f44076l.getRequestIdNotice(), this.f44075k);
                    }
                } else if (this.f44068d) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f44076l.getRequestIdNotice(), this.f44075k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f44076l.getRequestIdNotice(), this.f44075k);
                }
                o oVar = this.f44070f;
                if (oVar != null) {
                    oVar.a(str, this.f44074j, this.f44073i, this.f44069e, this.f44072h, this.f44075k);
                }
            } else if (this.f44070f != null) {
                this.f44070f.a(str, this.f44069e, this.f44072h, this.f44075k, b.b(880009, new MBridgeIds(this.f44074j, this.f44073i, this.f44069e), "readyState:" + i10, null, this.f44076l));
            }
            this.f44080p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.onPageFinished(webView, str);
            Handler handler2 = this.f44065a;
            if (handler2 != null && (runnable2 = this.f44082r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.f44079o) {
                return;
            }
            if (str.contains("wfr=1")) {
                Handler handler3 = this.f44065a;
                if (handler3 != null && (runnable = this.f44081q) != null) {
                    handler3.postDelayed(runnable, 5000L);
                }
            } else {
                String str2 = this.f44073i + "_" + this.f44072h;
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44073i + "_" + this.f44069e + "_" + this.f44072h, true);
                Runnable runnable3 = this.f44066b;
                if (runnable3 != null && (handler = this.f44065a) != null) {
                    handler.removeCallbacks(runnable3);
                }
                a.C0583a c0583a = this.f44075k;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                if (this.f44067c) {
                    if (this.f44076l.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f44076l.getRequestIdNotice(), this.f44075k);
                    } else {
                        com.mbridge.msdk.videocommon.a.b(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f44076l.getRequestIdNotice(), this.f44075k);
                    }
                } else if (this.f44076l.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f44076l.getRequestIdNotice(), this.f44075k);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f44076l.getRequestIdNotice(), this.f44075k);
                }
                o oVar = this.f44070f;
                if (oVar != null) {
                    oVar.a(str2, this.f44074j, this.f44073i, this.f44069e, this.f44072h, this.f44075k);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.f44079o = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44073i + "_" + this.f44069e + "_" + this.f44072h, false);
            Handler handler = this.f44065a;
            if (handler != null) {
                if (this.f44081q != null) {
                    handler.removeCallbacks(this.f44082r);
                }
                Runnable runnable = this.f44081q;
                if (runnable != null) {
                    this.f44065a.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.f44073i + "_" + this.f44072h;
                a.C0583a c0583a = this.f44075k;
                if (c0583a != null) {
                    c0583a.a(false);
                }
                if (this.f44070f != null) {
                    this.f44070f.a(str3, this.f44069e, str2, this.f44075k, b.b(880009, new MBridgeIds(this.f44074j, this.f44073i, this.f44069e), i10 + UserAuth.SUFFIX_SEPARATOR + str, null, this.f44076l));
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("WindVaneWebView", e10.getLocalizedMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44073i + "_" + this.f44069e + "_" + this.f44072h, false);
            Handler handler = this.f44065a;
            if (handler != null) {
                if (this.f44081q != null) {
                    handler.removeCallbacks(this.f44082r);
                }
                Runnable runnable = this.f44081q;
                if (runnable != null) {
                    this.f44065a.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.f44073i + "_" + this.f44072h;
                a.C0583a c0583a = this.f44075k;
                if (c0583a != null) {
                    c0583a.a(false);
                }
                if (this.f44070f != null) {
                    MBridgeIds mBridgeIds = new MBridgeIds(this.f44074j, this.f44073i, this.f44069e);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("onReceivedSslError:");
                    sb2.append(sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError()));
                    this.f44070f.a(str, this.f44069e, this.f44072h, this.f44075k, b.b(880009, mBridgeIds, sb2.toString(), null, this.f44076l));
                }
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("WindVaneWebView", e10.getLocalizedMessage());
                }
            }
        }
    }

    private static class q extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f44097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f44098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WindVaneWebView f44099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f44100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f44101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final a.C0583a f44102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final CampaignEx f44103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f44104h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f44105i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f44106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f44107k;

        public q(String str, boolean z10, WindVaneWebView windVaneWebView, String str2, String str3, a.C0583a c0583a, CampaignEx campaignEx, boolean z11, String str4) {
            this.f44098b = z10;
            this.f44099c = windVaneWebView;
            this.f44100d = str2;
            this.f44101e = str3;
            this.f44102f = c0583a;
            this.f44103g = campaignEx;
            this.f44097a = str;
            this.f44104h = z11;
            this.f44105i = str4;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i10) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                eVar.a("result", Integer.valueOf(i10));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.f44103g, eVar);
            } catch (Throwable th) {
                q0.b("WindVaneWebView", th.getMessage());
            }
            if (this.f44107k) {
                return;
            }
            if (this.f44099c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f44097a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i10);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f44099c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e10.getLocalizedMessage());
                    }
                }
            }
            String str = this.f44101e + "_" + this.f44103g.getId() + "_" + this.f44103g.getRequestId() + "_" + this.f44100d;
            if (i10 == 1) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44101e + "_" + this.f44105i + "_" + this.f44100d, true);
                a.C0583a c0583a = this.f44102f;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                if (this.f44098b) {
                    if (this.f44103g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(str, this.f44102f, false, this.f44104h);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str, this.f44102f, false, this.f44104h);
                    }
                } else if (this.f44103g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(str, this.f44102f, false, this.f44104h);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str, this.f44102f, false, this.f44104h);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44101e + "_" + this.f44105i + "_" + this.f44100d, false);
                a.C0583a c0583a2 = this.f44102f;
                if (c0583a2 != null) {
                    c0583a2.a(false);
                }
            }
            this.f44107k = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            if (this.f44106j) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.f44099c != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.f44097a);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f44099c, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("WindVaneWebView", e10.getLocalizedMessage());
                        }
                    }
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44101e + "_" + this.f44105i + "_" + this.f44100d, true);
                a.C0583a c0583a = this.f44102f;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                String str2 = this.f44101e + "_" + this.f44103g.getId() + "_" + this.f44103g.getRequestId() + "_" + this.f44100d;
                if (this.f44098b) {
                    if (this.f44103g.isBidCampaign()) {
                        com.mbridge.msdk.videocommon.a.a(MBSupportMuteAdType.INTERSTITIAL_VIDEO, this.f44103g.getRequestIdNotice(), this.f44102f);
                    } else {
                        com.mbridge.msdk.videocommon.a.a(str2, this.f44102f, false, this.f44104h);
                    }
                } else if (this.f44103g.isBidCampaign()) {
                    com.mbridge.msdk.videocommon.a.a(94, this.f44103g.getRequestIdNotice(), this.f44102f);
                } else {
                    com.mbridge.msdk.videocommon.a.a(str2, this.f44102f, false, this.f44104h);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.f44106j = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f44101e + "_" + this.f44105i + "_" + this.f44100d, false);
            a.C0583a c0583a = this.f44102f;
            if (c0583a != null) {
                c0583a.a(false);
            }
            if (this.f44099c != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.f44097a);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f44099c, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("WindVaneWebView", e10.getLocalizedMessage());
                    }
                }
            }
        }
    }

    private static final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f44108a = new b(null);
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i10) {
        if (i10 == 200) {
            return 880004;
        }
        if (i10 == 201) {
            return 880007;
        }
        if (i10 != 203) {
            return i10 != 205 ? 880024 : 880005;
        }
        return 880006;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String d(int i10) {
        return i10 != 200 ? i10 != 201 ? i10 != 203 ? i10 != 205 ? "unknown" : "tpl" : C3445d4.D : "zip/html" : "video";
    }

    private b() {
        this.f43943c = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
        this.f43944d = "down_type";
        this.f43945e = "h3c";
        this.f43946f = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        f43940g = new ConcurrentHashMap<>();
        handlerThread.start();
        this.f43941a = new m(handlerThread.getLooper());
    }

    public void c() {
    }

    public static b b() {
        return r.f44108a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.mbridge.msdk.foundation.entity.n nVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                nVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                nVar.r(aVarC.f());
            }
        } catch (Exception e10) {
            q0.b("RewardCampaignsResourceManager", e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.mbridge.msdk.foundation.error.b b(int i10, MBridgeIds mBridgeIds, String str, Throwable th, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(i10);
        bVar.a(mBridgeIds);
        bVar.a(th);
        bVar.c(str);
        bVar.a(campaignEx);
        return bVar;
    }

    private static final class k implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f44035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f44036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f44037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f44038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f44039e;

        public k(Handler handler, String str, String str2, String str3, String str4) {
            this.f44035a = handler;
            this.f44037c = str;
            this.f44036b = str2;
            this.f44038d = str3;
            this.f44039e = str4;
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44036b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44037c);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44038d);
            bundle.putString("key", this.f44039e);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.f44035a.sendMessage(messageObtain);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
            ResDownloadCheckManager.getInstance().setVideoDownloadDone(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f44036b);
            bundle.putString(MBridgeConstans.PLACEMENT_ID, this.f44037c);
            bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, this.f44038d);
            bundle.putString("url", str2);
            bundle.putString("key", this.f44039e);
            bundle.putString("message", str);
            messageObtain.setData(bundle);
            this.f44035a.sendMessage(messageObtain);
        }
    }

    public synchronized void a(Context context, boolean z10, int i10, boolean z11, int i11, String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, h hVar, n nVar) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        String str4 = str2 + "_" + str3 + "_" + copyOnWriteArrayList2.get(0).getSecondRequestIndex();
        f43940g.put(str4, new f(z10, z11, i10, copyOnWriteArrayList2.size(), str2, str3, i11, copyOnWriteArrayList2));
        this.f43941a.a(str4, hVar);
        this.f43941a.a(context);
        this.f43941a.a(str4, copyOnWriteArrayList2);
        this.f43941a.post(new a(copyOnWriteArrayList2, context, str2, i11, str, str3, str4, nVar));
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.reward.adapter.b$b, reason: collision with other inner class name */
    class C0531b implements z.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f43956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f43957b;

        C0531b(int i10, CampaignEx campaignEx) {
            this.f43956a = i10;
            this.f43957b = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.tools.z.c
        public void a(String str, String str2, String str3, String str4, boolean z10) {
            if (z10) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
                int i10 = this.f43956a;
                if (i10 == 0) {
                    nVar.e(1);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i10 == 1) {
                    nVar.e(2);
                    nVar.d(1);
                    nVar.j("m_download_end");
                } else if (i10 == 2) {
                    nVar.e(3);
                    nVar.d(1);
                    nVar.j("m_download_end");
                    nVar.b(this.f43957b.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
                    nVar.f("1");
                }
                nVar.o(this.f43957b.getRequestIdNotice());
                nVar.b("url", str);
                nVar.b("scenes", "1");
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f43957b);
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e10.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.z.c
        public void a(String str, DownloadError downloadError) {
            String message = "";
            if (downloadError != null) {
                try {
                    if (downloadError.getException() != null) {
                        message = downloadError.getException().getMessage();
                    }
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        e10.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
            int i10 = this.f43956a;
            if (i10 == 0) {
                nVar.e(1);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i10 == 1) {
                nVar.e(2);
                nVar.d(3);
                nVar.j("m_download_end");
            } else if (i10 == 2) {
                nVar.e(3);
                nVar.d(3);
                nVar.j("m_download_end");
                nVar.b(this.f43957b.isMraid() ? com.mbridge.msdk.foundation.entity.n.N : com.mbridge.msdk.foundation.entity.n.O);
                nVar.f("1");
            }
            b.b(nVar, this.f43957b);
            nVar.o(this.f43957b.getRequestIdNotice());
            nVar.m(message);
            nVar.b("scenes", "1");
            nVar.b("url", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(nVar, this.f43957b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, CampaignEx campaignEx, String str, String str2) {
        z.a(i10, str, str2, new C0531b(i10, campaignEx), campaignEx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, CampaignEx campaignEx, String str4, n nVar, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || campaignEx.isMraid()) {
            return;
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVarA = a(campaignEx, 3);
        if (str4.contains(".zip") && str4.contains(ResourceManager.KEY_MD5FILENAME)) {
            boolean zIsEmpty = TextUtils.isEmpty(H5DownLoadManager.getInstance().getH5ResAddress(str4));
            try {
                l lVar = new l(context, str, str2, str3, campaignEx, 497, this.f43941a, nVar, copyOnWriteArrayList);
                lVar.a(zIsEmpty);
                H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, lVar);
                return;
            } catch (Exception e10) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(HTMLResourceManager.getInstance().getHtmlContentFromUrl(str4));
        try {
            i iVar = new i(497, str, str2, str3, campaignEx, nVar, this.f43941a, copyOnWriteArrayList);
            iVar.a(zIsEmpty2);
            H5DownLoadManager.getInstance().downloadH5Res(cVarA, str4, iVar);
        } catch (Exception e11) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardCampaignsResourceManager", e11.getLocalizedMessage());
            }
        }
    }

    private static class g extends com.mbridge.msdk.mbsignalcommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f43991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f43992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f43993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f43994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f43995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f43996f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f43997g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f43998h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f43999i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private a.C0583a f44000j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CampaignEx f44001k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CopyOnWriteArrayList<CampaignEx> f44002l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private com.mbridge.msdk.videocommon.setting.c f44003m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final o f44004n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f44005o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f44006p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f44007q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44008r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f44009s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f44010t;

        public g(boolean z10, Handler handler, Runnable runnable, boolean z11, boolean z12, int i10, String str, String str2, String str3, String str4, a.C0583a c0583a, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, o oVar, boolean z13, long j10) {
            this.f43991a = handler;
            this.f43992b = runnable;
            this.f43993c = z11;
            this.f43994d = z12;
            this.f43995e = i10;
            this.f43996f = str;
            this.f43998h = str2;
            this.f43997g = str3;
            this.f43999i = str4;
            this.f44000j = c0583a;
            this.f44001k = campaignEx;
            this.f44002l = copyOnWriteArrayList;
            this.f44003m = cVar;
            this.f44004n = oVar;
            this.f44005o = z13;
            this.f44009s = z10;
            this.f44010t = j10;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i10) {
            Runnable runnable;
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                eVar.a("result", Integer.valueOf(i10));
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", this.f44001k, eVar);
            } catch (Throwable th) {
                q0.b("RVWindVaneWebView", th.getMessage());
            }
            if (this.f44007q) {
                return;
            }
            String str = this.f43997g + "_" + this.f43996f;
            if (i10 == 1) {
                if (this.f44005o) {
                    com.mbridge.msdk.videocommon.a.d(this.f43997g + "_" + this.f43999i);
                } else {
                    com.mbridge.msdk.videocommon.a.c(this.f43997g + "_" + this.f43999i);
                }
                com.mbridge.msdk.videocommon.a.a(this.f43997g + "_" + this.f43999i + "_" + this.f43996f, this.f44000j, true, this.f44005o);
                Handler handler = this.f43991a;
                if (handler != null && (runnable = this.f43992b) != null) {
                    handler.removeCallbacks(runnable);
                }
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f43997g + "_" + this.f43999i + "_" + this.f43996f, true);
                a.C0583a c0583a = this.f44000j;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                o oVar = this.f44004n;
                if (oVar != null) {
                    oVar.a(str, this.f43998h, this.f43997g, this.f43999i, this.f43996f, this.f44000j);
                }
            } else {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f43997g + "_" + this.f43999i + "_" + this.f43996f, false);
                a.C0583a c0583a2 = this.f44000j;
                if (c0583a2 != null) {
                    c0583a2.a(false);
                }
                if (this.f44004n != null) {
                    this.f44004n.a(str, this.f43999i, this.f43996f, this.f44000j, b.b(880008, new MBridgeIds(this.f43998h, this.f43997g, this.f43999i), "readyState:" + i10, null, this.f44001k));
                }
            }
            this.f44007q = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            super.onPageFinished(webView, str);
            if (this.f44006p) {
                return;
            }
            String str2 = this.f43997g + "_" + this.f43996f;
            if (!str.contains("wfr=1")) {
                ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f43997g + "_" + this.f43999i + "_" + this.f43996f, true);
                Handler handler = this.f43991a;
                if (handler != null && (runnable = this.f43992b) != null) {
                    handler.removeCallbacks(runnable);
                }
                a.C0583a c0583a = this.f44000j;
                if (c0583a != null) {
                    c0583a.a(true);
                }
                o oVar = this.f44004n;
                if (oVar != null) {
                    oVar.a(str2, this.f43998h, this.f43997g, this.f43999i, this.f43996f, this.f44000j);
                }
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
            this.f44006p = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            super.onReceivedError(webView, i10, str, str2);
            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(this.f43997g + "_" + this.f43999i + "_" + this.f43996f, false);
            if (this.f44004n != null) {
                String str3 = this.f43997g + "_" + this.f43996f;
                a.C0583a c0583a = this.f44000j;
                if (c0583a != null) {
                    c0583a.a(false);
                }
                this.f44004n.a(str3, this.f43999i, this.f43996f, this.f44000j, b.b(880008, new MBridgeIds(this.f43998h, this.f43997g, this.f43999i), "onReceivedError： " + i10 + "  " + str, null, this.f44001k));
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void onRenderProcessGone(WebView webView) {
            if (webView != null) {
                try {
                    com.mbridge.msdk.video.bt.component.d.c().c(this.f43997g, this.f43999i);
                } catch (Throwable th) {
                    q0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(WebView webView, String str, String str2, int i10, int i11) {
            boolean z10 = true;
            if (i10 == 1) {
                try {
                    com.mbridge.msdk.reward.controller.a aVar = new com.mbridge.msdk.reward.controller.a();
                    aVar.e(false);
                    if (i11 != 2) {
                        z10 = false;
                    }
                    aVar.d(z10);
                    aVar.c(str, str2);
                    aVar.a(new com.mbridge.msdk.video.bt.module.orglistener.a(null));
                    aVar.a(false, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(0, i11, str2, true, 1));
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        q0.b("RVWindVaneWebView", e10.getMessage());
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.a
        public void a(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.mbridge.msdk.video.bt.component.d.c().b(obj, strOptString);
                    String strF = com.mbridge.msdk.video.bt.component.d.c().f(strOptString);
                    CampaignEx campaignExC = com.mbridge.msdk.video.bt.component.d.c().c(strOptString);
                    com.mbridge.msdk.videocommon.setting.c cVarD = com.mbridge.msdk.video.bt.component.d.c().d(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(campaignExC);
                    WindVaneWebView windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f43672b;
                    if (windVaneWebView != null) {
                        b.b().a(this.f44009s, windVaneWebView, campaignExC, (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, cVarD, strF, strOptString, this.f44008r == 0 ? 3 : 6);
                        this.f44008r++;
                    }
                } catch (Throwable th) {
                    q0.b("RVWindVaneWebView", th.getMessage());
                }
            }
        }
    }

    public synchronized void a(Context context, CampaignEx campaignEx, String str, String str2, String str3, n nVar) {
        try {
            this.f43941a.a(context);
            if (campaignEx != null) {
                String cMPTEntryUrl = campaignEx.getCMPTEntryUrl();
                if (campaignEx.isDynamicView()) {
                    if (v0.b(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW, cMPTEntryUrl)) {
                        a(0, campaignEx, campaignEx.getMof_tplid() + "", cMPTEntryUrl);
                    }
                    ResDownloadCheckManager.getInstance().setZipDownloadDone(cMPTEntryUrl, true);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 105;
                    Bundle bundle = new Bundle();
                    bundle.putString(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                    bundle.putString(MBridgeConstans.PLACEMENT_ID, str);
                    bundle.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str3);
                    bundle.putString("key", str2 + "_" + str3 + "_" + campaignEx.getSecondRequestIndex());
                    bundle.putString("url", cMPTEntryUrl);
                    messageObtain.setData(bundle);
                    this.f43941a.sendMessage(messageObtain);
                    if (nVar != null) {
                        nVar.a(str, str2, str3, cMPTEntryUrl);
                    }
                    return;
                }
            }
            if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid());
                    if (cVarB == null) {
                        cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.c cVar = cVarB;
                    cVar.a(campaignEx);
                    cVar.e(1);
                    cVar.f(a(campaignEx));
                    H5DownLoadManager.getInstance().downloadH5Res(cVar, campaignEx.getCMPTEntryUrl(), new c(str2, str, str3, campaignEx, nVar, context));
                } catch (Exception e10) {
                    q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, int i10, CampaignEx campaignEx, String str, String str2, String str3, String str4) {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new d(campaignEx, context, i10, str, str2, str3, str4));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4 A[Catch: all -> 0x003c, TryCatch #7 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008a, B:29:0x0090, B:31:0x0096, B:34:0x00a5, B:36:0x00db, B:38:0x00f1, B:63:0x01b0, B:65:0x01b4, B:67:0x01bf, B:33:0x009f, B:60:0x0166, B:47:0x010d, B:49:0x011d, B:51:0x012f), top: B:81:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01bf A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x000b, B:5:0x0023, B:8:0x002b, B:16:0x0047, B:26:0x008a, B:29:0x0090, B:31:0x0096, B:34:0x00a5, B:36:0x00db, B:38:0x00f1, B:63:0x01b0, B:65:0x01b4, B:67:0x01bf, B:33:0x009f, B:60:0x0166, B:47:0x010d, B:49:0x011d, B:51:0x012f), top: B:81:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(boolean r24, android.os.Handler r25, boolean r26, boolean r27, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r28, java.lang.String r29, int r30, com.mbridge.msdk.foundation.entity.CampaignEx r31, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, com.mbridge.msdk.videocommon.setting.c r38, com.mbridge.msdk.reward.adapter.b.o r39) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01db A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0201 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x000d, B:7:0x0033, B:13:0x004b, B:15:0x007e, B:18:0x008b, B:20:0x00a6, B:22:0x00ac, B:24:0x00b6, B:27:0x00bd, B:29:0x00c3, B:30:0x00cd, B:32:0x00d3, B:34:0x00e7, B:36:0x00f5, B:38:0x00fe, B:39:0x0102, B:42:0x0113, B:44:0x0161, B:46:0x0175, B:48:0x0195, B:57:0x01db, B:58:0x01fd, B:60:0x0201, B:41:0x010c), top: B:67:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(boolean r27, android.os.Handler r28, boolean r29, boolean r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, int r36, com.mbridge.msdk.foundation.entity.CampaignEx r37, java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r38, java.lang.String r39, java.lang.String r40, com.mbridge.msdk.videocommon.setting.c r41, com.mbridge.msdk.reward.adapter.b.o r42, boolean r43) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.b.a(boolean, android.os.Handler, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.mbridge.msdk.foundation.entity.CampaignEx, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, com.mbridge.msdk.videocommon.setting.c, com.mbridge.msdk.reward.adapter.b$o, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10, WindVaneWebView windVaneWebView, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.videocommon.setting.c cVar, String str, String str2, int i10) {
        if (windVaneWebView != null) {
            if (campaignEx != null && cVar != null && campaignEx.getRewardTemplateMode() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e10) {
                        if (MBridgeConstans.DEBUG) {
                            q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
                            return;
                        }
                        return;
                    }
                }
                if (!TextUtils.isEmpty(campaignEx.getRewardTemplateMode().j()) && campaignEx.getRewardTemplateMode().j().contains(CampaignEx.KEY_IS_CMPT_ENTRY)) {
                    q0.a("RewardCampaignsResourceManager", "getTeamplateUrl contains cmpt=1");
                    return;
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new e(z10, windVaneWebView, campaignEx, copyOnWriteArrayList, str, cVar, str2), i10 * 1000);
                    return;
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e11) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("RewardCampaignsResourceManager", e11.getLocalizedMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10, WindVaneWebView windVaneWebView, String str, int i10, CampaignEx campaignEx, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, String str2, String str3, com.mbridge.msdk.videocommon.setting.c cVar, String str4, boolean z11) {
        com.mbridge.msdk.video.signal.impl.k kVar;
        String requestId;
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", campaignEx, eVar);
            a.C0583a c0583a = new a.C0583a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.mbridge.msdk.foundation.controller.c.n().d());
            if (campaignEx != null) {
                windVaneWebView2.setLocalRequestId(campaignEx.getCurrentLocalRid());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c0583a.a(windVaneWebView2);
            String requestId2 = "";
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayListB = com.mbridge.msdk.videocommon.download.b.getInstance().b(str3);
                if (copyOnWriteArrayListB != null && copyOnWriteArrayListB.size() > 0) {
                    for (int i11 = 0; i11 < copyOnWriteArrayList.size(); i11++) {
                        CampaignEx campaignEx2 = copyOnWriteArrayList.get(i11);
                        for (CampaignEx campaignEx3 : copyOnWriteArrayListB) {
                            if (campaignEx3.getId().equals(campaignEx2.getId()) && campaignEx3.getRequestId().equals(campaignEx2.getRequestId())) {
                                campaignEx2.setReady(true);
                                copyOnWriteArrayList.set(i11, campaignEx2);
                            }
                        }
                    }
                }
                com.mbridge.msdk.video.signal.impl.k kVar2 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx, copyOnWriteArrayList);
                requestId = copyOnWriteArrayList.get(0).getRequestId();
                kVar = kVar2;
            } else {
                com.mbridge.msdk.video.signal.impl.k kVar3 = new com.mbridge.msdk.video.signal.impl.k(null, campaignEx);
                if (campaignEx != null) {
                    requestId2 = campaignEx.getRequestId();
                }
                kVar = kVar3;
                requestId = requestId2;
            }
            kVar.g(i10);
            kVar.setUnitId(str3);
            kVar.c(str4);
            kVar.setRewardUnitSetting(cVar);
            kVar.d(z10);
            windVaneWebView2.setWebViewListener(new q(str4, false, windVaneWebView, str, str3, c0583a, campaignEx, z11, requestId));
            windVaneWebView2.setObject(kVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(requestId);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("RewardCampaignsResourceManager", e10.getLocalizedMessage());
            }
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                q0.b("RewardCampaignsResourceManager", th.getMessage());
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(CampaignEx campaignEx, int i10) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVarB = campaignEx != null ? com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid()) : null;
        if (cVarB == null) {
            cVarB = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        cVarB.a(campaignEx);
        cVarB.f(a(campaignEx));
        cVarB.e(i10);
        return cVarB;
    }
}
