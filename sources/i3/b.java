package i3;

import android.content.Context;
import android.util.Log;
import com.google.android.vending.licensing.ResponseData;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

/* JADX INFO: loaded from: classes5.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f55232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f55233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f55234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55235d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f55238g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55236e = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Vector f55239h = new Vector();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Vector f55240i = new Vector();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Vector f55241j = new Vector();

    public b(Context context, f fVar) {
        h hVar = new h(context.getSharedPreferences("com.android.vending.licensing.APKExpansionPolicy", 0), fVar);
        this.f55238g = hVar;
        this.f55237f = Integer.parseInt(hVar.getString("lastResponse", Integer.toString(291)));
        this.f55232a = Long.parseLong(this.f55238g.getString("validityTimestamp", "0"));
        this.f55233b = Long.parseLong(this.f55238g.getString("retryUntil", "0"));
        this.f55234c = Long.parseLong(this.f55238g.getString("maxRetries", "0"));
        this.f55235d = Long.parseLong(this.f55238g.getString("retryCount", "0"));
    }

    private Map a(String str) {
        HashMap map = new HashMap();
        try {
            for (NameValuePair nameValuePair : URLEncodedUtils.parse(new URI("?" + str), "UTF-8")) {
                String name = nameValuePair.getName();
                int i10 = 0;
                while (map.containsKey(name)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(nameValuePair.getName()));
                    i10++;
                    sb2.append(i10);
                    name = sb2.toString();
                }
                map.put(name, nameValuePair.getValue());
            }
        } catch (URISyntaxException unused) {
            Log.w("APKExpansionPolicy", "Invalid syntax error while decoding extras data from server.");
        }
        return map;
    }

    private void b(int i10) {
        this.f55236e = System.currentTimeMillis();
        this.f55237f = i10;
        this.f55238g.putString("lastResponse", Integer.toString(i10));
    }

    private void c(String str) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            Log.w("APKExpansionPolicy", "Licence retry count (GR) missing, grace period disabled");
            lValueOf = 0L;
            str = "0";
        }
        this.f55234c = lValueOf.longValue();
        this.f55238g.putString("maxRetries", str);
    }

    private void d(long j10) {
        this.f55235d = j10;
        this.f55238g.putString("retryCount", Long.toString(j10));
    }

    private void e(String str) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            Log.w("APKExpansionPolicy", "License retry timestamp (GT) missing, grace period disabled");
            lValueOf = 0L;
            str = "0";
        }
        this.f55233b = lValueOf.longValue();
        this.f55238g.putString("retryUntil", str);
    }

    private void f(String str) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            Log.w("APKExpansionPolicy", "License validity timestamp (VT) missing, caching for a minute");
            long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
            Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
            String string = Long.toString(jCurrentTimeMillis);
            lValueOf = lValueOf2;
            str = string;
        }
        this.f55232a = lValueOf.longValue();
        this.f55238g.putString("validityTimestamp", str);
    }

    @Override // i3.g
    public boolean allowAccess() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = this.f55237f;
        if (i10 == 256) {
            if (jCurrentTimeMillis <= this.f55232a) {
                return true;
            }
        } else if (i10 == 291 && jCurrentTimeMillis < this.f55236e + 60000) {
            return jCurrentTimeMillis <= this.f55233b || this.f55235d <= this.f55234c;
        }
        return false;
    }

    public String getExpansionFileName(int i10) {
        if (i10 < this.f55240i.size()) {
            return (String) this.f55240i.elementAt(i10);
        }
        return null;
    }

    public long getExpansionFileSize(int i10) {
        if (i10 < this.f55241j.size()) {
            return ((Long) this.f55241j.elementAt(i10)).longValue();
        }
        return -1L;
    }

    public String getExpansionURL(int i10) {
        if (i10 < this.f55239h.size()) {
            return (String) this.f55239h.elementAt(i10);
        }
        return null;
    }

    public int getExpansionURLCount() {
        return this.f55239h.size();
    }

    public long getMaxRetries() {
        return this.f55234c;
    }

    public long getRetryCount() {
        return this.f55235d;
    }

    public long getRetryUntil() {
        return this.f55233b;
    }

    public long getValidityTimestamp() {
        return this.f55232a;
    }

    @Override // i3.g
    public void processServerResponse(int i10, ResponseData responseData) {
        if (i10 != 291) {
            d(0L);
        } else {
            d(this.f55235d + 1);
        }
        if (i10 == 256) {
            Map mapA = a(responseData.f25943g);
            this.f55237f = i10;
            f(Long.toString(System.currentTimeMillis() + 60000));
            for (String str : mapA.keySet()) {
                if (str.equals("VT")) {
                    f((String) mapA.get(str));
                } else if (str.equals("GT")) {
                    e((String) mapA.get(str));
                } else if (str.equals("GR")) {
                    c((String) mapA.get(str));
                } else if (str.startsWith("FILE_URL")) {
                    setExpansionURL(Integer.parseInt(str.substring(8)) - 1, (String) mapA.get(str));
                } else if (str.startsWith("FILE_NAME")) {
                    setExpansionFileName(Integer.parseInt(str.substring(9)) - 1, (String) mapA.get(str));
                } else if (str.startsWith("FILE_SIZE")) {
                    setExpansionFileSize(Integer.parseInt(str.substring(9)) - 1, Long.parseLong((String) mapA.get(str)));
                }
            }
        } else if (i10 == 561) {
            f("0");
            e("0");
            c("0");
        }
        b(i10);
        this.f55238g.commit();
    }

    public void resetPolicy() {
        this.f55238g.putString("lastResponse", Integer.toString(291));
        e("0");
        c("0");
        d(Long.parseLong("0"));
        f("0");
        this.f55238g.commit();
    }

    public void setExpansionFileName(int i10, String str) {
        if (i10 >= this.f55240i.size()) {
            this.f55240i.setSize(i10 + 1);
        }
        this.f55240i.set(i10, str);
    }

    public void setExpansionFileSize(int i10, long j10) {
        if (i10 >= this.f55241j.size()) {
            this.f55241j.setSize(i10 + 1);
        }
        this.f55241j.set(i10, Long.valueOf(j10));
    }

    public void setExpansionURL(int i10, String str) {
        if (i10 >= this.f55239h.size()) {
            this.f55239h.setSize(i10 + 1);
        }
        this.f55239h.set(i10, str);
    }
}
