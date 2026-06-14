package io.bidmachine;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Size;
import androidx.annotation.NonNull;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import com.explorestack.protobuf.adcom.DeviceType;
import com.explorestack.protobuf.adcom.OS;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.sdk.Device;
import io.bidmachine.utils.BluetoothUtils;
import io.bidmachine.utils.DeviceUtils;
import io.bidmachine.utils.ProtoUtils;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2 f64777a;

    public t3(@NonNull u2 u2Var) {
        this.f64777a = u2Var;
    }

    private Device.Builder c(Context context, b9.d dVar) {
        try {
            Device.Builder builderNewBuilder = Device.newBuilder();
            e(context, builderNewBuilder, dVar);
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private Context.Device.Builder d(android.content.Context context, TargetingParams targetingParams, TargetingParams targetingParams2, b9.d dVar, ConnectionType connectionType) {
        try {
            Context.Device.Builder builderNewBuilder = Context.Device.newBuilder();
            f(context, builderNewBuilder, targetingParams, targetingParams2, dVar, connectionType);
            return builderNewBuilder;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void e(android.content.Context context, final Device.Builder builder, b9.d dVar) throws Throwable {
        g2 g2VarE = g2.e();
        String strJ = g2VarE.j();
        Objects.requireNonNull(builder);
        Utils.ifNotEmpty(strJ, new Executable() { // from class: io.bidmachine.p3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setIfv((String) obj);
            }
        });
        builder.setBmIfv(g2VarE.J(context));
        Set<String> inputLanguageSet = DeviceUtils.getInputLanguageSet(context);
        if (!inputLanguageSet.isEmpty()) {
            builder.addAllInputlanguage(inputLanguageSet);
        }
        Utils.ifNotNull(DeviceUtils.isCharging(context), new Executable() { // from class: io.bidmachine.a3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setCharging(((Boolean) obj).booleanValue());
            }
        });
        Utils.ifNotNull(BluetoothUtils.isHeadsetConnected(context), new Executable() { // from class: io.bidmachine.b3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setHeadset(((Boolean) obj).booleanValue());
            }
        });
        Double batteryLevel = DeviceUtils.getBatteryLevel(context);
        if (batteryLevel != null) {
            builder.setBatterylevel(batteryLevel.floatValue());
        }
        Utils.ifNotNull(DeviceUtils.isBatterySaverEnabled(context), new Executable() { // from class: io.bidmachine.c3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setBatterysaver(((Boolean) obj).booleanValue());
            }
        });
        builder.setDarkmode(DeviceUtils.isDarkModeEnabled(context));
        Utils.ifNotNull(DeviceUtils.isAirplaneModeOn(context), new Executable() { // from class: io.bidmachine.d3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setAirplane(((Boolean) obj).booleanValue());
            }
        });
        Utils.ifNotNull(DeviceUtils.isDoNotDisturbOn(context), new Executable() { // from class: io.bidmachine.e3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setDnd(((Boolean) obj).booleanValue());
            }
        });
        if (dVar.canSendDeviceInfo()) {
            Utils.ifNotEmpty(DeviceUtils.getDeviceName(context), new Executable() { // from class: io.bidmachine.f3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setDevicename((String) obj);
                }
            });
            this.f64777a.b(context, builder, DeviceUtils.getConnectionType(context));
        }
        Double screenBrightnessRatio = DeviceUtils.getScreenBrightnessRatio(context);
        if (screenBrightnessRatio != null) {
            builder.setScreenbright(screenBrightnessRatio.floatValue());
        }
        builder.setLastbootup(SystemClock.elapsedRealtime());
        Set<String> connectedHeadsets = BluetoothUtils.getConnectedHeadsets(context);
        if (connectedHeadsets != null && !connectedHeadsets.isEmpty()) {
            Utils.ifNotNull(connectedHeadsets.iterator().next(), new Executable() { // from class: io.bidmachine.g3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setHeadsetname((String) obj);
                }
            });
        }
        builder.setApilevel(Build.VERSION.SDK_INT);
        builder.setTime(TimeManager.currentTimeMillis());
        Utils.ifNotEmpty(TimeManager.getTimezoneId(), new Executable() { // from class: io.bidmachine.i3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setTimezone((String) obj);
            }
        });
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(context);
        if (deviceInfoObtain.getAvailableDiskSpaceInMB() != null) {
            builder.setDiskspace(r0.intValue());
        }
        if (deviceInfoObtain.getTotalDiskSpaceInMB() != null) {
            builder.setTotaldisk(r0.intValue());
        }
        builder.setJailbreak(deviceInfoObtain.isDeviceRooted());
        Utils.ifNotNull(deviceInfoObtain.getAudio().c(context), new Executable() { // from class: io.bidmachine.j3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setRingmute(((Boolean) obj).booleanValue());
            }
        });
        Float fB = deviceInfoObtain.getAudio().b(context);
        if (fB != null) {
            builder.setAudioContext(Context.Device.AudioContext.newBuilder().setVolumelevel(fB.floatValue()).build());
        }
        deviceInfoObtain.updateHwInfo(context);
        Utils.ifNotNull(deviceInfoObtain.getRam().c(), new Executable() { // from class: io.bidmachine.q3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setTotalmem(((Long) obj).longValue());
            }
        });
        Utils.ifNotNull(deviceInfoObtain.getRam().b(), new Executable() { // from class: io.bidmachine.r3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setFreemem(((Long) obj).longValue());
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getCpu().c(), new Executable() { // from class: io.bidmachine.s3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setCpuname((String) obj);
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getCpu().d(), new Executable() { // from class: io.bidmachine.x2
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setCpuvendor((String) obj);
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getGpu().f(), new Executable() { // from class: io.bidmachine.y2
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setGpuname((String) obj);
            }
        });
        Utils.ifNotEmpty(deviceInfoObtain.getGpu().g(), new Executable() { // from class: io.bidmachine.z2
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setGpuvendor((String) obj);
            }
        });
    }

    private void f(android.content.Context context, final Context.Device.Builder builder, TargetingParams targetingParams, TargetingParams targetingParams2, b9.d dVar, ConnectionType connectionType) {
        DeviceInfo deviceInfoObtain = DeviceInfo.obtain(context);
        builder.setType(deviceInfoObtain.isTablet ? DeviceType.DEVICE_TYPE_TABLET : DeviceType.DEVICE_TYPE_PHONE_DEVICE);
        builder.setOs(OS.OS_ANDROID);
        builder.setOsv(DeviceUtils.getOsVersion());
        builder.setPxratio(deviceInfoObtain.screenDensity);
        builder.setPpi(deviceInfoObtain.screenDpi);
        Size screenSize = Utils.getScreenSize(context);
        builder.setW(screenSize.getWidth());
        builder.setH(screenSize.getHeight());
        builder.setIfa(AdvertisingDataManager.a(context, !dVar.canSendIfa()));
        builder.setLmt(AdvertisingDataManager.b());
        if (dVar.canSendDeviceInfo()) {
            if (connectionType == null) {
                connectionType = DeviceUtils.getConnectionType(context);
            }
            builder.setContype(connectionType);
            builder.setMake(DeviceUtils.getManufacturer());
            Utils.ifNotEmpty(UserAgentManager.getUserAgent(context), new Executable() { // from class: io.bidmachine.w2
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setUa((String) obj);
                }
            });
            Utils.ifNotNull(deviceInfoObtain.model, new Executable() { // from class: io.bidmachine.h3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setModel((String) obj);
                }
            });
            Utils.ifNotNull(deviceInfoObtain.getHWV(), new Executable() { // from class: io.bidmachine.l3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setHwv((String) obj);
                }
            });
            Utils.ifNotEmpty(Locale.getDefault().getLanguage(), new Executable() { // from class: io.bidmachine.m3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setLang((String) obj);
                }
            });
            Utils.ifNotEmpty(deviceInfoObtain.phoneMCCMNC, new Executable() { // from class: io.bidmachine.n3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setMccmnc((String) obj);
                }
            });
            Utils.ifNotEmpty(deviceInfoObtain.phoneCarrier, new Executable() { // from class: io.bidmachine.o3
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    builder.setCarrier((String) obj);
                }
            });
            this.f64777a.a(context, builder, connectionType);
        }
        if (dVar.canSendGeoPosition()) {
            builder.setGeo(ProtoUtils.createGeoBuilderWithLocation(context, targetingParams.getDeviceLocation(), targetingParams2.getDeviceLocation(), true));
        }
    }

    void a(android.content.Context context, Context.Builder builder, TargetingParams targetingParams, TargetingParams targetingParams2, b9.d dVar, ConnectionType connectionType) {
        Context.Device.Builder builderD = d(context, targetingParams, targetingParams2, dVar, connectionType);
        if (builderD != null) {
            Device.Builder builderC = c(context, dVar);
            if (builderC != null) {
                builderD.addExtProto(Any.pack(builderC.build()));
            }
            builder.setDevice(builderD);
        }
    }

    void b(android.content.Context context, final RequestTokenPayload.Builder builder, b9.d dVar) {
        Device.Builder builderC = c(context, dVar);
        Objects.requireNonNull(builder);
        Utils.ifNotNull(builderC, new Executable() { // from class: io.bidmachine.k3
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builder.setDeviceData((Device.Builder) obj);
            }
        });
    }
}
