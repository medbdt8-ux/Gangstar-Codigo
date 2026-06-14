package ja;

import androidx.annotation.Nullable;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements b {
    @Override // ja.b
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // ja.b
    @Nullable
    public String getTimeZoneId() {
        return TimeZone.getDefault().getID();
    }
}
