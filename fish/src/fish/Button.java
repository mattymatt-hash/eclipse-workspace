package com.mypro.model.interfaces;

/**
 * Button interface
 * @author Xiloerfan
 *
 */
public interface Button extends Drawable {
    /**
     * Check whether the button is enabled
     * @return true if enabled, false otherwise
     */
    public boolean isEnable();

    /**
     * Handle button click event
     */
    public void onClick();
}
