package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.wd;
import com.bytedance.sdk.openadsdk.core.yt;
import com.bytedance.sdk.openadsdk.multipro.ud;
import java.io.File;
import o0.b;

/* JADX INFO: loaded from: classes4.dex */
public class CacheDirFactory {
    public static volatile b MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String qdl;

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }

    public static b getICacheDir(int i10) {
        return qdl();
    }

    public static String getImageCacheDir(String str) {
        if (qdl == null) {
            qdl = getDiskCacheDirPath(str);
        }
        return qdl;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileQdl = wd.qdl(yt.qdl(), ud.lnr(), "tt_ad");
        if (fileQdl.isFile()) {
            fileQdl.delete();
        }
        if (!fileQdl.exists()) {
            fileQdl.mkdirs();
        }
        String absolutePath = fileQdl.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    private static b qdl() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        q0.b bVar = new q0.b();
                        MEDIA_CACHE_DIR = bVar;
                        bVar.qdl(getRootDir());
                        MEDIA_CACHE_DIR.mml();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }
}
