package com.google.firebase.sessions;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoSessionEventEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f30161a = new AutoSessionEventEncoder();

    private static final class AndroidApplicationInfoEncoder implements ObjectEncoder<AndroidApplicationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final AndroidApplicationInfoEncoder f30162a = new AndroidApplicationInfoEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30163b = FieldDescriptor.of(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30164c = FieldDescriptor.of("versionName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30165d = FieldDescriptor.of("appBuildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f30166e = FieldDescriptor.of("deviceManufacturer");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f30167f = FieldDescriptor.of("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f30168g = FieldDescriptor.of("appProcessDetails");

        private AndroidApplicationInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(AndroidApplicationInfo androidApplicationInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30163b, androidApplicationInfo.getPackageName());
            objectEncoderContext.add(f30164c, androidApplicationInfo.getVersionName());
            objectEncoderContext.add(f30165d, androidApplicationInfo.getAppBuildVersion());
            objectEncoderContext.add(f30166e, androidApplicationInfo.getDeviceManufacturer());
            objectEncoderContext.add(f30167f, androidApplicationInfo.getCurrentProcessDetails());
            objectEncoderContext.add(f30168g, androidApplicationInfo.getAppProcessDetails());
        }
    }

    private static final class ApplicationInfoEncoder implements ObjectEncoder<ApplicationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ApplicationInfoEncoder f30169a = new ApplicationInfoEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30170b = FieldDescriptor.of("appId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30171c = FieldDescriptor.of("deviceModel");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30172d = FieldDescriptor.of("sessionSdkVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f30173e = FieldDescriptor.of("osVersion");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f30174f = FieldDescriptor.of("logEnvironment");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f30175g = FieldDescriptor.of("androidAppInfo");

        private ApplicationInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ApplicationInfo applicationInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30170b, applicationInfo.getAppId());
            objectEncoderContext.add(f30171c, applicationInfo.getDeviceModel());
            objectEncoderContext.add(f30172d, applicationInfo.getSessionSdkVersion());
            objectEncoderContext.add(f30173e, applicationInfo.getOsVersion());
            objectEncoderContext.add(f30174f, applicationInfo.getLogEnvironment());
            objectEncoderContext.add(f30175g, applicationInfo.getAndroidAppInfo());
        }
    }

    private static final class DataCollectionStatusEncoder implements ObjectEncoder<DataCollectionStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final DataCollectionStatusEncoder f30176a = new DataCollectionStatusEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30177b = FieldDescriptor.of("performance");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30178c = FieldDescriptor.of("crashlytics");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30179d = FieldDescriptor.of("sessionSamplingRate");

        private DataCollectionStatusEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(DataCollectionStatus dataCollectionStatus, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30177b, dataCollectionStatus.getPerformance());
            objectEncoderContext.add(f30178c, dataCollectionStatus.getCrashlytics());
            objectEncoderContext.add(f30179d, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    private static final class ProcessDetailsEncoder implements ObjectEncoder<ProcessDetails> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ProcessDetailsEncoder f30180a = new ProcessDetailsEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30181b = FieldDescriptor.of("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30182c = FieldDescriptor.of("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30183d = FieldDescriptor.of("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f30184e = FieldDescriptor.of("defaultProcess");

        private ProcessDetailsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ProcessDetails processDetails, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30181b, processDetails.getProcessName());
            objectEncoderContext.add(f30182c, processDetails.getPid());
            objectEncoderContext.add(f30183d, processDetails.getImportance());
            objectEncoderContext.add(f30184e, processDetails.isDefaultProcess());
        }
    }

    private static final class SessionEventEncoder implements ObjectEncoder<SessionEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SessionEventEncoder f30185a = new SessionEventEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30186b = FieldDescriptor.of("eventType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30187c = FieldDescriptor.of("sessionData");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30188d = FieldDescriptor.of("applicationInfo");

        private SessionEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(SessionEvent sessionEvent, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30186b, sessionEvent.getEventType());
            objectEncoderContext.add(f30187c, sessionEvent.getSessionData());
            objectEncoderContext.add(f30188d, sessionEvent.getApplicationInfo());
        }
    }

    private static final class SessionInfoEncoder implements ObjectEncoder<SessionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final SessionInfoEncoder f30189a = new SessionInfoEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f30190b = FieldDescriptor.of(JsonStorageKeyNames.SESSION_ID_KEY);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f30191c = FieldDescriptor.of("firstSessionId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f30192d = FieldDescriptor.of("sessionIndex");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f30193e = FieldDescriptor.of("eventTimestampUs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f30194f = FieldDescriptor.of("dataCollectionStatus");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f30195g = FieldDescriptor.of("firebaseInstallationId");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f30196h = FieldDescriptor.of("firebaseAuthenticationToken");

        private SessionInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(SessionInfo sessionInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f30190b, sessionInfo.getSessionId());
            objectEncoderContext.add(f30191c, sessionInfo.getFirstSessionId());
            objectEncoderContext.add(f30192d, sessionInfo.getSessionIndex());
            objectEncoderContext.add(f30193e, sessionInfo.getEventTimestampUs());
            objectEncoderContext.add(f30194f, sessionInfo.getDataCollectionStatus());
            objectEncoderContext.add(f30195g, sessionInfo.getFirebaseInstallationId());
            objectEncoderContext.add(f30196h, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    private AutoSessionEventEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        encoderConfig.registerEncoder(SessionEvent.class, SessionEventEncoder.f30185a);
        encoderConfig.registerEncoder(SessionInfo.class, SessionInfoEncoder.f30189a);
        encoderConfig.registerEncoder(DataCollectionStatus.class, DataCollectionStatusEncoder.f30176a);
        encoderConfig.registerEncoder(ApplicationInfo.class, ApplicationInfoEncoder.f30169a);
        encoderConfig.registerEncoder(AndroidApplicationInfo.class, AndroidApplicationInfoEncoder.f30162a);
        encoderConfig.registerEncoder(ProcessDetails.class, ProcessDetailsEncoder.f30180a);
    }
}
