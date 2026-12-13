public class Calculator {
    public int add(int a, int b){
        return a+b;
    }
    public int dif(int a, int b){
        return a-b;
    }
    public int div(int a, int b){
        if (b==0){
            throw new ArithmeticException("Деление на ноль");
        }
        return a/b;
    }
    public int times(int a, int b){
        return a*b;
    }
    public int solver(){
        return dif(times(add(2, 3), 4), div(10, 2));
        return add(div(dif(20, 8), 3), times(5, 2));
    }
}
