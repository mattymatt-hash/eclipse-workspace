package model;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 29, 2025  
*/
import java.text.DecimalFormat;

public class Blanket {
    private String size;
    private String color;
    private String material;
    protected double price;

    // Constants
    private static final double BASE_PRICE = 15.0;

    // Def constructor
    public Blanket() {
        this.size = "twin";
        this.color = "blue";
        this.material = "wool";
        this.price = BASE_PRICE;
        setSize(this.size);      // Applies price increase if needed
        setMaterial(this.material);  // wwwwwwwwwwwwwwwwwwwwwwwwww
    }

    // Non-def constructor
    public Blanket(String size, String color, String material) {
        this.color = color;
        this.price = BASE_PRICE;
        setSize(size);          // Applies price increase if needed
        setMaterial(material);  // Applies price increase if needed
    }

    // Geters
    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    public double getPrice() {
        return price;
    }

    // Seters
    public void setSize(String size) {
        if (!size.equalsIgnoreCase("twin") &&
            !size.equalsIgnoreCase("queen") &&
            !size.equalsIgnoreCase("king")) {
            throw new IllegalArgumentException("must be twin, queen, or king.");
        }

        this.size = size.toLowerCase();

        switch (this.size) {
            case "queen":
                price += 25.0;
                break;
            case "king":
                price += 40.0;
                break;
        }
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setMaterial(String material) {
        this.material = material.toLowerCase();

        switch (this.material) {
            case "wool":
                price += 20.0;
                break;
            case "cotton":
                price += 30.0;
                break;
            case "cashmere":
                price += 45.0;
                break;
        }
    }

    // feat report method
    public String featureReport() {
        DecimalFormat df = new DecimalFormat("0.00");
        return color + " " + size + " blanket made from " + material +
               ", total price: $" + df.format(price);
    }
}