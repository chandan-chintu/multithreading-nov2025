package beforemultithreading;

public class SamplClass {
    public static void main(String[] args) {

        System.out.println("part1 - printing numbers from 1-10 in ascending order");
        for(int i=1;i<=10;i++){
            System.out.println("i is : "+i);
        }

        System.out.println("part2 - printing numbers from 10-1 in descending order");
        for(int j=10;j>=1;j--){
            System.out.println("j is : "+j);
        }
    }
}
