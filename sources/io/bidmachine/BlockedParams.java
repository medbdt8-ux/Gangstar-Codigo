package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.models.RequestParams;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class BlockedParams extends RequestParams<BlockedParams> implements b9.g {
    private Set<String> blockedApplications;
    private Set<String> blockedCategories;
    private Set<String> blockedDomains;

    @Nullable
    private <T> Set<T> updateList(@Nullable Set<T> set, @Nullable Set<T> set2) {
        if (set == null) {
            return set2;
        }
        if (set2 == null) {
            return new HashSet(set);
        }
        set2.addAll(set);
        return set2;
    }

    void build(@NonNull Context.Restrictions.Builder builder) {
        Set<String> set = this.blockedDomains;
        if (set != null) {
            builder.addAllBadv(set);
        }
        Set<String> set2 = this.blockedCategories;
        if (set2 != null) {
            builder.addAllBcat(set2);
        }
        Set<String> set3 = this.blockedApplications;
        if (set3 != null) {
            builder.addAllBapp(set3);
        }
    }

    @Override // b9.g
    public BlockedParams addBlockedAdvertiserDomain(@NonNull String str) {
        if (this.blockedDomains == null) {
            this.blockedDomains = new HashSet();
        }
        this.blockedDomains.add(str);
        return this;
    }

    @Override // b9.g
    public BlockedParams addBlockedAdvertiserIABCategory(@NonNull String str) {
        if (this.blockedCategories == null) {
            this.blockedCategories = new HashSet();
        }
        this.blockedCategories.add(str);
        return this;
    }

    @Override // b9.g
    public BlockedParams addBlockedApplication(@NonNull String str) {
        if (this.blockedApplications == null) {
            this.blockedApplications = new HashSet();
        }
        this.blockedApplications.add(str);
        return this;
    }

    @Override // io.bidmachine.models.RequestParams
    public void merge(@NonNull BlockedParams blockedParams) {
        this.blockedDomains = updateList(blockedParams.blockedDomains, this.blockedDomains);
        this.blockedCategories = updateList(blockedParams.blockedCategories, this.blockedCategories);
        this.blockedApplications = updateList(blockedParams.blockedApplications, this.blockedApplications);
    }
}
