package c4;

import com.helpshift.log.HSLogger;
import com.helpshift.util.FileUtil;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.helpshift.network.d f5054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r4.d f5058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f5059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f5060h = new HashMap();

    public d(r4.d dVar, com.helpshift.network.d dVar2, e eVar, String str, String str2, String str3, String str4) {
        this.f5054b = dVar2;
        this.f5058f = dVar;
        this.f5059g = eVar;
        this.f5053a = str;
        this.f5055c = str2;
        this.f5056d = str3;
        this.f5057e = str4;
    }

    private void a(String str, String str2, String str3) {
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        String strGenerateURLStorageKey = Utils.generateURLStorageKey(str2, null);
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (!name.equals(str3) && this.f5059g.shouldEvictCache(name, strGenerateURLStorageKey) && !file.delete()) {
                HSLogger.d("resCacheMngr", "Failed to delete file : " + file.getPath());
            }
        }
    }

    private void b(String str, String str2, String str3) {
        a(str, str2, str3);
    }

    private void c(String str, File file) {
        HashMap map = new HashMap();
        if (Utils.isNotEmpty(str)) {
            map.put("If-None-Match", str);
        }
        com.helpshift.network.e eVarDownloadResource = this.f5054b.downloadResource(this.f5055c, map, file);
        if (eVarDownloadResource.f31034f) {
            l("url_mapping_etag", eVarDownloadResource.f31031c);
            k("url_mapping_last_success_time", System.currentTimeMillis());
            return;
        }
        HSLogger.e("resCacheMngr", "Failed to download the URLs mapping file " + this.f5055c + " Error code " + eVarDownloadResource.f31029a);
    }

    private Map d() {
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONObject(FileUtil.readFileToString(e())).getJSONArray("url_paths");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                map.put(jSONObject.getString("path"), Long.valueOf(jSONObject.optLong("ttl", SignalManager.TWENTY_FOUR_HOURS_MILLIS)));
            }
        } catch (Exception e10) {
            HSLogger.e("resCacheMngr", "Error getting URLs mapping", e10);
        }
        return map;
    }

    private String e() {
        return h() + File.separator + this.f5056d;
    }

    private long f() {
        try {
            return new JSONObject(FileUtil.readFileToString(e())).optLong("ttl", SignalManager.TWENTY_FOUR_HOURS_MILLIS);
        } catch (Exception e10) {
            HSLogger.e("resCacheMngr", "Error getting cache mapping ttl", e10);
            return SignalManager.TWENTY_FOUR_HOURS_MILLIS;
        }
    }

    private long g(String str) {
        return this.f5058f.getLong(str);
    }

    private String h() {
        return Utils.getResourceCacheDirPath(this.f5053a, this.f5057e);
    }

    private String i(String str) {
        return this.f5058f.getString(str);
    }

    private synchronized long j(String str) {
        try {
            long jLongValue = 0;
            if (Utils.isEmpty(str)) {
                return 0L;
            }
            Long l10 = 0L;
            Iterator it = this.f5060h.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (str.startsWith((String) entry.getKey())) {
                    l10 = (Long) this.f5060h.get(entry.getKey());
                    break;
                }
            }
            if (l10 != null) {
                jLongValue = l10.longValue();
            }
            return jLongValue;
        } finally {
        }
    }

    private void k(String str, long j10) {
        this.f5058f.putLong(str, j10);
    }

    private void l(String str, String str2) {
        this.f5058f.putString(str, str2);
    }

    private boolean m(boolean z10, String str, long j10, long j11) {
        return !z10 || Utils.isEmpty(str) || j10 < System.currentTimeMillis() - j11 || j10 < System.currentTimeMillis() - 604800000;
    }

    private boolean n(com.helpshift.network.e eVar, String str, String str2, File file, File file2, String str3) {
        l(str, eVar.f31031c);
        k(str2, System.currentTimeMillis());
        int i10 = eVar.f31029a;
        if (i10 < 200 || i10 > 300) {
            return true;
        }
        if (!file.delete()) {
            HSLogger.d("resCacheMngr", "Failed to delete file : " + file.getAbsolutePath());
        }
        if (!file2.renameTo(file)) {
            HSLogger.e("resCacheMngr", "Failed to rename temporary file: " + file2.getAbsolutePath());
            return false;
        }
        String str4 = str3 + "_mimetype";
        String str5 = eVar.f31032d;
        if (str5.contains("text/html")) {
            str5 = "text/html";
        }
        if (Utils.isNotEmpty(str5)) {
            l(str4, str5);
        }
        l(str3 + "_headers", eVar.f31030b.toString());
        return true;
    }

    public synchronized void deleteAllCachedFiles() {
        FileUtil.deleteDir(h());
        this.f5058f.clear();
        this.f5060h.clear();
    }

    public void ensureCacheURLsListAvailable() {
        String strI = i("url_mapping_etag");
        long jG = g("url_mapping_last_success_time");
        File file = new File(e());
        boolean zExists = file.exists();
        if (!zExists) {
            file.getParentFile().mkdirs();
            strI = "";
        }
        if (!zExists || Utils.isEmpty(strI) || jG < System.currentTimeMillis() - f() || jG < System.currentTimeMillis() - 604800000) {
            c(strI, file);
        }
        this.f5060h = d();
    }

    public File fetchCachedResource(String str, String str2, String str3, Map<String, String> map) {
        String strGenerateURLStorageKey = Utils.generateURLStorageKey(str2, str3);
        String str4 = strGenerateURLStorageKey + "_last_success_time";
        long j10 = this.f5058f.getLong(str4);
        String str5 = strGenerateURLStorageKey + "_etag";
        String string = this.f5058f.getString(str5);
        long j11 = j(str2);
        String strH = h();
        String str6 = strH + File.separator + strGenerateURLStorageKey;
        File file = new File(str6);
        boolean zExists = file.exists();
        try {
            if (m(zExists, string, j10, j11)) {
                if (!zExists) {
                    file.getParentFile().mkdirs();
                    string = "";
                }
                File file2 = new File(str6 + "_temp");
                if (Utils.isNotEmpty(string)) {
                    map.put("If-None-Match", string);
                }
                com.helpshift.network.e eVarDownloadResource = this.f5054b.downloadResource(str, map, file2);
                if (!eVarDownloadResource.f31034f) {
                    HSLogger.e("resCacheMngr", "Failed to download the cache resource " + str + " Error Code " + eVarDownloadResource.f31029a);
                    return null;
                }
                if (!n(eVarDownloadResource, str5, str4, file, file2, strGenerateURLStorageKey)) {
                    return null;
                }
                b(strH, str2, file.getName());
            }
            return file;
        } catch (Exception e10) {
            HSLogger.e("resCacheMngr", "Error while fetching resource file: " + str, e10);
            return null;
        }
    }

    public InputStream fetchCachedResourceStream(String str, String str2, String str3, Map<String, String> map) {
        try {
            File fileFetchCachedResource = fetchCachedResource(str, str2, str3, map);
            if (fileFetchCachedResource != null) {
                return new BufferedInputStream(new FileInputStream(fileFetchCachedResource));
            }
            HSLogger.e("resCacheMngr", "Error fetching file, cache/download result is null: " + str);
            return null;
        } catch (Exception e10) {
            HSLogger.e("resCacheMngr", "Error while fetching resource file: " + str, e10);
            return null;
        }
    }

    public Map<String, String> getCachedResponseHeadersForResource(String str, String str2) {
        return JsonUtils.jsonStringToStringMap(i(Utils.generateURLStorageKey(str, str2) + "_headers"));
    }

    public String getResourceMimeType(String str, String str2) {
        return this.f5058f.getString(Utils.generateURLStorageKey(str, str2) + "_mimetype");
    }

    public synchronized boolean shouldCacheUrl(String str) {
        try {
            boolean z10 = false;
            if (Utils.isEmpty(str)) {
                return false;
            }
            Iterator it = this.f5060h.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (str.startsWith((String) ((Map.Entry) it.next()).getKey())) {
                    z10 = true;
                    break;
                }
            }
            HSLogger.d("resCacheMngr", "Should cache url? " + z10 + "   with path - " + str);
            return z10;
        } catch (Throwable th) {
            throw th;
        }
    }
}
