package com.hyphenate.chat;

import com.hyphenate.chat.a.b;
import com.hyphenate.push.EMPushConfig;

public class EMOptions {
    private int imPort;
    private String imServer;
    private EMPushConfig pushConfig;
    private String reportServer;
    private String restServer;
    private String rtcConfigUrl;
    private int areaCode = -1;
    private boolean acceptInvitationAlways = true;
    private boolean autoAcceptGroupInvitation = true;
    private boolean useEncryption = false;
    private boolean requireReadAck = true;
    private boolean requireDeliveryAck = false;
    private boolean fpaEnable = false;
    private boolean deleteMessagesAsExitGroup = true;
    private boolean isChatroomOwnerLeaveAllowed = true;
    private boolean deleteMessagesAsExitChatRoom = true;
    private String appkey = "";
    private b config = null;
    private boolean enableAutoLogin = true;
    private String fcmNumber = null;
    private boolean useFCM = true;
    private boolean enableDNSConfig = true;
    private boolean sortMessageByServerTime = true;
    private boolean useHttps = false;
    private String dnsUrl = "";
    private boolean usingHttpsOnly = true;
    private boolean serverTransfer = true;
    private boolean isAutodownload = true;
    private boolean useStereoInput = false;
    private boolean enableStatistics = true;
    private boolean enableUseRtcConfig = false;
    private int fixedInterval = -1;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class AreaCode {
        public static final int AREA_CODE_AS = 8;
        public static final int AREA_CODE_CN = 1;
        public static final int AREA_CODE_EU = 4;
        public static final int AREA_CODE_GLOB = -1;
        public static final int AREA_CODE_IN = 32;
        public static final int AREA_CODE_JP = 16;
        public static final int AREA_CODE_NA = 2;
    }

