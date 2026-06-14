package s;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface f extends a {
    @Override // s.a
    /* synthetic */ boolean encode(@NonNull Object obj, @NonNull File file, @NonNull d dVar);

    @NonNull
    EncodeStrategy getEncodeStrategy(@NonNull d dVar);
}
