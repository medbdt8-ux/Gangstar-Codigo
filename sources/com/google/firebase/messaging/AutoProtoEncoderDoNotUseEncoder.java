package com.google.firebase.messaging;

import androidx.core.app.NotificationCompat;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f29840a = new AutoProtoEncoderDoNotUseEncoder();

    private static final class MessagingClientEventEncoder implements ObjectEncoder<MessagingClientEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final MessagingClientEventEncoder f29841a = new MessagingClientEventEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29842b = FieldDescriptor.builder("projectNumber").withProperty(AtProtobuf.builder().tag(1).build()).build();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f29843c = FieldDescriptor.builder("messageId").withProperty(AtProtobuf.builder().tag(2).build()).build();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f29844d = FieldDescriptor.builder("instanceId").withProperty(AtProtobuf.builder().tag(3).build()).build();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f29845e = FieldDescriptor.builder("messageType").withProperty(AtProtobuf.builder().tag(4).build()).build();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f29846f = FieldDescriptor.builder("sdkPlatform").withProperty(AtProtobuf.builder().tag(5).build()).build();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f29847g = FieldDescriptor.builder(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME).withProperty(AtProtobuf.builder().tag(6).build()).build();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f29848h = FieldDescriptor.builder("collapseKey").withProperty(AtProtobuf.builder().tag(7).build()).build();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f29849i = FieldDescriptor.builder(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).withProperty(AtProtobuf.builder().tag(8).build()).build();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f29850j = FieldDescriptor.builder("ttl").withProperty(AtProtobuf.builder().tag(9).build()).build();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f29851k = FieldDescriptor.builder("topic").withProperty(AtProtobuf.builder().tag(10).build()).build();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f29852l = FieldDescriptor.builder("bulkId").withProperty(AtProtobuf.builder().tag(11).build()).build();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f29853m = FieldDescriptor.builder(NotificationCompat.CATEGORY_EVENT).withProperty(AtProtobuf.builder().tag(12).build()).build();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final FieldDescriptor f29854n = FieldDescriptor.builder("analyticsLabel").withProperty(AtProtobuf.builder().tag(13).build()).build();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final FieldDescriptor f29855o = FieldDescriptor.builder("campaignId").withProperty(AtProtobuf.builder().tag(14).build()).build();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final FieldDescriptor f29856p = FieldDescriptor.builder("composerLabel").withProperty(AtProtobuf.builder().tag(15).build()).build();

        private MessagingClientEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(MessagingClientEvent messagingClientEvent, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29842b, messagingClientEvent.getProjectNumber());
            objectEncoderContext.add(f29843c, messagingClientEvent.getMessageId());
            objectEncoderContext.add(f29844d, messagingClientEvent.getInstanceId());
            objectEncoderContext.add(f29845e, messagingClientEvent.getMessageType());
            objectEncoderContext.add(f29846f, messagingClientEvent.getSdkPlatform());
            objectEncoderContext.add(f29847g, messagingClientEvent.getPackageName());
            objectEncoderContext.add(f29848h, messagingClientEvent.getCollapseKey());
            objectEncoderContext.add(f29849i, messagingClientEvent.getPriority());
            objectEncoderContext.add(f29850j, messagingClientEvent.getTtl());
            objectEncoderContext.add(f29851k, messagingClientEvent.getTopic());
            objectEncoderContext.add(f29852l, messagingClientEvent.getBulkId());
            objectEncoderContext.add(f29853m, messagingClientEvent.getEvent());
            objectEncoderContext.add(f29854n, messagingClientEvent.getAnalyticsLabel());
            objectEncoderContext.add(f29855o, messagingClientEvent.getCampaignId());
            objectEncoderContext.add(f29856p, messagingClientEvent.getComposerLabel());
        }
    }

    private static final class MessagingClientEventExtensionEncoder implements ObjectEncoder<MessagingClientEventExtension> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final MessagingClientEventExtensionEncoder f29857a = new MessagingClientEventExtensionEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29858b = FieldDescriptor.builder("messagingClientEvent").withProperty(AtProtobuf.builder().tag(1).build()).build();

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(MessagingClientEventExtension messagingClientEventExtension, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29858b, messagingClientEventExtension.getMessagingClientEventInternal());
        }
    }

    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ProtoEncoderDoNotUseEncoder f29859a = new ProtoEncoderDoNotUseEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f29860b = FieldDescriptor.of("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f29860b, protoEncoderDoNotUse.getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        encoderConfig.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.f29859a);
        encoderConfig.registerEncoder(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.f29857a);
        encoderConfig.registerEncoder(MessagingClientEvent.class, MessagingClientEventEncoder.f29841a);
    }
}
