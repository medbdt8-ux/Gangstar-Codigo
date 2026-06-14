package gadsme.support.http;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.download.Command;
import gadsme.bind.Support;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes8.dex */
public class HttpRequest {
    private static ExecutorService sExecutor;
    private byte[] mBinaryContent;
    private String mContent;
    private boolean mExecuting = false;
    private String mFinalDownloadPath = null;
    private Map<String, String> mHeaders;
    private Listener mListener;
    private final Map<String, Object> mParams;
    private int mStatusCode;
    private String mStatusMessage;
    private String mTargetDownloadPath;

    public interface Listener {
        void onComplete(int i10, String str, String str2, byte[] bArr, String str3, Map<String, String> map);
    }

    public HttpRequest(Map<String, Object> map, String str, Listener listener) {
        this.mParams = map;
        this.mTargetDownloadPath = str;
        this.mListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public void doInBackground() {
        File file;
        File file2;
        HttpURLConnection httpURLConnection;
        InputStream errorStream;
        byte[] bArr;
        InputStream errorStream2;
        String str;
        try {
            Map<String, Object> map = this.mParams;
            String absolutePath = this.mTargetDownloadPath;
            if (absolutePath != null) {
                file = new File(absolutePath);
                if (!file.isAbsolute()) {
                    file = new File(Support.getContext().getFilesDir().getAbsolutePath(), absolutePath);
                    absolutePath = file.getAbsolutePath();
                }
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                } else if (!parentFile.isDirectory()) {
                    throw new Error(parentFile + " is a file. Should be a directory");
                }
                file2 = new File(absolutePath + ".tmpdl");
                if (file2.exists()) {
                    if (file2.isDirectory()) {
                        throw new Error("Cannot overwrite " + file2 + " directory.");
                    }
                    file2.delete();
                }
            } else {
                file = null;
                file2 = null;
            }
            try {
                httpURLConnection = (HttpURLConnection) new URL((String) map.get("url")).openConnection();
                try {
                    String property = System.getProperty("http.agent");
                    if (property != null) {
                        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, property);
                    }
                    if (map.get("method") != null) {
                        String str2 = (String) map.get("method");
                        if (str2 != null) {
                            httpURLConnection.setRequestMethod(str2);
                        } else {
                            httpURLConnection.setRequestMethod("GET");
                        }
                    }
                    if (map.get("headers") != null) {
                        Map map2 = (Map) map.get("headers");
                        for (String str3 : map2.keySet()) {
                            if (map2.get(str3) != null) {
                                httpURLConnection.setRequestProperty(str3, "" + ((String) map2.get(str3)));
                            }
                        }
                    }
                    if (map.get("timeout") != null) {
                        int iIntValue = ((Integer) map.get("timeout")).intValue() * 1000;
                        httpURLConnection.setConnectTimeout(iIntValue);
                        httpURLConnection.setReadTimeout(iIntValue);
                    }
                    if (map.get("content") != null) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        dataOutputStream.writeBytes((String) map.get("content"));
                        dataOutputStream.flush();
                        dataOutputStream.close();
                    }
                    this.mStatusCode = httpURLConnection.getResponseCode();
                    this.mStatusMessage = httpURLConnection.getResponseMessage();
                    this.mHeaders = new HashMap();
                    String strTrim = null;
                    for (String str4 : httpURLConnection.getHeaderFields().keySet()) {
                        if (str4 != null) {
                            this.mHeaders.put(str4, httpURLConnection.getHeaderField(str4));
                            if (strTrim == null && str4.toLowerCase().equals("content-type")) {
                                strTrim = httpURLConnection.getHeaderField(str4).trim();
                            }
                        }
                    }
                    if (strTrim == null) {
                        strTrim = "application/octet-stream";
                    }
                    if (file != null) {
                        int i10 = this.mStatusCode;
                        if (i10 >= 200 && i10 < 300) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            InputStream inputStream = httpURLConnection.getInputStream();
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int i11 = inputStream.read(bArr2);
                                if (i11 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr2, 0, i11);
                                }
                            }
                            fileOutputStream.close();
                            if (file.exists()) {
                                if (file.isDirectory()) {
                                    throw new Error("Cannot overwrite " + file + " directory.");
                                }
                                file.delete();
                            }
                            file2.renameTo(file);
                            this.mFinalDownloadPath = file.getAbsolutePath();
                        }
                    } else if (isBinaryMimeType(strTrim)) {
                        try {
                            errorStream2 = this.mStatusCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                        } catch (Throwable th) {
                            th.printStackTrace();
                            int i12 = this.mStatusCode;
                            if (i12 >= 200 && i12 < 300) {
                                this.mStatusCode = 0;
                            }
                            errorStream2 = null;
                        }
                        if (errorStream2 != null) {
                            byte[] bArr3 = new byte[16384];
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int i13 = errorStream2.read(bArr3, 0, 16384);
                                if (i13 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr3, 0, i13);
                                }
                            }
                            errorStream2.close();
                            this.mBinaryContent = byteArrayOutputStream.toByteArray();
                            str = null;
                        } else {
                            str = null;
                            this.mBinaryContent = null;
                        }
                        this.mContent = str;
                    } else {
                        try {
                            errorStream = this.mStatusCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            int i14 = this.mStatusCode;
                            if (i14 >= 200 && i14 < 300) {
                                this.mStatusCode = 0;
                            }
                            errorStream = null;
                        }
                        if (errorStream != null) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb2.append(line);
                                sb2.append('\n');
                            }
                            bufferedReader.close();
                            this.mContent = sb2.toString();
                            bArr = null;
                        } else {
                            bArr = null;
                            this.mContent = null;
                        }
                        this.mBinaryContent = bArr;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        th.printStackTrace();
                        this.mStatusCode = 0;
                        this.mStatusMessage = th.getClass().getSimpleName() + " " + th.getMessage();
                        this.mContent = null;
                        this.mBinaryContent = null;
                        this.mHeaders = new HashMap();
                        if (httpURLConnection != null) {
                        }
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: gadsme.support.http.HttpRequest.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (HttpRequest.this.mListener != null) {
                                    HttpRequest.this.mListener.onComplete(HttpRequest.this.mStatusCode, HttpRequest.this.mStatusMessage, HttpRequest.this.mContent, HttpRequest.this.mBinaryContent, HttpRequest.this.mFinalDownloadPath, HttpRequest.this.mHeaders);
                                    HttpRequest.this.mListener = null;
                                }
                            }
                        });
                    } catch (Throwable th4) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
            }
            httpURLConnection.disconnect();
        } catch (Throwable th6) {
            th6.printStackTrace();
            this.mStatusCode = 0;
            this.mStatusMessage = th6.getClass().getSimpleName() + " " + th6.getMessage();
            this.mContent = null;
            this.mBinaryContent = null;
            this.mHeaders = new HashMap();
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: gadsme.support.http.HttpRequest.2
            @Override // java.lang.Runnable
            public void run() {
                if (HttpRequest.this.mListener != null) {
                    HttpRequest.this.mListener.onComplete(HttpRequest.this.mStatusCode, HttpRequest.this.mStatusMessage, HttpRequest.this.mContent, HttpRequest.this.mBinaryContent, HttpRequest.this.mFinalDownloadPath, HttpRequest.this.mHeaders);
                    HttpRequest.this.mListener = null;
                }
            }
        });
    }

    private static boolean isBinaryMimeType(String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.startsWith("text/")) {
            return false;
        }
        switch (lowerCase) {
            case "text/vnd.sun.j2me.app-descriptor":
            case "application/rss+xml":
            case "application/atom+xml":
            case "application/rtf":
            case "text/html":
            case "text/css":
            case "text/xml":
            case "application/xspf+xml":
            case "text/mathml":
            case "image/svg+xml":
            case "application/json":
            case "application/xhtml+xml":
            case "text/plain":
            case "application/x-perl":
            case "application/javascript":
            case "text/x-component":
            case "text/vnd.wap.wml":
                return false;
            default:
                return true;
        }
    }

    public HttpRequest execute() {
        if (!this.mExecuting) {
            this.mExecuting = true;
            if (sExecutor == null) {
                sExecutor = Executors.newCachedThreadPool();
            }
            sExecutor.execute(new Runnable() { // from class: gadsme.support.http.HttpRequest.1
                @Override // java.lang.Runnable
                public void run() {
                    HttpRequest.this.doInBackground();
                }
            });
        }
        return this;
    }
}
