package model;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 29, 2025  
*/
public class ElectricBlanket extends Blanket {
    private int heatSettings;
    private boolean hasAutoShutOff;

    // Def constructor
    public ElectricBlanket() {
        super(); // Call default constructor superclass
        this.heatSettings = 1;
        this.hasAutoShutOff = false;
    }

    // Non-def constructor
    public ElectricBlanket(String size, String color, String material, int heatSettings, boolean hasAutoShutOff) {
        super(size, color, material); // Calls Blanket constructor/sets price 
        setHeatSettings(heatSettings);
        this.hasAutoShutOff = hasAutoShutOff;

        if (hasAutoShutOff) {
            this.price += 5.75;
        }
    }

    // Getters
    public int getHeatSettings() {
        return heatSettings;
    }

    public boolean isHasAutoShutOff() {
        return hasAutoShutOff;
    }

    // Setters
    public void setHeatSettings(int heatSettings) {
        if (heatSettings < 1 || heatSettings > 5) {
            this.heatSettings = 1;
        } else {
            this.heatSettings = heatSettings;
        }
    }

    public void setHasAutoShutOff(boolean hasAutoShutOff) {
        this.hasAutoShutOff = hasAutoShutOff;
    }

    // Override feat report()
    @Override
    public String featureReport() {
        String baseReport = super.featureReport();
        String extras = " including " + heatSettings + " settings";

        if (hasAutoShutOff) {
            extras += " with auto shut off";
        }

        return baseReport + extras;
    }
}
