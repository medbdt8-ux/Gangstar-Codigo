package com.singular.sdk;

import android.content.Context;
import com.singular.sdk.internal.Constants;
import com.singular.sdk.internal.SingularExceptionReporter;
import com.singular.sdk.internal.SingularGlobalProperty;
import com.singular.sdk.internal.SingularInstance;
import com.singular.sdk.internal.SingularLog;
import com.singular.sdk.internal.Utils;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class Singular {
    private static SingularInstance singular;
    private static final SingularLog logger = SingularLog.getLogger(Singular.class.getSimpleName());
    private static boolean isInstanceAlreadyInitialized = false;
    private static Context savedApplicationContext = null;
    private static Boolean limitedIdentifiersEnabled = Boolean.FALSE;

    private Singular() {
    }

    public static void adRevenue(SingularAdData singularAdData) {
        try {
            if (isInitialized() && singularAdData != null && singularAdData.hasRequiredParams()) {
                eventJSON(Constants.ADMON_REVENUE_EVENT_NAME, singularAdData);
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void clearGlobalProperties() {
        try {
            if (isInitialized()) {
                singular.clearGlobalProperties();
            }
        } catch (RuntimeException e10) {
            logger.error(Utils.formatException(e10));
        }
    }

    public static void createReferrerShortLink(String str, String str2, String str3, JSONObject jSONObject, ShortLinkHandler shortLinkHandler) {
        if (shortLinkHandler == null) {
            return;
        }
        singular.createReferrerShortLink(str, str2, str3, jSONObject, shortLinkHandler);
    }

    public static boolean customRevenue(String str, String str2, double d10, Object obj) {
        return customRevenue(str, str2, d10, obj, (Map<String, Object>) null);
    }

    public static boolean event(String str) {
        try {
            if (!isInitialized()) {
                return false;
            }
            if (!Utils.isEmptyOrNull(str)) {
                return singular.logEvent(str);
            }
            logger.error("Event name can not be null or empty");
            return false;
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
            return false;
        }
    }

    public static boolean eventJSON(String str, JSONObject jSONObject) {
        try {
            if (!isInitialized()) {
                return false;
            }
            if (!Utils.isEmptyOrNull(str)) {
                return singular.logEvent(str, jSONObject != null ? jSONObject.toString() : null);
            }
            logger.error("Event name can not be null or empty");
            return false;
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error("Exception", e10);
            return false;
        }
    }

    public static Map<String, String> getGlobalProperties() {
        try {
            if (isInitialized()) {
                return singular.getGlobalProperties();
            }
            return null;
        } catch (RuntimeException e10) {
            logger.error(Utils.formatException(e10));
            return null;
        }
    }

    public static boolean getLimitDataSharing() {
        Boolean limitDataSharing = singular.getLimitDataSharing();
        if (limitDataSharing == null) {
            return false;
        }
        return limitDataSharing.booleanValue();
    }

    public static long getSessionId() {
        try {
            if (isInitialized()) {
                return singular.getSessionId();
            }
            return -1L;
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
            return -1L;
        }
    }

    private static Object getSku(Object obj) throws Exception {
        Method declaredMethod = Utils.getDeclaredMethod(obj, "getProducts", new Class[0]);
        if (declaredMethod != null) {
            return new JSONArray(declaredMethod.invoke(obj, null).toString());
        }
        Method declaredMethod2 = Utils.getDeclaredMethod(obj, "getSku", new Class[0]);
        if (declaredMethod2 != null) {
            return (String) declaredMethod2.invoke(obj, null);
        }
        Method declaredMethod3 = Utils.getDeclaredMethod(obj, "getSkus", new Class[0]);
        if (declaredMethod3 != null) {
            return new JSONArray(declaredMethod3.invoke(obj, null).toString());
        }
        return null;
    }

    public static boolean init(Context context, String str, String str2) {
        if (context == null || str == null || str2 == null) {
            return false;
        }
        return init(context, new SingularConfig(str, str2));
    }

    public static boolean isAllTrackingStopped() {
        return singular.isAllTrackingStopped();
    }

    private static boolean isInitialized() {
        if (singular != null) {
            return true;
        }
        logger.error("Singular not initialized. You must call Singular.init() ");
        return false;
    }

    public static void limitDataSharing(boolean z10) {
        singular.limitDataSharing(z10);
    }

    public static void onActivityPaused() {
        try {
            if (isInitialized()) {
                singular.onActivityPaused(Utils.getCurrentTimeMillis());
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void onActivityResumed() {
        try {
            if (isInitialized()) {
                singular.onActivityResumed(Utils.getCurrentTimeMillis());
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    private static void reportException(Throwable th) {
        try {
            SingularExceptionReporter.getReporter(savedApplicationContext, limitedIdentifiersEnabled).reportException(th);
        } catch (RuntimeException unused) {
        }
    }

    public static void resumeAllTracking() {
        singular.resumeAllTracking();
    }

    public static boolean revenue(String str, double d10, Object obj) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10, obj);
    }

    public static void setCustomUserId(String str) {
        try {
            if (isInitialized()) {
                singular.saveCustomUserId(str);
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void setDeviceCustomUserId(String str) {
        try {
            if (isInitialized()) {
                setCustomUserId(str);
                singular.logSetDeviceCustomUserId();
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void setFCMDeviceToken(String str) {
        try {
            if (isInitialized()) {
                singular.saveFCMDeviceToken(str);
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void setGCMDeviceToken(String str) {
        try {
            if (isInitialized()) {
                singular.saveGCMDeviceToken(str);
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static boolean setGlobalProperty(String str, String str2, boolean z10) {
        if (Utils.isEmptyOrNull(str)) {
            return false;
        }
        try {
            if (isInitialized()) {
                return singular.setGlobalProperty(new SingularGlobalProperty(str, str2, z10));
            }
        } catch (RuntimeException e10) {
            logger.error(Utils.formatException(e10));
        }
        return false;
    }

    public static void setIMEI(String str) {
        try {
            if (isInitialized()) {
                singular.setIMEI(str);
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void setWrapperNameAndVersion(String str, String str2) {
        try {
            Utils.setWrapperNameAndVersion(str, str2);
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void stopAllTracking() {
        singular.stopAllTracking();
    }

    public static void trackingOptIn() {
        singular.sendTrackingOptIn();
    }

    public static void trackingUnder13() {
        singular.sendTrackingUnder13();
    }

    public static void unsetCustomUserId() {
        try {
            if (isInitialized()) {
                singular.saveCustomUserId("");
            }
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
        }
    }

    public static void unsetGlobalProperty(String str) {
        if (Utils.isEmptyOrNull(str)) {
            return;
        }
        try {
            if (isInitialized()) {
                singular.removeGlobalProperty(str);
            }
        } catch (RuntimeException e10) {
            logger.error(Utils.formatException(e10));
        }
    }

    public static boolean customRevenue(String str, String str2, double d10, Object obj, Map<String, Object> map) {
        if (obj != null && obj.getClass().getName().equals("com.android.billingclient.api.Purchase")) {
            try {
                Class<?> cls = obj.getClass();
                Object sku = getSku(obj);
                String str3 = (String) cls.getDeclaredMethod("getOriginalJson", null).invoke(obj, null);
                String str4 = (String) cls.getDeclaredMethod("getSignature", null).invoke(obj, null);
                if (map != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(map);
                        jSONObject.put(Constants.REVENUE_CURRENCY_KEY, str2);
                        jSONObject.put("r", d10);
                        jSONObject.put(Constants.IS_REVENUE_EVENT_KEY, true);
                        jSONObject.put(Constants.REVENUE_RECEIPT_KEY, str3);
                        jSONObject.put(Constants.REVENUE_RECEIPT_SIGNATURE, str4);
                        jSONObject.put(Constants.REVENUE_PRODUCT_SKU_KEY, sku);
                        return eventJSON(str, jSONObject);
                    } catch (JSONException e10) {
                        logger.error(Utils.formatException(e10));
                    }
                }
                return event(str, Constants.REVENUE_CURRENCY_KEY, str2, "r", Double.valueOf(d10), Constants.REVENUE_PRODUCT_SKU_KEY, sku, Constants.REVENUE_RECEIPT_KEY, str3, Constants.REVENUE_RECEIPT_SIGNATURE, str4, Constants.IS_REVENUE_EVENT_KEY, Boolean.TRUE);
            } catch (Throwable th) {
                logger.error("customRevenue has encountered an unexpected exception. Please verify that the 'purchase' object is of type 'com.android.billingclient.api.Purchase'", th);
            }
        }
        return customRevenue(str, str2, d10, map);
    }

    public static boolean init(Context context, SingularConfig singularConfig) {
        if (context == null || singularConfig == null) {
            return false;
        }
        try {
            isInstanceAlreadyInitialized = singular != null;
            SingularInstance singularInstance = SingularInstance.getInstance(context, singularConfig);
            singular = singularInstance;
            if (isInstanceAlreadyInitialized) {
                singularInstance.startSessionIfOpenedWithDeeplink();
            }
            savedApplicationContext = context.getApplicationContext();
            limitedIdentifiersEnabled = singularConfig.limitedIdentifiresEnabled;
        } catch (IOException e10) {
            SingularLog singularLog = logger;
            singularLog.debug("Failed to init() Singular SDK");
            singularLog.error(Utils.formatException(e10));
            singular = null;
        } catch (RuntimeException e11) {
            reportException(e11);
            logger.error(Utils.formatException(e11));
        }
        return isInitialized();
    }

    public static boolean revenue(String str, double d10, Object obj, Map<String, Object> map) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10, obj, map);
    }

    public static boolean revenue(String str, double d10) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10);
    }

    public static boolean revenue(String str, double d10, Map<String, Object> map) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10, map);
    }

    public static boolean revenue(String str, double d10, String str2, String str3) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10, str2, str3);
    }

    public static boolean revenue(String str, double d10, String str2, String str3, String str4, int i10, double d11) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, str, d10, str2, str3, str4, i10, d11);
    }

    public static boolean event(String str, String str2) {
        try {
            if (!isInitialized()) {
                return false;
            }
            if (Utils.isEmptyOrNull(str)) {
                logger.error("Event name can not be null or empty");
                return false;
            }
            return singular.logEvent(str, str2);
        } catch (RuntimeException e10) {
            reportException(e10);
            logger.error(Utils.formatException(e10));
            return false;
        }
    }

    public static boolean revenue(JSONObject jSONObject) {
        return customRevenue(Constants.REVENUE_EVENT_NAME, jSONObject);
    }

    public static boolean event(String str, Object... objArr) {
        try {
            if (!isInitialized()) {
                return false;
            }
            if (Utils.isEmptyOrNull(str)) {
                logger.error("Event name can not be null or empty");
                return false;
            }
            if (objArr.length % 2 != 0) {
                logger.error("Extra arguments must be in even numbers.");
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (int i10 = 0; i10 < objArr.length; i10 += 2) {
                    jSONObject.put((String) objArr[i10], objArr[i10 + 1]);
                }
                return eventJSON(str, jSONObject);
            } catch (JSONException e10) {
                logger.error("error in serializing extra args", e10);
            }
        } catch (RuntimeException e11) {
            reportException(e11);
            logger.error("Exception", e11);
        }
        return false;
    }

    public static boolean customRevenue(String str, String str2, double d10) {
        return event(str, Constants.REVENUE_CURRENCY_KEY, str2, "r", Double.valueOf(d10), Constants.IS_REVENUE_EVENT_KEY, Boolean.TRUE);
    }

    public static boolean customRevenue(String str, String str2, double d10, Map<String, Object> map) {
        if (map != null) {
            try {
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.put(Constants.REVENUE_CURRENCY_KEY, str2);
                jSONObject.put("r", d10);
                jSONObject.put(Constants.IS_REVENUE_EVENT_KEY, true);
                return eventJSON(str, jSONObject);
            } catch (JSONException e10) {
                logger.error(Utils.formatException(e10));
            }
        }
        return customRevenue(str, str2, d10);
    }

    public static boolean customRevenue(String str, String str2, double d10, String str3, String str4) {
        return event(str, Constants.REVENUE_CURRENCY_KEY, str2, "r", Double.valueOf(d10), Constants.REVENUE_RECEIPT_KEY, str3, Constants.REVENUE_RECEIPT_SIGNATURE, str4, Constants.IS_REVENUE_EVENT_KEY, Boolean.TRUE);
    }

    public static boolean customRevenue(String str, String str2, double d10, String str3, String str4, String str5, int i10, double d11) {
        return event(str, Constants.REVENUE_CURRENCY_KEY, str2, "r", Double.valueOf(d10), Constants.REVENUE_PRODUCT_SKU_KEY, str3, Constants.REVENUE_PRODUCT_NAME_KEY, str4, Constants.REVENUE_PRODUCT_CATEGORY_KEY, str5, Constants.REVENUE_PRODUCT_QUANTITY_KEY, Integer.valueOf(i10), Constants.REVENUE_PRODUCT_PRICE_KEY, Double.valueOf(d11), Constants.IS_REVENUE_EVENT_KEY, Boolean.TRUE);
    }

    public static boolean customRevenue(String str, JSONObject jSONObject) {
        try {
            jSONObject.put(Constants.IS_REVENUE_EVENT_KEY, true);
        } catch (JSONException e10) {
            logger.error(Utils.formatException(e10));
        }
        return eventJSON(str, jSONObject);
    }
}