    public void allowChatroomOwnerLeave(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.isChatroomOwnerLeaveAllowed = z;
        } else {
            bVar.i(z);
        }
    }

    public boolean autoAcceptGroupInvitations() {
        b bVar = this.config;
        return bVar == null ? this.autoAcceptGroupInvitation : bVar.s();
    }

    public boolean canChatroomOwnerLeave() {
        b bVar = this.config;
        return bVar == null ? this.isChatroomOwnerLeaveAllowed : bVar.t();
    }

    public boolean deleteMessagesOnLeaveChatroom() {
        b bVar = this.config;
        return bVar == null ? this.deleteMessagesAsExitChatRoom : bVar.u();
    }

    public boolean deleteMessagesOnLeaveGroup() {
        b bVar = this.config;
        return bVar == null ? this.deleteMessagesAsExitGroup : bVar.r();
    }

    public void enableDNSConfig(boolean z) {
        this.enableDNSConfig = z;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.a(z);
    }

    public boolean getAcceptInvitationAlways() {
        b bVar = this.config;
        return bVar == null ? this.acceptInvitationAlways : bVar.q();
    }

    public String getAccessToken() {
        return this.config.m();
    }

    public String getAccessToken(boolean z) {
        return this.config.b(z);
    }

    public String getAppKey() {
        b bVar = this.config;
        return bVar == null ? this.appkey : bVar.k();
    }

    public int getAreaCode() {
        return this.areaCode;
    }

    public boolean getAutoLogin() {
        return this.enableAutoLogin;
    }

    public boolean getAutoTransferMessageAttachments() {
        b bVar = this.config;
        return bVar == null ? this.serverTransfer : bVar.A();
    }

    public boolean getAutodownloadThumbnail() {
        b bVar = this.config;
        return bVar == null ? this.isAutodownload : bVar.B();
    }

    public String getDnsUrl() {
        b bVar = this.config;
        return bVar != null ? bVar.G() : this.dnsUrl;
    }

    public boolean getEnableDNSConfig() {
        return this.enableDNSConfig;
    }

    public int getFixedInterval() {
        return this.fixedInterval;
    }

    public boolean getFpaEnable() {
        b bVar = this.config;
        return bVar == null ? this.fpaEnable : bVar.F();
    }

    public int getImPort() {
        return this.imPort;
    }

    public String getImServer() {
        return this.imServer;
    }

    public EMPushConfig getPushConfig() {
        return this.pushConfig;
    }

    public String getReportServer() {
        return this.reportServer;
    }

    public boolean getRequireAck() {
        b bVar = this.config;
        return bVar == null ? this.requireReadAck : bVar.p();
    }

    public boolean getRequireDeliveryAck() {
        b bVar = this.config;
        return bVar == null ? this.requireDeliveryAck : bVar.o();
    }

    public String getRestServer() {
        return this.restServer;
    }

    public boolean getUsingHttpsOnly() {
        b bVar = this.config;
        return bVar != null ? bVar.z() : this.usingHttpsOnly;
    }

    public String getVersion() {
        return this.config.e();
    }

    @Deprecated
    public boolean isAutoAcceptGroupInvitation() {
        return autoAcceptGroupInvitations();
    }

    @Deprecated
    public boolean isChatroomOwnerLeaveAllowed() {
        return canChatroomOwnerLeave();
    }

    @Deprecated
    public boolean isDeleteMessagesAsExitChatRoom() {
        return deleteMessagesOnLeaveChatroom();
    }

    @Deprecated
    public boolean isDeleteMessagesAsExitGroup() {
        return deleteMessagesOnLeaveGroup();
    }

    public boolean isEnableStatistics() {
        return this.enableStatistics;
    }

    public boolean isSortMessageByServerTime() {
        b bVar = this.config;
        return bVar == null ? this.sortMessageByServerTime : bVar.w();
    }

    public void setAcceptInvitationAlways(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.acceptInvitationAlways = z;
        } else {
            bVar.f(z);
        }
    }

    public void setAppKey(String str) {
        this.appkey = str;
        updatePath(str);
    }

    public void setAreaCode(int i) {
        this.areaCode = i;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.b(i);
    }

    public void setAutoAcceptGroupInvitation(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.autoAcceptGroupInvitation = z;
        } else {
            bVar.h(z);
        }
    }

    public void setAutoDownloadThumbnail(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.isAutodownload = z;
        } else {
            bVar.o(z);
        }
    }

    public void setAutoLogin(boolean z) {
        this.enableAutoLogin = z;
    }

    public void setAutoTransferMessageAttachments(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.serverTransfer = z;
        } else {
            bVar.n(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setConfig(b bVar) {
        this.config = bVar;
    }

    public void setDeleteMessagesAsExitChatRoom(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.deleteMessagesAsExitChatRoom = z;
        } else {
            bVar.j(z);
        }
    }

    public void setDeleteMessagesAsExitGroup(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.deleteMessagesAsExitGroup = z;
        } else {
            bVar.g(z);
        }
    }

    public void setDnsUrl(String str) {
        this.dnsUrl = str;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.j(str);
    }

    public void setEnableStatistics(boolean z) {
        this.enableStatistics = z;
    }

    public void setFixedHBInterval(int i) {
        if (i < 10) {
            this.fixedInterval = 10;
        }
        if (i > 300) {
            this.fixedInterval = 300;
        }
        this.fixedInterval = i;
    }

    public void setFpaEnable(boolean z) {
        this.fpaEnable = z;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.q(z);
    }

    public void setIMServer(String str) {
        if (str == null) {
            return;
        }
        this.imServer = str;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.c(str);
    }

    public void setImPort(int i) {
        this.imPort = i;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.a(i);
    }

    public void setPushConfig(EMPushConfig eMPushConfig) {
        this.pushConfig = eMPushConfig;
    }

    public void setReportServer(String str) {
        if (str == null) {
            return;
        }
        this.reportServer = str;
    }

    public void setRequireAck(boolean z) {
        this.requireReadAck = z;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.e(z);
    }

    public void setRequireDeliveryAck(boolean z) {
        this.requireDeliveryAck = z;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.d(z);
    }

    public void setRestServer(String str) {
        if (str == null) {
            return;
        }
        this.restServer = str;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.d(str);
    }

    public void setSortMessageByServerTime(boolean z) {
        b bVar = this.config;
        if (bVar == null) {
            this.sortMessageByServerTime = z;
        } else {
            bVar.k(z);
        }
    }

    public void setUsingHttpsOnly(boolean z) {
        this.usingHttpsOnly = z;
        b bVar = this.config;
        if (bVar == null) {
            return;
        }
        bVar.m(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updatePath(String str) {
        b bVar = this.config;
        if (bVar != null) {
            bVar.a(str);
        }
    }
}