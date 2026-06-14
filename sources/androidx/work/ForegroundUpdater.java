package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.k0;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface ForegroundUpdater {
    @NonNull
    k0 setForegroundAsync(@NonNull Context context, @NonNull UUID uuid, @NonNull ForegroundInfo foregroundInfo);
}
