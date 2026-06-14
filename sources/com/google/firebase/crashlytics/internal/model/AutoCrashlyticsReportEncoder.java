package com.google.firebase.crashlytics.internal.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.ironsource.C3411b4;
import com.ironsource.N6;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.b;
import com.singular.sdk.internal.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoCrashlyticsReportEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f29030a = new AutoCrashlyticsReportEncoder();

    private static final class CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder implements ObjectEncoder<CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder f29031a = new CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29032b = FieldDescriptor.of("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29033c = FieldDescriptor.of("libraryName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29034d = FieldDescriptor.of("buildId");

        private CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch buildIdMappingForArch, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29032b, buildIdMappingForArch.getArch());
            objectEncoderContext.add(f29033c, buildIdMappingForArch.getLibraryName());
            objectEncoderContext.add(f29034d, buildIdMappingForArch.getBuildId());
        }
    }

    private static final class CrashlyticsReportApplicationExitInfoEncoder implements ObjectEncoder<CrashlyticsReport.ApplicationExitInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportApplicationExitInfoEncoder f29035a = new CrashlyticsReportApplicationExitInfoEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29036b = FieldDescriptor.of("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29037c = FieldDescriptor.of("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29038d = FieldDescriptor.of("reasonCode");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29039e = FieldDescriptor.of("importance");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29040f = FieldDescriptor.of("pss");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29041g = FieldDescriptor.of("rss");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29042h = FieldDescriptor.of("timestamp");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f29043i = FieldDescriptor.of("traceFile");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f29044j = FieldDescriptor.of("buildIdMappingForArch");

        private CrashlyticsReportApplicationExitInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.ApplicationExitInfo applicationExitInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29036b, applicationExitInfo.getPid());
            objectEncoderContext.add(f29037c, applicationExitInfo.getProcessName());
            objectEncoderContext.add(f29038d, applicationExitInfo.getReasonCode());
            objectEncoderContext.add(f29039e, applicationExitInfo.getImportance());
            objectEncoderContext.add(f29040f, applicationExitInfo.getPss());
            objectEncoderContext.add(f29041g, applicationExitInfo.getRss());
            objectEncoderContext.add(f29042h, applicationExitInfo.getTimestamp());
            objectEncoderContext.add(f29043i, applicationExitInfo.getTraceFile());
            objectEncoderContext.add(f29044j, applicationExitInfo.getBuildIdMappingForArch());
        }
    }

    private static final class CrashlyticsReportCustomAttributeEncoder implements ObjectEncoder<CrashlyticsReport.CustomAttribute> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportCustomAttributeEncoder f29045a = new CrashlyticsReportCustomAttributeEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29046b = FieldDescriptor.of("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29047c = FieldDescriptor.of("value");

        private CrashlyticsReportCustomAttributeEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.CustomAttribute customAttribute, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29046b, customAttribute.getKey());
            objectEncoderContext.add(f29047c, customAttribute.getValue());
        }
    }

    private static final class CrashlyticsReportEncoder implements ObjectEncoder<CrashlyticsReport> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportEncoder f29048a = new CrashlyticsReportEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29049b = FieldDescriptor.of("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29050c = FieldDescriptor.of("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29051d = FieldDescriptor.of(N6.H);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29052e = FieldDescriptor.of("installationUuid");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29053f = FieldDescriptor.of("firebaseInstallationId");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29054g = FieldDescriptor.of("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29055h = FieldDescriptor.of("appQualitySessionId");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f29056i = FieldDescriptor.of("buildVersion");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f29057j = FieldDescriptor.of("displayVersion");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f29058k = FieldDescriptor.of("session");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f29059l = FieldDescriptor.of("ndkPayload");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f29060m = FieldDescriptor.of("appExitInfo");

        private CrashlyticsReportEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport crashlyticsReport, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29049b, crashlyticsReport.getSdkVersion());
            objectEncoderContext.add(f29050c, crashlyticsReport.getGmpAppId());
            objectEncoderContext.add(f29051d, crashlyticsReport.getPlatform());
            objectEncoderContext.add(f29052e, crashlyticsReport.getInstallationUuid());
            objectEncoderContext.add(f29053f, crashlyticsReport.getFirebaseInstallationId());
            objectEncoderContext.add(f29054g, crashlyticsReport.getFirebaseAuthenticationToken());
            objectEncoderContext.add(f29055h, crashlyticsReport.getAppQualitySessionId());
            objectEncoderContext.add(f29056i, crashlyticsReport.getBuildVersion());
            objectEncoderContext.add(f29057j, crashlyticsReport.getDisplayVersion());
            objectEncoderContext.add(f29058k, crashlyticsReport.getSession());
            objectEncoderContext.add(f29059l, crashlyticsReport.getNdkPayload());
            objectEncoderContext.add(f29060m, crashlyticsReport.getAppExitInfo());
        }
    }

    private static final class CrashlyticsReportFilesPayloadEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportFilesPayloadEncoder f29061a = new CrashlyticsReportFilesPayloadEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29062b = FieldDescriptor.of("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29063c = FieldDescriptor.of("orgId");

        private CrashlyticsReportFilesPayloadEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.FilesPayload filesPayload, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29062b, filesPayload.getFiles());
            objectEncoderContext.add(f29063c, filesPayload.getOrgId());
        }
    }

    private static final class CrashlyticsReportFilesPayloadFileEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload.File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportFilesPayloadFileEncoder f29064a = new CrashlyticsReportFilesPayloadFileEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29065b = FieldDescriptor.of("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29066c = FieldDescriptor.of("contents");

        private CrashlyticsReportFilesPayloadFileEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.FilesPayload.File file, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29065b, file.getFilename());
            objectEncoderContext.add(f29066c, file.getContents());
        }
    }

    private static final class CrashlyticsReportSessionApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionApplicationEncoder f29067a = new CrashlyticsReportSessionApplicationEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29068b = FieldDescriptor.of("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29069c = FieldDescriptor.of("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29070d = FieldDescriptor.of("displayVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29071e = FieldDescriptor.of("organization");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29072f = FieldDescriptor.of("installationUuid");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29073g = FieldDescriptor.of("developmentPlatform");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29074h = FieldDescriptor.of("developmentPlatformVersion");

        private CrashlyticsReportSessionApplicationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Application application, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29068b, application.getIdentifier());
            objectEncoderContext.add(f29069c, application.getVersion());
            objectEncoderContext.add(f29070d, application.getDisplayVersion());
            objectEncoderContext.add(f29071e, application.getOrganization());
            objectEncoderContext.add(f29072f, application.getInstallationUuid());
            objectEncoderContext.add(f29073g, application.getDevelopmentPlatform());
            objectEncoderContext.add(f29074h, application.getDevelopmentPlatformVersion());
        }
    }

    private static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application.Organization> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionApplicationOrganizationEncoder f29075a = new CrashlyticsReportSessionApplicationOrganizationEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29076b = FieldDescriptor.of("clsId");

        private CrashlyticsReportSessionApplicationOrganizationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Application.Organization organization, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29076b, organization.getClsId());
        }
    }

    private static final class CrashlyticsReportSessionDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Device> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionDeviceEncoder f29077a = new CrashlyticsReportSessionDeviceEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29078b = FieldDescriptor.of("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29079c = FieldDescriptor.of("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29080d = FieldDescriptor.of("cores");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29081e = FieldDescriptor.of("ram");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29082f = FieldDescriptor.of("diskSpace");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29083g = FieldDescriptor.of("simulator");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29084h = FieldDescriptor.of("state");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f29085i = FieldDescriptor.of("manufacturer");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f29086j = FieldDescriptor.of("modelClass");

        private CrashlyticsReportSessionDeviceEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Device device, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29078b, device.getArch());
            objectEncoderContext.add(f29079c, device.getModel());
            objectEncoderContext.add(f29080d, device.getCores());
            objectEncoderContext.add(f29081e, device.getRam());
            objectEncoderContext.add(f29082f, device.getDiskSpace());
            objectEncoderContext.add(f29083g, device.isSimulator());
            objectEncoderContext.add(f29084h, device.getState());
            objectEncoderContext.add(f29085i, device.getManufacturer());
            objectEncoderContext.add(f29086j, device.getModelClass());
        }
    }

    private static final class CrashlyticsReportSessionEncoder implements ObjectEncoder<CrashlyticsReport.Session> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEncoder f29087a = new CrashlyticsReportSessionEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29088b = FieldDescriptor.of("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29089c = FieldDescriptor.of("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29090d = FieldDescriptor.of("appQualitySessionId");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29091e = FieldDescriptor.of("startedAt");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29092f = FieldDescriptor.of("endedAt");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29093g = FieldDescriptor.of("crashed");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29094h = FieldDescriptor.of(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f29095i = FieldDescriptor.of("user");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f29096j = FieldDescriptor.of(N6.F);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f29097k = FieldDescriptor.of("device");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f29098l = FieldDescriptor.of("events");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f29099m = FieldDescriptor.of("generatorType");

        private CrashlyticsReportSessionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session session, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29088b, session.getGenerator());
            objectEncoderContext.add(f29089c, session.getIdentifierUtf8Bytes());
            objectEncoderContext.add(f29090d, session.getAppQualitySessionId());
            objectEncoderContext.add(f29091e, session.getStartedAt());
            objectEncoderContext.add(f29092f, session.getEndedAt());
            objectEncoderContext.add(f29093g, session.isCrashed());
            objectEncoderContext.add(f29094h, session.getApp());
            objectEncoderContext.add(f29095i, session.getUser());
            objectEncoderContext.add(f29096j, session.getOs());
            objectEncoderContext.add(f29097k, session.getDevice());
            objectEncoderContext.add(f29098l, session.getEvents());
            objectEncoderContext.add(f29099m, session.getGeneratorType());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationEncoder f29100a = new CrashlyticsReportSessionEventApplicationEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29101b = FieldDescriptor.of("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29102c = FieldDescriptor.of("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29103d = FieldDescriptor.of("internalKeys");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29104e = FieldDescriptor.of(TJAdUnitConstants.String.BACKGROUND);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29105f = FieldDescriptor.of("currentProcessDetails");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29106g = FieldDescriptor.of("appProcessDetails");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29107h = FieldDescriptor.of("uiOrientation");

        private CrashlyticsReportSessionEventApplicationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application application, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29101b, application.getExecution());
            objectEncoderContext.add(f29102c, application.getCustomAttributes());
            objectEncoderContext.add(f29103d, application.getInternalKeys());
            objectEncoderContext.add(f29104e, application.getBackground());
            objectEncoderContext.add(f29105f, application.getCurrentProcessDetails());
            objectEncoderContext.add(f29106g, application.getAppProcessDetails());
            objectEncoderContext.add(f29107h, application.getUiOrientation());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder f29108a = new CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29109b = FieldDescriptor.of("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29110c = FieldDescriptor.of(TJAdUnitConstants.String.SIZE);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29111d = FieldDescriptor.of("name");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29112e = FieldDescriptor.of("uuid");

        private CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29109b, binaryImage.getBaseAddress());
            objectEncoderContext.add(f29110c, binaryImage.getSize());
            objectEncoderContext.add(f29111d, binaryImage.getName());
            objectEncoderContext.add(f29112e, binaryImage.getUuidUtf8Bytes());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder f29113a = new CrashlyticsReportSessionEventApplicationExecutionEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29114b = FieldDescriptor.of("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29115c = FieldDescriptor.of("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29116d = FieldDescriptor.of("appExitInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29117e = FieldDescriptor.of("signal");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29118f = FieldDescriptor.of("binaries");

        private CrashlyticsReportSessionEventApplicationExecutionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution execution, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29114b, execution.getThreads());
            objectEncoderContext.add(f29115c, execution.getException());
            objectEncoderContext.add(f29116d, execution.getAppExitInfo());
            objectEncoderContext.add(f29117e, execution.getSignal());
            objectEncoderContext.add(f29118f, execution.getBinaries());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder f29119a = new CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29120b = FieldDescriptor.of("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29121c = FieldDescriptor.of("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29122d = FieldDescriptor.of(b.JSON_KEY_FRAME_ADS);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29123e = FieldDescriptor.of("causedBy");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29124f = FieldDescriptor.of("overflowCount");

        private CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29120b, exception.getType());
            objectEncoderContext.add(f29121c, exception.getReason());
            objectEncoderContext.add(f29122d, exception.getFrames());
            objectEncoderContext.add(f29123e, exception.getCausedBy());
            objectEncoderContext.add(f29124f, exception.getOverflowCount());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Signal> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder f29125a = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29126b = FieldDescriptor.of("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29127c = FieldDescriptor.of("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29128d = FieldDescriptor.of(IntegrityManager.INTEGRITY_TYPE_ADDRESS);

        private CrashlyticsReportSessionEventApplicationExecutionSignalEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29126b, signal.getName());
            objectEncoderContext.add(f29127c, signal.getCode());
            objectEncoderContext.add(f29128d, signal.getAddress());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder f29129a = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29130b = FieldDescriptor.of("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29131c = FieldDescriptor.of("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29132d = FieldDescriptor.of(b.JSON_KEY_FRAME_ADS);

        private CrashlyticsReportSessionEventApplicationExecutionThreadEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29130b, thread.getName());
            objectEncoderContext.add(f29131c, thread.getImportance());
            objectEncoderContext.add(f29132d, thread.getFrames());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder f29133a = new CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29134b = FieldDescriptor.of(Constants.REVENUE_PRODUCT_CATEGORY_KEY);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29135c = FieldDescriptor.of("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29136d = FieldDescriptor.of("file");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29137e = FieldDescriptor.of(TypedValues.CycleType.S_WAVE_OFFSET);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29138f = FieldDescriptor.of("importance");

        private CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29134b, frame.getPc());
            objectEncoderContext.add(f29135c, frame.getSymbol());
            objectEncoderContext.add(f29136d, frame.getFile());
            objectEncoderContext.add(f29137e, frame.getOffset());
            objectEncoderContext.add(f29138f, frame.getImportance());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationProcessDetailsEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.ProcessDetails> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventApplicationProcessDetailsEncoder f29139a = new CrashlyticsReportSessionEventApplicationProcessDetailsEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29140b = FieldDescriptor.of("processName");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29141c = FieldDescriptor.of("pid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29142d = FieldDescriptor.of("importance");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29143e = FieldDescriptor.of("defaultProcess");

        private CrashlyticsReportSessionEventApplicationProcessDetailsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29140b, processDetails.getProcessName());
            objectEncoderContext.add(f29141c, processDetails.getPid());
            objectEncoderContext.add(f29142d, processDetails.getImportance());
            objectEncoderContext.add(f29143e, processDetails.isDefaultProcess());
        }
    }

    private static final class CrashlyticsReportSessionEventDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Device> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventDeviceEncoder f29144a = new CrashlyticsReportSessionEventDeviceEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29145b = FieldDescriptor.of(C3411b4.j.Y);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29146c = FieldDescriptor.of("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29147d = FieldDescriptor.of("proximityOn");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29148e = FieldDescriptor.of("orientation");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29149f = FieldDescriptor.of("ramUsed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29150g = FieldDescriptor.of("diskUsed");

        private CrashlyticsReportSessionEventDeviceEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Device device, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29145b, device.getBatteryLevel());
            objectEncoderContext.add(f29146c, device.getBatteryVelocity());
            objectEncoderContext.add(f29147d, device.isProximityOn());
            objectEncoderContext.add(f29148e, device.getOrientation());
            objectEncoderContext.add(f29149f, device.getRamUsed());
            objectEncoderContext.add(f29150g, device.getDiskUsed());
        }
    }

    private static final class CrashlyticsReportSessionEventEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventEncoder f29151a = new CrashlyticsReportSessionEventEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29152b = FieldDescriptor.of("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29153c = FieldDescriptor.of("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29154d = FieldDescriptor.of(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29155e = FieldDescriptor.of("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29156f = FieldDescriptor.of("log");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29157g = FieldDescriptor.of("rollouts");

        private CrashlyticsReportSessionEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event event, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29152b, event.getTimestamp());
            objectEncoderContext.add(f29153c, event.getType());
            objectEncoderContext.add(f29154d, event.getApp());
            objectEncoderContext.add(f29155e, event.getDevice());
            objectEncoderContext.add(f29156f, event.getLog());
            objectEncoderContext.add(f29157g, event.getRollouts());
        }
    }

    private static final class CrashlyticsReportSessionEventLogEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Log> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventLogEncoder f29158a = new CrashlyticsReportSessionEventLogEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29159b = FieldDescriptor.of("content");

        private CrashlyticsReportSessionEventLogEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.Log log, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29159b, log.getContent());
        }
    }

    private static final class CrashlyticsReportSessionEventRolloutAssignmentEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutAssignment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventRolloutAssignmentEncoder f29160a = new CrashlyticsReportSessionEventRolloutAssignmentEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29161b = FieldDescriptor.of("rolloutVariant");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29162c = FieldDescriptor.of("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29163d = FieldDescriptor.of("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29164e = FieldDescriptor.of("templateVersion");

        private CrashlyticsReportSessionEventRolloutAssignmentEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment rolloutAssignment, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29161b, rolloutAssignment.getRolloutVariant());
            objectEncoderContext.add(f29162c, rolloutAssignment.getParameterKey());
            objectEncoderContext.add(f29163d, rolloutAssignment.getParameterValue());
            objectEncoderContext.add(f29164e, rolloutAssignment.getTemplateVersion());
        }
    }

    private static final class CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder f29165a = new CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29166b = FieldDescriptor.of("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29167c = FieldDescriptor.of("variantId");

        private CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29166b, rolloutVariant.getRolloutId());
            objectEncoderContext.add(f29167c, rolloutVariant.getVariantId());
        }
    }

    private static final class CrashlyticsReportSessionEventRolloutsStateEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutsState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionEventRolloutsStateEncoder f29168a = new CrashlyticsReportSessionEventRolloutsStateEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29169b = FieldDescriptor.of("assignments");

        private CrashlyticsReportSessionEventRolloutsStateEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.Event.RolloutsState rolloutsState, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29169b, rolloutsState.getRolloutAssignments());
        }
    }

    private static final class CrashlyticsReportSessionOperatingSystemEncoder implements ObjectEncoder<CrashlyticsReport.Session.OperatingSystem> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionOperatingSystemEncoder f29170a = new CrashlyticsReportSessionOperatingSystemEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29171b = FieldDescriptor.of(N6.H);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29172c = FieldDescriptor.of("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29173d = FieldDescriptor.of("buildVersion");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29174e = FieldDescriptor.of("jailbroken");

        private CrashlyticsReportSessionOperatingSystemEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.OperatingSystem operatingSystem, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29171b, operatingSystem.getPlatform());
            objectEncoderContext.add(f29172c, operatingSystem.getVersion());
            objectEncoderContext.add(f29173d, operatingSystem.getBuildVersion());
            objectEncoderContext.add(f29174e, operatingSystem.isJailbroken());
        }
    }

    private static final class CrashlyticsReportSessionUserEncoder implements ObjectEncoder<CrashlyticsReport.Session.User> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final CrashlyticsReportSessionUserEncoder f29175a = new CrashlyticsReportSessionUserEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29176b = FieldDescriptor.of("identifier");

        private CrashlyticsReportSessionUserEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(CrashlyticsReport.Session.User user, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29176b, user.getIdentifier());
        }
    }

    private AutoCrashlyticsReportEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        CrashlyticsReportEncoder crashlyticsReportEncoder = CrashlyticsReportEncoder.f29048a;
        encoderConfig.registerEncoder(CrashlyticsReport.class, crashlyticsReportEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport.class, crashlyticsReportEncoder);
        CrashlyticsReportSessionEncoder crashlyticsReportSessionEncoder = CrashlyticsReportSessionEncoder.f29087a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.class, crashlyticsReportSessionEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session.class, crashlyticsReportSessionEncoder);
        CrashlyticsReportSessionApplicationEncoder crashlyticsReportSessionApplicationEncoder = CrashlyticsReportSessionApplicationEncoder.f29067a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Application.class, crashlyticsReportSessionApplicationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Application.class, crashlyticsReportSessionApplicationEncoder);
        CrashlyticsReportSessionApplicationOrganizationEncoder crashlyticsReportSessionApplicationOrganizationEncoder = CrashlyticsReportSessionApplicationOrganizationEncoder.f29075a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Application.Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Application_Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        CrashlyticsReportSessionUserEncoder crashlyticsReportSessionUserEncoder = CrashlyticsReportSessionUserEncoder.f29175a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.User.class, crashlyticsReportSessionUserEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_User.class, crashlyticsReportSessionUserEncoder);
        CrashlyticsReportSessionOperatingSystemEncoder crashlyticsReportSessionOperatingSystemEncoder = CrashlyticsReportSessionOperatingSystemEncoder.f29170a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        CrashlyticsReportSessionDeviceEncoder crashlyticsReportSessionDeviceEncoder = CrashlyticsReportSessionDeviceEncoder.f29077a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Device.class, crashlyticsReportSessionDeviceEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Device.class, crashlyticsReportSessionDeviceEncoder);
        CrashlyticsReportSessionEventEncoder crashlyticsReportSessionEventEncoder = CrashlyticsReportSessionEventEncoder.f29151a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.class, crashlyticsReportSessionEventEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event.class, crashlyticsReportSessionEventEncoder);
        CrashlyticsReportSessionEventApplicationEncoder crashlyticsReportSessionEventApplicationEncoder = CrashlyticsReportSessionEventApplicationEncoder.f29100a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.class, crashlyticsReportSessionEventApplicationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application.class, crashlyticsReportSessionEventApplicationEncoder);
        CrashlyticsReportSessionEventApplicationExecutionEncoder crashlyticsReportSessionEventApplicationExecutionEncoder = CrashlyticsReportSessionEventApplicationExecutionEncoder.f29113a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadEncoder crashlyticsReportSessionEventApplicationExecutionThreadEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.f29129a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder.f29133a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.class, crashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder);
        CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder crashlyticsReportSessionEventApplicationExecutionExceptionEncoder = CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder.f29119a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.class, crashlyticsReportSessionEventApplicationExecutionExceptionEncoder);
        CrashlyticsReportApplicationExitInfoEncoder crashlyticsReportApplicationExitInfoEncoder = CrashlyticsReportApplicationExitInfoEncoder.f29035a;
        encoderConfig.registerEncoder(CrashlyticsReport.ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder = CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder.f29031a;
        encoderConfig.registerEncoder(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        CrashlyticsReportSessionEventApplicationExecutionSignalEncoder crashlyticsReportSessionEventApplicationExecutionSignalEncoder = CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.f29125a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder = CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder.f29108a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.class, crashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder);
        CrashlyticsReportCustomAttributeEncoder crashlyticsReportCustomAttributeEncoder = CrashlyticsReportCustomAttributeEncoder.f29045a;
        encoderConfig.registerEncoder(CrashlyticsReport.CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        CrashlyticsReportSessionEventApplicationProcessDetailsEncoder crashlyticsReportSessionEventApplicationProcessDetailsEncoder = CrashlyticsReportSessionEventApplicationProcessDetailsEncoder.f29139a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        CrashlyticsReportSessionEventDeviceEncoder crashlyticsReportSessionEventDeviceEncoder = CrashlyticsReportSessionEventDeviceEncoder.f29144a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Device.class, crashlyticsReportSessionEventDeviceEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Device.class, crashlyticsReportSessionEventDeviceEncoder);
        CrashlyticsReportSessionEventLogEncoder crashlyticsReportSessionEventLogEncoder = CrashlyticsReportSessionEventLogEncoder.f29158a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Log.class, crashlyticsReportSessionEventLogEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Log.class, crashlyticsReportSessionEventLogEncoder);
        CrashlyticsReportSessionEventRolloutsStateEncoder crashlyticsReportSessionEventRolloutsStateEncoder = CrashlyticsReportSessionEventRolloutsStateEncoder.f29168a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentEncoder crashlyticsReportSessionEventRolloutAssignmentEncoder = CrashlyticsReportSessionEventRolloutAssignmentEncoder.f29160a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder = CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder.f29165a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.class, crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant.class, crashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder);
        CrashlyticsReportFilesPayloadEncoder crashlyticsReportFilesPayloadEncoder = CrashlyticsReportFilesPayloadEncoder.f29061a;
        encoderConfig.registerEncoder(CrashlyticsReport.FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        CrashlyticsReportFilesPayloadFileEncoder crashlyticsReportFilesPayloadFileEncoder = CrashlyticsReportFilesPayloadFileEncoder.f29064a;
        encoderConfig.registerEncoder(CrashlyticsReport.FilesPayload.File.class, crashlyticsReportFilesPayloadFileEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload_File.class, crashlyticsReportFilesPayloadFileEncoder);
    }
}
