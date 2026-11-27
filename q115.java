import java.util.Scanner;

class q115{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] t = new int[n];

        for (int i = 0; i < n; i++){
            t[i]= sc.nextInt();
        }

        int count = 0;// 間に合ったタスク数

        while (true){
            int minVal = Integer.MAX_VALUE;
            int minIdx = -1;

            for (int i = 0; i < n; i++){
                if (t[i] > 0 && t[i] < minVal){
                    minVal = t[i];
                    minIdx = i;
                }
            }
            if (minIdx == -1){
                break;
            }
            count++;
            t[minIdx] = 0;

            for (int i = 0; i < n; i++){
                if (t[i] > 0){
                    t[i] -= 1;
                }
            }
        }
        System.out.println(count);
    }
}