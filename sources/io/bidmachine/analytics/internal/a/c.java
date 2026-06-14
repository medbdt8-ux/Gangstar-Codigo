package io.bidmachine.analytics.internal.a;

import androidx.media3.common.PlaybackException;
import com.explorestack.protobuf.BoolValue;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.Value;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c {
    public static final Timestamp a(long j10) {
        long j11 = 1000;
        return Timestamp.newBuilder().setSeconds(j10 / j11).setNanos((int) ((j10 % j11) * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE))).build();
    }

    public static final BytesValue b(String str) {
        return a(a(str));
    }

    public static final StringValue c(String str) {
        return StringValue.newBuilder().setValue(str).build();
    }

    public static final BoolValue a(boolean z10) {
        return BoolValue.newBuilder().setValue(z10).build();
    }

    public static final Struct a(Map map) {
        Value.Builder numberValue;
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            try {
                Result.a aVar = Result.f77513a;
                String strValueOf = String.valueOf(key);
                if (value instanceof List) {
                    numberValue = Value.newBuilder().setListValue(a((List) value));
                } else if (value instanceof Map) {
                    numberValue = Value.newBuilder().setStructValue(a((Map) value));
                } else if (value instanceof Boolean) {
                    numberValue = Value.newBuilder().setBoolValue(((Boolean) value).booleanValue());
                } else {
                    numberValue = value instanceof Number ? Value.newBuilder().setNumberValue(((Number) value).doubleValue()) : Value.newBuilder().setStringValue(String.valueOf(value));
                }
                Result.m8231constructorimpl(builderNewBuilder.putFields(strValueOf, numberValue.build()));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return builderNewBuilder.build();
    }

    public static final ListValue a(List list) {
        Value.Builder numberValue;
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        for (Object obj : list) {
            try {
                Result.a aVar = Result.f77513a;
                if (obj instanceof List) {
                    numberValue = Value.newBuilder().setListValue(a((List) obj));
                } else if (obj instanceof Map) {
                    numberValue = Value.newBuilder().setStructValue(a((Map) obj));
                } else if (obj instanceof Boolean) {
                    numberValue = Value.newBuilder().setBoolValue(((Boolean) obj).booleanValue());
                } else {
                    numberValue = obj instanceof Number ? Value.newBuilder().setNumberValue(((Number) obj).doubleValue()) : Value.newBuilder().setStringValue(String.valueOf(obj));
                }
                Result.m8231constructorimpl(builderNewBuilder.addValues(numberValue.build()));
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
        return builderNewBuilder.build();
    }

    public static final ByteString a(String str) {
        return ByteString.readFrom(new ByteArrayInputStream(str.getBytes(kotlin.text.c.f78271b)));
    }

    public static final BytesValue a(ByteString byteString) {
        return BytesValue.newBuilder().setValue(byteString).build();
    }
}
