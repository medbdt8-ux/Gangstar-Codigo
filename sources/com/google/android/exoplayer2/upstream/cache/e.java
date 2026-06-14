package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;

/* JADX INFO: loaded from: classes5.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25118a = new e() { // from class: com.google.android.exoplayer2.upstream.cache.d
        @Override // com.google.android.exoplayer2.upstream.cache.e
        public final String buildCacheKey(DataSpec dataSpec) {
            return e.a(dataSpec);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String a(DataSpec dataSpec) {
        String str = dataSpec.f24939i;
        return str != null ? str : dataSpec.f24931a.toString();
    }

    String buildCacheKey(DataSpec dataSpec);
}
