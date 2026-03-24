import java.util.Scanner;

public class Main {
    /*
    //task 1
    public static void printDigits(int n) {
        if (n==0) return;
        printDigits(n/10);
        System.out.println(n%10);
    }

public static void main(String[] args) {
    printDigits(5481);
}
*/
/*
    //task 2
     public static int sum(int[] arr, int n) {
            if (n == 0) return 0;
            return arr[n - 1] + sum(arr, n - 1);
        }
public static void main(String[] args) {
    int[] arr = {3, 2, 4, 1};
    int s = sum(arr, arr.length);
    double average = (double) s / arr.length;
    System.out.println(average);

}
}
*/

/*
    //task 3
        public static boolean isPrime(int n, int i) {
            if (n <= 2) return n == 2;
            if (n % i == 0) return false;
            if (i * i > n) return true;
            return isPrime(n, i + 1);
        }

        public static void main(String[] args) {
            System.out.println(isPrime(7, 2) ? "Prime" : "Composite");
        }
    }
 */
/*
//task 4
    public static int factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}

 */
/*
    //task 5
        public static int fibonacci(int n) {
            if (n <= 1) return n;
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

        public static void main(String[] args) {
            System.out.println(fibonacci(5));
        }

}

 */
    /*
//task 6
    public static int power(int i, int s) {
        if (s == 0) return 1;
        return  i* power(i, s - 1);
    }

    public static void main(String[] args) {
        System.out.println(power(2, 10));
    }
}

     */
    /*
//task7
    public static void reversePrint(int[] arr, int i) {
        if (i == arr.length) return;
        reversePrint(arr, i + 1);
        System.out.print(arr[i] + " ");
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 2};
        reversePrint(arr, 0);
    }
}

     */
    /*
//task8
    public static boolean Digits(String l, int i) {
        if (i == l.length()) return true;
        if (!Character.isDigit(l.charAt(i))) return false;
        return Digits(l, i + 1);
    }

    public static void main(String[] args) {
        System.out.println(Digits("123456", 0) ? "Yes" : "No");
    }
}

     */
    /*
//task9
    public static int count(String l) {
        if (l.equals("")) return 0;
        return 1 + count(l.substring(1));
    }

    public static void main(String[] args) {
        System.out.println(count("hello"));
    }
}

     */

    public static int gcd(int n, int t) {
        if (t == 0) return n;
        return gcd(t, n % t);
    }

    public static void main(String[] args) {
        System.out.println(gcd(32, 48));
    }
}
