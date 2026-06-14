package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import s.d;
import s.e;
import y.i;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
@Deprecated
public final class AnimatedWebpDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f11062b;

    private static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f11063a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f11063a = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public Class<Drawable> getResourceClass() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.s
        public int getSize() {
            return this.f11063a.getIntrinsicWidth() * this.f11063a.getIntrinsicHeight() * Util.getBytesPerPixel(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.s
        public void recycle() {
            this.f11063a.stop();
            this.f11063a.clearAnimationCallbacks();
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public AnimatedImageDrawable get() {
            return this.f11063a;
        }
    }

    private static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedWebpDecoder f11064a;

        b(AnimatedWebpDecoder animatedWebpDecoder) {
            this.f11064a = animatedWebpDecoder;
        }

        @Override // s.e
        public s decode(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull d dVar) throws IOException {
            return this.f11064a.a(ImageDecoder.createSource(byteBuffer), i10, i11, dVar);
        }

        @Override // s.e
        public boolean handles(@NonNull ByteBuffer byteBuffer, @NonNull d dVar) throws IOException {
            return this.f11064a.c(byteBuffer);
        }
    }

    private static final class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedWebpDecoder f11065a;

        c(AnimatedWebpDecoder animatedWebpDecoder) {
            this.f11065a = animatedWebpDecoder;
        }

        @Override // s.e
        public s decode(@NonNull InputStream inputStream, int i10, int i11, @NonNull d dVar) throws IOException {
            return this.f11065a.a(ImageDecoder.createSource(ByteBufferUtil.fromStream(inputStream)), i10, i11, dVar);
        }

        @Override // s.e
        public boolean handles(@NonNull InputStream inputStream, @NonNull d dVar) throws IOException {
            return this.f11065a.b(inputStream);
        }
    }

    private AnimatedWebpDecoder(List list, t.b bVar) {
        this.f11061a = list;
        this.f11062b = bVar;
    }

    public static e byteBufferDecoder(List<ImageHeaderParser> list, t.b bVar) {
        return new b(new AnimatedWebpDecoder(list, bVar));
    }

    private boolean d(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public static e streamDecoder(List<ImageHeaderParser> list, t.b bVar) {
        return new c(new AnimatedWebpDecoder(list, bVar));
    }

    s a(ImageDecoder.Source source, int i10, int i11, d dVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new i(i10, i11, dVar));
        if (a0.a.a(drawableDecodeDrawable)) {
            return new a(a0.b.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + drawableDecodeDrawable);
    }

    boolean b(InputStream inputStream) {
        return d(ImageHeaderParserUtils.getType((List<ImageHeaderParser>) this.f11061a, inputStream, this.f11062b));
    }

    boolean c(ByteBuffer byteBuffer) {
        return d(ImageHeaderParserUtils.getType(this.f11061a, byteBuffer));
    }
}
