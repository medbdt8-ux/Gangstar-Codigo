package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements s.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Option f11011b = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Option f11012c = Option.memory("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.b f11013a;

    public c(@NonNull t.b bVar) {
        this.f11013a = bVar;
    }

    private Bitmap.CompressFormat a(Bitmap bitmap, s.d dVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) dVar.get(f11012c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // s.f
    @NonNull
    public EncodeStrategy getEncodeStrategy(@NonNull s.d dVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // s.f, s.a
    public boolean encode(@NonNull com.bumptech.glide.load.engine.s sVar, @NonNull File file, @NonNull s.d dVar) {
        boolean z10;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = (Bitmap) sVar.get();
        Bitmap.CompressFormat compressFormatA = a(bitmap, dVar);
        GlideTrace.beginSectionFormat("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatA);
        try {
            long logTime = LogTime.getLogTime();
            int iIntValue = ((Integer) dVar.get(f11011b)).intValue();
            OutputStream cVar = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e10) {
                e = e10;
            }
            try {
                cVar = this.f11013a != null ? new com.bumptech.glide.load.data.c(fileOutputStream, this.f11013a) : fileOutputStream;
                bitmap.compress(compressFormatA, iIntValue, cVar);
                cVar.close();
                try {
                    cVar.close();
                } catch (IOException unused) {
                }
                z10 = true;
            } catch (IOException e11) {
                e = e11;
                cVar = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (cVar != null) {
                    try {
                        cVar.close();
                    } catch (IOException unused2) {
                    }
                }
                z10 = false;
            } catch (Throwable th2) {
                th = th2;
                cVar = fileOutputStream;
                if (cVar != null) {
                    try {
                        cVar.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatA + " of size " + Util.getBitmapByteSize(bitmap) + " in " + LogTime.getElapsedMillis(logTime) + ", options format: " + dVar.get(f11012c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z10;
        } finally {
            GlideTrace.endSection();
        }
    }

    @Deprecated
    public c() {
        this.f11013a = null;
    }
}
