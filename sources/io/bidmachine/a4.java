package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import com.explorestack.protobuf.adcom.DeviceType;
import com.explorestack.protobuf.adcom.OS;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.ApiRequest;
import io.bidmachine.a4;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.DeviceUtils;
import io.bidmachine.utils.ProtoUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
class a4 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f55461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f55462k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f55464b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue f55467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Queue f55468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f55469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ApiRequest f55470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f55471i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z9.k f55465c = new BidMachineTrackingObject();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f55466d = new b(this);

    class a implements Runnable {

        /* JADX INFO: renamed from: io.bidmachine.a4$a$a, reason: collision with other inner class name */
        class C0787a implements NetworkRequest.b {
            C0787a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ String b(long j10) {
                return String.format("reschedule init request (%s)", Long.valueOf(j10));
            }

            @Override // io.bidmachine.core.NetworkRequest.b
            public void onFail(@Nullable BMError bMError) {
                final long j10;
                a4.this.f55470h = null;
                if (a4.this.f55468f.isEmpty()) {
                    j10 = a4.this.j();
                    Logger.d(new ga.b() { // from class: io.bidmachine.z3
                        @Override // ga.b
                        public final Object get() {
                            return a4.a.C0787a.b(j10);
                        }
                    });
                    if (a4.this.f55469g != null) {
                        a4.this.f55469g.onFail(bMError);
                    }
                } else {
                    j10 = 0;
                }
                Utils.onBackgroundThread(a4.this.f55466d, j10);
                a4.this.f55465c.eventFinish(TrackEventType.InitLoading, null, null, bMError);
            }

            @Override // io.bidmachine.core.NetworkRequest.b
            public void onSuccess(@Nullable InitResponse initResponse) {
                a4.this.f55470h = null;
                a4.this.f55471i = 0L;
                Utils.cancelBackgroundThreadTask(a4.this.f55466d);
                if (a4.this.f55469g != null) {
                    a4.this.f55469g.onSuccess(initResponse);
                }
                a4.this.f55465c.eventFinish(TrackEventType.InitLoading, null, null, null);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a4.this.f55470h = new ApiRequest.Builder().url(a4.this.q()).setDataBinder(new ApiRequest.ApiInitDataBinder()).setRequestData(a4.this.l()).setCallback(new C0787a()).request();
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f55474a;

        public b(@NonNull a4 a4Var) {
            this.f55474a = new WeakReference(a4Var);
        }

        @Override // java.lang.Runnable
        public void run() {
            a4 a4Var = (a4) this.f55474a.get();
            if (a4Var != null) {
                a4Var.r();
            }
        }
    }

    interface c extends NetworkRequest.b {
        @Override // io.bidmachine.core.NetworkRequest.b
        /* synthetic */ void onFail(@Nullable Object obj);

        @Override // io.bidmachine.core.NetworkRequest.b
        /* synthetic */ void onSuccess(@Nullable Object obj);
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f55461j = timeUnit.toMillis(2L);
        f55462k = timeUnit.toMillis(128L);
    }

    public a4(@NonNull Context context, @NonNull String str, @NonNull Queue<String> queue) {
        this.f55463a = context;
        this.f55464b = str;
        this.f55467e = new LinkedList(queue);
        this.f55468f = new LinkedList(queue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long j() {
        long j10 = this.f55471i;
        if (j10 <= 0) {
            this.f55471i = f55461j;
        } else {
            long j11 = j10 * 2;
            this.f55471i = j11;
            long j12 = f55462k;
            if (j11 >= j12) {
                this.f55471i = j12;
            }
        }
        return this.f55471i;
    }

    private Struct k(Context context) {
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        builderNewBuilder.putFields("networks_info", Value.newBuilder().setListValue(m(context)).build());
        return builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InitRequest l() throws Throwable {
        ConnectionType connectionType;
        AdvertisingDataManager.d(this.f55463a);
        g2 g2VarE = g2.e();
        y5 y5VarV = g2VarE.v();
        TargetingParams targetingParamsT = g2VarE.t();
        InitRequest.Builder builderNewBuilder = InitRequest.newBuilder();
        String packageName = this.f55463a.getPackageName();
        if (packageName != null) {
            builderNewBuilder.setBundle(packageName);
        }
        builderNewBuilder.setSellerId(this.f55464b);
        builderNewBuilder.setOs(OS.OS_ANDROID);
        builderNewBuilder.setOsv(DeviceUtils.getOsVersion());
        String appVersion = Utils.getAppVersion(this.f55463a);
        if (appVersion != null) {
            builderNewBuilder.setAppVer(appVersion);
        }
        builderNewBuilder.setSdk(BidMachine.NAME);
        builderNewBuilder.setSdkver("3.5.0");
        builderNewBuilder.setIfa(AdvertisingDataManager.a(this.f55463a, !y5VarV.canSendIfa()));
        String strJ = g2VarE.j();
        if (!TextUtils.isEmpty(strJ)) {
            builderNewBuilder.setIfv(strJ);
        }
        builderNewBuilder.setBmIfv(g2VarE.J(this.f55463a));
        builderNewBuilder.setSessionId(SessionManager.get().getSessionId());
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(this.f55463a);
        String str = deviceInfoObtain.manufacturer;
        if (str != null) {
            builderNewBuilder.setMake(str);
        }
        String str2 = deviceInfoObtain.model;
        if (str2 != null) {
            builderNewBuilder.setModel(str2);
        }
        String hwv = deviceInfoObtain.getHWV();
        if (hwv != null) {
            builderNewBuilder.setHwv(hwv);
        }
        builderNewBuilder.setDeviceType(deviceInfoObtain.isTablet ? DeviceType.DEVICE_TYPE_TABLET : DeviceType.DEVICE_TYPE_PHONE_DEVICE);
        if (y5VarV.canSendDeviceInfo()) {
            ConnectionType connectionType2 = DeviceUtils.getConnectionType(this.f55463a);
            builderNewBuilder.setContype(connectionType2);
            connectionType = connectionType2;
        } else {
            connectionType = null;
        }
        if (y5VarV.canSendGeoPosition()) {
            Context.Geo.Builder builderCreateGeoBuilderWithLocation = ProtoUtils.createGeoBuilderWithLocation(this.f55463a, targetingParamsT.getDeviceLocation(), null, true);
            targetingParamsT.build(builderCreateGeoBuilderWithLocation);
            builderNewBuilder.setGeo(builderCreateGeoBuilderWithLocation);
        }
        builderNewBuilder.setContext(RequestDataRetriever.collectContext(this.f55463a, g2VarE, y5VarV, targetingParamsT, connectionType, null));
        builderNewBuilder.setAndroid(o(this.f55463a));
        builderNewBuilder.setExt(k(this.f55463a));
        return builderNewBuilder.build();
    }

    private ListValue.Builder m(android.content.Context context) {
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        for (k4 k4Var : j4.e(context).values()) {
            builderNewBuilder.addValues(n(k4Var.getName(), k4Var.getSdkVersion(), k4Var.getAdapterVersion()));
        }
        builderNewBuilder.addValues(n(CampaignEx.JSON_KEY_MRAID, "3.5.0", "3.5.0.1"));
        builderNewBuilder.addValues(n("vast", "3.5.0", "3.5.0.1"));
        builderNewBuilder.addValues(n("nast", com.gameloft.adsmanager.misc.manifestdata.BuildConfig.VERSION_NAME, "3.5.0.1"));
        builderNewBuilder.addValues(n("adaptive_rendering", "3.5.0", "3.5.0.1"));
        return builderNewBuilder;
    }

    private Value n(String str, String str2, String str3) {
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        Value valueBuild2 = Value.newBuilder().setStringValue(str2).build();
        return Value.newBuilder().setStructValue(Struct.newBuilder().putFields("network", valueBuild).putFields("network_version", valueBuild2).putFields("network_adapter_version", Value.newBuilder().setStringValue(str3).build()).build()).build();
    }

    private InitRequest.AndroidPlatformData o(android.content.Context context) {
        PlatformData platformData = PlatformData.get(context);
        final InitRequest.AndroidPlatformData.Builder builderNewBuilder = InitRequest.AndroidPlatformData.newBuilder();
        Integer minSdkVersion = platformData.getMinSdkVersion();
        Objects.requireNonNull(builderNewBuilder);
        Utils.ifNotNull(minSdkVersion, new Executable() { // from class: io.bidmachine.x3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builderNewBuilder.setMinApiLevel(((Integer) obj).intValue());
            }
        });
        Utils.ifNotNull(platformData.kotlinVersion, new Executable() { // from class: io.bidmachine.y3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builderNewBuilder.setKotlinVersion((String) obj);
            }
        });
        return builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String q() {
        if (this.f55468f.isEmpty()) {
            this.f55468f.addAll(this.f55467e);
        }
        return (String) this.f55468f.poll();
    }

    void p() {
        this.f55469g = null;
        this.f55470h = null;
    }

    void r() {
        this.f55465c.eventStart(TrackEventType.InitLoading, null);
        Utils.onBackgroundThread(new a());
    }

    void s(c cVar) {
        this.f55469g = cVar;
    }
}
