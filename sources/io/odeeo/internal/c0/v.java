package io.odeeo.internal.c0;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.odeeo.internal.r0.t;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f70675a = new a();

    public class a implements v {
        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public /* bridge */ /* synthetic */ t createMediaSource(Uri uri) {
            return super.createMediaSource(uri);
        }

        @Override // io.odeeo.internal.c0.v
        public int[] getSupportedTypes() {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public v setDrmHttpDataSourceFactory(@Nullable t.b bVar) {
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public v setDrmSessionManager(@Nullable io.odeeo.internal.h.h hVar) {
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        public v setDrmSessionManagerProvider(@Nullable io.odeeo.internal.h.i iVar) {
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public v setDrmUserAgent(@Nullable String str) {
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        public v setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar) {
            return this;
        }

        @Override // io.odeeo.internal.c0.v
        @Deprecated
        public /* bridge */ /* synthetic */ v setStreamKeys(@Nullable List list) {
            return super.setStreamKeys(list);
        }

        @Override // io.odeeo.internal.c0.v
        public t createMediaSource(io.odeeo.internal.d.z zVar) {
            throw new UnsupportedOperationException();
        }
    }

    @Deprecated
    default t createMediaSource(Uri uri) {
        return createMediaSource(io.odeeo.internal.d.z.fromUri(uri));
    }

    t createMediaSource(io.odeeo.internal.d.z zVar);

    int[] getSupportedTypes();

    @Deprecated
    v setDrmHttpDataSourceFactory(@Nullable t.b bVar);

    @Deprecated
    v setDrmSessionManager(@Nullable io.odeeo.internal.h.h hVar);

    v setDrmSessionManagerProvider(@Nullable io.odeeo.internal.h.i iVar);

    @Deprecated
    v setDrmUserAgent(@Nullable String str);

    v setLoadErrorHandlingPolicy(@Nullable io.odeeo.internal.r0.v vVar);

    @Deprecated
    default v setStreamKeys(@Nullable List<Object> list) {
        return this;
    }
}
