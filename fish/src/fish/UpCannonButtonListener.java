package com.mypro.model.componets;

import com.mypro.manager.CannonManager;
import com.mypro.model.interfaces.OnClickListener;

/**
 * Logic for the button that increases the cannon level
 * @author Xiloerfan
 */
public class UpCannonButtonListener implements OnClickListener {

    @Override
    public void onClick() {
        CannonManager.getCannonManager().upCannon();
    }
}
