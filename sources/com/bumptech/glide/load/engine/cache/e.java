package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    class a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10696b;

        a(Context context, String str) {
            this.f10695a = context;
            this.f10696b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File getCacheDirectory() {
            File cacheDir = this.f10695a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f10696b != null ? new File(cacheDir, this.f10696b) : cacheDir;
        }
    }

    public e(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public e(Context context, long j10) {
        this(context, "image_manager_disk_cache", j10);
    }

    public e(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
