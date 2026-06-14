package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.k0;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface ProgressUpdater {
    @NonNull
    k0 updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
