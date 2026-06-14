package com.android.vending.expansion.zipfile;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.util.Vector;
import n.a;

/* JADX INFO: loaded from: classes3.dex */
public class APKExpansionSupport {
    static String[] a(Context context, int i10, int i11) {
        String packageName = context.getPackageName();
        Vector vector = new Vector();
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(Environment.getExternalStorageDirectory().toString() + "/Android/obb/" + packageName);
            if (file.exists()) {
                if (i10 > 0) {
                    String str = file + File.separator + "main." + i10 + "." + packageName + ".obb";
                    if (new File(str).isFile()) {
                        vector.add(str);
                    }
                }
                if (i11 > 0) {
                    String str2 = file + File.separator + "patch." + i10 + "." + packageName + ".obb";
                    if (new File(str2).isFile()) {
                        vector.add(str2);
                    }
                }
            }
        }
        String[] strArr = new String[vector.size()];
        vector.toArray(strArr);
        return strArr;
    }

    public static a getAPKExpansionZipFile(Context context, int i10, int i11) throws IOException {
        String[] strArrA = a(context, i10, i11);
        int length = strArrA.length;
        a aVar = null;
        int i12 = 0;
        while (i12 < length) {
            a aVar2 = new a(strArrA[i12], aVar);
            i12++;
            aVar = aVar2;
        }
        return aVar;
    }
}
