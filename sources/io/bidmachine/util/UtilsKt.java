package io.bidmachine.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DownloadManager;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetManager;
import android.graphics.Rect;
import android.hardware.SensorManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.TypedValue;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.ColorRes;
import androidx.annotation.RequiresPermission;
import androidx.autofill.HintConstants;
import com.ironsource.X3;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class UtilsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ba.g f64820a = new ba.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ba.b f64821b = new ba.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ba.e f64822c = new ba.e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ba.f f64823d = new ba.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ba.d f64824e = new ba.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ba.c f64825f = new ba.c();

    public static final <T> void addAllSafely(@NotNull Collection<T> collection, @Nullable Collection<? extends T> collection2) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (collection2 == null) {
            return;
        }
        collection.addAll(collection2);
    }

    @Nullable
    public static final byte[] applyMD5(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final void closeSafely(@Nullable Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
    }

    @NotNull
    public static final String createHexHashCode(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String hexString = Integer.toHexString(obj.hashCode());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(hashCode())");
        return hexString;
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            byte[] bytes = str.getBytes(kotlin.text.c.f78271b);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return decodeBase64(bytes, i10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] decodeBase64$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return decodeBase64(str, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        byte[] bArrDecodeBase64 = decodeBase64(bArr, i10);
        if (bArrDecodeBase64 != null) {
            return new String(bArrDecodeBase64, kotlin.text.c.f78271b);
        }
        return null;
    }

    public static /* synthetic */ String decodeBase64ToString$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return decodeBase64ToString(bArr, i10);
    }

    public static final int dpToPx(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return unitToPx(context, 1, f10);
    }

    @Nullable
    public static final String encodeToStringBase64(@NotNull byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            return Base64.encodeToString(bArr, i10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String encodeToStringBase64$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return encodeToStringBase64(bArr, i10);
    }

    public static final void finalize(@Nullable OutputStream outputStream) {
        flushSafely(outputStream);
        closeSafely(outputStream);
    }

    @Nullable
    public static final <T extends j> T find(@NotNull T[] tArr, @Nullable String str) {
        String lowerCase;
        String key;
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (str == null || str.length() == 0) {
            return null;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase2 = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        for (T t10 : tArr) {
            if (t10 == null || (key = t10.getKey()) == null) {
                lowerCase = null;
            } else {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                lowerCase = key.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            if (kotlin.text.j.equals$default(lowerCase, lowerCase2, false, 2, null)) {
                return t10;
            }
        }
        return null;
    }

    @Nullable
    public static final Activity findActivity(@NotNull ContextWrapper contextWrapper, int i10) {
        Intrinsics.checkNotNullParameter(contextWrapper, "<this>");
        if (i10 >= 10) {
            return null;
        }
        Context baseContext = contextWrapper.getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        if (baseContext instanceof ContextWrapper) {
            return findActivity((ContextWrapper) baseContext, i10 + 1);
        }
        return null;
    }

    public static /* synthetic */ Activity findActivity$default(ContextWrapper contextWrapper, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return findActivity(contextWrapper, i10);
    }

    public static final void flushSafely(@Nullable Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
    }

    public static final <T extends Number> double fromRatio(@NotNull T t10, double d10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return (d10 * t10.doubleValue()) / 1.0d;
    }

    @Nullable
    public static final AudioManager getAudioManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            return (AudioManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final BluetoothManager getBluetoothManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService(X3.f36034d);
            if (!(systemService instanceof BluetoothManager)) {
                systemService = null;
            }
            return (BluetoothManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final ClipboardManager getClipboardManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("clipboard");
            if (!(systemService instanceof ClipboardManager)) {
                systemService = null;
            }
            return (ClipboardManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final int getColorCompat(@NotNull Context context, @ColorRes int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getColor(i10);
    }

    @Nullable
    public static final ConnectivityManager getConnectivityManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("connectivity");
            if (!(systemService instanceof ConnectivityManager)) {
                systemService = null;
            }
            return (ConnectivityManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final DownloadManager getDownloadManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService(NativeAdPresenter.DOWNLOAD);
            if (!(systemService instanceof DownloadManager)) {
                systemService = null;
            }
            return (DownloadManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final InputMethodManager getInputMethodManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            return (InputMethodManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @RequiresPermission(conditional = true, value = "android.permission.ACCESS_COARSE_LOCATION")
    @Nullable
    public static final Location getLocation(@NotNull Context context) {
        LocationManager locationManager;
        Location lastKnownLocation;
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            if (!isPermissionGranted(context, "android.permission.ACCESS_COARSE_LOCATION") || (locationManager = getLocationManager(context)) == null) {
                return null;
            }
            String bestProvider = Build.VERSION.SDK_INT >= 34 ? "fused" : locationManager.getBestProvider(new Criteria(), false);
            if (bestProvider == null) {
                return null;
            }
            Location lastKnownLocation2 = locationManager.getLastKnownLocation(bestProvider);
            if (lastKnownLocation2 != null) {
                return lastKnownLocation2;
            }
            List<String> allProviders = locationManager.getAllProviders();
            Intrinsics.checkNotNullExpressionValue(allProviders, "locationManager.allProviders");
            if (allProviders.size() <= 1) {
                return null;
            }
            for (String str : allProviders) {
                if (str != null && !Intrinsics.areEqual(str, bestProvider) && (lastKnownLocation = locationManager.getLastKnownLocation(str)) != null) {
                    return lastKnownLocation;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Nullable
    public static final LocationManager getLocationManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("location");
            if (!(systemService instanceof LocationManager)) {
                systemService = null;
            }
            return (LocationManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final PowerManager getPowerManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("power");
            if (!(systemService instanceof PowerManager)) {
                systemService = null;
            }
            return (PowerManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final SensorManager getSensorManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("sensor");
            if (!(systemService instanceof SensorManager)) {
                systemService = null;
            }
            return (SensorManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final TelephonyManager getTelephonyManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            if (!(systemService instanceof TelephonyManager)) {
                systemService = null;
            }
            return (TelephonyManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static final WindowManager getWindowManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            Object systemService = context.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            return (WindowManager) systemService;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean isHttpUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return kotlin.text.j.startsWith$default(str, "http://", false, 2, (Object) null) || kotlin.text.j.startsWith$default(str, "https://", false, 2, (Object) null);
    }

    public static final boolean isPermissionGranted(@NotNull Context context, @Nullable String str) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            boolValueOf = Boolean.valueOf(context.checkPermission(str, Process.myPid(), Process.myUid()) == 0);
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    @Nullable
    public static final <R> R letSafely(@NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return (R) block.invoke();
        } catch (Throwable unused) {
            return null;
        }
    }

    @NotNull
    public static final String notEmptyOrDefault(@Nullable String str, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (str == null || str.length() == 0) ? defaultValue : str;
    }

    @Nullable
    public static final String notEmptyOrNull(@Nullable String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            str = null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void putAllIfNotEmpty(@NotNull Map<K, V> map, @Nullable Map<K, ? extends V> map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map2 == 0 || map2.isEmpty()) {
            return;
        }
        map.putAll(map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void putAllSafely(@NotNull Map<K, V> map, @Nullable Map<K, ? extends V> map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map2 == 0) {
            return;
        }
        map.putAll(map2);
    }

    public static final int pxToDp(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return Utils.pxToDp(DeviceUtilsKt.getScreenDensity(context), f10);
    }

    @Nullable
    public static final String readAssetFile(@NotNull AssetManager assetManager, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(assetManager, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            InputStream inputStreamOpen = assetManager.open(fileName);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(fileName)");
            return readSafely(inputStreamOpen);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final long readIntoFile(@NotNull InputStream inputStream, @NotNull File file) throws Throwable {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                long jCopyTo$default = ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStream, null);
                return jCopyTo$default;
            } finally {
            }
        } finally {
        }
    }

    @Nullable
    public static final String readSafely(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, kotlin.text.c.f78271b), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    CloseableKt.closeFinally(inputStream, null);
                    return text;
                } finally {
                }
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"UnspecifiedRegisterReceiverFlag"})
    @Nullable
    public static final Intent registerBroadcastReceiver(@NotNull Context context, @NotNull BroadcastReceiver receiver, @NotNull IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        return Build.VERSION.SDK_INT >= 33 ? context.registerReceiver(receiver, intentFilter, 2) : context.registerReceiver(receiver, intentFilter);
    }

    @Nullable
    public static final Intent registerSystemReceiver(@NotNull Context context, @NotNull IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        return Build.VERSION.SDK_INT >= 34 ? context.registerReceiver(null, intentFilter, 4) : context.registerReceiver(null, intentFilter);
    }

    public static final void setDpFromPx(@NotNull Rect rect, @NotNull Rect rectPx, float f10) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        Intrinsics.checkNotNullParameter(rectPx, "rectPx");
        rect.set(Utils.pxToDp(f10, rectPx.left), Utils.pxToDp(f10, rectPx.top), Utils.pxToDp(f10, rectPx.right), Utils.pxToDp(f10, rectPx.bottom));
    }

    public static final <T> void setSafely(@NotNull Collection<T> collection, @Nullable Collection<? extends T> collection2) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        collection.clear();
        addAllSafely(collection, collection2);
    }

    public static final int spToPx(@NotNull Context context, float f10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return unitToPx(context, 2, f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ <R> R takeIfIsInstance(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.reifiedOperationMarker(3, "R");
        if ((obj != 0 ? obj : null) == null) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(1, "R");
        return obj;
    }

    public static final void takeIfNotBlank(@Nullable String str, @NotNull oc.l action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (str != null && !kotlin.text.j.isBlank(str)) {
            action.invoke(str);
        }
        List listEmptyList = b0.emptyList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (obj instanceof ba.g) {
                arrayList.add(obj);
            }
        }
    }

    @Nullable
    public static final Boolean toBooleanOrDefault(@Nullable Object obj, @Nullable Boolean bool) {
        return (Boolean) f64821b.toOrDefault(obj, bool);
    }

    public static /* synthetic */ Boolean toBooleanOrDefault$default(Object obj, Boolean bool, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            bool = null;
        }
        return toBooleanOrDefault(obj, bool);
    }

    @NotNull
    public static final String toCamelCase(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = new Regex("_([a-z])").replace(str, new oc.l() { // from class: io.bidmachine.util.UtilsKt.toCamelCase.1
            @Override // oc.l
            @NotNull
            public final CharSequence invoke(@NotNull MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String upperCase = it.getGroupValues().get(1).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                return upperCase;
            }
        });
        if (strReplace.length() <= 0) {
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = strReplace.charAt(0);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        sb2.append((Object) kotlin.text.b.lowercase(cCharAt, locale));
        String strSubstring = strReplace.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @Nullable
    public static final Double toDoubleOrDefault(@Nullable Object obj, @Nullable Double d10) {
        return (Double) f64825f.toOrDefault(obj, d10);
    }

    public static /* synthetic */ Double toDoubleOrDefault$default(Object obj, Double d10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            d10 = null;
        }
        return toDoubleOrDefault(obj, d10);
    }

    @Nullable
    public static final Float toFloatOrDefault(@Nullable Object obj, @Nullable Float f10) {
        return (Float) f64824e.toOrDefault(obj, f10);
    }

    public static /* synthetic */ Float toFloatOrDefault$default(Object obj, Float f10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            f10 = null;
        }
        return toFloatOrDefault(obj, f10);
    }

    @Nullable
    public static final Integer toIntOrDefault(@Nullable Object obj, @Nullable Integer num) {
        return (Integer) f64822c.toOrDefault(obj, num);
    }

    public static /* synthetic */ Integer toIntOrDefault$default(Object obj, Integer num, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        return toIntOrDefault(obj, num);
    }

    @NotNull
    public static final JSONArray toJsonArray(@NotNull List<?> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object objFromObjectToJsonElementOrNull = Utils.fromObjectToJsonElementOrNull(it.next());
            if (objFromObjectToJsonElementOrNull != null) {
                jSONArray.put(objFromObjectToJsonElementOrNull);
            }
        }
        return jSONArray;
    }

    @NotNull
    public static final JSONObject toJsonObject(@NotNull Map<?, ?> map) throws JSONException {
        Object objFromObjectToJsonElementOrNull;
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            String string = key != null ? key.toString() : null;
            Object value = entry.getValue();
            if (string != null && string.length() > 0 && value != null && (objFromObjectToJsonElementOrNull = Utils.fromObjectToJsonElementOrNull(value)) != null) {
                jSONObject.put(string, objFromObjectToJsonElementOrNull);
            }
        }
        return jSONObject;
    }

    @NotNull
    public static final List<Object> toList(@NotNull JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            Object objFromJsonElementToObjectOrNull = Utils.fromJsonElementToObjectOrNull(jSONArray.opt(i10));
            if (objFromJsonElementToObjectOrNull != null) {
                arrayList.add(objFromJsonElementToObjectOrNull);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final Long toLongOrDefault(@Nullable Object obj, @Nullable Long l10) {
        return (Long) f64823d.toOrDefault(obj, l10);
    }

    public static /* synthetic */ Long toLongOrDefault$default(Object obj, Long l10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        return toLongOrDefault(obj, l10);
    }

    @NotNull
    public static final Map<String, Object> toMap(@NotNull JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        for (String key : kotlin.sequences.i.asSequence(itKeys)) {
            Object objFromJsonElementToObjectOrNull = Utils.fromJsonElementToObjectOrNull(jSONObject.opt(key));
            if (objFromJsonElementToObjectOrNull != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, objFromJsonElementToObjectOrNull);
            }
        }
        return linkedHashMap;
    }

    public static final <T extends Number> double toRatio(@NotNull T t10, double d10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return ((double) kotlin.math.b.roundToInt((t10.doubleValue() / d10) * ((double) 100))) / 100.0d;
    }

    @Nullable
    public static final String toStringOrDefault(@Nullable Object obj, @Nullable String str) {
        return (String) f64820a.toOrDefault(obj, str);
    }

    public static /* synthetic */ String toStringOrDefault$default(Object obj, String str, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return toStringOrDefault(obj, str);
    }

    @NotNull
    public static final String toUnderScore(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = new Regex("(?<=.)[A-Z]").replace(str, "_$0");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = strReplace.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public static final int unitToPx(@NotNull Context context, int i10, float f10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (f10 == 0.0f) {
            return 0;
        }
        return (int) TypedValue.applyDimension(i10, f10, DeviceUtilsKt.getDisplayMetrics(context));
    }

    @Nullable
    public static final byte[] decodeBase64(@NotNull byte[] bArr, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            return Base64.decode(bArr, i10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ byte[] decodeBase64$default(byte[] bArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return decodeBase64(bArr, i10);
    }

    @Nullable
    public static final String decodeBase64ToString(@NotNull String str, int i10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return decodeBase64ToString(bytes, i10);
    }

    public static /* synthetic */ String decodeBase64ToString$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return decodeBase64ToString(str, i10);
    }

    public static final <T extends Number> float fromRatio(@NotNull T t10, float f10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return (f10 * t10.floatValue()) / 1.0f;
    }

    @Nullable
    public static final <T, R> R letSafely(T t10, @NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return (R) block.invoke(t10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final int pxToDp(@NotNull Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return Utils.pxToDp(DeviceUtilsKt.getScreenDensity(context), i10);
    }

    public static final <T extends Number> float toRatio(@NotNull T t10, float f10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        return kotlin.math.b.roundToInt((t10.floatValue() / f10) * 100) / 100.0f;
    }

    public static final <K, V> void setSafely(@NotNull Map<K, V> map, @Nullable Map<K, ? extends V> map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.clear();
        putAllSafely(map, map2);
    }
}
