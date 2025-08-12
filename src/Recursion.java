public class Recursion {
    public int exponential(int value, int exp){
        if(exp == 0){
            return 1;
        }
        return value * exponential(value, exp - 1);
    }

    public int digitCounter(int value, int counter){
        if(value < 1){
            return counter;
        }
        return digitCounter(value, counter + 1);
    }

    public int fibonacci(int value){
        if(value == 1){
            return 0;
        }
        if(value == 2){
            return 1;
        }
        return fibonacci(value - 1) + fibonacci(value - 2);
    }
}
