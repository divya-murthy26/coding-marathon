<<<<<<< HEAD
public class sumofdigits {
    class Solution {
    static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;   // add last digit
            n = n / 10;      // remove last digit
        }
        return sum;
    }
}
}
=======
public class sumofdigits {
    class Solution {
    static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;   // add last digit
            n = n / 10;      // remove last digit
        }
        return sum;
    }
}
}
>>>>>>> 50219853ecce50694ca4d7f75bba59766b6a767c
