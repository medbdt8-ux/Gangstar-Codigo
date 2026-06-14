package d0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.ByteBufferUtil;

/* JADX INFO: loaded from: classes.dex */
public class d implements e {
    @Override // d0.e
    @Nullable
    public s transcode(@NonNull s sVar, @NonNull s.d dVar) {
        return new z.b(ByteBufferUtil.toBytes(((c0.c) sVar.get()).getBuffer()));
    }
}
