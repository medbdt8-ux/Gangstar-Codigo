package c0;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.ironsource.C3411b4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import r.a;

/* JADX INFO: loaded from: classes.dex */
public class a implements s.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0115a f4990f = new C0115a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f4991g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f4994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0115a f4995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c0.b f4996e;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    static class C0115a {
        C0115a() {
        }

        r.a a(a.InterfaceC1110a interfaceC1110a, r.c cVar, ByteBuffer byteBuffer, int i10) {
            return new r.e(interfaceC1110a, cVar, byteBuffer, i10);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f4997a = Util.createQueue(0);

        b() {
        }

        synchronized r.d a(ByteBuffer byteBuffer) {
            r.d dVar;
            try {
                dVar = (r.d) this.f4997a.poll();
                if (dVar == null) {
                    dVar = new r.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVar.setData(byteBuffer);
        }

        synchronized void b(r.d dVar) {
            dVar.clear();
            this.f4997a.offer(dVar);
        }
    }

    public a(Context context) {
        this(context, Glide.get(context).getRegistry().getImageHeaderParsers(), Glide.get(context).getBitmapPool(), Glide.get(context).getArrayPool());
    }

    private e a(ByteBuffer byteBuffer, int i10, int i11, r.d dVar, s.d dVar2) {
        long logTime = LogTime.getLogTime();
        try {
            r.c header = dVar.parseHeader();
            if (header.getNumFrames() > 0 && header.getStatus() == 0) {
                Bitmap.Config config = dVar2.get(i.f5037a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                r.a aVarA = this.f4995d.a(this.f4996e, header, byteBuffer, b(header, i10, i11));
                aVarA.setDefaultBitmapConfig(config);
                aVarA.advance();
                Bitmap nextFrame = aVarA.getNextFrame();
                if (nextFrame == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.getElapsedMillis(logTime));
                    }
                    return null;
                }
                e eVar = new e(new c(this.f4992a, aVarA, UnitTransformation.get(), i10, i11, nextFrame));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.getElapsedMillis(logTime));
                }
                return eVar;
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.getElapsedMillis(logTime));
            }
        }
    }

    private static int b(r.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.getHeight() / i11, cVar.getWidth() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.getWidth() + "x" + cVar.getHeight() + C3411b4.j.f36702e);
        }
        return iMax;
    }

    @Override // s.e
    public e decode(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull s.d dVar) {
        r.d dVarA = this.f4994c.a(byteBuffer);
        try {
            return a(byteBuffer, i10, i11, dVarA, dVar);
        } finally {
            this.f4994c.b(dVarA);
        }
    }

    @Override // s.e
    public boolean handles(@NonNull ByteBuffer byteBuffer, @NonNull s.d dVar) throws IOException {
        return !((Boolean) dVar.get(i.f5038b)).booleanValue() && ImageHeaderParserUtils.getType(this.f4993b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public a(Context context, List<ImageHeaderParser> list, t.d dVar, t.b bVar) {
        this(context, list, dVar, bVar, f4991g, f4990f);
    }

    a(Context context, List list, t.d dVar, t.b bVar, b bVar2, C0115a c0115a) {
        this.f4992a = context.getApplicationContext();
        this.f4993b = list;
        this.f4995d = c0115a;
        this.f4996e = new c0.b(dVar, bVar);
        this.f4994c = bVar2;
    }
}
