package com.google.android.gms.games.internal.player;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.games.zzx;

/* JADX INFO: loaded from: classes5.dex */
@UsedByReflection("GamesGmsClientImpl.java")
@SafeParcelable.Class(creator = "ProfileSettingsEntityCreator")
@SafeParcelable.Reserved({1000})
public class ProfileSettingsEntity extends com.google.android.gms.games.internal.zzh implements zzx {

    @NonNull
    public static final Parcelable.Creator<ProfileSettingsEntity> CREATOR = new zzg();

    @SafeParcelable.Field(getter = "getStatus", id = 1)
    private final Status zza;

    @SafeParcelable.Field(getter = "getGamerTag", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "isGamerTagExplicitlySet", id = 3)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "isProfileVisible", id = 4)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "isVisibilityExplicitlySet", id = 5)
    private final boolean zze;

    @SafeParcelable.Field(getter = "getStockProfileImage", id = 6)
    private final StockProfileImageEntity zzf;

    @SafeParcelable.Field(getter = "isProfileDiscoverable", id = 7)
    private final boolean zzg;

    @SafeParcelable.Field(getter = "isAutoSignInEnabled", id = 8)
    private final boolean zzh;

    @SafeParcelable.Field(getter = "getHttpErrorCode", id = 9)
    private final int zzi;

    @SafeParcelable.Field(getter = "isSettingsChangesProhibited", id = 10)
    private final boolean zzj;

    @SafeParcelable.Field(getter = "allowFriendInvites", id = 11)
    private final boolean zzk;

    @SafeParcelable.Field(getter = "getProfileVisibility", id = 12)
    private final int zzl;

    @SafeParcelable.Field(getter = "getGlobalFriendsListVisibility", id = 13)
    private final int zzm;

    @SafeParcelable.Field(getter = "isAlwaysAutoSignIn", id = 14)
    private final boolean zzn;

    @SafeParcelable.Field(getter = "getProfilelessRecallSummary", id = 15)
    private final zzh zzo;

    @SafeParcelable.Constructor
    public ProfileSettingsEntity(@SafeParcelable.Param(id = 1) Status status, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) boolean z10, @SafeParcelable.Param(id = 4) boolean z11, @SafeParcelable.Param(id = 5) boolean z12, @SafeParcelable.Param(id = 6) StockProfileImageEntity stockProfileImageEntity, @SafeParcelable.Param(id = 7) boolean z13, @SafeParcelable.Param(id = 8) boolean z14, @SafeParcelable.Param(id = 9) int i10, @SafeParcelable.Param(id = 10) boolean z15, @SafeParcelable.Param(id = 11) boolean z16, @SafeParcelable.Param(id = 12) int i11, @SafeParcelable.Param(id = 13) int i12, @SafeParcelable.Param(id = 14) boolean z17, @SafeParcelable.Param(id = 15) zzh zzhVar) {
        this.zza = status;
        this.zzb = str;
        this.zzc = z10;
        this.zzd = z11;
        this.zze = z12;
        this.zzf = stockProfileImageEntity;
        this.zzg = z13;
        this.zzh = z14;
        this.zzi = i10;
        this.zzj = z15;
        this.zzk = z16;
        this.zzl = i11;
        this.zzm = i12;
        this.zzn = z17;
        this.zzo = zzhVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzx)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        zzx zzxVar = (zzx) obj;
        return Objects.equal(this.zzb, zzxVar.zzf()) && Objects.equal(Boolean.valueOf(this.zzc), Boolean.valueOf(zzxVar.zzj())) && Objects.equal(Boolean.valueOf(this.zzd), Boolean.valueOf(zzxVar.zzl())) && Objects.equal(Boolean.valueOf(this.zze), Boolean.valueOf(zzxVar.zzn())) && Objects.equal(this.zza, zzxVar.getStatus()) && Objects.equal(this.zzf, zzxVar.zze()) && Objects.equal(Boolean.valueOf(this.zzg), Boolean.valueOf(zzxVar.zzk())) && Objects.equal(Boolean.valueOf(this.zzh), Boolean.valueOf(zzxVar.zzi())) && this.zzi == zzxVar.zzb() && this.zzj == zzxVar.zzm() && this.zzk == zzxVar.zzg() && this.zzl == zzxVar.zzc() && this.zzm == zzxVar.zza() && this.zzn == zzxVar.zzh() && Objects.equal(this.zzo, zzxVar.zzd());
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public final Status getStatus() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzb, Boolean.valueOf(this.zzc), Boolean.valueOf(this.zzd), Boolean.valueOf(this.zze), this.zza, this.zzf, Boolean.valueOf(this.zzg), Boolean.valueOf(this.zzh), Integer.valueOf(this.zzi), Boolean.valueOf(this.zzj), Boolean.valueOf(this.zzk), Integer.valueOf(this.zzl), Integer.valueOf(this.zzm), Boolean.valueOf(this.zzn), this.zzo);
    }

    @NonNull
    public final String toString() {
        return Objects.toStringHelper(this).add("GamerTag", this.zzb).add("IsGamerTagExplicitlySet", Boolean.valueOf(this.zzc)).add("IsProfileVisible", Boolean.valueOf(this.zzd)).add("IsVisibilityExplicitlySet", Boolean.valueOf(this.zze)).add("Status", this.zza).add("StockProfileImage", this.zzf).add("IsProfileDiscoverable", Boolean.valueOf(this.zzg)).add("AutoSignIn", Boolean.valueOf(this.zzh)).add("httpErrorCode", Integer.valueOf(this.zzi)).add("IsSettingsChangesProhibited", Boolean.valueOf(this.zzj)).add("AllowFriendInvites", Boolean.valueOf(this.zzk)).add("ProfileVisibility", Integer.valueOf(this.zzl)).add("global_friends_list_visibility", Integer.valueOf(this.zzm)).add("always_auto_sign_in", Boolean.valueOf(this.zzn)).add("profileless_recall_summary", this.zzo).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i10, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zze);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i10, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzh);
        SafeParcelWriter.writeInt(parcel, 9, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzk);
        SafeParcelWriter.writeInt(parcel, 12, this.zzl);
        SafeParcelWriter.writeInt(parcel, 13, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzn);
        SafeParcelWriter.writeParcelable(parcel, 15, this.zzo, i10, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.games.zzx
    public final int zza() {
        return this.zzm;
    }

    @Override // com.google.android.gms.games.zzx
    public final int zzb() {
        return this.zzi;
    }

    @Override // com.google.android.gms.games.zzx
    public final int zzc() {
        return this.zzl;
    }

    @Override // com.google.android.gms.games.zzx
    @Nullable
    public final zzh zzd() {
        return this.zzo;
    }

    @Override // com.google.android.gms.games.zzx
    @NonNull
    public final StockProfileImage zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.games.zzx
    @NonNull
    public final String zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzg() {
        return this.zzk;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzh() {
        return this.zzn;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzi() {
        return this.zzh;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzj() {
        return this.zzc;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzk() {
        return this.zzg;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzl() {
        return this.zzd;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzm() {
        return this.zzj;
    }

    @Override // com.google.android.gms.games.zzx
    public final boolean zzn() {
        return this.zze;
    }
}
