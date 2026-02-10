package cn.sharesdk.framework.loopshare.watermark;

@Deprecated
public interface ReadQrImageListener {
    void onFailed(Throwable th, int i);

    void onSucessed(String str);
}