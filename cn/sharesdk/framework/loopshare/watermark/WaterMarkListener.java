package cn.sharesdk.framework.loopshare.watermark;

@Deprecated
public interface WaterMarkListener {
    void onCancel();

    void onEnd(int i);

    void onFailed(String str, int i);

    void onProgress(int i);

    void onStart();
}