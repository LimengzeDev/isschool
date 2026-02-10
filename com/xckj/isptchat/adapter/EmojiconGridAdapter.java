package com.xckj.isptchat.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.xckj.isptchat.R;
import com.xckj.isptchat.domain.EaseEmojicon;
import com.xckj.isptchat.utils.EaseSmileUtils;
import java.util.List;

public class EmojiconGridAdapter extends ArrayAdapter<EaseEmojicon> {
    private EaseEmojicon.Type emojiconType;

    public EmojiconGridAdapter(Context context, int i, List<EaseEmojicon> list, EaseEmojicon.Type type) {
        super(context, i, list);
        this.emojiconType = type;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            if (this.emojiconType == EaseEmojicon.Type.BIG_EXPRESSION) {
                view = View.inflate(getContext(), R.layout.ease_row_big_expression, null);
            } else {
                view = View.inflate(getContext(), R.layout.ease_row_expression, null);
            }
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_expression);
        TextView textView = (TextView) view.findViewById(R.id.tv_name);
        EaseEmojicon item = getItem(i);
        if (textView != null && item.getName() != null) {
            textView.setText(item.getName());
        }
        if (EaseSmileUtils.DELETE_KEY.equals(item.getEmojiText())) {
            imageView.setImageResource(R.drawable.ease_delete_expression);
        } else if (item.getIcon() != 0) {
            imageView.setImageResource(item.getIcon());
        } else if (item.getIconPath() != null) {
            Glide.with(getContext()).load(item.getIconPath()).placeholder(R.drawable.ease_default_expression).into(imageView);
        }
        return view;
    }
}