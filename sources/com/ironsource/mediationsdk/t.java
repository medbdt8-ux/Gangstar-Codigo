package com.ironsource.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.datasource.cache.ContentMetadata;
import com.ironsource.A5;
import com.ironsource.C3408b1;
import com.ironsource.C3454dd;
import com.ironsource.C3536ia;
import com.ironsource.C3633o4;
import com.ironsource.C3820z5;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3757va;
import com.ironsource.InterfaceC3801y3;
import com.ironsource.M8;
import com.ironsource.Td;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class t extends A implements RewardedVideoSmashListener, InterfaceC3801y3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f38269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterfaceC3757va f38270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Timer f38271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f38273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f38274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C3454dd f38275n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f38277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONObject f38278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f38279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f38280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f38281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f38282u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f38283v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final M8.a f38284w;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i10;
            boolean z10;
            t tVar = t.this;
            b bVar = tVar.f38269h;
            b bVar2 = b.LOAD_IN_PROGRESS;
            String str = "Rewarded Video - load instance time out";
            if (bVar == bVar2 || bVar == b.INIT_IN_PROGRESS) {
                if (bVar == bVar2) {
                    i10 = 1025;
                } else {
                    i10 = IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT;
                    str = "Rewarded Video - init instance time out";
                }
                tVar.a(b.NOT_LOADED);
                z10 = true;
            } else {
                z10 = false;
                i10 = 510;
            }
            t.this.a(str);
            if (!z10) {
                t.this.a(A5.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1025}, new Object[]{"duration", Long.valueOf(t.this.v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, t.this.f38269h.name()}});
                return;
            }
            t.this.a(A5.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i10)}, new Object[]{"duration", Long.valueOf(t.this.v())}});
            t.this.a(A5.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i10)}, new Object[]{"reason", str}, new Object[]{"duration", Long.valueOf(t.this.v())}});
            t tVar2 = t.this;
            tVar2.f38270i.d(tVar2);
        }
    }

    protected enum b {
        NO_INIT,
        INIT_IN_PROGRESS,
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS,
        ENDED
    }

    public t(String str, String str2, NetworkSettings networkSettings, InterfaceC3757va interfaceC3757va, int i10, AbstractAdapter abstractAdapter, int i11) {
        super(new C3408b1(networkSettings, networkSettings.getRewardedVideoSettings(), IronSource.a.REWARDED_VIDEO), abstractAdapter);
        this.f38281t = new Object();
        this.f38282u = new Object();
        this.f38284w = Ib.O().h();
        this.f38273l = str;
        this.f38274m = str2;
        this.f38270i = interfaceC3757va;
        this.f38271j = null;
        this.f38272k = i10;
        this.f37777f = i11;
        this.f38269h = b.NO_INIT;
        this.f38283v = 0L;
        if (r()) {
            t();
        }
    }

    private void C() {
        try {
            String pluginType = ConfigFile.getConfigFile().getPluginType();
            if (TextUtils.isEmpty(pluginType)) {
                return;
            }
            this.f37772a.setPluginData(pluginType);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            a("setCustomParams() " + th.getMessage());
        }
    }

    private void D() {
        synchronized (this.f38282u) {
            Timer timer = new Timer();
            this.f38271j = timer;
            timer.schedule(new a(), this.f38272k * 1000);
        }
    }

    private void E() {
        synchronized (this.f38282u) {
            try {
                Timer timer = this.f38271j;
                if (timer != null) {
                    timer.cancel();
                    this.f38271j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean c(A5 a52) {
        return a52 == A5.RV_BUSINESS_INSTANCE_LOAD || a52 == A5.RV_BUSINESS_INSTANCE_LOAD_SUCCESS || a52 == A5.RV_INSTANCE_LOAD_FAILED || a52 == A5.RV_INSTANCE_LOAD_FAILED_REASON || a52 == A5.RV_INSTANCE_LOAD_NO_FILL || a52 == A5.RV_BUSINESS_INSTANCE_OPENED || a52 == A5.RV_INSTANCE_CLOSED || a52 == A5.RV_INSTANCE_SHOW || a52 == A5.RV_INSTANCE_SHOW_FAILED || a52 == A5.RV_BUSINESS_INSTANCE_CLICKED || a52 == A5.RV_BUSINESS_INSTANCE_REWARDED;
    }

    public boolean A() {
        if (this.f38269h != b.LOADED) {
            return false;
        }
        try {
            return this.f37772a.isRewardedVideoAvailable(this.f37775d);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("isReadyToShow exception: " + th.getLocalizedMessage());
            a(A5.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 5002}, new Object[]{"reason", th.getLocalizedMessage()}});
            return false;
        }
    }

    public void B() {
        a(A5.RV_CAP_SESSION);
    }

    public void a(String str, JSONObject jSONObject) {
        b bVar;
        b bVar2;
        a("loadVideo() auctionId: " + this.f38277p + " state: " + this.f38269h);
        this.f37778g = null;
        a(false);
        synchronized (this.f38281t) {
            try {
                bVar = this.f38269h;
                bVar2 = b.LOAD_IN_PROGRESS;
                if (bVar != bVar2 && bVar != b.SHOW_IN_PROGRESS) {
                    a(bVar2);
                }
            } finally {
            }
        }
        if (bVar == bVar2) {
            a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_loadInProgress)}, new Object[]{"reason", "load during load"}});
            return;
        }
        if (bVar == b.SHOW_IN_PROGRESS) {
            a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showInProgress)}, new Object[]{"reason", "load during show"}});
            return;
        }
        D();
        this.f38276o = new Date().getTime();
        a(A5.RV_BUSINESS_INSTANCE_LOAD);
        try {
            if (p()) {
                this.f37772a.loadRewardedVideoForBidding(this.f37775d, jSONObject, str, this);
            } else {
                C();
                this.f37772a.initAndLoadRewardedVideo(this.f38273l, this.f38274m, this.f37775d, jSONObject, this);
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("loadVideo exception: " + th.getLocalizedMessage());
            a(A5.TROUBLESHOOTING_RV_SMASH_UNEXPECTED_EXCEPTION, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(p() ? IronSourceConstants.errorCode_loadException : IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", th.getLocalizedMessage()}});
        }
    }

    public void b(boolean z10) {
        b(A5.RV_INSTANCE_SHOW_CHANCE, new Object[][]{new Object[]{"status", z10 ? "true" : TJAdUnitConstants.String.FALSE}});
    }

    @Override // com.ironsource.InterfaceC3801y3
    public void collectBiddingData(AdData adData, @NotNull Context context, @NotNull BiddingDataCallback biddingDataCallback) {
        a(A5.RV_INSTANCE_COLLECT_TOKEN);
        try {
            this.f37772a.collectRewardedVideoBiddingData(this.f37775d, adData != null ? C3536ia.a(adData.getAdUnitData()) : null, biddingDataCallback);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("collectBiddingData exception: " + th.getLocalizedMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    @Override // com.ironsource.mediationsdk.A
    public IronSource.a d() {
        return IronSource.a.REWARDED_VIDEO;
    }

    @Override // com.ironsource.mediationsdk.A
    public String k() {
        return "LWSProgRvSmash";
    }

    @Override // com.ironsource.mediationsdk.A
    public int l() {
        return 2;
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClicked() {
        a("onRewardedVideoAdClicked");
        this.f38270i.b(this, this.f38275n);
        b(A5.RV_BUSINESS_INSTANCE_CLICKED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdClosed() {
        a("onRewardedVideoAdClosed");
        synchronized (this.f38281t) {
            try {
                if (this.f38269h == b.SHOW_IN_PROGRESS) {
                    a(b.ENDED);
                    this.f38283v = new Date().getTime();
                    this.f38270i.c(this);
                    return;
                }
                b(A5.RV_INSTANCE_CLOSED);
                a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_adClosed)}, new Object[]{"reason", "adClosed: " + this.f38269h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdEnded() {
        a("onRewardedVideoAdEnded");
        this.f38270i.e(this);
        b(A5.RV_INSTANCE_ENDED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdOpened() {
        a("onRewardedVideoAdOpened");
        this.f38270i.f(this);
        b(A5.RV_BUSINESS_INSTANCE_OPENED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdRewarded() {
        a("onRewardedVideoAdRewarded");
        long time = new Date().getTime();
        this.f38270i.a(this, this.f38275n);
        Map<String, Object> mapM = m();
        C3454dd c3454dd = this.f38275n;
        if (c3454dd != null) {
            mapM.put("placement", c3454dd.c());
            mapM.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f38275n.f());
            mapM.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f38275n.e()));
        }
        if (!TextUtils.isEmpty(r.m().l())) {
            mapM.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, r.m().l());
        }
        if (r.m().r() != null) {
            for (String str : r.m().r().keySet()) {
                mapM.put(ContentMetadata.KEY_CUSTOM_PREFIX + str, r.m().r().get(str));
            }
        }
        if (!TextUtils.isEmpty(this.f38277p)) {
            mapM.put("auctionId", this.f38277p);
        }
        JSONObject jSONObject = this.f38278q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM.put("genericParams", this.f38278q);
        }
        A5 a52 = A5.RV_BUSINESS_INSTANCE_REWARDED;
        if (c(a52)) {
            Td.i().a(mapM, this.f38279r, this.f38280s);
        }
        mapM.put("sessionDepth", Integer.valueOf(this.f37777f));
        C3820z5 c3820z5 = new C3820z5(a52, new JSONObject(mapM));
        c3820z5.a(IronSourceConstants.EVENTS_TRANS_ID, IronSourceUtils.a(c3820z5.d(), c()));
        long j10 = this.f38283v;
        if (j10 != 0) {
            long j11 = time - j10;
            a("onRewardedVideoAdRewarded timeAfterClosed=" + j11);
            c3820z5.a("duration", Long.valueOf(j11));
        }
        Td.i().a(c3820z5);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdShowFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        b(A5.RV_INSTANCE_SHOW_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
        synchronized (this.f38281t) {
            try {
                if (this.f38269h == b.SHOW_IN_PROGRESS) {
                    a(b.ENDED);
                    this.f38270i.a(ironSourceError, this);
                    return;
                }
                a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_showFailed)}, new Object[]{"reason", "showFailed: " + this.f38269h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdStarted() {
        a("onRewardedVideoAdStarted");
        this.f38270i.b(this);
        b(A5.RV_INSTANCE_STARTED);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAdVisible() {
        a("onRewardedVideoAdVisible");
        b(A5.RV_INSTANCE_VISIBLE);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoAvailabilityChanged(boolean z10) {
        boolean z11;
        a("onRewardedVideoAvailabilityChanged available=" + z10 + " state=" + this.f38269h.name());
        synchronized (this.f38281t) {
            try {
                if (this.f38269h == b.LOAD_IN_PROGRESS) {
                    a(z10 ? b.LOADED : b.NOT_LOADED);
                    z11 = false;
                } else {
                    z11 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z11) {
            if (z10) {
                a(A5.RV_INSTANCE_AVAILABILITY_TRUE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, this.f38269h.name()}});
                return;
            } else {
                a(A5.RV_INSTANCE_AVAILABILITY_FALSE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK)}, new Object[]{"duration", Long.valueOf(v())}, new Object[]{IronSourceConstants.EVENTS_EXT1, this.f38269h.name()}});
                return;
            }
        }
        E();
        a(z10 ? A5.RV_BUSINESS_INSTANCE_LOAD_SUCCESS : A5.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{"duration", Long.valueOf(v())}});
        if (z10) {
            this.f38270i.a(this);
        } else {
            this.f38270i.d(this);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitFailed(IronSourceError ironSourceError) {
        a("onRewardedVideoInitFailed error=" + ironSourceError.getErrorMessage());
        E();
        a(A5.RV_INSTANCE_LOAD_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT)}, new Object[]{"duration", Long.valueOf(v())}});
        a(A5.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(v())}});
        synchronized (this.f38281t) {
            try {
                if (this.f38269h == b.INIT_IN_PROGRESS) {
                    a(b.NO_INIT);
                    this.f38270i.d(this);
                    return;
                }
                a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initFailed)}, new Object[]{"reason", "initFailed: " + this.f38269h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoInitSuccess() {
        a("onRewardedVideoInitSuccess");
        synchronized (this.f38281t) {
            try {
                if (this.f38269h == b.INIT_IN_PROGRESS) {
                    a(b.NOT_LOADED);
                    return;
                }
                a(A5.RV_SMASH_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.errorCode_initSuccess)}, new Object[]{"reason", "initSuccess: " + this.f38269h}});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadFailed(IronSourceError ironSourceError) {
        if (ironSourceError.getErrorCode() == 1058) {
            a(A5.RV_INSTANCE_LOAD_NO_FILL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"duration", Long.valueOf(v())}});
            return;
        }
        if (ironSourceError.getErrorCode() == 1057) {
            this.f37778g = Long.valueOf(System.currentTimeMillis());
        }
        a(A5.RV_INSTANCE_LOAD_FAILED_REASON, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{"duration", Long.valueOf(v())}});
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener
    public void onRewardedVideoLoadSuccess() {
    }

    public C3454dd x() {
        return this.f38275n;
    }

    public boolean y() {
        return this.f38269h == b.LOADED;
    }

    public boolean z() {
        b bVar = this.f38269h;
        return bVar == b.INIT_IN_PROGRESS || bVar == b.LOAD_IN_PROGRESS;
    }

    private void t() {
        a("isBidder = " + p() + ", shouldEarlyInit = " + s());
        a(b.INIT_IN_PROGRESS);
        C();
        try {
            this.f37772a.initRewardedVideoWithCallback(this.f38273l, this.f38274m, this.f37775d, this);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("initForBidding exception: " + th.getLocalizedMessage());
            onRewardedVideoInitFailed(new IronSourceError(IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        return new Date().getTime() - this.f38276o;
    }

    public String u() {
        return this.f38277p;
    }

    public LoadWhileShowSupportState w() {
        try {
            return this.f37772a.getLoadWhileShowSupportState(this.f37775d);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("Exception while calling adapter.getLoadWhileShowSupportState() - " + th.getLocalizedMessage());
            return LoadWhileShowSupportState.NONE;
        }
    }

    private void b(A5 a52) {
        b(a52, null);
    }

    public void b(A5 a52, Object[][] objArr) {
        a(a52, objArr, true);
    }

    public t(t tVar, InterfaceC3757va interfaceC3757va, AbstractAdapter abstractAdapter, int i10, String str, JSONObject jSONObject, int i11, String str2) {
        this(tVar.f38273l, tVar.f38274m, tVar.f37773b.h(), interfaceC3757va, tVar.f38272k, abstractAdapter, i10);
        this.f38277p = str;
        this.f38278q = jSONObject;
        this.f38279r = i11;
        this.f38280s = str2;
    }

    public void a(C3454dd c3454dd) {
        E();
        a("showVideo()");
        this.f38275n = c3454dd;
        a(b.SHOW_IN_PROGRESS);
        b(A5.RV_INSTANCE_SHOW);
        try {
            this.f37772a.showRewardedVideo(this.f37775d, this);
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("showVideo exception: " + th.getLocalizedMessage());
            onRewardedVideoAdShowFailed(new IronSourceError(IronSourceError.ERROR_RV_SHOW_EXCEPTION, th.getLocalizedMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        a("current state=" + this.f38269h + ", new state=" + bVar);
        synchronized (this.f38281t) {
            this.f38269h = bVar;
        }
    }

    public void a(A5 a52) {
        a(a52, null, false);
    }

    public void a(A5 a52, Object[][] objArr) {
        a(a52, objArr, false);
    }

    private void a(A5 a52, Object[][] objArr, boolean z10) {
        C3454dd c3454dd;
        Map<String, Object> mapM = m();
        if (!TextUtils.isEmpty(this.f38277p)) {
            mapM.put("auctionId", this.f38277p);
        }
        JSONObject jSONObject = this.f38278q;
        if (jSONObject != null && jSONObject.length() > 0) {
            mapM.put("genericParams", this.f38278q);
        }
        if (z10 && (c3454dd = this.f38275n) != null && !TextUtils.isEmpty(c3454dd.c())) {
            mapM.put("placement", this.f38275n.c());
        }
        if (c(a52)) {
            Td.i().a(mapM, this.f38279r, this.f38280s);
        }
        mapM.put("sessionDepth", Integer.valueOf(this.f37777f));
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    mapM.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, c() + " smash: RV sendProviderEvent " + Log.getStackTraceString(e10), 3);
            }
        }
        Td.i().a(new C3820z5(a52, new JSONObject(mapM)));
        if (a52 == A5.RV_INSTANCE_CLOSED) {
            this.f38284w.b(IronSource.a.REWARDED_VIDEO);
        }
    }
}
