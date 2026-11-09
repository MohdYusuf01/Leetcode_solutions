class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {

        boolean bulky = false;
        boolean heavy = false;

        // Check Bulky condition
        if (length >= 10000 || width >= 10000 || height >= 10000 ||
            (long) length * width * height >= 1000000000L) {
            bulky = true;
        }

        // Check Heavy condition
        if (mass >= 100) {
            heavy = true;
        }

        // Determine category
        if (bulky && heavy) {
            return "Both";
        } 
        else if (bulky) {
            return "Bulky";
        } 
        else if (heavy) {
            return "Heavy";
        } 
        else {
            return "Neither";
        }
    }
}
