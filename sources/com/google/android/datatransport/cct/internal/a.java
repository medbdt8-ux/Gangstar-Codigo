package com.google.android.datatransport.cct.internal;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f20593a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.a$a, reason: collision with other inner class name */
    private static final class C0292a implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0292a f20594a = new C0292a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20595b = FieldDescriptor.of("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20596c = FieldDescriptor.of("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f20597d = FieldDescriptor.of("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f20598e = FieldDescriptor.of("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f20599f = FieldDescriptor.of(AppLovinEventTypes.USER_VIEWED_PRODUCT);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f20600g = FieldDescriptor.of("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f20601h = FieldDescriptor.of("manufacturer");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f20602i = FieldDescriptor.of("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f20603j = FieldDescriptor.of("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f20604k = FieldDescriptor.of("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f20605l = FieldDescriptor.of("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f20606m = FieldDescriptor.of("applicationBuild");

        private C0292a() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(AndroidClientInfo androidClientInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20595b, androidClientInfo.getSdkVersion());
            objectEncoderContext.add(f20596c, androidClientInfo.getModel());
            objectEncoderContext.add(f20597d, androidClientInfo.getHardware());
            objectEncoderContext.add(f20598e, androidClientInfo.getDevice());
            objectEncoderContext.add(f20599f, androidClientInfo.getProduct());
            objectEncoderContext.add(f20600g, androidClientInfo.getOsBuild());
            objectEncoderContext.add(f20601h, androidClientInfo.getManufacturer());
            objectEncoderContext.add(f20602i, androidClientInfo.getFingerprint());
            objectEncoderContext.add(f20603j, androidClientInfo.getLocale());
            objectEncoderContext.add(f20604k, androidClientInfo.getCountry());
            objectEncoderContext.add(f20605l, androidClientInfo.getMccMnc());
            objectEncoderContext.add(f20606m, androidClientInfo.getApplicationBuild());
        }
    }

    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f20607a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20608b = FieldDescriptor.of("logRequest");

        private b() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(BatchedLogRequest batchedLogRequest, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20608b, batchedLogRequest.getLogRequests());
        }
    }

    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f20609a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20610b = FieldDescriptor.of("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20611c = FieldDescriptor.of("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ClientInfo clientInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20610b, clientInfo.getClientType());
            objectEncoderContext.add(f20611c, clientInfo.getAndroidClientInfo());
        }
    }

    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f20612a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20613b = FieldDescriptor.of("privacyContext");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20614c = FieldDescriptor.of("productIdOrigin");

        private d() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ComplianceData complianceData, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20613b, complianceData.getPrivacyContext());
            objectEncoderContext.add(f20614c, complianceData.getProductIdOrigin());
        }
    }

    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f20615a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20616b = FieldDescriptor.of("clearBlob");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20617c = FieldDescriptor.of("encryptedBlob");

        private e() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ExperimentIds experimentIds, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20616b, experimentIds.getClearBlob());
            objectEncoderContext.add(f20617c, experimentIds.getEncryptedBlob());
        }
    }

    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f20618a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20619b = FieldDescriptor.of("originAssociatedProductId");

        private f() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ExternalPRequestContext externalPRequestContext, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20619b, externalPRequestContext.getOriginAssociatedProductId());
        }
    }

    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f20620a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20621b = FieldDescriptor.of("prequest");

        private g() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ExternalPrivacyContext externalPrivacyContext, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20621b, externalPrivacyContext.getPrequest());
        }
    }

    private static final class h implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f20622a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20623b = FieldDescriptor.of("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20624c = FieldDescriptor.of("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f20625d = FieldDescriptor.of("complianceData");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f20626e = FieldDescriptor.of("eventUptimeMs");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f20627f = FieldDescriptor.of("sourceExtension");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f20628g = FieldDescriptor.of("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f20629h = FieldDescriptor.of("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f20630i = FieldDescriptor.of("networkConnectionInfo");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f20631j = FieldDescriptor.of("experimentIds");

        private h() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(LogEvent logEvent, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20623b, logEvent.getEventTimeMs());
            objectEncoderContext.add(f20624c, logEvent.getEventCode());
            objectEncoderContext.add(f20625d, logEvent.getComplianceData());
            objectEncoderContext.add(f20626e, logEvent.getEventUptimeMs());
            objectEncoderContext.add(f20627f, logEvent.getSourceExtension());
            objectEncoderContext.add(f20628g, logEvent.getSourceExtensionJsonProto3());
            objectEncoderContext.add(f20629h, logEvent.getTimezoneOffsetSeconds());
            objectEncoderContext.add(f20630i, logEvent.getNetworkConnectionInfo());
            objectEncoderContext.add(f20631j, logEvent.getExperimentIds());
        }
    }

    private static final class i implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f20632a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20633b = FieldDescriptor.of("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20634c = FieldDescriptor.of("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f20635d = FieldDescriptor.of("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f20636e = FieldDescriptor.of("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f20637f = FieldDescriptor.of("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f20638g = FieldDescriptor.of("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f20639h = FieldDescriptor.of("qosTier");

        private i() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(LogRequest logRequest, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20633b, logRequest.getRequestTimeMs());
            objectEncoderContext.add(f20634c, logRequest.getRequestUptimeMs());
            objectEncoderContext.add(f20635d, logRequest.getClientInfo());
            objectEncoderContext.add(f20636e, logRequest.getLogSource());
            objectEncoderContext.add(f20637f, logRequest.getLogSourceName());
            objectEncoderContext.add(f20638g, logRequest.getLogEvents());
            objectEncoderContext.add(f20639h, logRequest.getQosTier());
        }
    }

    private static final class j implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f20640a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20641b = FieldDescriptor.of("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20642c = FieldDescriptor.of("mobileSubtype");

        private j() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(NetworkConnectionInfo networkConnectionInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20641b, networkConnectionInfo.getNetworkType());
            objectEncoderContext.add(f20642c, networkConnectionInfo.getMobileSubtype());
        }
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        b bVar = b.f20607a;
        encoderConfig.registerEncoder(BatchedLogRequest.class, bVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.c.class, bVar);
        i iVar = i.f20632a;
        encoderConfig.registerEncoder(LogRequest.class, iVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.j.class, iVar);
        c cVar = c.f20609a;
        encoderConfig.registerEncoder(ClientInfo.class, cVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.d.class, cVar);
        C0292a c0292a = C0292a.f20594a;
        encoderConfig.registerEncoder(AndroidClientInfo.class, c0292a);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.b.class, c0292a);
        h hVar = h.f20622a;
        encoderConfig.registerEncoder(LogEvent.class, hVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.i.class, hVar);
        d dVar = d.f20612a;
        encoderConfig.registerEncoder(ComplianceData.class, dVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.e.class, dVar);
        g gVar = g.f20620a;
        encoderConfig.registerEncoder(ExternalPrivacyContext.class, gVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.h.class, gVar);
        f fVar = f.f20618a;
        encoderConfig.registerEncoder(ExternalPRequestContext.class, fVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.g.class, fVar);
        j jVar = j.f20640a;
        encoderConfig.registerEncoder(NetworkConnectionInfo.class, jVar);
        encoderConfig.registerEncoder(l.class, jVar);
        e eVar = e.f20615a;
        encoderConfig.registerEncoder(ExperimentIds.class, eVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.f.class, eVar);
    }
}
