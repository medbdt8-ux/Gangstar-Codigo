package gadsme.support;

import gadsme.bind.Support;

/* JADX INFO: loaded from: classes8.dex */
class bind_Web {

    public static class bind_Result {
        Object value = null;

        private bind_Result() {
        }
    }

    public static native void callN_BooleanStringVoid(String str, int i10, String str2);

    public static native void callN_BooleanVoid(String str, int i10);

    public static native void callN_IntegerIntegerIntegerVoid(String str, int i10, int i11, int i12);

    public static native void callN_StringIntegerVoid(String str, String str2, int i10);

    public static native void callN_StringVoid(String str, String str2);

    public static native void callN_Void(String str);

    public static void click(final int i10, final double d10, final double d11) {
        if (Support.isUIThread()) {
            Web.click(i10, d10, d11);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.9
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.click(i10, d10, d11);
                }
            });
        }
    }

    public static void load(final int i10, final String str, final String str2, final int i11, final int i12, final int i13, final int i14, final int i15, final int i16, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        String str10;
        Support.Func1<String, Void> func1;
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.1
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.load(i10, str, str2, i11, i12, i13, i14, i15, i16, str3, str4, str5, str6, str7, str8, str9);
                }
            });
            return;
        }
        boolean z10 = i11 != 0;
        final Support.HObject hObject = str3 == null ? null : new Support.HObject(str3);
        Support.Func0<Void> func0 = str3 == null ? null : new Support.Func0<Void>() { // from class: gadsme.support.bind_Web.2
            @Override // gadsme.bind.Support.Func0
            public Void run() {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_Void(hObject.address);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject2 = str4 == null ? null : new Support.HObject(str4);
        Support.Func3<Integer, Integer, Integer, Void> func3 = str4 == null ? null : new Support.Func3<Integer, Integer, Integer, Void>() { // from class: gadsme.support.bind_Web.3
            @Override // gadsme.bind.Support.Func3
            public Void run(Integer num, Integer num2, Integer num3) {
                final int iIntValue = num.intValue();
                final int iIntValue2 = num2.intValue();
                final int iIntValue3 = num3.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_IntegerIntegerIntegerVoid(hObject2.address, iIntValue, iIntValue2, iIntValue3);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject3 = str5 == null ? null : new Support.HObject(str5);
        Support.Func1<String, Void> func12 = str5 == null ? null : new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Web.4
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str11) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_StringVoid(hObject3.address, str11);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject4 = str6 == null ? null : new Support.HObject(str6);
        Support.Func1<String, Void> func13 = str6 == null ? null : new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Web.5
            @Override // gadsme.bind.Support.Func1
            public Void run(final String str11) {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_StringVoid(hObject4.address, str11);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject5 = str7 == null ? null : new Support.HObject(str7);
        Support.Func0<Void> func02 = str7 == null ? null : new Support.Func0<Void>() { // from class: gadsme.support.bind_Web.6
            @Override // gadsme.bind.Support.Func0
            public Void run() {
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_Void(hObject5.address);
                    }
                });
                return null;
            }
        };
        final Support.HObject hObject6 = str8 == null ? null : new Support.HObject(str8);
        if (str8 == null) {
            str10 = str9;
            func1 = null;
        } else {
            Support.Func1<String, Void> func14 = new Support.Func1<String, Void>() { // from class: gadsme.support.bind_Web.7
                @Override // gadsme.bind.Support.Func1
                public Void run(final String str11) {
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Web.callN_StringVoid(hObject6.address, str11);
                        }
                    });
                    return null;
                }
            };
            str10 = str9;
            func1 = func14;
        }
        final Support.HObject hObject7 = str10 == null ? null : new Support.HObject(str10);
        Web.load(i10, str, str2, z10, i12, i13, i14, i15, i16, func0, func3, func12, func13, func02, func1, str10 != null ? new Support.Func2<String, Integer, Void>() { // from class: gadsme.support.bind_Web.8
            @Override // gadsme.bind.Support.Func2
            public Void run(final String str11, Integer num) {
                final int iIntValue = num.intValue();
                Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bind_Web.callN_StringIntegerVoid(hObject7.address, str11, iIntValue);
                    }
                });
                return null;
            }
        } : null);
    }

    public static void release(final int i10, final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.10
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.release(i10, str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Web.release(i10, str != null ? new Support.Func2<Boolean, String, Void>() { // from class: gadsme.support.bind_Web.11
                @Override // gadsme.bind.Support.Func2
                public Void run(Boolean bool, final String str2) {
                    final int i11 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Web.callN_BooleanStringVoid(hObject.address, i11, str2);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }

    public static void requestBitmapRender(final int i10) {
        if (Support.isUIThread()) {
            Web.requestBitmapRender(i10);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.12
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.requestBitmapRender(i10);
                }
            });
        }
    }

    public static void setGadsmeBridgeJs(final String str) {
        if (Support.isUIThread()) {
            Web.setGadsmeBridgeJs(str);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.14
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.setGadsmeBridgeJs(str);
                }
            });
        }
    }

    public static void setGadsmeBridgeJsAddon(final String str) {
        if (Support.isUIThread()) {
            Web.setGadsmeBridgeJsAddon(str);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.15
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.setGadsmeBridgeJsAddon(str);
                }
            });
        }
    }

    public static void setVisibility(final int i10, final double d10, final double d11, final double d12) {
        if (Support.isUIThread()) {
            Web.setVisibility(i10, d10, d11, d12);
        } else {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.13
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.setVisibility(i10, d10, d11, d12);
                }
            });
        }
    }

    public static void testWebviewAvailability(final String str) {
        if (!Support.isUIThread()) {
            Support.getUIThreadHandler().post(new Runnable() { // from class: gadsme.support.bind_Web.16
                @Override // java.lang.Runnable
                public void run() {
                    bind_Web.testWebviewAvailability(str);
                }
            });
        } else {
            final Support.HObject hObject = str == null ? null : new Support.HObject(str);
            Web.testWebviewAvailability(str != null ? new Support.Func1<Boolean, Void>() { // from class: gadsme.support.bind_Web.17
                @Override // gadsme.bind.Support.Func1
                public Void run(Boolean bool) {
                    final int i10 = bool.booleanValue() ? 1 : 0;
                    Support.runInNativeThread(new Runnable() { // from class: gadsme.support.bind_Web.17.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bind_Web.callN_BooleanVoid(hObject.address, i10);
                        }
                    });
                    return null;
                }
            } : null);
        }
    }
}
