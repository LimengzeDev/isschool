package com.xckj.isptchat.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.hyphenate.util.EMLog;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.ISAlertDialog;
import com.xckj.isptchat.R;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.Permission;
import com.yanzhenjie.permission.SettingService;
import java.util.List;

public class EaseChatPrimaryMenu extends EaseChatPrimaryMenuBase implements View.OnClickListener {
    private Button buttonMore;
    private View buttonPressToSpeak;
    private View buttonSend;
    private View buttonSetModeKeyboard;
    private View buttonSetModeVoice;
    private boolean ctrlPress;
    private EditText editText;
    private RelativeLayout edittext_layout;
    private ImageView faceChecked;
    private ImageView faceNormal;

    public void setPressToSpeakRecorderView(EaseVoiceRecorderView easeVoiceRecorderView) {
    }

    public EaseChatPrimaryMenu(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ctrlPress = false;
        init(context, attributeSet);
    }

    public EaseChatPrimaryMenu(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EaseChatPrimaryMenu(Context context) {
        super(context);
        this.ctrlPress = false;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(R.layout.ease_widget_chat_primary_menu, this);
        this.editText = (EditText) findViewById(R.id.et_sendmessage);
        this.buttonSetModeKeyboard = findViewById(R.id.btn_set_mode_keyboard);
        this.edittext_layout = (RelativeLayout) findViewById(R.id.edittext_layout);
        this.buttonSetModeVoice = findViewById(R.id.btn_set_mode_voice);
        this.buttonSend = findViewById(R.id.btn_send);
        this.buttonPressToSpeak = findViewById(R.id.btn_press_to_speak);
        this.faceNormal = (ImageView) findViewById(R.id.iv_face_normal);
        this.faceChecked = (ImageView) findViewById(R.id.iv_face_checked);
        this.buttonMore = (Button) findViewById(R.id.btn_more);
        this.buttonSend.setOnClickListener(this);
        this.buttonSetModeKeyboard.setOnClickListener(this);
        this.buttonSetModeVoice.setOnClickListener(this);
        this.buttonMore.setOnClickListener(this);
        ((RelativeLayout) findViewById(R.id.rl_face)).setOnClickListener(this);
        this.editText.setOnClickListener(this);
        this.editText.requestFocus();
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
            }
        });
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.2
            String oldStr;

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!IsStringUtil.isEmpty(charSequence)) {
                    EaseChatPrimaryMenu.this.buttonMore.setVisibility(8);
                    EaseChatPrimaryMenu.this.buttonSend.setVisibility(0);
                } else {
                    EaseChatPrimaryMenu.this.buttonMore.setVisibility(0);
                    EaseChatPrimaryMenu.this.buttonSend.setVisibility(8);
                }
                if (EaseChatPrimaryMenu.this.listener != null) {
                    EaseChatPrimaryMenu.this.listener.onTyping(this.oldStr, charSequence, i, i2, i3);
                }
                this.oldStr = "";
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                this.oldStr = charSequence.toString();
            }
        });
        this.editText.setOnKeyListener(new View.OnKeyListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.3
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                EMLog.d("key", "keyCode:" + i + " action:" + keyEvent.getAction());
                if (i == 0) {
                    if (keyEvent.getAction() == 0) {
                        EaseChatPrimaryMenu.this.ctrlPress = true;
                    } else if (keyEvent.getAction() == 1) {
                        EaseChatPrimaryMenu.this.ctrlPress = false;
                    }
                }
                return false;
            }
        });
        this.editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                EMLog.i("EaseChatPrimaryMenu", "actionId: " + i);
                if (i == 4 || (keyEvent != null && keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0 && EaseChatPrimaryMenu.this.ctrlPress)) {
                    String obj = EaseChatPrimaryMenu.this.editText.getText().toString();
                    EaseChatPrimaryMenu.this.editText.setText("");
                    EaseChatPrimaryMenu.this.listener.onSendBtnClicked(obj);
                    return true;
                }
                return false;
            }
        });
        this.buttonPressToSpeak.setOnTouchListener(new AnonymousClass5(context));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xckj.isptchat.widget.EaseChatPrimaryMenu$5  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class AnonymousClass5 implements View.OnTouchListener {
        final /* synthetic */ Context val$context;

        AnonymousClass5(Context context) {
            this.val$context = context;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.val$context.checkCallingOrSelfPermission(Permission.RECORD_AUDIO) != 0) {
                if (motionEvent.getAction() == 0 && ContextCompat.checkSelfPermission(this.val$context, Permission.RECORD_AUDIO) != 0) {
                    ISAlertDialog iSAlertDialog = new ISAlertDialog(this.val$context, R.style.ISDialogTheme);
                    if (iSAlertDialog.getWindow() != null) {
                        iSAlertDialog.getWindow().setDimAmount(0.0f);
                    }
                    iSAlertDialog.setTitle(R.string.toast_tishi);
                    iSAlertDialog.setMessage(this.val$context.getString(R.string.permission_no_audio_record));
                    iSAlertDialog.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.5.1
                        @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                        public void OnClick(ISAlertDialog iSAlertDialog2, View view2) {
                            iSAlertDialog2.dismiss();
                            AndPermission.with(AnonymousClass5.this.val$context).permission(Permission.RECORD_AUDIO).onGranted(new Action() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.5.1.2
                                @Override // com.yanzhenjie.permission.Action
                                public void onAction(List<String> list) {
                                }
                            }).onDenied(new Action() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.5.1.1
                                @Override // com.yanzhenjie.permission.Action
                                public void onAction(List<String> list) {
                                    if (AndPermission.hasAlwaysDeniedPermission(AnonymousClass5.this.val$context, Permission.RECORD_AUDIO)) {
                                        final SettingService permissionSetting = AndPermission.permissionSetting(AnonymousClass5.this.val$context);
                                        ISAlertDialog iSAlertDialog3 = new ISAlertDialog(AnonymousClass5.this.val$context, R.style.ISDialogTheme);
                                        iSAlertDialog3.setTitle(R.string.toast_tishi);
                                        iSAlertDialog3.setMessage(AnonymousClass5.this.val$context.getString(R.string.permission_no_audio_record));
                                        iSAlertDialog3.setCancelable(false);
                                        iSAlertDialog3.setPositiveButton(R.string.confirm, new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.5.1.1.1
                                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                            public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                                iSAlertDialog4.dismiss();
                                                permissionSetting.execute();
                                            }
                                        });
                                        iSAlertDialog3.setNegativeButton(R.string.cancel, new ISAlertDialog.OnClickListener() { // from class: com.xckj.isptchat.widget.EaseChatPrimaryMenu.5.1.1.2
                                            @Override // com.xckj.base.Utils.ui.customView.ISAlertDialog.OnClickListener
                                            public void OnClick(ISAlertDialog iSAlertDialog4, View view3) {
                                                iSAlertDialog4.dismiss();
                                                permissionSetting.cancel();
                                            }
                                        });
                                        iSAlertDialog3.show();
                                        return;
                                    }
                                    ToastUtil.showToast(AnonymousClass5.this.val$context, R.string.permission_no_audio_record);
                                }
                            }).start();
                        }
                    });
                    iSAlertDialog.setNegativeButton(R.string.cancel, (ISAlertDialog.OnClickListener) null);
                    iSAlertDialog.setCancelable(false);
                    iSAlertDialog.setCloseViewVisible(false);
                    iSAlertDialog.show();
                }
            } else if (EaseChatPrimaryMenu.this.listener != null) {
                return EaseChatPrimaryMenu.this.listener.onPressToSpeakBtnTouch(view, motionEvent);
            }
            return false;
        }
    }

    @Override // com.xckj.isptchat.widget.EaseChatPrimaryMenuBase
    public void onEmojiconInputEvent(CharSequence charSequence) {
        this.editText.append(charSequence);
    }

    @Override // com.xckj.isptchat.widget.EaseChatPrimaryMenuBase
    public void onEmojiconDeleteEvent() {
        if (IsStringUtil.isEmpty(this.editText.getText())) {
            return;
        }
        this.editText.dispatchKeyEvent(new KeyEvent(0L, 0L, 0, 67, 0, 0, 0, 0, 6));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_send) {
            if (this.listener != null) {
                String obj = this.editText.getText().toString();
                this.editText.setText("");
                this.listener.onSendBtnClicked(obj);
            }
        } else if (id == R.id.btn_set_mode_voice) {
            setModeVoice();
            showNormalFaceImage();
            if (this.listener != null) {
                this.listener.onToggleVoiceBtnClicked();
            }
        } else if (id == R.id.btn_set_mode_keyboard) {
            setModeKeyboard();
            showNormalFaceImage();
            if (this.listener != null) {
                this.listener.onToggleVoiceBtnClicked();
            }
        } else if (id == R.id.btn_more) {
            this.buttonSetModeVoice.setVisibility(0);
            this.buttonSetModeKeyboard.setVisibility(8);
            this.edittext_layout.setVisibility(0);
            this.buttonPressToSpeak.setVisibility(8);
            this.editText.requestFocus();
            showNormalFaceImage();
            if (this.listener != null) {
                this.listener.onToggleExtendClicked();
            }
        } else if (id == R.id.et_sendmessage) {
            this.faceNormal.setVisibility(0);
            this.faceChecked.setVisibility(4);
            if (this.listener != null) {
                this.listener.onEditTextClicked();
            }
        } else if (id == R.id.rl_face) {
            toggleFaceImage();
            if (this.listener != null) {
                this.listener.onToggleEmojiconClicked();
            }
        }
    }

    public void setModeVoice() {
        hideKeyboard();
        this.edittext_layout.setVisibility(8);
        this.buttonSetModeVoice.setVisibility(8);
        this.buttonSetModeKeyboard.setVisibility(0);
        this.buttonSend.setVisibility(8);
        this.buttonMore.setVisibility(0);
        this.buttonPressToSpeak.setVisibility(0);
        this.faceNormal.setVisibility(0);
        this.faceChecked.setVisibility(4);
    }

    public void setModeKeyboard() {
        this.edittext_layout.setVisibility(0);
        this.buttonSetModeKeyboard.setVisibility(8);
        this.buttonSetModeVoice.setVisibility(0);
        this.editText.requestFocus();
        this.buttonPressToSpeak.setVisibility(8);
        if (IsStringUtil.isEmpty(this.editText.getText())) {
            this.buttonMore.setVisibility(0);
            this.buttonSend.setVisibility(8);
            return;
        }
        this.buttonMore.setVisibility(8);
        this.buttonSend.setVisibility(0);
    }

    protected void toggleFaceImage() {
        if (this.faceNormal.getVisibility() == 0) {
            showSelectedFaceImage();
        } else {
            showNormalFaceImage();
        }
    }

    private void showNormalFaceImage() {
        this.faceNormal.setVisibility(0);
        this.faceChecked.setVisibility(4);
    }

    private void showSelectedFaceImage() {
        this.faceNormal.setVisibility(4);
        this.faceChecked.setVisibility(0);
    }

    @Override // com.xckj.isptchat.widget.EaseChatPrimaryMenuBase
    public void onExtendMenuContainerHide() {
        showNormalFaceImage();
    }

    @Override // com.xckj.isptchat.widget.EaseChatPrimaryMenuBase
    public void onTextInsert(CharSequence charSequence) {
        this.editText.getEditableText().insert(this.editText.getSelectionStart(), charSequence);
        setModeKeyboard();
    }

    @Override // com.xckj.isptchat.widget.EaseChatPrimaryMenuBase
    public EditText getEditText() {
        return this.editText;
    }
}