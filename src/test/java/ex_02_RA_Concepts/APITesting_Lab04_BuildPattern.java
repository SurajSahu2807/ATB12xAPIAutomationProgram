package ex_02_RA_Concepts;

public class APITesting_Lab04_BuildPattern {
    public APITesting_Lab04_BuildPattern step1(){
        System.out.println("Step 1");
        return this;
    }

    public APITesting_Lab04_BuildPattern step2(){
        System.out.println("Step 2");
        return this;
    }

    public APITesting_Lab04_BuildPattern step3(String param1){
        System.out.println("Step 3");
        return this;
    }

    public static void main(String[] args) {
        APITesting_Lab04_BuildPattern bp = new APITesting_Lab04_BuildPattern();
        bp.step1().step2().step3("Suraj");
    }
}
