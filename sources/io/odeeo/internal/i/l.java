package io.odeeo.internal.i;

import android.net.Uri;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.l;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f72537a = new l() { // from class: hb.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return l.a();
        }
    };

    static /* synthetic */ h[] a() {
        return new h[0];
    }

    h[] createExtractors();

    default h[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }
}
