package com.mypro.tools;

import com.mypro.model.GamingInfo;

/**
 * Logging utility class
 * Author: Xiloerfan
 */
public class LogTools {

    /**
     * Logs exception information
     * @param e Exception to log
     */
    public static void doLogForException(Exception e){
        // Print stack trace to standard error
        e.printStackTrace();

        // If the game is not running, ignore logging the exception further
        if(!GamingInfo.getGamingInfo().isGaming()){
            return;
        }

        // Iterate over each element in the stack trace
        for(StackTraceElement ste : e.getStackTrace()){
            // Here you can log detailed info, e.g. using Android's Log.e or any logging framework
            // Example (commented out):
            // Log.e(ste.getClassName() + ":", e.toString());
            // Log.e("line:", ste.getLineNumber() + "");
            // Log.e("method:", ste.getMethodName());
            // Log.e("file:", ste.getFileName());
        }
    }
}
