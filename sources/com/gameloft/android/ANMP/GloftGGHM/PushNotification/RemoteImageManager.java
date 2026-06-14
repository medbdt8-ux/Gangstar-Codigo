package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.Command;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RemoteImageManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Bitmap f19524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f19525b = Boolean.FALSE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19526c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f19527d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f19528e = "1622:53102:9.7.0f:android:googleplay";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HashMap f19529f;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19530a;

        a(Context context) {
            this.f19530a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            String unused = RemoteImageManager.f19526c = RemoteImageManager.GetAssetURL(this.f19530a);
            if (RemoteImageManager.f19526c == null || RemoteImageManager.f19526c.isEmpty()) {
                RemoteImageManager.GetIrisService(this.f19530a);
                String unused2 = RemoteImageManager.f19526c = RemoteImageManager.GetAssetURL(this.f19530a);
                if (RemoteImageManager.f19526c == null || RemoteImageManager.f19526c.isEmpty()) {
                    Boolean unused3 = RemoteImageManager.f19525b = Boolean.TRUE;
                    return;
                }
            }
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(RemoteImageManager.f19526c).openConnection();
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.addRequestProperty("Accept-Language", "en-US,en;q=0.8");
                httpURLConnection.addRequestProperty(Command.HTTP_HEADER_USER_AGENT, "Mozilla");
                httpURLConnection.addRequestProperty("Referer", "google.com");
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200 && (responseCode == 302 || responseCode == 301 || responseCode == 303)) {
                    httpURLConnection = (HttpURLConnection) new URL(httpURLConnection.getHeaderField("Location")).openConnection();
                }
                String headerField = httpURLConnection.getHeaderField(Command.HTTP_HEADER_ETAG);
                Environment.getExternalStorageDirectory().getAbsolutePath();
                String etagAssetFromFile = PNImageHelper.getEtagAssetFromFile(this.f19530a, SimplifiedAndroidUtils.f19540k);
                if (headerField == null || headerField.isEmpty()) {
                    RemoteImageManager.GetLocalAsset(this.f19530a);
                    return;
                }
                if (headerField.equals(etagAssetFromFile)) {
                    Bitmap unused4 = RemoteImageManager.f19524a = PNImageHelper.LoadBitmapImageFromStorage(this.f19530a, SimplifiedAndroidUtils.f19540k);
                    return;
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(httpURLConnection.getInputStream());
                    if (PNImageHelper.SaveBitmapImageToExternalStorage(this.f19530a, bitmapDecodeStream, SimplifiedAndroidUtils.f19540k) != null) {
                        PNImageHelper.saveAssetEtag(this.f19530a, SimplifiedAndroidUtils.f19540k, headerField);
                        PNImageHelper.loadMap(this.f19530a);
                        PNImageHelper.addAsset(this.f19530a, SimplifiedAndroidUtils.f19540k, Long.valueOf(System.currentTimeMillis()));
                        PNImageHelper.saveMap(this.f19530a);
                    }
                    Bitmap unused5 = RemoteImageManager.f19524a = bitmapDecodeStream;
                } catch (IOException unused6) {
                }
            } catch (Exception unused7) {
                Boolean unused8 = RemoteImageManager.f19525b = Boolean.TRUE;
                Bitmap unused9 = RemoteImageManager.f19524a = null;
            }
        }
    }

    public static Bitmap GetAsset() {
        return f19524a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GetAssetURL(Context context) throws Throwable {
        String strGetIrisServiceFromPreference = GetIrisServiceFromPreference(context);
        if (strGetIrisServiceFromPreference == null) {
            strGetIrisServiceFromPreference = GetIrisService(context);
        }
        if (strGetIrisServiceFromPreference == null) {
            return null;
        }
        return "https://" + strGetIrisServiceFromPreference + "/assets/" + f19528e + "/" + SimplifiedAndroidUtils.f19540k;
    }

    private static String GetDatacenter() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://eve.gameloft.com:443/config/" + f19528e + "/datacenters").openConnection();
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    try {
                        return new JSONObject(stringBuffer.toString()).getString("name");
                    } catch (JSONException unused) {
                        JSONArray jSONArray = new JSONArray(stringBuffer.toString());
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string = jSONObject.getString("name");
                            String string2 = jSONObject.getString("status");
                            boolean z10 = jSONObject.getBoolean("preferred");
                            if (string2.equals(AppMeasurementSdk.ConditionalUserProperty.ACTIVE) && z10) {
                                return string;
                            }
                        }
                        return null;
                    }
                }
                stringBuffer.append(line);
                stringBuffer.append('\r');
            }
        } catch (JSONException | Exception unused2) {
            return null;
        }
    }

    private static String GetEnvironment() {
        String str = f19528e;
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (f19529f == null) {
            f19529f = new HashMap();
        }
        String string = (String) f19529f.get("pandora");
        if (string != null && !string.isEmpty()) {
            return string;
        }
        try {
            String strGetDatacenter = GetDatacenter();
            if (strGetDatacenter == null) {
                return string;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://eve.gameloft.com:443/config/" + f19528e + "/datacenters/" + strGetDatacenter + "/urls").openConnection();
            if (httpURLConnection.getResponseCode() == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                    stringBuffer.append('\r');
                }
                bufferedReader.close();
                try {
                    try {
                        string = new JSONObject(stringBuffer.toString()).getString("pandora");
                    } catch (JSONException unused) {
                        string = new JSONObject(new JSONArray(stringBuffer.toString()).get(0).toString()).getString("pandora");
                    }
                } catch (JSONException unused2) {
                }
                if (string != null && !string.isEmpty()) {
                    f19529f.put("pandora", string);
                }
            }
            httpURLConnection.disconnect();
            return string;
        } catch (UnknownHostException | Exception unused3) {
            return string;
        }
    }

    public static String GetIrisService(Context context) throws Throwable {
        String strGetEnvironment = GetEnvironment();
        if (strGetEnvironment == null || strGetEnvironment.isEmpty()) {
            return null;
        }
        String stringFromURL = getStringFromURL(strGetEnvironment + "/locate?service=asset");
        if (stringFromURL == null || stringFromURL.isEmpty()) {
            return stringFromURL;
        }
        SharedPreferences.Editor editorEdit = Prefs.get(context).edit();
        editorEdit.putString("iris_service", stringFromURL);
        editorEdit.apply();
        return stringFromURL;
    }

    private static String GetIrisServiceFromPreference(Context context) {
        SharedPreferences sharedPreferences = Prefs.get(context);
        sharedPreferences.edit();
        if (sharedPreferences.contains("iris_service")) {
            return sharedPreferences.getString("iris_service", "");
        }
        return null;
    }

    public static boolean GetLocalAsset(Context context) {
        int identifier;
        f19524a = null;
        try {
            identifier = context.getResources().getIdentifier(SimplifiedAndroidUtils.f19540k, "raw", context.getPackageName());
            try {
                f19524a = BitmapFactory.decodeResource(context.getResources(), identifier);
            } catch (Exception unused) {
                f19524a = null;
            }
        } catch (Exception unused2) {
            identifier = 0;
        }
        return f19524a != null && identifier > 0;
    }

    public static boolean GetRemoteAsset(Context context) {
        f19524a = null;
        f19526c = null;
        f19525b = Boolean.FALSE;
        new a(context).start();
        int i10 = 0;
        do {
            i10++;
            if (f19524a != null || f19525b.booleanValue()) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
        } while (i10 <= 20);
        f19526c = null;
        return f19524a != null;
    }

    private static String getStringFromStream(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        byte[] bArr;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(inputStream.available(), 2048));
            try {
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    bArr = new byte[2048];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i10 = bufferedInputStream.read(bArr);
                if (i10 == -1) {
                    String string = byteArrayOutputStream.toString("UTF-8");
                    bufferedInputStream.close();
                    byteArrayOutputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    private static String getStringFromURL(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception unused) {
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setInstanceFollowRedirects(true);
            String stringFromStream = getStringFromStream(httpURLConnection.getInputStream());
            httpURLConnection.disconnect();
            return stringFromStream;
        } catch (Exception unused2) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }
}
