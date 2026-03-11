public class MarsWeight {
    public static void main(String[] args) {
        String name ="Nurbek";
        float earthWeightNurbek = 70.0f;
        float marsGravityNurbek = 0.38f;
        float marsWeightNurbek;


        marsWeightNurbek = earthWeightNurbek * marsGravityNurbek;

        double marsWeightDoubleNurbek = marsWeightNurbek;
        System.out.printf("Weight on Mars (double, 4 decimals): %.4f%n", marsWeightDoubleNurbek);
        int marsWeightIntNurbek = (int) marsWeightDoubleNurbek;
        System.out.println("Weight on Mars after casting to int: " + marsWeightIntNurbek);
        char marsWeightCharNurbek = (char) marsWeightIntNurbek;
        System.out.println("Weight on Mars after casting to char: " + marsWeightCharNurbek);
        int newIntFromCharNurbek = marsWeightCharNurbek + 2;
        System.out.println("Result of math operation on char assigned to int: " + newIntFromCharNurbek);
    }
}
