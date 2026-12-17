package br.softpos.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SoftPos.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lbr/softpos/sdk/Config;", "", "url", "", "serverPublicKey", "allowDebug", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAllowDebug", "()Z", "getServerPublicKey", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "softpos-sdk_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class Config {
    private final boolean allowDebug;
    private final String serverPublicKey;
    private final String url;

    public Config(String url, String serverPublicKey, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(serverPublicKey, "serverPublicKey");
        this.url = url;
        this.serverPublicKey = serverPublicKey;
        this.allowDebug = z;
    }

    public /* synthetic */ Config(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }

    public static /* synthetic */ Config copy$default(Config config, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = config.url;
        }
        if ((i & 2) != 0) {
            str2 = config.serverPublicKey;
        }
        if ((i & 4) != 0) {
            z = config.allowDebug;
        }
        return config.copy(str, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final String getServerPublicKey() {
        return this.serverPublicKey;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getAllowDebug() {
        return this.allowDebug;
    }

    public final Config copy(String url, String serverPublicKey, boolean allowDebug) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(serverPublicKey, "serverPublicKey");
        return new Config(url, serverPublicKey, allowDebug);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Config)) {
            return false;
        }
        Config config = (Config) other;
        return Intrinsics.areEqual(this.url, config.url) && Intrinsics.areEqual(this.serverPublicKey, config.serverPublicKey) && this.allowDebug == config.allowDebug;
    }

    public final boolean getAllowDebug() {
        return this.allowDebug;
    }

    public final String getServerPublicKey() {
        return this.serverPublicKey;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.serverPublicKey.hashCode()) * 31) + Boolean.hashCode(this.allowDebug);
    }

    public String toString() {
        return "Config(url=" + this.url + ", serverPublicKey=" + this.serverPublicKey + ", allowDebug=" + this.allowDebug + ")";
    }
}
