package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class PNImageHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f19521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Integer f19522b = 604800000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Integer f19523c = 15;

    public static String GetExternalPnFolder(Context context) {
        return SUtils.getSDFolder() + "/pn_images";
    }

    public static Bitmap LoadBitmapImageFromStorage(Context context, String str) {
        try {
            File file = new File(GetExternalPnFolder(context) + "/" + str + "/image.jpg");
            if (file.exists()) {
                return BitmapFactory.decodeStream(new FileInputStream(file));
            }
            return null;
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public static String SaveBitmapImageToExternalStorage(Context context, Bitmap bitmap, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        String strGetExternalPnFolder = GetExternalPnFolder(context);
        File file = new File(strGetExternalPnFolder);
        if (!file.exists()) {
            file.mkdir();
        }
        String str2 = strGetExternalPnFolder + "/" + str;
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdir();
        }
        try {
            fileOutputStream = new FileOutputStream(new File(str2 + "/image.jpg"));
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                return str2;
            } catch (Exception unused2) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                }
                throw th;
            }
        } catch (Exception unused5) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
        }
    }

    public static void addAsset(Context context, String str, Long l10) {
        removeAssetByName(str);
        f19521a.put(l10, str);
    }

    public static void checkAndRemoveExpiredResouce(Context context) {
        Map map = f19521a;
        if (map == null || map.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = f19521a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((Long) entry.getKey()).longValue() + ((long) f19522b.intValue()) < jCurrentTimeMillis) {
                removeSavedImageFile(context, (String) entry.getValue());
                it.remove();
            }
        }
    }

    public static void checkAndRemoveIfReachLimitedResourceAmount(Context context) {
        Map map = f19521a;
        if (map == null || map.isEmpty()) {
            return;
        }
        sortMapByKey();
        ArrayList arrayList = new ArrayList(f19521a.keySet());
        int size = (f19521a.size() - f19523c.intValue()) + 1;
        for (int i10 = 0; i10 < size; i10++) {
            removeSavedImageFile(context, (String) f19521a.get(arrayList.get(i10)));
            f19521a.remove(arrayList.get(i10));
        }
    }

    public static String getEtagAssetFromFile(Context context, String str) {
        try {
            File file = new File(GetExternalPnFolder(context) + "/" + str + "/etag.txt");
            if (!file.exists()) {
                return "0000000000";
            }
            byte[] bArr = new byte[(int) file.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr);
        } catch (Exception unused) {
            return "0000000000";
        }
    }

    public static Map<Long, String> getmTimeLog() {
        return f19521a;
    }

    public static void loadMap(Context context) {
        String str = GetExternalPnFolder(context) + "/Time_log.txt";
        f19521a = null;
        f19521a = new HashMap();
        try {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String[] strArrSplit = line.split(",", 2);
                if (strArrSplit.length >= 2) {
                    f19521a.put(Long.valueOf(Long.parseLong(strArrSplit[0])), strArrSplit[1]);
                }
            }
        } catch (FileNotFoundException | IOException unused) {
        }
        sortMapByKey();
    }

    public static void removeAssetByName(String str) {
        Map map = f19521a;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator it = f19521a.entrySet().iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase((String) ((Map.Entry) it.next()).getValue())) {
                it.remove();
            }
        }
    }

    public static boolean removeSavedImageFile(Context context, String str) {
        File file = new File(GetExternalPnFolder(context) + "/" + str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        return file.delete();
    }

    public static void saveAssetEtag(Context context, String str, String str2) {
        String str3 = GetExternalPnFolder(context) + "/" + str + "/etag.txt";
        try {
            File file = new File(str3);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
        } catch (Exception unused) {
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str3);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            outputStreamWriter.write(str2);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            fileOutputStream.close();
        } catch (Exception unused2) {
        }
    }

    public static void saveMap(Context context) {
        if (f19521a == null) {
            return;
        }
        try {
            File file = new File(GetExternalPnFolder(context) + "/Time_log.txt");
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
            if (f19521a.isEmpty()) {
                file.delete();
                return;
            }
            sortMapByKey();
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            for (Long l10 : f19521a.keySet()) {
                bufferedWriter.write(l10.toString() + "," + ((String) f19521a.get(l10)) + "\n");
            }
            bufferedWriter.close();
        } catch (Exception unused) {
        }
    }

    public static void sortMapByKey() {
        f19521a = new TreeMap(f19521a);
    }

    public boolean isAssetAlreadyExist(Context context, String str) {
        return new File(GetExternalPnFolder(context) + "/" + str + "/image.jpg").exists();
    }
}
