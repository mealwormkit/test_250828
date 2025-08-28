package test;
import java.util.Random;

public class test {
    public static void main(String[] args) {
        int rows = 3; 
        int cols = 4; 
        int[][] array = new int[3][4];
        Random random = new Random();
        int sum = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
            	// 0~9 범위의 난수 생성
                array[i][j] = random.nextInt(10); 
                sum += array[i][j];
            }
        }

        //2차원 배열
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("배열의 합: " + sum);
    }
}

