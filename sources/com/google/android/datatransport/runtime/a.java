package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f20748a = new a();

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.a$a, reason: collision with other inner class name */
    private static final class C0294a implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0294a f20749a = new C0294a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20750b = FieldDescriptor.builder("window").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20751c = FieldDescriptor.builder("logSourceMetrics").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f20752d = FieldDescriptor.builder("globalMetrics").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f20753e = FieldDescriptor.builder("appNamespace").withProperty(AtProtobuf.builder().tag(4).build()).build();

        private C0294a() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ClientMetrics clientMetrics, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20750b, clientMetrics.getWindowInternal());
            objectEncoderContext.add(f20751c, clientMetrics.getLogSourceMetricsList());
            objectEncoderContext.add(f20752d, clientMetrics.getGlobalMetricsInternal());
            objectEncoderContext.add(f20753e, clientMetrics.getAppNamespace());
        }
    }

    private static final class b implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f20754a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20755b = FieldDescriptor.builder("storageMetrics").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private b() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(GlobalMetrics globalMetrics, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20755b, globalMetrics.getStorageMetricsInternal());
        }
    }

    private static final class c implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f20756a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20757b = FieldDescriptor.builder("eventsDroppedCount").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20758c = FieldDescriptor.builder("reason").withProperty(AtProtobuf.builder().tag(3).build()).build();

        private c() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(LogEventDropped logEventDropped, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20757b, logEventDropped.getEventsDroppedCount());
            objectEncoderContext.add(f20758c, logEventDropped.getReason());
        }
    }

    private static final class d implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f20759a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20760b = FieldDescriptor.builder("logSource").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20761c = FieldDescriptor.builder("logEventDropped").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private d() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(LogSourceMetrics logSourceMetrics, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20760b, logSourceMetrics.getLogSource());
            objectEncoderContext.add(f20761c, logSourceMetrics.getLogEventDroppedList());
        }
    }

    private static final class e implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f20762a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20763b = FieldDescriptor.of("clientMetrics");

        private e() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20763b, protoEncoderDoNotUse.getClientMetrics());
        }
    }

    private static final class f implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f20764a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20765b = FieldDescriptor.builder("currentCacheSizeBytes").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20766c = FieldDescriptor.builder("maxCacheSizeBytes").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private f() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(StorageMetrics storageMetrics, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20765b, storageMetrics.getCurrentCacheSizeBytes());
            objectEncoderContext.add(f20766c, storageMetrics.getMaxCacheSizeBytes());
        }
    }

    private static final class g implements ObjectEncoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f20767a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f20768b = FieldDescriptor.builder("startMs").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f20769c = FieldDescriptor.builder("endMs").withProperty(AtProtobuf.builder().tag(2).build()).build();

        private g() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(TimeWindow timeWindow, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f20768b, timeWindow.getStartMs());
            objectEncoderContext.add(f20769c, timeWindow.getEndMs());
        }
    }

    private a() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        encoderConfig.registerEncoder(ProtoEncoderDoNotUse.class, e.f20762a);
        encoderConfig.registerEncoder(ClientMetrics.class, C0294a.f20749a);
        encoderConfig.registerEncoder(TimeWindow.class, g.f20767a);
        encoderConfig.registerEncoder(LogSourceMetrics.class, d.f20759a);
        encoderConfig.registerEncoder(LogEventDropped.class, c.f20756a);
        encoderConfig.registerEncoder(GlobalMetrics.class, b.f20754a);
        encoderConfig.registerEncoder(StorageMetrics.class, f.f20764a);
    }
}
