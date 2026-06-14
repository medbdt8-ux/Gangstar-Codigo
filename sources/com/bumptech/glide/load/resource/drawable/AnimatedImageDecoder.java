package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
public final class AnimatedImageDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f11057b;

    private static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f11058a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f11058a = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public Class<Drawable> getResourceClass() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.s
        public int getSize() {
            return this.f11058a.getIntrinsicWidth() * this.f11058a.getIntrinsicHeight() * Util.getBytesPerPixel(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.s
        public void recycle() {
            this.f11058a.stop();
            this.f11058a.clearAnimationCallbacks();
        }

        @Override // com.bumptech.glide.load.engine.s
        @NonNull
        public AnimatedImageDrawable get() {
            return this.f11058a;
        }
    }

    private static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDecoder f11059a;

        b(AnimatedImageDecoder animatedImageDecoder) {
            this.f11059a = animatedImageDecoder;
        }

        @Override // s.e
        public s decode(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull d dVar) throws IOException {
            return this.f11059a.a(ImageDecoder.createSource(byteBuffer), i10, i11, dVar);
        }

        @Override // s.e
        public boolean handles(@NonNull ByteBuffer byteBuffer, @NonNull d dVar) throws IOException {
            return this.f11059a.c(byteBuffer);
        }
    }

    private static final class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDecoder f11060a;

        c(AnimatedImageDecoder animatedImageDecoder) {
            this.f11060a = animatedImageDecoder;
        }

        @Override // s.e
        public s decode(@NonNull InputStream inputStream, int i10, int i11, @NonNull d dVar) throws IOException {
            return this.f11060a.a(ImageDecoder.createSource(ByteBufferUtil.fromStream(inputStream)), i10, i11, dVar);
        }

        @Override // s.e
        public boolean handles(@NonNull InputStream inputStream, @NonNull d dVar) throws IOException {
            return this.f11060a.b(inputStream);
        }
    }

    private AnimatedImageDecoder(List list, t.b bVar) {
        this.f11056a = list;
        this.f11057b = bVar;
    }

    public static e byteBufferDecoder(List<ImageHeaderParser> list, t.b bVar) {
        return new b(new AnimatedImageDecoder(list, bVar));
    }

    private boolean d(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }

    public static e streamDecoder(List<ImageHeaderParser> list, t.b bVar) {
        return new c(new AnimatedImageDecoder(list, bVar));
    }

    s a(ImageDecoder.Source source, int i10, int i11, d dVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new i(i10, i11, dVar));
        if (a0.a.a(drawableDecodeDrawable)) {
            return new a(a0.b.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean b(InputStream inputStream) {
        return d(ImageHeaderParserUtils.getType((List<ImageHeaderParser>) this.f11056a, inputStream, this.f11057b));
    }

    boolean c(ByteBuffer byteBuffer) {
        return d(ImageHeaderParserUtils.getType(this.f11056a, byteBuffer));
    }
}
