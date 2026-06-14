package l2;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f79709a = new j() { // from class: l2.i
        @Override // l2.j
        public final f[] createExtractors() {
            return j.lambda$static$0();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ f[] lambda$static$0() {
        return new f[0];
    }

    f[] createExtractors();

    default f[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }
}
