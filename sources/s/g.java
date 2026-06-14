package s;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public interface g extends b {
    @NonNull
    s transform(@NonNull Context context, @NonNull s sVar, int i10, int i11);

    @Override // s.b
    /* synthetic */ void updateDiskCacheKey(@NonNull MessageDigest messageDigest);
}
