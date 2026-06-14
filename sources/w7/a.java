package w7;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.datasource.BitmapUtil;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.image.ImageDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;
import q7.f;
import w7.c;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends f implements w7.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f83086o;

    /* JADX INFO: renamed from: w7.a$a, reason: collision with other inner class name */
    class C1127a extends d {
        C1127a() {
        }

        @Override // q7.e
        public void release() {
            a.this.l(this);
        }
    }

    public interface b {
        Bitmap decode(byte[] bArr, int i10) throws ImageDecoderException;
    }

    public static final class c implements c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f83088b;

        public c() {
            this.f83088b = new b() { // from class: w7.b
                @Override // w7.a.b
                public final Bitmap decode(byte[] bArr, int i10) {
                    return a.p(bArr, i10);
                }
            };
        }

        @Override // w7.c.a
        public int supportsFormat(Format format) {
            String str = format.f57309o;
            return (str == null || !MimeTypes.isImage(str)) ? RendererCapabilities.create(0) : Util.isBitmapFactorySupportedMimeType(format.f57309o) ? RendererCapabilities.create(4) : RendererCapabilities.create(1);
        }

        @Override // w7.c.a
        public a createImageDecoder() {
            return new a(this.f83088b, null);
        }

        public c(b bVar) {
            this.f83088b = bVar;
        }
    }

    /* synthetic */ a(b bVar, C1127a c1127a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bitmap p(byte[] bArr, int i10) {
        return t(bArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap t(byte[] bArr, int i10) throws ImageDecoderException {
        try {
            return BitmapUtil.decode(bArr, i10, null, -1);
        } catch (ParserException e10) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i10 + ")", e10);
        } catch (IOException e11) {
            throw new ImageDecoderException(e11);
        }
    }

    @Override // q7.f
    protected DecoderInputBuffer c() {
        return new DecoderInputBuffer(1);
    }

    @Override // q7.f, q7.d
    @Nullable
    public /* bridge */ /* synthetic */ d dequeueOutputBuffer() throws ImageDecoderException {
        return (d) super.dequeueOutputBuffer();
    }

    @Override // q7.f, q7.d
    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public d d() {
        return new C1127a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException e(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q7.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ImageDecoderException f(DecoderInputBuffer decoderInputBuffer, d dVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f58454e);
            Assertions.checkState(byteBuffer.hasArray());
            Assertions.checkArgument(byteBuffer.arrayOffset() == 0);
            dVar.f83090f = this.f83086o.decode(byteBuffer.array(), byteBuffer.remaining());
            dVar.f81929b = decoderInputBuffer.f58456g;
            return null;
        } catch (ImageDecoderException e10) {
            return e10;
        }
    }

    private a(b bVar) {
        super(new DecoderInputBuffer[1], new d[1]);
        this.f83086o = bVar;
    }
}
