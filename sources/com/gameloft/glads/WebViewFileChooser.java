package com.gameloft.glads;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes5.dex */
class WebViewFileChooser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f20396a = "image/*";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ValueCallback f20397b;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 == 0) {
                WebViewFileChooser.TakePicture();
            } else {
                if (i10 != 1) {
                    return;
                }
                WebViewFileChooser.FilePicker();
            }
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            WebViewFileChooser.Close(null);
        }
    }

    private static boolean CanTakePhotoFromBuffer() {
        String lowerCase = Build.MODEL.toLowerCase();
        return lowerCase.contains("nexus") || lowerCase.contains("asus") || lowerCase.contains("sm-g928f");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Close(Uri[] uriArr) {
        ValueCallback valueCallback = f20397b;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uriArr);
        }
        f20397b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void FilePicker() {
        try {
            Intent intent = new Intent();
            intent.setType(f20396a);
            intent.setAction("android.intent.action.GET_CONTENT");
            Utils.GetActivity().startActivityForResult(Intent.createChooser(intent, "Select File"), 143592);
        } catch (Exception unused) {
            Close(null);
        }
    }

    private static void HandleFilePickerResponse(int i10, int i11, Intent intent) {
        Uri[] uriArr = null;
        if (i11 != -1) {
            Close(null);
        } else {
            try {
                uriArr = new Uri[]{Uri.parse(intent.getDataString())};
            } catch (Exception unused) {
            }
            Close(uriArr);
        }
    }

    private static void HandleTakePictureResponse(int i10, int i11, Intent intent) {
        Uri[] uriArr = null;
        if (i11 != -1) {
            Close(null);
            return;
        }
        if (!CanTakePhotoFromBuffer()) {
            Cursor cursorManagedQuery = Utils.GetActivity().managedQuery(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data"}, null, null, "_id DESC");
            cursorManagedQuery.moveToFirst();
            while (true) {
                String string = cursorManagedQuery.getString(cursorManagedQuery.getColumnIndex("_data"));
                if (string != null) {
                    uriArr = new Uri[]{Uri.fromFile(new File(string))};
                    break;
                } else if (cursorManagedQuery.moveToNext()) {
                }
            }
            Close(uriArr);
        }
        Bitmap bitmap = (Bitmap) intent.getExtras().get("data");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "GL" + System.currentTimeMillis() + ".png";
        File file = new File(str);
        file.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(byteArray);
        fileOutputStream.flush();
        uriArr = new Uri[]{Uri.fromFile(new File(str))};
        Close(uriArr);
    }

    static boolean ShowFileChooser(ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback valueCallback2 = f20397b;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        f20397b = valueCallback;
        ShowSelectionMenu();
        return true;
    }

    private static void ShowSelectionMenu() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Utils.GetActivity());
        builder.setTitle("Add Photo!");
        builder.setItems(new CharSequence[]{"Take Photo", "Choose from Library"}, new a());
        builder.setOnCancelListener(new b());
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void TakePicture() {
        try {
            Activity activityGetActivity = Utils.GetActivity();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(activityGetActivity.getPackageManager()) != null) {
                activityGetActivity.startActivityForResult(intent, 143591);
            } else {
                Close(null);
            }
        } catch (Exception unused) {
            Close(null);
        }
    }

    static boolean onActivityResult(int i10, int i11, Intent intent) {
        switch (i10) {
            case 143591:
                HandleTakePictureResponse(i10, i11, intent);
                break;
            case 143592:
                HandleFilePickerResponse(i10, i11, intent);
                break;
        }
        return true;
    }
}
