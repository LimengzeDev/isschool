package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.hikvision.netsdk.HCNetSDK;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import com.hikvision.netsdk.SDKError;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

@Descriptor(tags = {19, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, NET_DVR_LOG_TYPE.MINOR_STOP_VT, NET_DVR_LOG_TYPE.MINOR_REMOTE_UPGRADE, NET_DVR_LOG_TYPE.MINOR_REMOTE_PLAYBYFILE, 128, 129, 130, NET_DVR_LOG_TYPE.MINOR_REMOTE_STOP, NET_DVR_LOG_TYPE.MINOR_REMOTE_LOCKFILE, NET_DVR_LOG_TYPE.MINOR_REMOTE_UNLOCKFILE, 134, 135, NET_DVR_LOG_TYPE.MINOR_REMOTE_RECFILE_OUTPUT, NET_DVR_LOG_TYPE.MINOR_REMOTE_DVR_ALARM, 138, NET_DVR_LOG_TYPE.MINOR_REMOTE_IPC_DEL, NET_DVR_LOG_TYPE.MINOR_REMOTE_IPC_SET, NET_DVR_LOG_TYPE.MINOR_REBOOT_VCA_LIB, NET_DVR_LOG_TYPE.MINOR_REMOTE_ADD_NAS, NET_DVR_LOG_TYPE.MINOR_REMOTE_DEL_NAS, 144, NET_DVR_LOG_TYPE.MINOR_LOCAL_START_REC_CDRW, NET_DVR_LOG_TYPE.MINOR_LOCAL_STOP_REC_CDRW, NET_DVR_LOG_TYPE.MINOR_REMOTE_START_REC_CDRW, NET_DVR_LOG_TYPE.MINOR_REMOTE_STOP_REC_CDRW, NET_DVR_LOG_TYPE.MINOR_LOCAL_PIC_OUTPUT, 150, NET_DVR_LOG_TYPE.MINOR_LOCAL_INQUEST_RESUME, NET_DVR_LOG_TYPE.MINOR_REMOTE_INQUEST_RESUME, 153, NET_DVR_LOG_TYPE.MINOR_REMOTE_DELETE_HDISK, NET_DVR_LOG_TYPE.MINOR_REMOTE_LOAD_HDISK, NET_DVR_LOG_TYPE.MINOR_REMOTE_UNLOAD_HDISK, NET_DVR_LOG_TYPE.MINOR_LOCAL_OPERATE_LOCK, NET_DVR_LOG_TYPE.MINOR_LOCAL_OPERATE_UNLOCK, NET_DVR_LOG_TYPE.MINOR_LOCAL_DEL_FILE, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, NET_DVR_LOG_TYPE.MINOR_SPARE_START_BACKUP, 172, NET_DVR_LOG_TYPE.MINOR_SPARE_CLIENT_INFO, NET_DVR_LOG_TYPE.MINOR_ANR_RECORD_START, NET_DVR_LOG_TYPE.MINOR_ANR_RECORD_END, 176, 177, NET_DVR_LOG_TYPE.MINOR_GET_CYC_CFG, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, NET_DVR_LOG_TYPE.MINOR_CTRL_REMOTE_REPLAY, NET_DVR_LOG_TYPE.MINOR_SET_DISP_CFG, NET_DVR_LOG_TYPE.MINOR_GET_DISP_CFG, NET_DVR_LOG_TYPE.MINOR_SET_PLANTABLE, NET_DVR_LOG_TYPE.MINOR_GET_PLANTABLE, NET_DVR_LOG_TYPE.MINOR_START_PPPPOE, NET_DVR_LOG_TYPE.MINOR_STOP_PPPPOE, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 223, 224, HCNetSDK.NET_DVR_SET_NTPCFG, 226, 227, 228, 229, 230, 231, 232, 233, 234, 235, 236, 237, 238, 239, 240, 241, 242, 243, 244, 245, 246, 247, 248, 249, SDKError.NET_DVR_ERROR_DEVICE_NOT_ACTIVATED, SDKError.NET_DVR_ERROR_RISK_PASSWORD, SDKError.NET_DVR_ERROR_DEVICE_HAS_ACTIVATED, 253})
public class ExtensionDescriptor extends BaseDescriptor {
    private static Logger log = Logger.getLogger(ExtensionDescriptor.class.getName());
    byte[] bytes;

    static int[] allTags() {
        int[] iArr = new int[NET_DVR_LOG_TYPE.MINOR_REMOTE_STOP_REC_CDRW];
        for (int i = 106; i < 254; i++) {
            int i2 = i - 106;
            log.finest("pos:" + i2);
            iArr[i2] = i;
        }
        return iArr;
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public void parseDetail(ByteBuffer byteBuffer) throws IOException {
        if (getSize() > 0) {
            byte[] bArr = new byte[this.sizeOfInstance];
            this.bytes = bArr;
            byteBuffer.get(bArr);
        }
    }

    @Override // com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ExtensionDescriptor");
        sb.append("{bytes=");
        byte[] bArr = this.bytes;
        sb.append(bArr == null ? "null" : Hex.encodeHex(bArr));
        sb.append('}');
        return sb.toString();
    }
}