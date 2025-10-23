package Array;

public class ArrayTiga {
    public static void main(String[] args) {
        String[] hewan = {"Kucing", "Anjing", "Kelinci", "Burung", "Ikan", "Beo"};
        for (int i = 0; i < hewan.length; i++) {
            if(hewan[i].length() > 4){
                System.out.println((i + 1) + ". " + hewan[i] + " (index ke-" + i + ")");
            }
        }
    }
}
