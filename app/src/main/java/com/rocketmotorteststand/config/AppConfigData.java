package com.rocketmotorteststand.config;

import android.content.Context;

import com.rocketmotorteststand.ConsoleApplication;
import com.rocketmotorteststand.R;

/**
 *   @description: This class define all the values for the application conf drop down
 *
 *   @author: boris.dureau@neuf.fr
 *
 **/
public class AppConfigData {

    private Context context;

    // cannot initialize those that require translations
    //"Phone language", then the languages of ConsoleApplication.LANGUAGE_NAMES
    private String[] itemsLanguages = null;

    private String[] itemsColor = null;
    //"kg", "pounds", "newtons"
    private String[] itemsUnits = null;

    private String[] itemsUnitsPressure = null;
    private String[] itemsFontSize = new String[]{"8","9", "10", "11", "12","13",
            "14", "15", "16", "17", "18", "19", "20", "25", "30", "40"};

    private String[] itemsBaudRate = new String[]{ "300",
            "1200",
            "2400",
            "4800",
            "9600",
            "14400",
            "19200",
            "28800",
            "38400",
            "57600",
            "115200",
            "230400"};
    private String[] itemsConnectionType = new String[]{ "bluetooth",
            "usb"};
    private String[] itemsGraphicsLib = new String[] {"AFreeChart",
            "MPAndroidChart"};

    private String fullUSBSupport = "false";

    public AppConfigData(Context current)
    {
        context = current;
        // The languages are shown with their own name ("Deutsch", "Polski"...) so that a
        // user can always find his language, whatever the current language of the screen
        itemsLanguages = new String[ConsoleApplication.LANGUAGE_NAMES.length];
        itemsLanguages[0] = context.getResources().getString(R.string.phone_language);//"Phone language"
        for (int i = 1; i < ConsoleApplication.LANGUAGE_NAMES.length; i++) {
            itemsLanguages[i] = ConsoleApplication.LANGUAGE_NAMES[i];
        }
        itemsUnits = new String[]{
                context.getResources().getString(R.string.config_unit_kg),
                context.getResources().getString(R.string.config_unit_pounds),
                context.getResources().getString(R.string.config_unit_newtons)
        };

        itemsUnitsPressure = new String[]{
                "PSI",
                "BAR",
                "KPascal"
        };
        itemsColor = new String[]{
                context.getResources().getString(R.string.color_black), //"BLACK",
                context.getResources().getString(R.string.color_white), //"WHITE",
                context.getResources().getString(R.string.color_magenta), //"MAGENTA",
                context.getResources().getString(R.string.color_blue), //"BLUE",
                context.getResources().getString(R.string.color_yellow), //"YELLOW",
                context.getResources().getString(R.string.color_green), //"GREEN",
                context.getResources().getString(R.string.color_gray), //"GRAY",
                context.getResources().getString(R.string.color_cyan), //"CYAN",
                context.getResources().getString(R.string.color_dkgray), //"DKGRAY",
                context.getResources().getString(R.string.color_ltgray), //"LTGRAY",
                context.getResources().getString(R.string.color_red) //"RED"
        };
    }
    public String [] getItemsLanguages() {
        return itemsLanguages;
    }
    public String getLanguageByNbr(int langNbr) {
        if (langNbr < 0 || langNbr >= itemsLanguages.length)
            langNbr = 0;
        return itemsLanguages [langNbr];
    }

    public String [] getItemsColor() {
        return itemsColor;
    }

    public String  getColorByNbr(int colorNbr) {
        return itemsColor[colorNbr];
    }

    public String[] getItemsUnits() {
        return itemsUnits;
    }
    public String getUnitsByNbr(int unitNbr) {
        return itemsUnits[unitNbr];
    }

    public String[] getItemsUnitsPressure() {
        return itemsUnitsPressure;
    }
    public String getUnitsPressureByNbr(int unitPressureNbr) {
        return itemsUnitsPressure[unitPressureNbr];
    }

    public String[] getItemsFontSize() {
        return itemsFontSize;
    }
    public String getFontSizeByNbr(int fontSize) {
        return itemsFontSize[fontSize];
    }
    public String[] getItemsBaudRate () {
        return itemsBaudRate;
    }

    public String getBaudRateByNbr(int baudRateNbr) {
        return itemsBaudRate[baudRateNbr];
    }

    public String[] getItemsConnectionType () {
        return itemsConnectionType;
    }

    public String getConnectionTypeByNbr (int connectionTypeNbr) {
        return itemsConnectionType[connectionTypeNbr];
    }
    public String[] getItemsGraphicsLib() {return itemsGraphicsLib;}
    public String getGraphicsLibTypeByNbr(int graphicsLibNbr) {return itemsGraphicsLib[graphicsLibNbr];}
}
