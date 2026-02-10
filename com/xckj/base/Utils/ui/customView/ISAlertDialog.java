package com.xckj.base.Utils.ui.customView;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.xckj.base.R;
import com.xckj.base.Utils.tool.IsStringUtil;

public class ISAlertDialog extends AlertDialog {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ImageView closeView;
    private EditText editView;
    private Drawable iconDeawable;
    private ImageView iconView;
    private View layout;
    private Context mContext;
    private TextView messageView;
    private Button negativeButton;
    private Button positiveButton;
    private TextView titleView;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnClickListener {
        void OnClick(ISAlertDialog iSAlertDialog, View view);
    }

    public static ISAlertDialog createDialog(Context context, int i, String str, int i2, OnClickListener onClickListener, int i3, OnClickListener onClickListener2) {
        ISAlertDialog iSAlertDialog = new ISAlertDialog(context, R.style.ISDialogTheme);
        iSAlertDialog.setTitle(i);
        iSAlertDialog.setMessage(str);
        iSAlertDialog.setPositiveButton(i2, onClickListener);
        iSAlertDialog.setNegativeButton(i3, onClickListener2);
        return iSAlertDialog;
    }

    public ISAlertDialog(Context context, int i) {
        super(context, i);
        this.mContext = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_is_base_layout, (ViewGroup) null);
        this.layout = inflate;
        this.titleView = (TextView) inflate.findViewById(R.id.dialogTitle);
        this.messageView = (TextView) this.layout.findViewById(R.id.dialogMessage);
        this.editView = (EditText) this.layout.findViewById(R.id.dialogEdit);
        this.iconView = (ImageView) this.layout.findViewById(R.id.dialogIcon);
        this.negativeButton = (Button) this.layout.findViewById(R.id.NegativeBtn);
        this.positiveButton = (Button) this.layout.findViewById(R.id.PositiveBtn);
        ImageView imageView = (ImageView) this.layout.findViewById(R.id.isDialogClose);
        this.closeView = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.ISAlertDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISAlertDialog.this.dismiss();
            }
        });
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
        super.setTitle(charSequence);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(i);
        }
        super.setTitle(i);
    }

    @Override // android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView = this.messageView;
        if (textView != null) {
            textView.setText(charSequence);
        }
        super.setMessage(charSequence);
    }

    public String getMessage() {
        TextView textView = this.messageView;
        if (textView != null) {
            return String.valueOf(textView.getText());
        }
        return null;
    }

    public void setMessageSupportClick(boolean z) {
        if (z) {
            this.messageView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @Override // android.app.AlertDialog
    public void setIcon(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.iconDeawable = this.mContext.getDrawable(i);
        } else {
            this.iconDeawable = this.mContext.getResources().getDrawable(i);
        }
    }

    @Override // android.app.AlertDialog
    public void setIcon(Drawable drawable) {
        this.iconDeawable = drawable;
    }

    public ISAlertDialog setPositiveButton(int i, final OnClickListener onClickListener) {
        Button button = this.positiveButton;
        if (button != null) {
            button.setText(i);
            this.positiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.ISAlertDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.OnClick(ISAlertDialog.this, view);
                    } else {
                        ISAlertDialog.this.dismiss();
                    }
                }
            });
        }
        return this;
    }

    public ISAlertDialog setPositiveButton(CharSequence charSequence, final OnClickListener onClickListener) {
        Button button = this.positiveButton;
        if (button != null) {
            button.setText(charSequence);
            this.positiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.ISAlertDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.OnClick(ISAlertDialog.this, view);
                    } else {
                        ISAlertDialog.this.dismiss();
                    }
                }
            });
        }
        return this;
    }

    public ISAlertDialog setNegativeButton(int i, final OnClickListener onClickListener) {
        Button button = this.negativeButton;
        if (button != null) {
            button.setText(i);
            this.negativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.ISAlertDialog.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.OnClick(ISAlertDialog.this, view);
                    } else {
                        ISAlertDialog.this.dismiss();
                    }
                }
            });
        }
        return this;
    }

    public ISAlertDialog setNegativeButton(CharSequence charSequence, final OnClickListener onClickListener) {
        Button button = this.negativeButton;
        if (button != null) {
            button.setText(charSequence);
            this.negativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.ui.customView.ISAlertDialog.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.OnClick(ISAlertDialog.this, view);
                    } else {
                        ISAlertDialog.this.dismiss();
                    }
                }
            });
        }
        return this;
    }

    public void setCloseViewVisible(boolean z) {
        if (z) {
            this.closeView.setVisibility(0);
        } else {
            this.closeView.setVisibility(8);
        }
    }

    public ISAlertDialog setEditVisibility(boolean z) {
        EditText editText = this.editView;
        if (editText != null) {
            if (z) {
                editText.setVisibility(0);
            } else {
                editText.setVisibility(8);
            }
        }
        return this;
    }

    public EditText getEditView() {
        return this.editView;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        TextView textView = this.titleView;
        if (textView != null) {
            if (!IsStringUtil.isEmpty(textView.getText())) {
                this.titleView.setVisibility(0);
            } else {
                this.titleView.setVisibility(8);
            }
        }
        TextView textView2 = this.messageView;
        if (textView2 != null) {
            if (!IsStringUtil.isEmpty(textView2.getText())) {
                this.messageView.setVisibility(0);
            } else {
                this.messageView.setVisibility(8);
            }
        }
        Button button = this.negativeButton;
        if (button != null) {
            if (!IsStringUtil.isEmpty(button.getText())) {
                this.negativeButton.setVisibility(0);
            } else {
                this.negativeButton.setVisibility(8);
            }
        }
        Button button2 = this.positiveButton;
        if (button2 != null) {
            if (!IsStringUtil.isEmpty(button2.getText())) {
                this.positiveButton.setVisibility(0);
            } else {
                this.positiveButton.setVisibility(8);
            }
        }
        Drawable drawable = this.iconDeawable;
        if (drawable != null) {
            this.iconView.setImageDrawable(drawable);
        } else {
            EditText editText = this.editView;
            if (editText != null && editText.getVisibility() == 0) {
                this.iconView.setImageResource(R.drawable.dialog_icon_edit);
                if (getWindow() != null) {
                    getWindow().clearFlags(131080);
                    getWindow().setSoftInputMode(4);
                }
            } else {
                Button button3 = this.negativeButton;
                if (button3 != null && !IsStringUtil.isEmpty(button3.getText())) {
                    this.iconView.setImageResource(R.drawable.dialog_icon_confirm);
                } else {
                    this.iconView.setImageResource(R.drawable.dialog_icon_alert);
                }
            }
        }
        View view = this.layout;
        if (view != null) {
            setContentView(view);
        }
    }
}