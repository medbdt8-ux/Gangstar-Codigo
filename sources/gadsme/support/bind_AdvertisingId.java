package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_AdvertisingId {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_StringIntegerStringVoid(String str, String str2, int i10, String str3);

    public static void requestAdvertisingId(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_AdvertisingId.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_AdvertisingId.requestAdvertisingId(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            AdvertisingId.requestAdvertisingId(str != null ? new Support.Func3<String, Integer, String, Void>() { // from class: gadsme.support.bind_AdvertisingId.2
                @Override // gadsme.bind.Support.Func3
                public Void run(final String str2, Integer num, final String str3) {
                    final int iIntValue = num.intValue();
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_AdvertisingId.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_AdvertisingId.callN_StringIntegerStringVoid(hObject.address, str2, iIntValue, str3);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }
}
