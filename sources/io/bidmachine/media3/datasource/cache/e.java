package io.bidmachine.media3.datasource.cache;

import io.bidmachine.media3.datasource.DataSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f58422a = new e() { // from class: io.bidmachine.media3.datasource.cache.d
        @Override // io.bidmachine.media3.datasource.cache.e
        public final String buildCacheKey(DataSpec dataSpec) {
            return e.a(dataSpec);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String a(DataSpec dataSpec) {
        String str = dataSpec.f58264i;
        return str != null ? str : dataSpec.f58256a.toString();
    }

    String buildCacheKey(DataSpec dataSpec);
}
