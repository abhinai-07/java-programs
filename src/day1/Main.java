package day1;

import java.util.*;

public class Main {
	
	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int[] arr = {1, 3, 4, 2, 5, 6};

        Objects obj = new Objects();

        obj.product(arr);
    }
}

class Objects {
    @Override
    public String toString() {
        return "This is my object";
    }

    void sumofArray(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        System.out.println("Sum of Array Element is : " + sum);
    }

    void maxElem(int[] arr) {
        int max = Integer.MIN_VALUE;

        for (int num : arr) {
            max = Math.max(max, num);
        }

        System.out.println(max);
    }

    void minElem(int[] arr) {
        int min = Integer.MAX_VALUE;

        for (int num : arr) {
            min = Math.min(min, num);
        }

        System.out.println(min);
    }

    void evenAndOdd(int[] arr) {
        int even = 0, odd = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                even += num;
            } else {
                odd += num;
            }
        }

        System.out.println(odd + " " + even);
    }

    void square(int[] arr) {
        for (int num : arr) {
            System.out.print(num * num + " ");
        }
    }

    void multidimarr(int[][] arr) {
        int n = arr[0].length;
        int m = arr.length;

        System.out.println(n + " " + m);
    }

    void average(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        double avg = sum / 2;
        System.out.println(avg);
    }

    void findpos(int[] arr) {
        int pos = 0;
        int zeros = 0;
        int neg = 0;

        for (int num : arr) {
            if (num > 0)
                pos++;
            else if (num < 0)
                zeros++;
            else
                neg++;
        }

        System.out.println(zeros + " " + pos + " " + neg);
    }

    void product(int[] arr) {
        int prod = 1;

        for (int num : arr) {
            prod *= num;
        }

        System.out.println(prod);
    }


		
	}
