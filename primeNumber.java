<<<<<<< HEAD

class Solution {
    public static boolean isPrime(int n) {
        
        if (n <= 1)
            return false;

    
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) 
                return false;

        
        return true;
    }
}

=======

class Solution {
    public static boolean isPrime(int n) {
        
        if (n <= 1)
            return false;

    
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) 
                return false;

        
        return true;
    }
}

>>>>>>> 50219853ecce50694ca4d7f75bba59766b6a767c
