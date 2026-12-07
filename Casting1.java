class Demo{
    public static void main(String []args){
        byte b = 42;
        char c ='a';
        short s=1224;
        int i= 50000;
        float f = 5.67f;
        double d= .1234;

        double result =(f*b)+(i/c)-(d*s);

        //f*b =float
        //i/c =integer
        //d*s=double

        //float+integer=float
        //float-double=double
        //so ans in double

        System.out.println(result);

    }
}