package number;

public class Sumprime {
//	public static int count(int num) {
//		int count = 0;
//		for (int i = 1; i <= num; i++) {
//			if (num % i == 0) {
//				count++;
//			}
//		}
//		return count;
//	}
//
//	public static int prime(int next) {
//		int sum = 0;
//		
//		for (int i = 1;; i++) {
//			int count = count(next);
//			if (count == 2) {
//				while (next != 0) {
//					int rem = next % 10;
//					sum = sum + rem;
//					next /= 10;
//				}
//			} 
//			else {
//				next++;
//			}
//			
//		}
//		return sum;
//		
//
//	}
//
//	public static void main(String[] args) {
//		int num = 20;
//		int next = num + 1;
//		int prime = prime(next);
//		System.out.println(prime);
//
//	}
//
//}

 

    // Check if number is prime
    public static boolean isPrime(int num) {
      
        int count=0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if(count==2) {
        return true;
        }
        else {
        	return false;
        }
    }

    // Find sum of digits
    public static int digitSum(int num) {
        int sum = 0;

        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }

    // Find next prime whose digit sum is also prime
    public static int nextSpecialPrime(int num) {
        int next = num + 1;

        while (true) {
            if (isPrime(next)) {
                int sum = digitSum(next);

                if (isPrime(sum)) {
                    return next;
                }
            }
            next++;
        }
    }

    public static void main(String[] args) {
        int num = 20;

        int result = nextSpecialPrime(num);
        System.out.println(result);
    }
}
