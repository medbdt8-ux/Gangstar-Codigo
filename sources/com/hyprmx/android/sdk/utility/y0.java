package com.hyprmx.android.sdk.utility;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.hyprmx.android.sdk.utility.y0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32301a;

    public y0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f32301a = context;
    }

    public final void a(String str, Bitmap bitmap) throws FileNotFoundException {
        File file = new File(str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        Intrinsics.checkNotNullParameter(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(this)");
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uriFromFile.toString());
        contentValues.put("mime_type", fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null);
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
        ContentResolver contentResolver = this.f32301a.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert != null) {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                    outputStreamOpenOutputStream.flush();
                    kotlin.m mVar = kotlin.m.f77947a;
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            MediaScannerConnection.scanFile(this.f32301a, new String[]{file.toString()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: a5.c
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    y0.a(str2, uri);
                }
            });
        }
    }

    public static final void a(String str, Uri uri) {
        HyprMXLog.d("Scanned media file: -> " + str);
    }

    @Override // com.hyprmx.android.sdk.utility.w0
    public final Object a(Bitmap bitmap, String str, jc.c cVar) throws FileNotFoundException {
        if (Build.VERSION.SDK_INT < 29) {
            return BuildersKt.withContext(Dispatchers.getIO(), new x0(bitmap, str, null), cVar);
        }
        a(str, bitmap);
        return kotlin.m.f77947a;
    }
}
