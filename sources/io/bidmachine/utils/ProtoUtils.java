package io.bidmachine.utils;

import android.location.Location;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackException;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.Context;
import com.explorestack.protobuf.adcom.EventType;
import com.explorestack.protobuf.adcom.LocationType;
import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFormat;
import io.bidmachine.BannerAdSize;
import io.bidmachine.MediaAssetType;
import io.bidmachine.TrackEventType;
import io.bidmachine.banner.BannerSize;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.sdk.AdFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ProtoUtils {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f65040a;

        static {
            int[] iArr = new int[Value.KindCase.values().length];
            f65040a = iArr;
            try {
                iArr[Value.KindCase.NUMBER_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65040a[Value.KindCase.STRING_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65040a[Value.KindCase.BOOL_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65040a[Value.KindCase.STRUCT_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65040a[Value.KindCase.LIST_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void addEvent(@NonNull Map<TrackEventType, List<String>> map, @NonNull TrackEventType trackEventType, @Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List<String> arrayList = map.get(trackEventType);
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            map.put(trackEventType, arrayList);
        }
        arrayList.add(str);
    }

    @NonNull
    public static AdFormat.Builder createAdFormatBuilder(@NonNull io.bidmachine.AdFormat adFormat) {
        AdFormat.Builder builderNewBuilder = AdFormat.newBuilder();
        if (adFormat instanceof AdFormat.Banner) {
            BannerAdSize bannerAdSize = ((AdFormat.Banner) adFormat).getBannerAdSize();
            builderNewBuilder.setBanner(AdFormat.Banner.newBuilder().setWidth(bannerAdSize.getWidth()).setHeight(bannerAdSize.getHeight()).setIsAdaptive(bannerAdSize.isAdaptive()));
        } else {
            if (adFormat instanceof AdFormat.Interstitial) {
                AdContentType adContentType = ((AdFormat.Interstitial) adFormat).getAdContentType();
                boolean z10 = adContentType == AdContentType.All;
                builderNewBuilder.setInterstitial(AdFormat.Interstitial.newBuilder().setHasBanner(z10 || adContentType == AdContentType.Static).setHasVideo(z10 || adContentType == AdContentType.Video));
            } else if (adFormat instanceof AdFormat.Rewarded) {
                AdContentType adContentType2 = ((AdFormat.Rewarded) adFormat).getAdContentType();
                boolean z11 = adContentType2 == AdContentType.All;
                builderNewBuilder.setRewarded(AdFormat.Rewarded.newBuilder().setHasBanner(z11 || adContentType2 == AdContentType.Static).setHasVideo(z11 || adContentType2 == AdContentType.Video));
            } else if (adFormat instanceof AdFormat.Native) {
                List<MediaAssetType> mediaAssetTypes = ((AdFormat.Native) adFormat).getMediaAssetTypes();
                boolean zIsAll = MediaAssetType.isAll(mediaAssetTypes);
                builderNewBuilder.setNative(AdFormat.Native.newBuilder().setHasVideo(zIsAll || mediaAssetTypes.contains(MediaAssetType.Video)).setHasIcon(zIsAll || mediaAssetTypes.contains(MediaAssetType.Icon)).setHasImage(zIsAll || mediaAssetTypes.contains(MediaAssetType.Image)));
            }
        }
        return builderNewBuilder;
    }

    @NonNull
    public static Context.Geo.Builder createGeoBuilderWithLocation(@NonNull android.content.Context context, @Nullable Location location, @Nullable Location location2, boolean z10) {
        Context.Geo.Builder builderNewBuilder = Context.Geo.newBuilder();
        fillGeoBuilder(builderNewBuilder, Utils.getBestLocation(context, location, location2), z10);
        return builderNewBuilder;
    }

    @Nullable
    public static String encodeToString(@Nullable MessageLite messageLite) {
        if (messageLite == null) {
            return null;
        }
        try {
            return Base64.encodeToString(messageLite.toByteArray(), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void fillGeoBuilder(@NonNull Context.Geo.Builder builder, @Nullable Location location, boolean z10) {
        if (z10) {
            builder.setUtcoffset(Utils.getUtcOffsetMinutes());
        }
        if (location != null) {
            builder.setType(getLocationType(location));
            builder.setLat((float) location.getLatitude());
            builder.setLon((float) location.getLongitude());
            builder.setAccur((int) location.getAccuracy());
            builder.setLastfix(location.getTime());
        }
    }

    public static void fillStructWithPrimitiveValues(@NonNull Struct.Builder builder, @NonNull Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                if (value.getClass() == String.class) {
                    builder.putFields(key, Value.newBuilder().setStringValue((String) value).build());
                } else if (value.getClass() == Boolean.class) {
                    builder.putFields(key, Value.newBuilder().setBoolValue(((Boolean) value).booleanValue()).build());
                } else if (value instanceof Number) {
                    builder.putFields(key, Value.newBuilder().setNumberValue(((Number) value).doubleValue()).build());
                }
            }
        }
    }

    @Nullable
    public static AdExtension findFirstAdExtension(@NonNull Ad ad2) {
        int extProtoCount = ad2.getExtProtoCount();
        if (extProtoCount <= 0) {
            return null;
        }
        for (int i10 = 0; i10 < extProtoCount; i10++) {
            try {
                Any extProto = ad2.getExtProto(i10);
                if (extProto.is(AdExtension.class)) {
                    return (AdExtension) extProto.unpack(AdExtension.class);
                }
                continue;
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
        return null;
    }

    public static LocationType getLocationType(@Nullable Location location) {
        if (location != null) {
            if ("gps".equals(location.getProvider())) {
                return LocationType.LOCATION_TYPE_GPS;
            }
            if ("network".equals(location.getProvider()) || "passive".equals(location.getProvider())) {
                return LocationType.LOCATION_TYPE_IP;
            }
        }
        return LocationType.LOCATION_TYPE_INVALID;
    }

    public static boolean isBannerPlacement(@NonNull Placement placement, @NonNull BannerAdSize bannerAdSize) {
        Placement.DisplayPlacement display = placement.getDisplay();
        if (display.getInstl()) {
            return false;
        }
        return bannerAdSize.isSuitable(display.getW(), display.getH());
    }

    public static boolean isEmpty(@Nullable Struct struct) {
        return struct == null || struct.getFieldsCount() <= 0;
    }

    public static boolean isInterstitialPlacement(@NonNull Placement placement) {
        if (isRewardedPlacement(placement)) {
            return false;
        }
        Placement.DisplayPlacement display = placement.getDisplay();
        if (display == Placement.DisplayPlacement.getDefaultInstance() || !display.getInstl()) {
            return isVideoPlacement(placement);
        }
        return true;
    }

    public static boolean isNativePlacement(@NonNull Placement placement) {
        return placement.getDisplay().getNativefmt().getAssetCount() > 0;
    }

    public static boolean isRewardedPlacement(@NonNull Placement placement) {
        return placement.getReward();
    }

    public static boolean isVideoPlacement(@NonNull Placement placement) {
        return placement.getVideo() != Placement.VideoPlacement.getDefaultInstance();
    }

    @NonNull
    public static Timestamp msToTimestamp(long j10) {
        return Timestamp.newBuilder().setSeconds(j10 / 1000).setNanos(((int) (j10 % 1000)) * PlaybackException.CUSTOM_ERROR_CODE_BASE).build();
    }

    public static void prepareEvents(@NonNull Map<TrackEventType, List<String>> map, @Nullable List<Ad.Event> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Ad.Event event : list) {
            TrackEventType trackEventTypeFromNumber = event.getType() == EventType.EVENT_TYPE_IMPRESSION ? TrackEventType.Show : TrackEventType.fromNumber(event.getTypeValue());
            if (trackEventTypeFromNumber != null) {
                addEvent(map, trackEventTypeFromNumber, event.getUrl());
            }
        }
    }

    @NonNull
    public static Timestamp secToTimestamp(long j10) {
        return Timestamp.newBuilder().setSeconds(j10).setNanos(0).build();
    }

    @NonNull
    public static List<Object> toList(@Nullable ListValue listValue) {
        List<Object> listOrNull = toListOrNull(listValue);
        return listOrNull != null ? listOrNull : new ArrayList();
    }

    @Nullable
    public static List<Object> toListOrNull(@Nullable ListValue listValue) {
        if (isEmpty(listValue)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Value> it = listValue.getValuesList().iterator();
        while (it.hasNext()) {
            Object objectOrNull = toObjectOrNull(it.next());
            if (objectOrNull != null) {
                arrayList.add(objectOrNull);
            }
        }
        return arrayList;
    }

    @Nullable
    public static ListValue.Builder toListValueBuilderOrNull(@Nullable List<?> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            Value.Builder valueBuilderOrNull = toValueBuilderOrNull(it.next());
            if (valueBuilderOrNull != null) {
                builderNewBuilder.addValues(valueBuilderOrNull);
            }
        }
        return builderNewBuilder;
    }

    @NonNull
    public static Map<String, Object> toMap(@Nullable Struct struct) {
        Map<String, Object> mapOrNull = toMapOrNull(struct);
        return mapOrNull != null ? mapOrNull : new HashMap();
    }

    @Nullable
    public static Map<String, Object> toMapOrNull(@Nullable Struct struct) {
        Object objectOrNull;
        if (isEmpty(struct)) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, Value> entry : struct.getFieldsMap().entrySet()) {
            String key = entry.getKey();
            Value value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null && (objectOrNull = toObjectOrNull(value)) != null) {
                map.put(key, objectOrNull);
            }
        }
        return map;
    }

    @Nullable
    public static Object toObjectOrNull(@Nullable Value value) {
        if (value == null) {
            return null;
        }
        int i10 = a.f65040a[value.getKindCase().ordinal()];
        if (i10 == 1) {
            return Double.valueOf(value.getNumberValue());
        }
        if (i10 == 2) {
            return value.getStringValue();
        }
        if (i10 == 3) {
            return Boolean.valueOf(value.getBoolValue());
        }
        if (i10 == 4) {
            return toMapOrNull(value.getStructValue());
        }
        if (i10 != 5) {
            return null;
        }
        return toListOrNull(value.getListValue());
    }

    @Nullable
    public static Struct.Builder toStructBuilderOrNull(@Nullable Map<?, ?> map) {
        Value.Builder valueBuilderOrNull;
        if (map == null || map.isEmpty()) {
            return null;
        }
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key != null) {
                String strValueOf = String.valueOf(key);
                if (!TextUtils.isEmpty(strValueOf) && (valueBuilderOrNull = toValueBuilderOrNull(entry.getValue())) != null) {
                    builderNewBuilder.putFields(strValueOf, valueBuilderOrNull.build());
                }
            }
        }
        return builderNewBuilder;
    }

    @Nullable
    public static Value.Builder toValueBuilderOrNull(@Nullable Object obj) {
        Struct.Builder structBuilderOrNull;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Value) {
            return ((Value) obj).toBuilder();
        }
        if (obj instanceof Value.Builder) {
            return (Value.Builder) obj;
        }
        if (obj instanceof String) {
            return Value.newBuilder().setStringValue((String) obj);
        }
        if (obj instanceof Number) {
            return Value.newBuilder().setNumberValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return Value.newBuilder().setBoolValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof List) {
            ListValue.Builder listValueBuilderOrNull = toListValueBuilderOrNull((List) obj);
            if (listValueBuilderOrNull != null) {
                return Value.newBuilder().setListValue(listValueBuilderOrNull);
            }
        } else if ((obj instanceof Map) && (structBuilderOrNull = toStructBuilderOrNull((Map) obj)) != null) {
            return Value.newBuilder().setStructValue(structBuilderOrNull);
        }
        return null;
    }

    @Nullable
    public static Value toValueOrNull(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Value) {
            return (Value) obj;
        }
        if (obj instanceof Value.Builder) {
            return ((Value.Builder) obj).build();
        }
        Value.Builder valueBuilderOrNull = toValueBuilderOrNull(obj);
        if (valueBuilderOrNull != null) {
            return valueBuilderOrNull.build();
        }
        return null;
    }

    public static boolean isEmpty(@Nullable ListValue listValue) {
        return listValue == null || listValue.getValuesCount() <= 0;
    }

    @Deprecated(since = "3.5.0")
    public static boolean isBannerPlacement(@NonNull Placement placement, @NonNull BannerSize bannerSize) {
        return isBannerPlacement(placement, BannerSize.toBannerAdSize(bannerSize));
    }
}
