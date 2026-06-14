package z;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f83458a;

    /* JADX INFO: renamed from: z.a$a, reason: collision with other inner class name */
    public static class C1139a implements e.a {
        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<ByteBuffer> getDataClass() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public e build(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f83458a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.e
    @NonNull
    public ByteBuffer rewindAndGet() {
        this.f83458a.position(0);
        return this.f83458a;
    }

    @Override // com.bumptech.glide.load.data.e
    public void cleanup() {
    }
}
