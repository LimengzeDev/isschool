package com.example.is.activities.media;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.util.l;
import com.company.NetSDK.CtrlType;
import com.example.is.ISApplication;
import com.example.is.R;
import com.example.is.utils.net.RecordHttpMultipartPostUtil;
import com.example.is.utils.tool.MediaScanUtil;
import com.example.is.utils.ui.StudyVoiceRecorderViewUtil;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.base.Utils.ui.customView.PermissionDialog;
import com.xckj.base.base.BaseActivitySimple;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.SettingService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class AudioRecordActivity extends BaseActivitySimple implements View.OnClickListener {
    private static final String INTENT_KEY_CALLBACK = "callback";
    private static final String INTENT_KEY_UUID = "uuid";
    private static final String path = ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + "/audio/";
    private ImageButton backBtn;
    private ImageView deleteBtn;
    private String filePath;
    private LinearLayout layout;
    private MediaPlayer mPlayer;
    private ImageView playBtn;
    private TextView playText;
    private ImageView recordBtn;
    private TextView recordText;
    private ImageButton uploadBtn;
    private String uploadInterface;
    private String uuid;
    private StudyVoiceRecorderViewUtil voiceRecorderView;
    private boolean isRecording = false;
    private boolean isPlaying = false;
    private int isFirstPlay = -1;
    Handler handler = new Handler() { // from class: com.example.is.activities.media.AudioRecordActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1011) {
                Intent intent = new Intent();
                intent.putExtra(l.c, (ArrayList) message.obj);
                intent.putExtra(e.p, 1);
                AudioRecordActivity.this.setResult(-1, intent);
                AudioRecordActivity.this.finish();
            } else if (i == 1012) {
                ToastUtil.showToast(AudioRecordActivity.this, (int) R.string.upload_failed);
            }
            super.handleMessage(message);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            PermissionDialog.showPermissionDialog(this, getString(2131821551), new AnonymousClass1(), new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.AudioRecordActivity.2
                public void OnClick(ISAlertDialog iSAlertDialog, View view) {
                    iSAlertDialog.dismiss();
                    AudioRecordActivity.this.finish();
                }
            });
        }
        getWindow().addFlags(128);
        requestWindowFeature(1);
        setContentView(R.layout.activity_audio_record);
        if (bundle != null) {
            this.uuid = bundle.getString("uuid");
            this.uploadInterface = bundle.getString(INTENT_KEY_CALLBACK);
        } else {
            Intent intent = getIntent();
            if (intent != null) {
                this.uuid = intent.getStringExtra("uuid");
                this.uploadInterface = intent.getStringExtra(INTENT_KEY_CALLBACK);
            } else {
                ToastUtil.showToast(this, (int) R.string.record_no_uuid);
                finish();
            }
        }
        String navicolor = ((ISApplication) getApplication()).getLoginInfo().getNavicolor();
        findViews();
        setListener();
        StatusBarUtil.initSystemBar(this, this.layout);
        if (navicolor != null && navicolor.contains("0x")) {
            navicolor.replace("0x", "#");
        } else {
            this.layout.setBackgroundColor(UIUtils.getColor(this, (int) R.color.zhuangtailan));
        }
    }

    /* renamed from: com.example.is.activities.media.AudioRecordActivity$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class AnonymousClass1 implements ISAlertDialog.OnClickListener {
        AnonymousClass1() {
        }

        public void OnClick(ISAlertDialog iSAlertDialog, View view) {
            iSAlertDialog.dismiss();
            AndPermission.with(AudioRecordActivity.this).permission(new String[]{"android.permission.RECORD_AUDIO"}).onGranted(new Action() { // from class: com.example.is.activities.media.AudioRecordActivity.1.2
                public void onAction(List<String> list) {
                }
            }).onDenied(new Action() { // from class: com.example.is.activities.media.AudioRecordActivity.1.1
                public void onAction(List<String> list) {
                    if (AndPermission.hasAlwaysDeniedPermission(AudioRecordActivity.this, new String[]{"android.permission.RECORD_AUDIO"})) {
                        final SettingService permissionSetting = AndPermission.permissionSetting(AudioRecordActivity.this);
                        ISAlertDialog iSAlertDialog2 = new ISAlertDialog(AudioRecordActivity.this, 2131886361);
                        iSAlertDialog2.setTitle(2131822020);
                        iSAlertDialog2.setMessage(AudioRecordActivity.this.getString(2131821551));
                        iSAlertDialog2.setCancelable(false);
                        iSAlertDialog2.setPositiveButton(2131820897, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.AudioRecordActivity.1.1.1
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.execute();
                            }
                        });
                        iSAlertDialog2.setNegativeButton(2131820797, new ISAlertDialog.OnClickListener() { // from class: com.example.is.activities.media.AudioRecordActivity.1.1.2
                            public void OnClick(ISAlertDialog iSAlertDialog3, View view2) {
                                iSAlertDialog3.dismiss();
                                permissionSetting.cancel();
                                AudioRecordActivity.this.finish();
                            }
                        });
                        iSAlertDialog2.show();
                        return;
                    }
                    ToastUtil.showToast(AudioRecordActivity.this, 2131821551);
                    AudioRecordActivity.this.finish();
                }
            }).start();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        String str = this.uuid;
        if (str != null) {
            bundle.putString("uuid", BaseStringUtil.getUnNullString(str));
        }
        String str2 = this.uploadInterface;
        if (str2 != null) {
            bundle.putString(INTENT_KEY_CALLBACK, BaseStringUtil.getUnNullString(str2));
        }
        super.onSaveInstanceState(bundle);
    }

    protected void onDestroy() {
        if (this.mPlayer != null) {
            stopPlay();
        }
        super.onDestroy();
    }

    protected void onPause() {
        if (this.isRecording) {
            finishRecord();
        }
        if (this.isPlaying) {
            puseAndRestart();
        }
        super.onPause();
    }

    private void findViews() {
        this.backBtn = (ImageButton) findViewById(2131362903);
        this.layout = (LinearLayout) findViewById(2131362912);
        this.recordBtn = (ImageView) findViewById(R.id.record_btn);
        this.deleteBtn = (ImageView) findViewById(R.id.delete_btn);
        this.playBtn = (ImageView) findViewById(2131362580);
        this.uploadBtn = (ImageButton) findViewById(R.id.upload_btn);
        this.voiceRecorderView = (StudyVoiceRecorderViewUtil) findViewById(R.id.anim_record);
        this.playText = (TextView) findViewById(R.id.play_tv);
        this.recordText = (TextView) findViewById(R.id.tv_hint);
        ((TextView) findViewById(2131362902)).setText(R.string.audio_record);
        this.deleteBtn.setEnabled(false);
        this.uploadBtn.setEnabled(false);
        this.uploadBtn.setAlpha(0.3f);
    }

    private void setListener() {
        this.recordBtn.setOnClickListener(this);
        this.deleteBtn.setOnClickListener(this);
        this.playBtn.setOnClickListener(this);
        this.uploadBtn.setOnClickListener(this);
        this.backBtn.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.delete_btn /* 2131362045 */:
                this.voiceRecorderView.discardRecording();
                this.filePath = null;
                this.recordBtn.setImageDrawable(getResources().getDrawable(2131231621));
                this.recordText.setTextColor(Color.rgb(128, 128, 128));
                this.recordText.setText(getString(R.string.record_audio_unstart));
                this.uploadBtn.setAlpha(0.3f);
                this.isRecording = false;
                return;
            case 2131362580:
                if (this.isRecording) {
                    return;
                }
                if (this.isFirstPlay == 1) {
                    startPlay();
                    this.isFirstPlay = 0;
                    return;
                }
                puseAndRestart();
                return;
            case R.id.record_btn /* 2131362628 */:
                if (this.isPlaying) {
                    return;
                }
                if (!this.isRecording) {
                    String str = path;
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    this.voiceRecorderView.startRecording(str);
                    this.deleteBtn.setEnabled(true);
                    this.recordBtn.setImageDrawable(getResources().getDrawable(R.drawable.record_2));
                    this.recordText.setTextColor(Color.rgb((int) CtrlType.SDK_CTRL_IP_MODIFY, 77, 66));
                    this.recordText.setText(getString(R.string.record_audio_recording));
                    this.isRecording = true;
                    return;
                }
                finishRecord();
                return;
            case 2131362903:
                finish();
                return;
            case R.id.upload_btn /* 2131363004 */:
                upload();
                return;
            default:
                return;
        }
    }

    private void finishRecord() {
        this.voiceRecorderView.finishRecod(new StudyVoiceRecorderViewUtil.EaseVoiceRecorderCallback() { // from class: com.example.is.activities.media.AudioRecordActivity.3
            @Override // com.example.is.utils.ui.StudyVoiceRecorderViewUtil.EaseVoiceRecorderCallback
            public void onVoiceRecordComplete(String str, int i) {
                AudioRecordActivity.this.filePath = str;
                AudioRecordActivity.this.isFirstPlay = 1;
                AudioRecordActivity.this.playText.setText(R.string.play);
                AudioRecordActivity.this.playBtn.setImageDrawable(AudioRecordActivity.this.getResources().getDrawable(R.drawable.paly));
                AudioRecordActivity.this.recordText.setTextColor(Color.rgb((int) CtrlType.SDK_CTRL_IP_MODIFY, 77, 66));
                AudioRecordActivity.this.recordText.setText(AudioRecordActivity.this.getString(R.string.record_audio_finish));
                AudioRecordActivity.this.uploadBtn.setAlpha(1.0f);
                new MediaScanUtil(AudioRecordActivity.this, new File(AudioRecordActivity.this.filePath));
            }
        });
        this.uploadBtn.setEnabled(true);
        this.isRecording = false;
        this.recordBtn.setImageDrawable(getResources().getDrawable(2131231621));
    }

    private void startPlay() {
        if (this.filePath == null || this.isRecording) {
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mPlayer = mediaPlayer;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.example.is.activities.media.AudioRecordActivity.4
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer2) {
                AudioRecordActivity.this.isPlaying = false;
                AudioRecordActivity.this.playBtn.setImageDrawable(AudioRecordActivity.this.getResources().getDrawable(R.drawable.paly));
                AudioRecordActivity.this.isFirstPlay = 1;
                AudioRecordActivity.this.playText.setText(R.string.play);
            }
        });
        try {
            this.mPlayer.setDataSource(this.filePath);
            this.mPlayer.setAudioStreamType(3);
            this.mPlayer.prepare();
            this.mPlayer.start();
            this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.pause));
            this.isPlaying = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void puseAndRestart() {
        if (this.filePath != null) {
            MediaPlayer mediaPlayer = this.mPlayer;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                this.mPlayer.pause();
                this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.paly));
                this.playText.setText(R.string.regain);
                this.isPlaying = false;
                return;
            }
            MediaPlayer mediaPlayer2 = this.mPlayer;
            if (mediaPlayer2 == null || mediaPlayer2.isPlaying()) {
                return;
            }
            this.mPlayer.start();
            this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.pause));
            this.playText.setText(R.string.pause);
            this.isPlaying = true;
        }
    }

    private void stopPlay() {
        MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.mPlayer.stop();
        this.mPlayer.release();
        this.mPlayer = null;
        this.isFirstPlay = 1;
        this.playText.setText(R.string.play);
        this.playBtn.setImageDrawable(getResources().getDrawable(R.drawable.paly));
        this.isPlaying = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void upload() {
        RecordHttpMultipartPostUtil recordHttpMultipartPostUtil;
        if (this.filePath != null) {
            File file = new File(this.filePath);
            if (file.exists() && file.isFile()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(file.getAbsolutePath());
                String str = this.uploadInterface;
                if (str == null || str.equals("")) {
                    recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(this, arrayList, ISConstant.HTML5_ISLEARN_PREFIX + getString(R.string.islearn_upload), this.uuid, 1, this.handler);
                } else {
                    recordHttpMultipartPostUtil = new RecordHttpMultipartPostUtil(this, arrayList, this.uploadInterface, this.uuid, 1, this.handler);
                }
                recordHttpMultipartPostUtil.execute(new String[0]);
            }
        }
    }

    public static void startActivity(Activity activity, String str, String str2, int i) {
        Intent intent = new Intent(activity, AudioRecordActivity.class);
        intent.putExtra("uuid", BaseStringUtil.getUnNullString(str));
        intent.putExtra(INTENT_KEY_CALLBACK, BaseStringUtil.getUnNullString(str2));
        activity.startActivityForResult(intent, i);
    }
}