package app.cash.zipline.internal.bridge;

import androidx.core.app.NotificationCompat;
import app.cash.zipline.ZiplineApiMismatchException;
import app.cash.zipline.ZiplineService;
import com.facebook.internal.AnalyticsEvents;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class RealCallSerializer implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Endpoint f4756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4757b;

    public static final class a extends d0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4758f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, List list, KSerializer kSerializer, KSerializer kSerializer2) {
            super(str, "suspend fun unknownFunction(): kotlin.Unit", list, kSerializer, kSerializer2);
            this.f4758f = str2;
        }

        @Override // app.cash.zipline.internal.bridge.d0
        public Object callSuspending(ZiplineService ziplineService, List<?> list, jc.c<?> cVar) throws ZiplineApiMismatchException {
            throw new ZiplineApiMismatchException(this.f4758f);
        }
    }

    public static final class b extends a0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f4759e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, List list, KSerializer kSerializer) {
            super(str, "fun unknownFunction(): kotlin.Unit", list, kSerializer);
            this.f4759e = str2;
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call(ziplineService, (List<?>) list);
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public Void call(ZiplineService service, List<?> args) throws ZiplineApiMismatchException {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            throw new ZiplineApiMismatchException(this.f4759e);
        }
    }

    public static final class c implements ZiplineService {
        c() {
        }

        @Override // app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            ZiplineService.DefaultImpls.close(this);
        }
    }

    public RealCallSerializer(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f4756a = endpoint;
        this.f4757b = SerialDescriptorsKt.buildClassSerialDescriptor("RealCall", new SerialDescriptor[0], new oc.l() { // from class: app.cash.zipline.internal.bridge.u
            @Override // oc.l
            public final Object invoke(Object obj) {
                return RealCallSerializer.b((ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.f77944a;
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, NotificationCompat.CATEGORY_SERVICE, BuiltinSerializersKt.serializer(rVar).getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "function", BuiltinSerializersKt.serializer(rVar).getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "callback", BuiltinSerializersKt.serializer(rVar).getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "args", CallsKt.f4701a, null, false, 12, null);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g.e c(String str, SuspendCallback suspendCallback, String str2) {
        return suspendCallback != null ? new a(str, str2, kotlin.collections.b0.emptyList(), BuiltinSerializersKt.serializer(IntCompanionObject.f77906a), CallsKt.getFailureSuspendCallbackSerializer()) : new b(str, str2, kotlin.collections.b0.emptyList(), BuiltinSerializersKt.serializer(IntCompanionObject.f77906a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InboundService d() {
        return new InboundService(new v(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN, kotlin.collections.b0.emptyList()), new c(), this.f4756a);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4757b;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x000f, B:5:0x0025, B:14:0x003b, B:16:0x003f, B:25:0x005a, B:27:0x0071, B:20:0x004b, B:22:0x004f, B:28:0x0079, B:29:0x0093, B:30:0x0094, B:32:0x0099, B:34:0x00a5, B:33:0x00a1, B:35:0x00be, B:37:0x00c8, B:39:0x00ce, B:41:0x00d4, B:43:0x00e0, B:45:0x00ff, B:47:0x0105, B:49:0x0109, B:52:0x010f, B:54:0x0115, B:55:0x011a, B:57:0x011f, B:63:0x0131, B:65:0x013a), top: B:70:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x000f, B:5:0x0025, B:14:0x003b, B:16:0x003f, B:25:0x005a, B:27:0x0071, B:20:0x004b, B:22:0x004f, B:28:0x0079, B:29:0x0093, B:30:0x0094, B:32:0x0099, B:34:0x00a5, B:33:0x00a1, B:35:0x00be, B:37:0x00c8, B:39:0x00ce, B:41:0x00d4, B:43:0x00e0, B:45:0x00ff, B:47:0x0105, B:49:0x0109, B:52:0x010f, B:54:0x0115, B:55:0x011a, B:57:0x011f, B:63:0x0131, B:65:0x013a), top: B:70:0x000f }] */
    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public app.cash.zipline.internal.bridge.k deserialize(@org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.Decoder r24) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.RealCallSerializer.deserialize(kotlinx.serialization.encoding.Decoder):app.cash.zipline.internal.bridge.k");
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull k value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 0, value.getServiceName());
        compositeEncoderBeginStructure.encodeStringElement(getDescriptor(), 1, value.getFunction().getId());
        if (value.getSuspendCallback() != null) {
            SerialDescriptor descriptor2 = getDescriptor();
            KSerializer suspendCallbackSerializer = value.getSuspendCallbackSerializer();
            Intrinsics.checkNotNull(suspendCallbackSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            compositeEncoderBeginStructure.encodeSerializableElement(descriptor2, 2, suspendCallbackSerializer, value.getSuspendCallback());
        }
        SerialDescriptor descriptor3 = getDescriptor();
        app.cash.zipline.internal.bridge.a argsListSerializer = value.getArgsListSerializer();
        Intrinsics.checkNotNull(argsListSerializer);
        compositeEncoderBeginStructure.encodeSerializableElement(descriptor3, 3, argsListSerializer, value.getArgs());
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
