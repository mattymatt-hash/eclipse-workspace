package com.mypro.model.componets;

import com.mypro.base.graphics.Bitmap;
import com.mypro.model.interfaces.Button;
import com.mypro.model.interfaces.OnClickListener;

public class ButtonAdapter extends Componet implements Button {
    private boolean enable = true;
    private OnClickListener onClickListener;
    private Bitmap btn_img;

    public ButtonAdapter(Bitmap btn_img, OnClickListener onClickListener) throws Exception {
        if (btn_img == null) {
            throw new Exception("ButtonAdapter: Image cannot be null");
        }
        this.onClickListener = onClickListener;
        this.btn_img = btn_img;
    }

    @Override
    public Bitmap getCurrentPic() {
        return btn_img;
    }

    @Override
    public int getPicWidth() {
        return btn_img.getWidth();
    }

    @Override
    public int getPicHeight() {
        return btn_img.getHeight();
    }

    @Override
    public void onClick() {
        onClickListener.onClick();
    }

    @Override
    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}
