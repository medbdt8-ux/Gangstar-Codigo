package io.bidmachine.util;

import android.app.DownloadManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Rect;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.annotation.RequiresPermission;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Utils f64817a = new Utils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f64818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f64819c;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        f64818b = charArray;
        char[] charArray2 = "0123456789ABCDEF".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray2, "this as java.lang.String).toCharArray()");
        f64819c = charArray2;
    }

    private Utils() {
    }

    public static final <T> void addAll(@NotNull Collection<T> to, @Nullable Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(to, "to");
        UtilsKt.addAllSafely(to, collection);
    }

    @Nullable
    public static final byte[] applyMD5(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return UtilsKt.applyMD5(bytes);
    }

    public static final float blueToRatio(int i10) {
        return UtilsKt.toRatio(Integer.valueOf(Color.blue(i10)), 255.0f);
    }

    @NotNull
    public static final String capitalize(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = value.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = strSubstring.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        sb2.append(upperCase);
        String strSubstring2 = value.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
        String lowerCase = strSubstring2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        sb2.append(lowerCase);
        return sb2.toString();
    }

    public static final void closeSafely(@Nullable Closeable closeable) {
        UtilsKt.closeSafely(closeable);
    }

    @NotNull
    public static final Handler createHandlerWithMyOrMainLooper() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return new Handler(looperMyLooper);
    }

    @NotNull
    public static final String createHexHashCode(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return UtilsKt.createHexHashCode(value);
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull String base64) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        return decodeBase64$default(base64, 0, 2, (Object) null);
    }

    public static /* synthetic */ byte[] decodeBase64$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 2;
        }
        return decodeBase64(str, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return decodeBase64ToString$default(data, 0, 2, (Object) null);
    }

    public static /* synthetic */ String decodeBase64ToString$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 2;
        }
        return decodeBase64ToString(bArr, i10);
    }

    public static final int dpToPx(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.dpToPx(context, f10);
    }

    @Nullable
    public static final String encodeToStringBase64(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return encodeToStringBase64$default(bytes, 0, 2, null);
    }

    public static /* synthetic */ String encodeToStringBase64$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 2;
        }
        return encodeToStringBase64(bArr, i10);
    }

    public static final void finalize(@Nullable OutputStream outputStream) {
        UtilsKt.finalize(outputStream);
    }

    @Nullable
    public static final <T extends j> T find(@Nullable String str, @NotNull T[] from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return (T) UtilsKt.find(from, str);
    }

    public static final void flushSafely(@Nullable Flushable flushable) {
        UtilsKt.flushSafely(flushable);
    }

    @Nullable
    public static final Object fromJsonElementToObjectOrNull(@Nullable Object obj) {
        if (obj != null && !Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return obj instanceof JSONObject ? UtilsKt.toMap((JSONObject) obj) : obj instanceof JSONArray ? UtilsKt.toList((JSONArray) obj) : obj;
        }
        return null;
    }

    @Nullable
    public static final Object fromObjectToJsonElementOrNull(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof List ? UtilsKt.toJsonArray((List) obj) : obj instanceof Map ? UtilsKt.toJsonObject((Map) obj) : obj;
    }

    @Nullable
    public static final AudioManager getAudioManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getAudioManager(context);
    }

    @Nullable
    public static final BluetoothManager getBluetoothManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getBluetoothManager(context);
    }

    @Nullable
    public static final ClipboardManager getClipboardManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getClipboardManager(context);
    }

    public static final int getColorCompat(@NotNull Context context, @ColorRes int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getColorCompat(context, i10);
    }

    @Nullable
    public static final ConnectivityManager getConnectivityManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getConnectivityManager(context);
    }

    @Nullable
    public static final DownloadManager getDownloadManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getDownloadManager(context);
    }

    @Nullable
    public static final InputMethodManager getInputMethodManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getInputMethodManager(context);
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_COARSE_LOCATION")
    @Nullable
    public static final Location getLocation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getLocation(context);
    }

    @Nullable
    public static final LocationManager getLocationManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getLocationManager(context);
    }

    public static final float getNotOverlappedAreaPercent(@NotNull Rect mainRect, @NotNull Rect coverRect) {
        Intrinsics.checkNotNullParameter(mainRect, "mainRect");
        Intrinsics.checkNotNullParameter(coverRect, "coverRect");
        int iWidth = mainRect.width() * mainRect.height();
        if (iWidth == 0) {
            return 0.0f;
        }
        return (iWidth - (Math.max(0, Math.min(mainRect.right, coverRect.right) - Math.max(mainRect.left, coverRect.left)) * Math.max(0, Math.min(mainRect.bottom, coverRect.bottom) - Math.max(mainRect.top, coverRect.top)))) / iWidth;
    }

    @Nullable
    public static final PowerManager getPowerManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getPowerManager(context);
    }

    @Nullable
    public static final SensorManager getSensorManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getSensorManager(context);
    }

    @Nullable
    public static final TelephonyManager getTelephonyManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getTelephonyManager(context);
    }

    @Nullable
    public static final Uri getValidUri(@Nullable String str) {
        try {
            return Uri.parse(getValidUrl(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final String getValidUrl(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (isUrlValid(str)) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
            return str;
        }
    }

    @Nullable
    public static final WindowManager getWindowManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.getWindowManager(context);
    }

    public static final float greenToRatio(int i10) {
        return UtilsKt.toRatio(Integer.valueOf(Color.green(i10)), 255.0f);
    }

    public static final <T> void ifNotNull(@Nullable T t10, @NotNull f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (t10 != null) {
            action.execute(t10);
        }
    }

    public static final boolean isExternalMemoryAvailable() {
        return Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted");
    }

    public static final boolean isHttpUri(@Nullable Uri uri) {
        String string;
        return (uri == null || (string = uri.toString()) == null || !UtilsKt.isHttpUrl(string)) ? false : true;
    }

    public static final boolean isHttpUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return UtilsKt.isHttpUrl(url);
    }

    public static final boolean isPermissionGranted(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.isPermissionGranted(context, str);
    }

    public static final boolean isUrlValid(@Nullable String str) {
        Boolean bool;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            new URL(str);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    @NotNull
    public static final String notEmptyOrDefault(@Nullable String str, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return UtilsKt.notEmptyOrDefault(str, defaultValue);
    }

    @Nullable
    public static final Integer parseColorARGBSafely(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return Integer.valueOf(Color.parseColor(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final Integer parseColorRGBASafely(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            if (str.charAt(0) == '#' && str.length() == 9) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('#');
                String strSubstring = str.substring(7, 9);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(strSubstring);
                String strSubstring2 = str.substring(1, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(strSubstring2);
                str = sb2.toString();
            }
            return Integer.valueOf(Color.parseColor(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final <K, V> void putAll(@NotNull Map<K, V> to, @Nullable Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(to, "to");
        UtilsKt.putAllSafely(to, map);
    }

    public static final <K, V> void putAllIfNotEmpty(@NotNull Map<K, V> to, @Nullable Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(to, "to");
        UtilsKt.putAllIfNotEmpty(to, map);
    }

    public static final int pxToDp(float f10, int i10) {
        return (int) ((i10 / f10) + 0.5f);
    }

    @Nullable
    public static final String readAssetFile(@NotNull AssetManager assetManager, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return UtilsKt.readAssetFile(assetManager, fileName);
    }

    public static final long readIntoFile(@NotNull InputStream inputStream, @NotNull File file) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(file, "file");
        return UtilsKt.readIntoFile(inputStream, file);
    }

    @Nullable
    public static final String readSafely(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        return UtilsKt.readSafely(inputStream);
    }

    public static final float redToRatio(int i10) {
        return UtilsKt.toRatio(Integer.valueOf(Color.red(i10)), 255.0f);
    }

    @Nullable
    public static final Intent registerBroadcastReceiver(@NotNull BroadcastReceiver receiver, @NotNull Context context, @NotNull IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        return UtilsKt.registerBroadcastReceiver(context, receiver, intentFilter);
    }

    @Nullable
    public static final Intent registerSystemReceiver(@NotNull Context context, @NotNull IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        return UtilsKt.registerSystemReceiver(context, intentFilter);
    }

    public static final <T> void set(@NotNull Collection<T> to, @Nullable Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(to, "to");
        UtilsKt.setSafely(to, collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <T> void sort(CopyOnWriteArrayList<T> list, Comparator<T> comparator) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.reifiedOperationMarker(0, "T?");
        Object[] array = list.toArray(new Object[0]);
        Arrays.sort(array, comparator);
        int length = array.length;
        for (int i10 = 0; i10 < length; i10++) {
            list.set(i10, array[i10]);
        }
    }

    public static final int spToPx(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.spToPx(context, f10);
    }

    @Nullable
    public static final Boolean toBooleanOrDefault(@Nullable Object obj, @Nullable Boolean bool) {
        return UtilsKt.toBooleanOrDefault(obj, bool);
    }

    public static /* synthetic */ Boolean toBooleanOrDefault$default(Object obj, Boolean bool, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            bool = null;
        }
        return toBooleanOrDefault(obj, bool);
    }

    @Nullable
    public static final Boolean toBooleanOrNull(@Nullable Object obj) {
        return toBooleanOrDefault(obj, null);
    }

    @NotNull
    public static final String toCamelCase(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return UtilsKt.toCamelCase(value);
    }

    @Nullable
    public static final Double toDoubleOrDefault(@Nullable Object obj, @Nullable Double d10) {
        return UtilsKt.toDoubleOrDefault(obj, d10);
    }

    public static /* synthetic */ Double toDoubleOrDefault$default(Object obj, Double d10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            d10 = null;
        }
        return toDoubleOrDefault(obj, d10);
    }

    @Nullable
    public static final Double toDoubleOrNull(@Nullable Object obj) {
        return toDoubleOrDefault(obj, null);
    }

    @Nullable
    public static final Float toFloatOrDefault(@Nullable Object obj, @Nullable Float f10) {
        return UtilsKt.toFloatOrDefault(obj, f10);
    }

    public static /* synthetic */ Float toFloatOrDefault$default(Object obj, Float f10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            f10 = null;
        }
        return toFloatOrDefault(obj, f10);
    }

    @Nullable
    public static final Float toFloatOrNull(@Nullable Object obj) {
        return toFloatOrDefault(obj, null);
    }

    @Nullable
    public static final String toHexString(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            char[] cArr2 = f64818b;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    @Nullable
    public static final Integer toIntOrDefault(@Nullable Object obj, @Nullable Integer num) {
        return UtilsKt.toIntOrDefault(obj, num);
    }

    public static /* synthetic */ Integer toIntOrDefault$default(Object obj, Integer num, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return toIntOrDefault(obj, num);
    }

    @Nullable
    public static final Integer toIntOrNull(@Nullable Object obj) {
        return toIntOrDefault(obj, null);
    }

    @NotNull
    public static final JSONArray toJsonArray(@NotNull List<?> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return UtilsKt.toJsonArray(list);
    }

    @NotNull
    public static final JSONObject toJsonObject(@NotNull Map<?, ?> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return UtilsKt.toJsonObject(map);
    }

    @NotNull
    public static final List<Object> toList(@NotNull JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        return UtilsKt.toList(jsonArray);
    }

    @Nullable
    public static final Long toLongOrDefault(@Nullable Object obj, @Nullable Long l10) {
        return UtilsKt.toLongOrDefault(obj, l10);
    }

    public static /* synthetic */ Long toLongOrDefault$default(Object obj, Long l10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            l10 = null;
        }
        return toLongOrDefault(obj, l10);
    }

    @Nullable
    public static final Long toLongOrNull(@Nullable Object obj) {
        return toLongOrDefault(obj, null);
    }

    @NotNull
    public static final Map<String, Object> toMap(@NotNull JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return UtilsKt.toMap(jsonObject);
    }

    @Nullable
    public static final String toSignatureHexString(@Nullable byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        int length = bArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            byte b10 = bArr[i11];
            char[] cArr2 = f64819c;
            cArr[i10] = cArr2[(b10 & 255) >>> 4];
            int i12 = i10 + 2;
            cArr[i10 + 1] = cArr2[b10 & 15];
            if (i11 < bArr.length - 1) {
                i10 += 3;
                cArr[i12] = ':';
            } else {
                i10 = i12;
            }
        }
        return new String(cArr);
    }

    @Nullable
    public static final String toStringOrDefault(@Nullable Object obj, @Nullable String str) {
        return UtilsKt.toStringOrDefault(obj, str);
    }

    public static /* synthetic */ String toStringOrDefault$default(Object obj, String str, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return toStringOrDefault(obj, str);
    }

    @Nullable
    public static final String toStringOrNull(@Nullable Object obj) {
        return toStringOrDefault(obj, null);
    }

    @NotNull
    public static final String toUnderScore(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return UtilsKt.toUnderScore(value);
    }

    public static final int unitToPx(@NotNull Context context, int i10, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.unitToPx(context, i10, f10);
    }

    public static final long write(@NotNull InputStream inputStream, @NotNull OutputStream outputStream, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        byte[] bArr = new byte[i10];
        long j10 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 <= 0) {
                return j10;
            }
            outputStream.write(bArr, 0, i11);
            j10 += (long) i11;
        }
    }

    public static /* synthetic */ long write$default(InputStream inputStream, OutputStream outputStream, int i10, int i11, Object obj) throws IOException {
        if ((i11 & 4) != 0) {
            i10 = 1024;
        }
        return write(inputStream, outputStream, i10);
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return decodeBase64$default(bytes, 0, 2, (Object) null);
    }

    public static /* synthetic */ byte[] decodeBase64$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 2;
        }
        return decodeBase64(bArr, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return decodeBase64ToString$default(bytes, 0, 2, (Object) null);
    }

    public static /* synthetic */ String decodeBase64ToString$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 2;
        }
        return decodeBase64ToString(str, i10);
    }

    @Nullable
    public static final String encodeToStringBase64(@NotNull byte[] bytes, int i10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return UtilsKt.encodeToStringBase64(bytes, i10);
    }

    public static final int pxToDp(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.pxToDp(context, f10);
    }

    public static final <K, V> void set(@NotNull Map<K, V> to, @Nullable Map<K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(to, "to");
        UtilsKt.setSafely(to, map);
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull String base64, int i10) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        return UtilsKt.decodeBase64(base64, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull byte[] bytes, int i10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return UtilsKt.decodeBase64ToString(bytes, i10);
    }

    public static final int pxToDp(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return UtilsKt.pxToDp(context, i10);
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull byte[] bytes, int i10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return UtilsKt.decodeBase64(bytes, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull String data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        return UtilsKt.decodeBase64ToString(data, i10);
    }

    public static final int pxToDp(float f10, float f11) {
        return pxToDp(f10, (int) f11);
    }
}
