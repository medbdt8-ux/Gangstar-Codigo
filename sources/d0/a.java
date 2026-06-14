package d0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f54195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54196b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // d0.e
    @Nullable
    public s transcode(@NonNull s sVar, @NonNull s.d dVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) sVar.get()).compress(this.f54195a, this.f54196b, byteArrayOutputStream);
        sVar.recycle();
        return new z.b(byteArrayOutputStream.toByteArray());
    }

    public a(@NonNull Bitmap.CompressFormat compressFormat, int i10) {
        this.f54195a = compressFormat;
        this.f54196b = i10;
    }
}
