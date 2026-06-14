package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.tracing.Trace;
import c0.j;
import com.bumptech.glide.a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.model.DirectResourceLoader;
import com.bumptech.glide.load.model.ResourceUriLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.a;
import com.bumptech.glide.load.model.b;
import com.bumptech.glide.load.model.c;
import com.bumptech.glide.load.model.d;
import com.bumptech.glide.load.model.e;
import com.bumptech.glide.load.model.f;
import com.bumptech.glide.load.model.k;
import com.bumptech.glide.load.model.l;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.i;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.load.resource.bitmap.v;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.x;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.load.resource.bitmap.z;
import com.bumptech.glide.load.resource.drawable.AnimatedImageDecoder;
import com.bumptech.glide.util.GlideSuppliers;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import x.a;
import x.b;
import x.c;
import x.d;
import x.g;
import z.a;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    class a implements GlideSuppliers.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Glide f10507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f10508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e0.a f10509d;

        a(Glide glide, List list, e0.a aVar) {
            this.f10507b = glide;
            this.f10508c = list;
            this.f10509d = aVar;
        }

        @Override // com.bumptech.glide.util.GlideSuppliers.b
        public Registry get() {
            if (this.f10506a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.f10506a = true;
            try {
                return e.a(this.f10507b, this.f10508c, this.f10509d);
            } finally {
                this.f10506a = false;
                Trace.endSection();
            }
        }
    }

    static Registry a(Glide glide, List list, e0.a aVar) {
        t.d bitmapPool = glide.getBitmapPool();
        t.b arrayPool = glide.getArrayPool();
        Context applicationContext = glide.d().getApplicationContext();
        c experiments = glide.d().getExperiments();
        Registry registry = new Registry();
        b(applicationContext, registry, bitmapPool, arrayPool, experiments);
        c(applicationContext, glide, registry, list, aVar);
        return registry;
    }

    private static void b(Context context, Registry registry, t.d dVar, t.b bVar, c cVar) {
        s.e gVar;
        s.e yVar;
        Registry registry2;
        Object obj;
        registry.register(new DefaultImageHeaderParser());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 27) {
            registry.register(new s());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> imageHeaderParsers = registry.getImageHeaderParsers();
        c0.a aVar = new c0.a(context, imageHeaderParsers, dVar, bVar);
        s.e eVarParcel = VideoDecoder.parcel(dVar);
        p pVar = new p(registry.getImageHeaderParsers(), resources.getDisplayMetrics(), dVar, bVar);
        if (i10 < 28 || !cVar.isEnabled(a.c.class)) {
            gVar = new com.bumptech.glide.load.resource.bitmap.g(pVar);
            yVar = new y(pVar, bVar);
        } else {
            yVar = new v();
            gVar = new i();
        }
        if (i10 >= 28) {
            registry.append("Animation", InputStream.class, Drawable.class, AnimatedImageDecoder.streamDecoder(imageHeaderParsers, bVar));
            registry.append("Animation", ByteBuffer.class, Drawable.class, AnimatedImageDecoder.byteBufferDecoder(imageHeaderParsers, bVar));
        }
        a0.i iVar = new a0.i(context);
        com.bumptech.glide.load.resource.bitmap.c cVar2 = new com.bumptech.glide.load.resource.bitmap.c(bVar);
        d0.a aVar2 = new d0.a();
        d0.d dVar2 = new d0.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.append(ByteBuffer.class, new w.a()).append(InputStream.class, new w.h(bVar)).append("Bitmap", ByteBuffer.class, Bitmap.class, gVar).append("Bitmap", InputStream.class, Bitmap.class, yVar);
        if (ParcelFileDescriptorRewinder.isSupported()) {
            registry.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new w(pVar));
        }
        registry.append("Bitmap", ParcelFileDescriptor.class, Bitmap.class, eVarParcel).append("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.asset(dVar)).append(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.getInstance()).append("Bitmap", Bitmap.class, Bitmap.class, new z()).append(Bitmap.class, (s.f) cVar2).append("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVar)).append("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, yVar)).append("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, eVarParcel)).append(BitmapDrawable.class, (s.f) new com.bumptech.glide.load.resource.bitmap.b(dVar, cVar2)).append("Animation", InputStream.class, c0.c.class, new j(imageHeaderParsers, aVar, bVar)).append("Animation", ByteBuffer.class, c0.c.class, aVar).append(c0.c.class, (s.f) new c0.d()).append(r.a.class, r.a.class, UnitModelLoader.Factory.getInstance()).append("Bitmap", r.a.class, Bitmap.class, new c0.h(dVar)).append(Uri.class, Drawable.class, iVar).append(Uri.class, Bitmap.class, new x(iVar, dVar)).register(new a.C1139a()).append(File.class, ByteBuffer.class, new c.b()).append(File.class, InputStream.class, new e.C0161e()).append(File.class, File.class, new b0.a()).append(File.class, ParcelFileDescriptor.class, new e.b()).append(File.class, File.class, UnitModelLoader.Factory.getInstance()).register(new k.a(bVar));
        if (ParcelFileDescriptorRewinder.isSupported()) {
            registry2 = registry;
            obj = AssetFileDescriptor.class;
            registry2.register(new ParcelFileDescriptorRewinder.a());
        } else {
            registry2 = registry;
            obj = AssetFileDescriptor.class;
        }
        w.g gVarInputStreamFactory = DirectResourceLoader.inputStreamFactory(context);
        w.g gVarAssetFileDescriptorFactory = DirectResourceLoader.assetFileDescriptorFactory(context);
        w.g gVarDrawableFactory = DirectResourceLoader.drawableFactory(context);
        Class cls = Integer.TYPE;
        registry2.append(cls, InputStream.class, gVarInputStreamFactory).append(Integer.class, InputStream.class, gVarInputStreamFactory).append(cls, (Class) obj, gVarAssetFileDescriptorFactory).append(Integer.class, (Class) obj, gVarAssetFileDescriptorFactory).append(cls, Drawable.class, gVarDrawableFactory).append(Integer.class, Drawable.class, gVarDrawableFactory).append(Uri.class, InputStream.class, ResourceUriLoader.newStreamFactory(context)).append(Uri.class, (Class) obj, ResourceUriLoader.newAssetFileDescriptorFactory(context));
        k.c cVar3 = new k.c(resources);
        k.a aVar3 = new k.a(resources);
        k.b bVar2 = new k.b(resources);
        registry2.append(Integer.class, Uri.class, cVar3).append(cls, Uri.class, cVar3).append(Integer.class, (Class) obj, (w.g) aVar3).append(cls, (Class) obj, (w.g) aVar3).append(Integer.class, InputStream.class, bVar2).append(cls, InputStream.class, bVar2);
        registry2.append(String.class, InputStream.class, new d.c()).append(Uri.class, InputStream.class, new d.c()).append(String.class, InputStream.class, new l.c()).append(String.class, ParcelFileDescriptor.class, new l.b()).append(String.class, (Class) obj, (w.g) new l.a()).append(Uri.class, InputStream.class, new a.c(context.getAssets())).append(Uri.class, (Class) obj, (w.g) new a.b(context.getAssets())).append(Uri.class, InputStream.class, new b.a(context)).append(Uri.class, InputStream.class, new c.a(context));
        if (i10 >= 29) {
            registry2.append(Uri.class, InputStream.class, new d.c(context));
            registry2.append(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        registry2.append(Uri.class, InputStream.class, new m.d(contentResolver)).append(Uri.class, ParcelFileDescriptor.class, new m.b(contentResolver)).append(Uri.class, (Class) obj, (w.g) new m.a(contentResolver)).append(Uri.class, InputStream.class, new n.a()).append(URL.class, InputStream.class, new g.a()).append(Uri.class, File.class, new f.a(context)).append(w.b.class, InputStream.class, new a.C1130a()).append(byte[].class, ByteBuffer.class, new b.a()).append(byte[].class, InputStream.class, new b.d()).append(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance()).append(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance()).append(Drawable.class, Drawable.class, new a0.j()).register(Bitmap.class, BitmapDrawable.class, new d0.b(resources)).register(Bitmap.class, byte[].class, aVar2).register(Drawable.class, byte[].class, new d0.c(dVar, aVar2, dVar2)).register(c0.c.class, byte[].class, dVar2);
        s.e eVarByteBuffer = VideoDecoder.byteBuffer(dVar);
        registry2.append(ByteBuffer.class, Bitmap.class, eVarByteBuffer);
        registry2.append(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, eVarByteBuffer));
    }

    private static void c(Context context, Glide glide, Registry registry, List list, e0.a aVar) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            coil.intercept.a.a(it.next());
            throw null;
        }
        if (aVar != null) {
            aVar.registerComponents(context, glide, registry);
        }
    }

    static GlideSuppliers.b d(Glide glide, List list, e0.a aVar) {
        return new a(glide, list, aVar);
    }
}
