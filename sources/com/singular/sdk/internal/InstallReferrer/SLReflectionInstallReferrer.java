package com.singular.sdk.internal.InstallReferrer;

import android.content.Context;
import com.singular.sdk.internal.SLReflectionUtils;
import com.singular.sdk.internal.SingularLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class SLReflectionInstallReferrer implements InvocationHandler {
    private static final long DEFAULT_TIMESTAMP_VALUE = -1;
    private static final SingularLog logger = SingularLog.getLogger(SLReflectionInstallReferrer.class.getSimpleName());
    private Context context;
    private String packageName;
    private final SLInstallReferrerCompletionHandler referrerCallback;
    private Object referrerClient;

    /* JADX INFO: renamed from: com.singular.sdk.internal.InstallReferrer.SLReflectionInstallReferrer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$singular$sdk$internal$InstallReferrer$SLReflectionInstallReferrer$InstallReferrerCodes;

        static {
            int[] iArr = new int[InstallReferrerCodes.values().length];
            $SwitchMap$com$singular$sdk$internal$InstallReferrer$SLReflectionInstallReferrer$InstallReferrerCodes = iArr;
            try {
                iArr[InstallReferrerCodes.STATUS_OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$singular$sdk$internal$InstallReferrer$SLReflectionInstallReferrer$InstallReferrerCodes[InstallReferrerCodes.STATUS_FEATURE_NOT_SUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$singular$sdk$internal$InstallReferrer$SLReflectionInstallReferrer$InstallReferrerCodes[InstallReferrerCodes.STATUS_SERVICE_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    enum InstallReferrerCodes {
        STATUS_OK(0),
        STATUS_FEATURE_NOT_SUPPORTED(1),
        STATUS_SERVICE_UNAVAILABLE(2);

        private int value;

        InstallReferrerCodes(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    public SLReflectionInstallReferrer(Context context, String str, SLInstallReferrerCompletionHandler sLInstallReferrerCompletionHandler) {
        this.context = context;
        this.referrerCallback = sLInstallReferrerCompletionHandler;
        this.packageName = str;
    }

    private void closeReferrerClient() {
        Object obj = this.referrerClient;
        if (obj == null) {
            return;
        }
        try {
            SLReflectionUtils.invokeInstanceMethod(obj, "endConnection", null, new Object[0]);
        } catch (Exception e10) {
            logger.error("closeReferrerClient %s", e10.getMessage());
        }
        this.referrerClient = null;
    }

    private Object createInstallReferrerClient(Context context) {
        try {
            return SLReflectionUtils.invokeInstanceMethod(SLReflectionUtils.invokeStaticMethod(this.packageName + ".InstallReferrerClient", "newBuilder", new Class[]{Context.class}, context), "build", null, new Object[0]);
        } catch (Throwable th) {
            logger.error("could not create install referrer client %s", th.getMessage());
            return null;
        }
    }

    private Object createProxyInstallReferrerStateListener(Class cls) {
        try {
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, this);
        } catch (Exception e10) {
            logger.error("InstallReferrer proxy exception %s", e10.getMessage());
            return null;
        }
    }

    private long getInstallBeginTimestampSeconds(Object obj) {
        if (obj == null) {
            return -1L;
        }
        try {
            return ((Long) SLReflectionUtils.invokeInstanceMethod(obj, "getInstallBeginTimestampSeconds", null, new Object[0])).longValue();
        } catch (Exception e10) {
            logger.error("getInstallBeginTimestampSeconds error %s", e10.getMessage());
            return -1L;
        }
    }

    private Object getInstallReferrer() {
        Object obj = this.referrerClient;
        if (obj == null) {
            return null;
        }
        try {
            return SLReflectionUtils.invokeInstanceMethod(obj, "getInstallReferrer", null, new Object[0]);
        } catch (Exception e10) {
            logger.error("getInstallReferrer error %s", e10.getMessage());
            return null;
        }
    }

    private Class getInstallReferrerStateListenerClass() {
        try {
            return Class.forName(this.packageName + ".InstallReferrerStateListener");
        } catch (Exception e10) {
            logger.error("getInstallReferrerStateListenerClass %s", e10.getMessage());
            return null;
        }
    }

    private long getReferrerClickTimestampSeconds(Object obj) {
        if (obj == null) {
            return -1L;
        }
        try {
            return ((Long) SLReflectionUtils.invokeInstanceMethod(obj, "getReferrerClickTimestampSeconds", null, new Object[0])).longValue();
        } catch (Exception e10) {
            logger.error("getReferrerClickTimestampSeconds error %s", e10.getMessage());
            return -1L;
        }
    }

    private String getStringInstallReferrer(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (String) SLReflectionUtils.invokeInstanceMethod(obj, "getInstallReferrer", null, new Object[0]);
        } catch (Exception e10) {
            logger.error("getStringInstallReferrer error %s", e10.getMessage());
            return null;
        }
    }

    private void handleOnInstallReferrerSetupFinished(int i10) {
        int i11 = AnonymousClass1.$SwitchMap$com$singular$sdk$internal$InstallReferrer$SLReflectionInstallReferrer$InstallReferrerCodes[InstallReferrerCodes.values()[i10].ordinal()];
        if (i11 == 1) {
            try {
                Object installReferrer = getInstallReferrer();
                HashMap map = new HashMap();
                map.put("referral_url", getStringInstallReferrer(installReferrer));
                map.put("click_time", Long.valueOf(getReferrerClickTimestampSeconds(installReferrer)));
                map.put("install_time", Long.valueOf(getInstallBeginTimestampSeconds(installReferrer)));
                this.referrerCallback.onInstallReferrerReceived(map);
                return;
            } catch (Exception e10) {
                logger.error("Couldn't get install referrer %s", e10.getMessage());
                return;
            }
        }
        if (i11 == 2) {
            logger.debug("STATUS_FEATURE_NOT_SUPPORTED");
            this.referrerCallback.onInstallReferrerReceived(null);
        } else if (i11 != 3) {
            logger.debug("Unexpected response code of install referrer response %d", Integer.valueOf(i10));
            this.referrerCallback.onInstallReferrerReceived(null);
        } else {
            logger.debug("STATUS_SERVICE_UNAVAILABLE");
            this.referrerCallback.onInstallReferrerReceived(null);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
        } catch (Throwable th) {
            logger.error("invoke error %s", th.getMessage());
        }
        if (method == null) {
            logger.error("InstallReferrer invoke method null");
            return null;
        }
        String name = method.getName();
        if (name == null) {
            logger.error("InstallReferrer invoke method name null");
            return null;
        }
        if (name.equals("onInstallReferrerSetupFinished")) {
            if (objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (!(obj2 instanceof Integer)) {
                    logger.error("onInstallReferrerSetupFinished invalid arg");
                    return null;
                }
                Integer num = (Integer) obj2;
                if (num == null) {
                    logger.error("InstallReferrer invoke onInstallReferrerSetupFinished responseCode arg is null");
                    return null;
                }
                handleOnInstallReferrerSetupFinished(num.intValue());
            }
            logger.error("onInstallReferrerSetupFinished invalid args");
            return null;
        }
        if (name.equals("onInstallReferrerServiceDisconnected")) {
            logger.debug("onInstallReferrerServiceDisconnected");
            closeReferrerClient();
        }
        return null;
    }

    public void startConnection() {
        Context context = this.context;
        if (context == null) {
            logger.error("context can not be null");
            this.referrerCallback.onInstallReferrerReceived(null);
            return;
        }
        Object objCreateInstallReferrerClient = createInstallReferrerClient(context);
        this.referrerClient = objCreateInstallReferrerClient;
        if (objCreateInstallReferrerClient == null) {
            this.referrerCallback.onInstallReferrerReceived(null);
            return;
        }
        Class installReferrerStateListenerClass = getInstallReferrerStateListenerClass();
        if (installReferrerStateListenerClass == null) {
            this.referrerCallback.onInstallReferrerReceived(null);
            return;
        }
        Object objCreateProxyInstallReferrerStateListener = createProxyInstallReferrerStateListener(installReferrerStateListenerClass);
        if (objCreateProxyInstallReferrerStateListener == null) {
            this.referrerCallback.onInstallReferrerReceived(null);
        } else {
            startConnection(installReferrerStateListenerClass, objCreateProxyInstallReferrerStateListener);
        }
    }

    private void startConnection(Class cls, Object obj) {
        try {
            SLReflectionUtils.invokeInstanceMethod(this.referrerClient, "startConnection", new Class[]{cls}, obj);
        } catch (Exception e10) {
            logger.error("startConnection error %s", e10.getMessage());
        }
    }
}
