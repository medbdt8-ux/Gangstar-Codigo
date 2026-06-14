package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoRolloutAssignmentEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f28962a = new AutoRolloutAssignmentEncoder();

    private static final class RolloutAssignmentEncoder implements ObjectEncoder<RolloutAssignment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final RolloutAssignmentEncoder f28963a = new RolloutAssignmentEncoder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f28964b = FieldDescriptor.of("rolloutId");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f28965c = FieldDescriptor.of("parameterKey");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f28966d = FieldDescriptor.of("parameterValue");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f28967e = FieldDescriptor.of("variantId");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f28968f = FieldDescriptor.of("templateVersion");

        private RolloutAssignmentEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public void encode(RolloutAssignment rolloutAssignment, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f28964b, rolloutAssignment.getRolloutId());
            objectEncoderContext.add(f28965c, rolloutAssignment.getParameterKey());
            objectEncoderContext.add(f28966d, rolloutAssignment.getParameterValue());
            objectEncoderContext.add(f28967e, rolloutAssignment.getVariantId());
            objectEncoderContext.add(f28968f, rolloutAssignment.getTemplateVersion());
        }
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        RolloutAssignmentEncoder rolloutAssignmentEncoder = RolloutAssignmentEncoder.f28963a;
        encoderConfig.registerEncoder(RolloutAssignment.class, rolloutAssignmentEncoder);
        encoderConfig.registerEncoder(AutoValue_RolloutAssignment.class, rolloutAssignmentEncoder);
    }
}
