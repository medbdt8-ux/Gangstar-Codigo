package s;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    @Nullable
    s decode(@NonNull Object obj, int i10, int i11, @NonNull d dVar) throws IOException;

    boolean handles(@NonNull Object obj, @NonNull d dVar) throws IOException;
}
