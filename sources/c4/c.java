package c4;

import com.helpshift.util.FileUtil;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r4.c f5050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5052c;

    public c(r4.c cVar, String str, String str2) {
        this.f5050a = cVar;
        this.f5051b = str;
        this.f5052c = str2;
    }

    private void a(long j10) {
        this.f5050a.setLastHCCacheEvictedTime(j10);
    }

    public void deleteOlderHelpcenterCachedFiles() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long lastHCCacheEvictedTime = this.f5050a.getLastHCCacheEvictedTime();
        if (lastHCCacheEvictedTime == 0) {
            a(jCurrentTimeMillis);
        } else {
            if (jCurrentTimeMillis - lastHCCacheEvictedTime < 604800000) {
                return;
            }
            a(jCurrentTimeMillis);
            FileUtil.deleteOlderCachedFiles(this.f5051b, this.f5052c, 2592000000L);
        }
    }
}
