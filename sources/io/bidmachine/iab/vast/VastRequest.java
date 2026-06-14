package io.bidmachine.iab.vast;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3445d4;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.IabError;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.utils.Utils;
import io.bidmachine.iab.vast.VastUrlProcessorRegistry;
import io.bidmachine.iab.vast.activity.VastActivity;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.iab.vast.processor.DefaultMediaPicker;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.processor.VastMediaPicker;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class VastRequest {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f56804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VastAd f56805d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bundle f56807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private VastMediaPicker f56808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f7.e f56809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private VastAdMeasurer f56810i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Float f56812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f56813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f56814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f56815n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f56817p;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final VastUrlProcessorRegistry.b f56801z = new l();
    private static int A = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CacheControl f56803b = CacheControl.FullLoad;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private VideoType f56806e = VideoType.NonRewarded;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f56811j = 3.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56816o = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f56818q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f56819r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f56820s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f56821t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f56822u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f56823v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f56824w = 5.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f56825x = new AtomicBoolean(false);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicBoolean f56826y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56802a = UUID.randomUUID().toString();

    public class a {
        public a() {
        }

        public a addExtra(@NonNull String str, @Nullable String str2) {
            VastRequest.this.addExtra(str, str2);
            return this;
        }

        @NonNull
        public VastRequest build() {
            return VastRequest.this;
        }

        public a forceUseNativeCloseTime(boolean z10) {
            VastRequest.this.f56814m = z10;
            return this;
        }

        public a setAdMeasurer(@Nullable VastAdMeasurer vastAdMeasurer) {
            VastRequest.this.f56810i = vastAdMeasurer;
            return this;
        }

        public a setAutoClose(boolean z10) {
            VastRequest.this.f56817p = z10;
            return this;
        }

        public a setCacheControl(@NonNull CacheControl cacheControl) {
            VastRequest.this.f56803b = cacheControl;
            return this;
        }

        public a setCompanionCloseTime(int i10) {
            VastRequest.this.f56813l = i10;
            return this;
        }

        public a setMaxDuration(int i10) {
            VastRequest.this.f56815n = i10;
            return this;
        }

        public a setMediaFilePicker(@Nullable VastMediaPicker<MediaFileTag> vastMediaPicker) {
            VastRequest.this.f56808g = vastMediaPicker;
            return this;
        }

        public a setPlaceholderTimeoutSec(float f10) {
            VastRequest.this.f56811j = f10;
            return this;
        }

        public a setPreloadCompanion(boolean z10) {
            VastRequest.this.f56820s = z10;
            return this;
        }

        public a setUseScreenSizeForCompanionOrientation(boolean z10) {
            VastRequest.this.f56819r = z10;
            return this;
        }

        public a setUseScreenSizeForVideoOrientation(boolean z10) {
            VastRequest.this.f56818q = z10;
            return this;
        }

        public a setVideoCloseTime(int i10) {
            VastRequest.this.f56812k = Float.valueOf(i10);
            return this;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56828a;

        static {
            int[] iArr = new int[CacheControl.values().length];
            f56828a = iArr;
            try {
                iArr[CacheControl.FullLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56828a[CacheControl.Stream.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56828a[CacheControl.PartialLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f56829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f7.c f56830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f56831c;

        c(String str, f7.c cVar, Context context) {
            this.f56829a = str;
            this.f56830b = cVar;
            this.f56831c = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            BufferedReader bufferedReader;
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new URL(this.f56829a).openStream()));
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        stringBuffer.append(line);
                        stringBuffer.append(System.getProperty("line.separator"));
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                }
                bufferedReader.close();
                VastRequest.this.loadVideoWithData(this.f56831c, stringBuffer.toString(), this.f56830b);
            } catch (Exception e11) {
                e = e11;
                bufferedReader2 = bufferedReader;
                VastLog.e("VastRequest", e);
                VastRequest.this.sendVastSpecError(f7.d.f54743b);
                VastRequest.this.o(IabError.throwable("Exception during loading xml by url", e), this.f56830b);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        }
    }

    class d extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f56833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f56834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f7.c f56835c;

        d(Context context, String str, f7.c cVar) {
            this.f56833a = context;
            this.f56834b = str;
            this.f56835c = cVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VastRequest.this.loadVideoWithDataSync(this.f56833a, this.f56834b, this.f56835c);
        }
    }

    class e extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f56837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f7.c f56838b;

        e(Context context, f7.c cVar) {
            this.f56837a = context;
            this.f56838b = cVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VastRequest vastRequest = VastRequest.this;
            vastRequest.k(this.f56837a, vastRequest.f56805d, this.f56838b);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f7.c f56840a;

        f(f7.c cVar) {
            this.f56840a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f56840a.onVastLoaded(VastRequest.this);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IabError f56842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f7.c f56843b;

        g(IabError iabError, f7.c cVar) {
            this.f56842a = iabError;
            this.f56843b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastRequest.this.f56810i != null) {
                VastRequest.this.f56810i.onError(this.f56842a);
            }
            if (this.f56843b != null) {
                if (VastRequest.this.f56803b != CacheControl.PartialLoad || !VastRequest.this.f56825x.get() || VastRequest.this.f56826y.get()) {
                    this.f56843b.onVastLoadFailed(VastRequest.this, this.f56842a);
                    return;
                }
                f7.c cVar = this.f56843b;
                VastRequest vastRequest = VastRequest.this;
                cVar.onVastLoadFailed(vastRequest, IabError.expired(String.format("%s load failed after display - %s", vastRequest.f56803b, this.f56842a)));
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f7.a f56845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IabError f56846b;

        h(f7.a aVar, IabError iabError) {
            this.f56845a = aVar;
            this.f56846b = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            f7.a aVar = this.f56845a;
            if (aVar != null) {
                aVar.onVastShowFailed(VastRequest.this, this.f56846b);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f7.f f56848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ VastView f56849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ IabError f56850c;

        i(f7.f fVar, VastView vastView, IabError iabError) {
            this.f56848a = fVar;
            this.f56849b = vastView;
            this.f56850c = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            f7.f fVar = this.f56848a;
            if (fVar != null) {
                fVar.onShowFailed(this.f56849b, VastRequest.this, this.f56850c);
            }
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ VastAd f56852a;

        j(VastAd vastAd) {
            this.f56852a = vastAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastRequest.this.f56809h != null) {
                VastRequest.this.f56809h.onSuccess(VastRequest.this, this.f56852a);
            }
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IabError f56854a;

        k(IabError iabError) {
            this.f56854a = iabError;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VastRequest.this.f56809h != null) {
                VastRequest.this.f56809h.onError(VastRequest.this, this.f56854a);
            }
        }
    }

    static class l implements VastUrlProcessorRegistry.b {
        l() {
        }

        @Override // io.bidmachine.iab.vast.VastUrlProcessorRegistry.b
        public void onUrlReady(String str) {
            VastLog.d("VastRequest", "Fire url: %s", str);
            Utils.simpleTrackUrl(str);
        }
    }

    static class m implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f56856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public File f56857b;

        public m(File file) {
            this.f56857b = file;
            this.f56856a = file.lastModified();
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            long j10 = this.f56856a;
            long j11 = ((m) obj).f56856a;
            if (j10 > j11) {
                return -1;
            }
            return j10 == j11 ? 0 : 1;
        }
    }

    private VastRequest() {
    }

    private Uri c(Context context, String str) throws IOException {
        String strW = w(context);
        if (strW == null) {
            throw new FileNotFoundException("No dir for caching file");
        }
        File file = new File(strW);
        if (!file.exists()) {
            file.mkdirs();
        }
        int length = 230 - file.getPath().length();
        String str2 = C3445d4.D + System.currentTimeMillis();
        String strReplace = str.substring(0, Math.min(length, str.length())).replace("/", "").replace(CertificateUtil.DELIMITER, "");
        File file2 = new File(file, strReplace);
        if (file2.exists()) {
            return Uri.fromFile(file2);
        }
        File file3 = new File(file, str2);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        InputStream inputStream = httpURLConnection.getInputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        long contentLength = httpURLConnection.getContentLength();
        byte[] bArr = new byte[1024];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                break;
            }
            fileOutputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
        fileOutputStream.close();
        if (contentLength != j10) {
            throw new IllegalStateException("The downloaded file size does not match the stated size");
        }
        file3.renameTo(new File(file, strReplace));
        return Uri.fromFile(new File(file, strReplace));
    }

    private Float i(VastAd vastAd, f7.b bVar) {
        Float closeTimeSec = bVar != null ? bVar.getCloseTimeSec() : null;
        if (isForceUseNativeCloseTime()) {
            closeTimeSec = Utils.max(closeTimeSec, getVideoCloseTime());
        }
        Float fMin = Utils.min(closeTimeSec, vastAd.getDurationSec());
        return fMin == null ? Float.valueOf(5.0f) : fMin;
    }

    private void j(Context context) {
        File[] fileArrListFiles;
        try {
            String strW = w(context);
            if (strW == null || (fileArrListFiles = new File(strW).listFiles()) == null || fileArrListFiles.length <= A) {
                return;
            }
            m[] mVarArr = new m[fileArrListFiles.length];
            for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                mVarArr[i10] = new m(fileArrListFiles[i10]);
            }
            Arrays.sort(mVarArr);
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                fileArrListFiles[i11] = mVarArr[i11].f56857b;
            }
            for (int i12 = A; i12 < fileArrListFiles.length; i12++) {
                if (!Uri.fromFile(fileArrListFiles[i12]).equals(this.f56804c)) {
                    fileArrListFiles[i12].delete();
                }
            }
        } catch (Exception e10) {
            VastLog.e("VastRequest", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Context context, VastAd vastAd, f7.c cVar) {
        try {
            Uri uriC = c(context, vastAd.getPickedMediaFileTag().getText());
            if (uriC != null && !TextUtils.isEmpty(uriC.getPath()) && new File(uriC.getPath()).exists()) {
                Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(uriC.getPath(), 1);
                if (bitmapCreateVideoThumbnail == null) {
                    VastLog.d("VastRequest", "Video file not supported", new Object[0]);
                    sendVastSpecError(f7.d.f54752k);
                    o(IabError.badContent("Failed to get thumbnail by file URI"), cVar);
                } else if (bitmapCreateVideoThumbnail.equals(Bitmap.createBitmap(bitmapCreateVideoThumbnail.getWidth(), bitmapCreateVideoThumbnail.getHeight(), bitmapCreateVideoThumbnail.getConfig()))) {
                    VastLog.d("VastRequest", "Empty thumbnail", new Object[0]);
                    sendVastSpecError(f7.d.f54752k);
                    o(IabError.badContent("Thumbnail is empty"), cVar);
                } else {
                    try {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        mediaMetadataRetriever.setDataSource(context, uriC);
                        long j10 = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                        int i10 = this.f56815n;
                        if (i10 == 0 || j10 <= i10) {
                            this.f56804c = uriC;
                            s(vastAd);
                            l(cVar);
                        } else {
                            sendVastSpecError(f7.d.f54745d);
                            o(IabError.badContent("Estimated duration does not match actual duration"), cVar);
                        }
                    } catch (Exception e10) {
                        VastLog.e("VastRequest", e10);
                        sendVastSpecError(f7.d.f54752k);
                        o(IabError.throwable("Exception during metadata retrieval", e10), cVar);
                    }
                }
                j(context);
                return;
            }
            VastLog.d("VastRequest", "fileUri is null", new Object[0]);
            sendVastSpecError(f7.d.f54747f);
            o(IabError.badContent("Can't find video by local URI"), cVar);
        } catch (Exception e11) {
            VastLog.e("VastRequest", e11);
            sendVastSpecError(f7.d.f54747f);
            o(IabError.throwable("Exception during caching media file", e11), cVar);
        }
    }

    private void l(f7.c cVar) {
        if (this.f56825x.getAndSet(true)) {
            return;
        }
        VastLog.d("VastRequest", "sendLoaded", new Object[0]);
        if (cVar != null) {
            Utils.onUiThread(new f(cVar));
        }
    }

    private synchronized void m(IabError iabError) {
        if (this.f56809h == null) {
            return;
        }
        Utils.onUiThread(new k(iabError));
    }

    private void n(IabError iabError, f7.a aVar) {
        VastLog.d("VastRequest", "sendShowFailed - %s", iabError);
        Utils.onUiThread(new h(aVar, iabError));
    }

    public static a newBuilder() {
        return new VastRequest().new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(IabError iabError, f7.c cVar) {
        VastLog.d("VastRequest", "sendLoadFailed - %s", iabError);
        m(iabError);
        Utils.onUiThread(new g(iabError, cVar));
    }

    private void p(IabError iabError, VastView vastView, f7.f fVar) {
        VastLog.d("VastRequest", "sendShowFailed - %s", iabError);
        Utils.onUiThread(new i(fVar, vastView, iabError));
    }

    private synchronized void s(VastAd vastAd) {
        if (this.f56809h == null) {
            return;
        }
        Utils.onUiThread(new j(vastAd));
    }

    public static void setCacheSize(int i10) {
        if (i10 > 0) {
            A = i10;
        }
    }

    private String w(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        return externalFilesDir.getPath() + "/vast_rtb_cache/";
    }

    public void addExtra(String str, String str2) {
        if (this.f56807f == null) {
            this.f56807f = new Bundle();
        }
        this.f56807f.putString(str, str2);
    }

    public boolean canDisplay() {
        return this.f56825x.get() && (this.f56803b != CacheControl.FullLoad || checkFile());
    }

    public boolean checkFile() {
        try {
            Uri uri = this.f56804c;
            if (uri == null || TextUtils.isEmpty(uri.getPath())) {
                return false;
            }
            return new File(this.f56804c.getPath()).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public void destroy() {
        this.f56809h = null;
        VastRequestManager.a(this);
    }

    public void display(@NonNull Context context, @NonNull VideoType videoType, @Nullable f7.a aVar) {
        display(context, videoType, aVar, null, null, null);
    }

    public void fireErrorUrls(@Nullable List<String> list, @Nullable Bundle bundle) {
        fireUrls(list, bundle);
    }

    public void fireUrls(@Nullable List<String> list, @Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f56807f;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        if (list != null) {
            VastUrlProcessorRegistry.processUrls(list, bundle2, f56801z);
        } else {
            VastLog.d("VastRequest", "Url list is null", new Object[0]);
        }
    }

    @NonNull
    public CacheControl getCacheControl() {
        return this.f56803b;
    }

    public float getCompanionCloseTime() {
        return this.f56813l;
    }

    @Nullable
    public Uri getFileUri() {
        return this.f56804c;
    }

    public int getForceOrientation() {
        return this.f56823v;
    }

    public float getFusedVideoCloseTimeSec() {
        return this.f56824w;
    }

    @NonNull
    public String getId() {
        return this.f56802a;
    }

    public int getMaxDurationMillis() {
        return this.f56815n;
    }

    public float getPlaceholderTimeoutSec() {
        return this.f56811j;
    }

    public int getPreferredVideoOrientation() {
        if (!shouldUseScreenSizeForVideoOrientation()) {
            return 0;
        }
        VastAd vastAd = this.f56805d;
        if (vastAd == null) {
            return 2;
        }
        MediaFileTag pickedMediaFileTag = vastAd.getPickedMediaFileTag();
        return Utils.orientationBySize(pickedMediaFileTag.getWidth(), pickedMediaFileTag.getHeight());
    }

    public int getRequestedOrientation() {
        return this.f56816o;
    }

    @Nullable
    public VastAd getVastAd() {
        return this.f56805d;
    }

    @Nullable
    public Float getVideoCloseTime() {
        return this.f56812k;
    }

    @NonNull
    public VideoType getVideoType() {
        return this.f56806e;
    }

    public boolean isAutoClose() {
        return this.f56817p;
    }

    public boolean isForceUseNativeCloseTime() {
        return this.f56814m;
    }

    public boolean isR1() {
        return this.f56821t;
    }

    public boolean isR2() {
        return this.f56822u;
    }

    public void loadVideoWithData(@NonNull Context context, @NonNull String str, @Nullable f7.c cVar) {
        VastLog.d("VastRequest", "loadVideoWithData\n%s", str);
        this.f56805d = null;
        if (!Utils.isNetworkAvailable(context)) {
            o(IabError.f56522c, cVar);
            return;
        }
        try {
            new d(context, str, cVar).start();
        } catch (Exception e10) {
            VastLog.e("VastRequest", e10);
            o(IabError.throwable("Exception during creating background thread", e10), cVar);
        }
    }

    public void loadVideoWithDataSync(@NonNull Context context, @NonNull String str, @Nullable f7.c cVar) {
        String str2;
        VastMediaPicker defaultMediaPicker = this.f56808g;
        if (defaultMediaPicker == null) {
            defaultMediaPicker = new DefaultMediaPicker(context);
        }
        io.bidmachine.iab.vast.processor.b bVarProcess = new io.bidmachine.iab.vast.processor.a(this, defaultMediaPicker).process(str);
        VastAd vastAd = bVarProcess.getVastAd();
        this.f56805d = vastAd;
        if (vastAd == null) {
            f7.d vastSpecError = bVarProcess.getVastSpecError();
            if (vastSpecError != null) {
                sendVastSpecError(vastSpecError);
                str2 = String.format("VastAd is null during loadVideoWithDataSync with VastSpecCode - %s", Integer.valueOf(vastSpecError.getCode()));
            } else {
                str2 = "VastAd is null during loadVideoWithDataSync without VastSpecCode";
            }
            o(IabError.badContent(str2), cVar);
            return;
        }
        vastAd.setVastRequest(this);
        AppodealExtensionTag appodealExtension = this.f56805d.getAppodealExtension();
        if (appodealExtension != null) {
            Boolean boolIsAutoRotate = appodealExtension.isAutoRotate();
            if (boolIsAutoRotate != null) {
                if (boolIsAutoRotate.booleanValue()) {
                    this.f56818q = false;
                    this.f56819r = false;
                } else {
                    this.f56818q = true;
                    this.f56819r = true;
                }
            }
            if (appodealExtension.getPostBannerTag().getCloseTimeSec() > 0.0f) {
                this.f56813l = appodealExtension.getPostBannerTag().getCloseTimeSec();
            }
            this.f56821t = appodealExtension.isR1();
            this.f56822u = appodealExtension.isR2();
            Integer forceOrientation = appodealExtension.getForceOrientation();
            if (forceOrientation != null) {
                this.f56823v = forceOrientation.intValue();
            }
        }
        this.f56824w = i(this.f56805d, appodealExtension).floatValue();
        VastAdMeasurer vastAdMeasurer = this.f56810i;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.onVastModelLoaded(this);
        }
        int i10 = b.f56828a[this.f56803b.ordinal()];
        if (i10 == 1) {
            k(context, this.f56805d, cVar);
            return;
        }
        if (i10 == 2) {
            l(cVar);
        } else {
            if (i10 != 3) {
                return;
            }
            l(cVar);
            k(context, this.f56805d, cVar);
        }
    }

    public void loadVideoWithUrl(@NonNull Context context, @NonNull String str, @Nullable f7.c cVar) {
        VastLog.d("VastRequest", "loadVideoWithUrl - %s", str);
        this.f56805d = null;
        if (!Utils.isNetworkAvailable(context)) {
            o(IabError.f56522c, cVar);
            return;
        }
        try {
            new c(str, cVar, context).start();
        } catch (Exception e10) {
            VastLog.e("VastRequest", e10);
            o(IabError.throwable("Exception during creating background thread", e10), cVar);
        }
    }

    public void performCache(@NonNull Context context, @Nullable f7.c cVar) {
        if (this.f56805d == null) {
            o(IabError.internal("VastAd is null during performCache"), cVar);
            return;
        }
        try {
            new e(context, cVar).start();
        } catch (Exception e10) {
            VastLog.e("VastRequest", e10);
            o(IabError.throwable("Exception during creating background thread", e10), cVar);
        }
    }

    public void sendVastSpecError(@NonNull f7.d dVar) {
        VastLog.d("VastRequest", "sendVastSpecError - %s", dVar);
        try {
            if (this.f56805d != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("params_error_code", dVar.getCode());
                fireErrorUrls(this.f56805d.getErrorUrlList(), bundle);
            }
        } catch (Exception e10) {
            VastLog.e("VastRequest", e10);
        }
    }

    public synchronized void setVastVideoLoadedListener(@Nullable f7.e eVar) {
        this.f56809h = eVar;
    }

    public boolean shouldPreloadCompanion() {
        return this.f56820s;
    }

    public boolean shouldUseScreenSizeForCompanionOrientation() {
        return this.f56819r;
    }

    public boolean shouldUseScreenSizeForVideoOrientation() {
        return this.f56818q;
    }

    public void display(@NonNull Context context, @NonNull VideoType videoType, @Nullable f7.a aVar, @Nullable VastView vastView, @Nullable VastPlaybackListener vastPlaybackListener, @Nullable MraidAdMeasurer mraidAdMeasurer) {
        VastLog.d("VastRequest", "display", new Object[0]);
        this.f56826y.set(true);
        if (this.f56805d == null) {
            n(IabError.internal("VastAd is null during display VastActivity"), aVar);
            return;
        }
        this.f56806e = videoType;
        this.f56816o = context.getResources().getConfiguration().orientation;
        IabError iabErrorDisplay = new VastActivity.a().setRequest(this).setListener(aVar).setVastView(vastView).setPlaybackListener(vastPlaybackListener).setAdMeasurer(this.f56810i).setPostBannerAdMeasurer(mraidAdMeasurer).display(context);
        if (iabErrorDisplay != null) {
            n(iabErrorDisplay, aVar);
        }
    }

    public void display(@NonNull VastView vastView) {
        this.f56826y.set(true);
        if (this.f56805d == null) {
            p(IabError.internal("VastAd is null during display VastView"), vastView, vastView.getListener());
            return;
        }
        this.f56806e = VideoType.NonRewarded;
        VastRequestManager.store(this);
        vastView.display(this, Boolean.FALSE);
    }
}
