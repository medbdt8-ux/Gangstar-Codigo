package c0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d implements s.f {
    @Override // s.f
    @NonNull
    public EncodeStrategy getEncodeStrategy(@NonNull s.d dVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // s.f, s.a
    public boolean encode(@NonNull s sVar, @NonNull File file, @NonNull s.d dVar) throws Throwable {
        try {
            ByteBufferUtil.toFile(((c) sVar.get()).getBuffer(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            }
            return false;
        }
    }
}
