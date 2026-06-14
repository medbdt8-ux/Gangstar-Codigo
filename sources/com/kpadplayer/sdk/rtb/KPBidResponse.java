package com.kpadplayer.sdk.rtb;

import com.facebook.AuthenticationTokenClaims;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class KPBidResponse {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final String bidid;

    @NotNull
    private final String cur;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f40067id;

    @Nullable
    private String jsonStr;

    @NotNull
    private final List<Seatbid> seatbid;

    public static final class Bid {
        private final int exp;
        private final double price;

        public Bid(double d10, int i10) {
            this.price = d10;
            this.exp = i10;
        }

        public final int getExp() {
            return this.exp;
        }

        public final double getPrice() {
            return this.price;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @Nullable
        public final KPBidResponse decode(@NotNull String jsonString) {
            String str = BidResponsed.KEY_CUR;
            String str2 = "bidid";
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                String id2 = jSONObject.getString("id");
                String string = jSONObject.getString("bidid");
                String string2 = jSONObject.getString(BidResponsed.KEY_CUR);
                JSONArray jSONArray = jSONObject.getJSONArray("seatbid");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                int i10 = 0;
                while (i10 < length) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    String seat = jSONObject2.getString("seat");
                    int i11 = jSONObject2.getInt("group");
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("bid");
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray3 = jSONArray;
                    int length2 = jSONArray2.length();
                    int i12 = length;
                    int i13 = 0;
                    while (i13 < length2) {
                        int i14 = length2;
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i13);
                        arrayList2.add(new Bid(jSONObject3.getDouble("price"), jSONObject3.getInt(AuthenticationTokenClaims.JSON_KEY_EXP)));
                        i13++;
                        length2 = i14;
                        jSONArray2 = jSONArray2;
                        str = str;
                        str2 = str2;
                    }
                    Intrinsics.checkNotNullExpressionValue(seat, "seat");
                    arrayList.add(new Seatbid(seat, i11, arrayList2));
                    i10++;
                    jSONArray = jSONArray3;
                    length = i12;
                    str = str;
                    str2 = str2;
                }
                Intrinsics.checkNotNullExpressionValue(id2, "id");
                Intrinsics.checkNotNullExpressionValue(string, str2);
                Intrinsics.checkNotNullExpressionValue(string2, str);
                KPBidResponse kPBidResponse = new KPBidResponse(id2, string, string2, arrayList);
                kPBidResponse.setJsonStr(jsonString);
                return kPBidResponse;
            } catch (Exception e10) {
                System.out.println((Object) ("Decoding error: " + e10));
                return null;
            }
        }

        private Companion() {
        }
    }

    public static final class Seatbid {

        @NotNull
        private final List<Bid> bid;
        private final int group;

        @NotNull
        private final String seat;

        public Seatbid(@NotNull String seat, int i10, @NotNull List<Bid> bid) {
            Intrinsics.checkNotNullParameter(seat, "seat");
            Intrinsics.checkNotNullParameter(bid, "bid");
            this.seat = seat;
            this.group = i10;
            this.bid = bid;
        }

        @NotNull
        public final List<Bid> getBid() {
            return this.bid;
        }

        public final int getGroup() {
            return this.group;
        }

        @NotNull
        public final String getSeat() {
            return this.seat;
        }
    }

    public KPBidResponse(@NotNull String id2, @NotNull String bidid, @NotNull String cur, @NotNull List<Seatbid> seatbid) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(bidid, "bidid");
        Intrinsics.checkNotNullParameter(cur, "cur");
        Intrinsics.checkNotNullParameter(seatbid, "seatbid");
        this.f40067id = id2;
        this.bidid = bidid;
        this.cur = cur;
        this.seatbid = seatbid;
    }

    private final Bid firstBid() {
        List<Bid> bid;
        Seatbid seatbid = (Seatbid) b0.firstOrNull((List) this.seatbid);
        if (seatbid == null || (bid = seatbid.getBid()) == null) {
            return null;
        }
        return (Bid) b0.firstOrNull((List) bid);
    }

    @NotNull
    public final String getBidid() {
        return this.bidid;
    }

    @NotNull
    public final String getCur() {
        return this.cur;
    }

    public final int getExp() {
        Bid bidFirstBid = firstBid();
        if (bidFirstBid != null) {
            return bidFirstBid.getExp();
        }
        return -1;
    }

    @NotNull
    public final String getId() {
        return this.f40067id;
    }

    @Nullable
    public final String getJsonStr() {
        return this.jsonStr;
    }

    public final double getPrice() {
        Bid bidFirstBid = firstBid();
        if (bidFirstBid != null) {
            return bidFirstBid.getPrice();
        }
        return -1.0d;
    }

    @NotNull
    public final List<Seatbid> getSeatbid() {
        return this.seatbid;
    }

    public final void setJsonStr(@Nullable String str) {
        this.jsonStr = str;
    }
}
