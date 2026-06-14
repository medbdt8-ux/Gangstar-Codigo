package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_Native {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanVoid(String str, int i10);

    public static native void callN_IntegerIntegerIntegerVoid(String str, int i10, int i11, int i12);

    public static native void callN_StringStringVoid(String str, String str2, String str3);

    public static native void callN_StringVoid(String str, String str2);

    public static void detectMobileConnection(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.15
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.detectMobileConnection(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.detectMobileConnection(str != null ? new Support.Func1<Boolean, Void>() { // from class: gadsme.support.bind_Native.16
                @Override // gadsme.bind.Support.Func1
                public Void run(Boolean bool) {
                    final int i10 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.16.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_BooleanVoid(hObject.address, i10);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static String getGADSME_SDK_VERSION() {
        if (Support.isUIThread()) {
            return Native.GADSME_SDK_VERSION;
        }
        final Support.BindResult bindResult = new Support.BindResult();
        Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.17
            @Override // java.lang.Runnable
            public void run() {
                synchronized (bindResult) {
                    try {
                        bindResult.value = bind_Native.getGADSME_SDK_VERSION();
                    } finally {
                    }
                    Support.BindResult bindResult2 = bindResult;
                    bindResult2.resolved = true;
                    bindResult2.notifyAll();
                }
            }
        });
        synchronized (bindResult) {
            try {
                if (!bindResult.resolved) {
                    try {
                        bindResult.wait();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return (String) bindResult.value;
    }

    public static void openUrl(final String str) {
        if (Support.isUIThread()) {
            Native.openUrl(str);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.2
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.openUrl(str);
                }
            });
        }
    }

    public static void requestBundleId(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.7
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestBundleId(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestBundleId(str != null ? new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Native.8
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str2) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_StringVoid(hObject.address, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestDeviceModel(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.9
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestDeviceModel(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestDeviceModel(str != null ? new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Native.10
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str2) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_StringVoid(hObject.address, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestGdprConsentString(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.5
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestGdprConsentString(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestGdprConsentString(str != null ? new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Native.6
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str2) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_StringVoid(hObject.address, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestOperatingSystem(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.11
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestOperatingSystem(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestOperatingSystem(str != null ? new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Native.12
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str2) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_StringVoid(hObject.address, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestScreenMetrics(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.13
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestScreenMetrics(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestScreenMetrics(str != null ? new Support.Func3<Integer, Integer, Integer, Void>() { // from class: gadsme.support.bind_Native.14
                @Override // gadsme.bind.Support.Func3
                public Void run(Integer num, Integer num2, Integer num3) {
                    final int iIntValue = num.intValue();
                    final int iIntValue2 = num2.intValue();
                    final int iIntValue3 = num3.intValue();
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_IntegerIntegerIntegerVoid(hObject.address, iIntValue, iIntValue2, iIntValue3);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestStorageDirectories(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.3
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.requestStorageDirectories(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Native.requestStorageDirectories(str != null ? new Support.Func2<String, String, Void>() { // from class: gadsme.support.bind_Native.4
                @Override // gadsme.bind.Support.Func2
                public Void run(final String str2, final String str3) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Native.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Native.callN_StringStringVoid(hObject.address, str2, str3);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void setGADSME_SDK_VERSION(final String str) {
        if (Support.isUIThread()) {
            Native.GADSME_SDK_VERSION = str;
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.18
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.setGADSME_SDK_VERSION(str);
                }
            });
        }
    }

    public static void setGadsmeSdkVersion(final String str) {
        if (Support.isUIThread()) {
            Native.setGadsmeSdkVersion(str);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Native.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_Native.setGadsmeSdkVersion(str);
                }
            });
        }
    }
}
