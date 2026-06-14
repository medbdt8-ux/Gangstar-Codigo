package c0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.s;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j implements s.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.e f5040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.b f5041c;

    public j(List<ImageHeaderParser> list, s.e eVar, t.b bVar) {
        this.f5039a = list;
        this.f5040b = eVar;
        this.f5041c = bVar;
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e10) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            return null;
        }
    }

    @Override // s.e
    public s decode(@NonNull InputStream inputStream, int i10, int i11, @NonNull s.d dVar) throws IOException {
        byte[] bArrA = a(inputStream);
        if (bArrA == null) {
            return null;
        }
        return this.f5040b.decode(ByteBuffer.wrap(bArrA), i10, i11, dVar);
    }

    @Override // s.e
    public boolean handles(@NonNull InputStream inputStream, @NonNull s.d dVar) throws IOException {
        return !((Boolean) dVar.get(i.f5038b)).booleanValue() && ImageHeaderParserUtils.getType((List<ImageHeaderParser>) this.f5039a, inputStream, this.f5041c) == ImageHeaderParser.ImageType.GIF;
    }
}
