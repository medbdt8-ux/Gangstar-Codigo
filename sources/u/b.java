package u;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public interface a {
        void onResourceRemoved(@NonNull s sVar);
    }

    void clearMemory();

    long getCurrentSize();

    long getMaxSize();

    @Nullable
    s put(@NonNull s.b bVar, @Nullable s sVar);

    @Nullable
    s remove(@NonNull s.b bVar);

    void setResourceRemovedListener(@NonNull a aVar);

    void setSizeMultiplier(float f10);

    void trimMemory(int i10);
}
