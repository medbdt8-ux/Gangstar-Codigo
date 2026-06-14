package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface u {

    public static final class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f11038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f11039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t.b f11040c;

        a(ByteBuffer byteBuffer, List list, t.b bVar) {
            this.f11038a = byteBuffer;
            this.f11039b = list;
            this.f11040c = bVar;
        }

        private InputStream a() {
            return ByteBufferUtil.toStream(ByteBufferUtil.rewind(this.f11038a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        @Nullable
        public Bitmap decodeBitmap(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public int getImageOrientation() throws IOException {
            return ImageHeaderParserUtils.getOrientation((List<ImageHeaderParser>) this.f11039b, ByteBufferUtil.rewind(this.f11038a), this.f11040c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return ImageHeaderParserUtils.getType(this.f11039b, ByteBufferUtil.rewind(this.f11038a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public void stopGrowingBuffers() {
        }
    }

    public static final class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f11041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t.b f11042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f11043c;

        b(InputStream inputStream, List list, t.b bVar) {
            this.f11042b = (t.b) Preconditions.checkNotNull(bVar);
            this.f11043c = (List) Preconditions.checkNotNull(list);
            this.f11041a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        @Nullable
        public Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f11041a.rewindAndGet(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public int getImageOrientation() throws IOException {
            return ImageHeaderParserUtils.getOrientation((List<ImageHeaderParser>) this.f11043c, this.f11041a.rewindAndGet(), this.f11042b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return ImageHeaderParserUtils.getType((List<ImageHeaderParser>) this.f11043c, this.f11041a.rewindAndGet(), this.f11042b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public void stopGrowingBuffers() {
            this.f11041a.fixMarkLimits();
        }
    }

    public static final class c implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t.b f11044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f11045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f11046c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, t.b bVar) {
            this.f11044a = (t.b) Preconditions.checkNotNull(bVar);
            this.f11045b = (List) Preconditions.checkNotNull(list);
            this.f11046c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        @Nullable
        public Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f11046c.rewindAndGet().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public int getImageOrientation() throws IOException {
            return ImageHeaderParserUtils.getOrientation((List<ImageHeaderParser>) this.f11045b, this.f11046c, this.f11044a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public ImageHeaderParser.ImageType getImageType() throws IOException {
            return ImageHeaderParserUtils.getType((List<ImageHeaderParser>) this.f11045b, this.f11046c, this.f11044a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u
        public void stopGrowingBuffers() {
        }
    }

    @Nullable
    Bitmap decodeBitmap(BitmapFactory.Options options) throws IOException;

    int getImageOrientation() throws IOException;

    ImageHeaderParser.ImageType getImageType() throws IOException;

    void stopGrowingBuffers();
}
