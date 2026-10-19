import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Tapşırıq 41
        Scanner a = new Scanner(System.in);

        System.out.println("Ədəd daxil edin:");
        int num = a.nextInt();

        if(num % 2 == 0){
            System.out.println("Ədəd cütdür");
        }else {
            System.out.println("Ədəd təkdir");
        }

        // Tapşırıq 42
        System.out.println("Ədəd daxil edin:");
        int num1 = a.nextInt();
        System.out.println("Ədəd daxil edin:");
        int num2 = a.nextInt();

        int n = num1;
        int sum = 0;

        for (int i = 1; i <= num2; i++) {
            sum = sum + i;
        }

        System.out.println(sum);

        // Tapşırıq 43

        int[] numbers = {1,3,5,2,8};
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if(numbers[i] > max){
                max = numbers[i];
            }
        }


        // Tapşırıq 48
        int[] reqemler = {1,7,4,8};

        int cem = 0;
        int ededOrta = 0;
        for (int i = 0; i < reqemler.length; i++) {
            cem = cem + reqemler[i];
            ededOrta = cem / reqemler.length;
        }
        System.out.println("Ədədlərin cemi:" + cem);
        System.out.println("Ədədi orta:" + ededOrta);


        // Tapşırıq 49
        for (int i = 1; i <= 50; i++) {
            if(i % 3 == 0){
                System.out.println(i + "Fizz");
            } else if (i % 5 == 0) {
                System.out.println(i + "Buzz");
            } else if (i % 3 == 0 && i % 5 ==0) {
                System.out.println(i + "FizzBuzz");
            }else {
                System.out.println(i);
            }
        }

        // Tapşırıq 50

        int[] numbers = {5, 2, 8, 1, 3};

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {

                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }
}