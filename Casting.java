class Casting {
    public static void main(String []args){
        //implicit conersion
        // byte to int
        // byte b = 23;
        // int i;
        // i=b;
        // System.out.println(i); //23 
//****************************************** */
        // short can also convert to int

        // short s = 33;
        // int a;
        // a=s;
        // System.out.println(a); //33


        //********************************** */
        // //char to int
        // char c = 'a';
        // int i;
        // i=c;
        // System.out.println(i); //33


        //********************************** */
        //Explicit conversion

//         int i=24;
//         byte b;
//         b =i;
        
//  System.out.println(b);//gives error so explicit it

//**************************************** */
//  int i=24;
//         byte b;
//         b =(byte)i;
        
//  System.out.println(b);//24
//****************************************** */

//  int i=300;
//         byte b; //-128 to 127
//     b =(byte)i;
        
//  System.out.println(b);//44
 //300%256=44


 //***************************************** */

 //Truncating Conversion
 
//  float f= 15.434f;
//  int i;
//  i=(int)f;
//  System.out.println(i);
       

byte b=50;
b=(byte)(b*2);

System.out.println(b);
    } 
    
    
}