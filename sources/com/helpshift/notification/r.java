package com.helpshift.notification;

import com.helpshift.log.HSLogger;
import com.helpshift.util.FileUtil;
import com.helpshift.util.Utils;
import com.ironsource.C3595m2;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.helpshift.network.d f31131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e4.e f31132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f31134d = 604800000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31135e = C3595m2.f37662x;

    public r(com.helpshift.network.d dVar, String str, e4.e eVar) {
        this.f31131a = dVar;
        this.f31132b = eVar;
        this.f31133c = str;
    }

    private void c(final int i10, final int i11, final Map map, final t4.h hVar) {
        Utils.executeWithDelay(new Runnable() { // from class: com.helpshift.notification.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f31126a.d(i10, i11, map, hVar);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i10, int i11, Map map, t4.h hVar) {
        if (i10 == 0 || i11 == map.size()) {
            hVar.update(map);
        } else {
            c(i10 - 1, i11, map, hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(String str, Map map) {
        try {
            URL url = new URL(str);
            File file = new File(Utils.getResourceCacheDirPath(this.f31133c, C3595m2.f37662x), Utils.generateURLStorageKey(url.getPath(), url.getQuery()));
            if (!file.exists() || file.length() <= 0) {
                file.getParentFile().mkdirs();
                this.f31131a.downloadResource(str, new HashMap(), file);
                map.put(str, file);
            } else {
                HSLogger.d("HelpshiftNotificationResourceCacheManager", "File exists in cache, skip network: " + str);
                map.put(str, file);
            }
        } catch (Exception e10) {
            HSLogger.e("HelpshiftNotificationResourceCacheManager", "Error downloading notification resource", e10);
            map.put(str, null);
        }
    }

    public void deleteOlderCachedFiles() {
        FileUtil.deleteOlderCachedFiles(this.f31133c, C3595m2.f37662x, 604800000L);
    }

    public void queueDownloads(Set<String> set, t4.h hVar) {
        final HashMap map = new HashMap();
        Utils.removeEmptyValues(set);
        HSLogger.d("HelpshiftNotificationResourceCacheManager", "Queueing notification resource downloads, size: " + set.size());
        for (final String str : set) {
            this.f31132b.getNetworkService().submit(new Runnable() { // from class: com.helpshift.notification.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31123a.e(str, map);
                }
            });
        }
        c(20, set.size(), map, hVar);
    }
}
