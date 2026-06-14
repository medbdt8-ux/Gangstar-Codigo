package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_Image {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanStringVoid(String str, int i10, String str2);

    public static native void callN_IntegerIntegerIntegerVoid(String str, int i10, int i11, int i12);

    public static native void callN_StringIntegerVoid(String str, String str2, int i10);

    public static native void callN_StringVoid(String str, String str2);

    public static native void callN_Void(String str);

    public static void load(final int i10, final String str, final int i11, final int i12, final int i13, final String str2, final String str3, final String str4, final String str5) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Image.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_Image.load(i10, str, i11, i12, i13, str2, str3, str4, str5);
                }
            });
            return;
        }
        final Support.HObject hObject = str2 == null ? null : new Support.HObject(str2);
        Support.Func0<Void> func0 = str2 == null ? null : new Support.Func0<Void>() { // from class: gadsme.support.bind_Image.2
            @Override // gadsme.bind.Support.Func0
            public Void run() {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Image.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Image.callN_Void(hObject.address);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject2 = str3 == null ? null : new Support.HObject(str3);
        Support.Func3<Integer, Integer, Integer, Void> func3 = str3 == null ? null : new Support.Func3<Integer, Integer, Integer, Void>() { // from class: gadsme.support.bind_Image.3
            @Override // gadsme.bind.Support.Func3
            public Void run(Integer num, Integer num2, Integer num3) {
                final int iIntValue = num.intValue();
                final int iIntValue2 = num2.intValue();
                final int iIntValue3 = num3.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Image.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Image.callN_IntegerIntegerIntegerVoid(hObject2.address, iIntValue, iIntValue2, iIntValue3);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject3 = str4 == null ? null : new Support.HObject(str4);
        Support.Func1<String, Void> func1 = str4 == null ? null : new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Image.4
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str6) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Image.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Image.callN_StringVoid(hObject3.address, str6);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject4 = str5 == null ? null : new Support.HObject(str5);
        Image.load(i10, str, i11, i12, i13, func0, func3, func1, str5 != null ? new Support.Func2<String, Integer, Void>() { // from class: gadsme.support.bind_Image.5
            @Override // gadsme.bind.Support.Func2
            public Void run(final String str6, Integer num) {
                final int iIntValue = num.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Image.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Image.callN_StringIntegerVoid(hObject4.address, str6, iIntValue);
                    }
                });
                return null;
            }
        } : null);
    }

    public static void release(final int i10, final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Image.6
                @Override // java.lang.Runnable
                public void run() {
                    bind_Image.release(i10, str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Image.release(i10, str != null ? new Support.Func2<Boolean, String, Void>() { // from class: gadsme.support.bind_Image.7
                @Override // gadsme.bind.Support.Func2
                public Void run(Boolean bool, final String str2) {
                    final int i11 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Image.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Image.callN_BooleanStringVoid(hObject.address, i11, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }
}
