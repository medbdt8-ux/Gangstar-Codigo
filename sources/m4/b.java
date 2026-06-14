package m4;

import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import com.helpshift.log.HSLogger;
import com.helpshift.network.NetworkUtils;
import com.helpshift.network.h;
import com.helpshift.network.i;
import com.helpshift.network.j;
import com.helpshift.network.k;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.ironsource.N6;
import e4.e;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.d f79899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f79900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r4.c f79901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o4.a f79902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f79903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f79904f = new AtomicBoolean(false);

    public b(r4.d dVar, j jVar, r4.c cVar, o4.a aVar, e eVar) {
        this.f79899a = dVar;
        this.f79900b = jVar;
        this.f79901c = cVar;
        this.f79902d = aVar;
        this.f79903e = eVar;
    }

    private JSONArray b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c("domain", this.f79901c.getDomain() + "." + this.f79901c.getHost()));
        arrayList.add(c("dm", this.f79902d.getDeviceModel()));
        arrayList.add(c("did", this.f79902d.getDeviceId()));
        arrayList.add(c(N6.F, this.f79902d.getOSVersion()));
        String appName = this.f79902d.getAppName();
        if (!Utils.isEmpty(appName)) {
            arrayList.add(c("an", appName));
        }
        String appVersion = this.f79902d.getAppVersion();
        if (!Utils.isEmpty(appVersion)) {
            arrayList.add(c(CmcdHeadersFactory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO, appVersion));
        }
        return JsonUtils.jsonArrayFromList(arrayList);
    }

    private JSONObject c(String str, String str2) {
        return new JSONObject().put(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        try {
            if (this.f79904f.get()) {
                HSLogger.d("MgrFailLog", "Migration failure log sync already in progress. Skipping.");
                return;
            }
            String string = this.f79899a.getString("failure_logs");
            if (Utils.isEmpty(string)) {
                HSLogger.d("MgrFailLog", "Migration failure logs are empty. Skipping.");
            } else {
                f(e(new JSONArray().put(new JSONObject(string)), b()));
            }
        } catch (Exception e10) {
            HSLogger.e("MgrFailLog", "Migration failure logs sync failed", e10);
        }
    }

    private HashMap e(JSONArray jSONArray, JSONArray jSONArray2) {
        HashMap map = new HashMap();
        map.put("id", UUID.randomUUID().toString());
        map.put("v", "1");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        map.put("ctime", simpleDateFormat.format(new Date()));
        map.put("src", "sdkx.android." + this.f79902d.getSDKVersion());
        map.put("logs", jSONArray.toString());
        map.put(N6.f35439u, jSONArray2.toString());
        map.put("platform-id", this.f79901c.getPlatformId());
        return map;
    }

    private void f(HashMap map) {
        i iVarMakeRequest = new k(this.f79900b, NetworkUtils.getCrashLogsRoute(this.f79901c)).makeRequest(new h(NetworkUtils.buildHeaderMap(this.f79902d, this.f79901c.getPlatformId()), map));
        if (iVarMakeRequest.getStatus() < 200 || iVarMakeRequest.getStatus() >= 300) {
            return;
        }
        this.f79899a.putBoolean("failure_logs_synced", true);
        this.f79899a.putString("failure_logs", "");
    }

    private boolean g() {
        int i10 = this.f79899a.getInt("migration_state", 0);
        if (i10 == 1 || i10 == 0) {
            return true;
        }
        return this.f79899a.getBoolean("failure_logs_synced");
    }

    public void sendMigrationFailureLogs() {
        if (g()) {
            return;
        }
        this.f79904f = this.f79903e.getNetworkService().submit(new Runnable() { // from class: m4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f79898a.d();
            }
        });
    }
}
