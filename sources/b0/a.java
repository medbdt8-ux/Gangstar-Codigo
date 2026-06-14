package b0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.io.File;
import s.d;
import s.e;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {
    @Override // s.e
    public s decode(@NonNull File file, int i10, int i11, @NonNull d dVar) {
        return new b(file);
    }

    @Override // s.e
    public boolean handles(@NonNull File file, @NonNull d dVar) {
        return true;
    }
}
