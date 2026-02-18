package Day05;

public class CountNumber {
    public static void main(String[] args) {
        int num = 7238;
        int count = 0;
    
      while(num >0){
        count ++;
        num = num/10;
      }
      System.out.println(count);
    }
}
