package app.cash.zipline.internal.bridge;

import com.facebook.login.LoginLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KSerializer f4863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4864b;

    public z(@NotNull KSerializer successSerializer) {
        Intrinsics.checkNotNullParameter(successSerializer, "successSerializer");
        this.f4863a = successSerializer;
        this.f4864b = SerialDescriptorsKt.buildClassSerialDescriptor("Result", new SerialDescriptor[0], new oc.l() { // from class: app.cash.zipline.internal.bridge.y
            @Override // oc.l
            public final Object invoke(Object obj) {
                return z.b(this.f4862a, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(z zVar, ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "cancelCallback", CallsKt.getCancelCallbackSerializer().getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, LoginLogger.EVENT_EXTRAS_FAILURE, ThrowableSerializer.f4778a.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "success", zVar.f4863a.getDescriptor(), null, false, 12, null);
        return kotlin.m.f77947a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4864b;
    }

    @NotNull
    public final KSerializer getSuccessSerializer$zipline_release() {
        return this.f4863a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public x deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        Result resultM8230boximpl = null;
        CancelCallback cancelCallback = null;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                x xVar = new x(resultM8230boximpl, cancelCallback);
                compositeDecoderBeginStructure.endStructure(descriptor);
                return xVar;
            }
            if (iDecodeElementIndex == 0) {
                cancelCallback = (CancelCallback) CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 0, CallsKt.getCancelCallbackSerializer(), null, 8, null);
            } else if (iDecodeElementIndex == 1) {
                Result.a aVar = Result.f77513a;
                resultM8230boximpl = Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure((Throwable) CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 1, ThrowableSerializer.f4778a, null, 8, null))));
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new IllegalStateException(("Unexpected index: " + iDecodeElementIndex).toString());
                }
                Result.a aVar2 = Result.f77513a;
                resultM8230boximpl = Result.m8230boximpl(Result.m8231constructorimpl(CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 2, getSuccessSerializer$zipline_release(), null, 8, null)));
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull x value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        if (value.getCallback() != null) {
            compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 0, CallsKt.getCancelCallbackSerializer(), value.getCallback());
        } else {
            Result<Object> resultM4397getResultxLWZpok = value.m4397getResultxLWZpok();
            Intrinsics.checkNotNull(resultM4397getResultxLWZpok);
            Object objM8239unboximpl = resultM4397getResultxLWZpok.m8239unboximpl();
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8239unboximpl);
            if (thM8234exceptionOrNullimpl != null) {
                compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 1, ThrowableSerializer.f4778a, thM8234exceptionOrNullimpl);
            } else {
                SerialDescriptor descriptor2 = getDescriptor();
                KSerializer successSerializer$zipline_release = getSuccessSerializer$zipline_release();
                if (Result.m8236isFailureimpl(objM8239unboximpl)) {
                    objM8239unboximpl = null;
                }
                compositeEncoderBeginStructure.encodeSerializableElement(descriptor2, 2, successSerializer$zipline_release, objM8239unboximpl);
            }
        }
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
