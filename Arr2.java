public class Arr2 {
    public static void main(String[]args)
{
    //arry with diff col length

    /* []
       [] []
       [] [] []*/ 
int[][] marks =new int[3][];
marks[0]= new int[1];
marks[1]=new int[2];
marks[2]=new int[3];

marks[0][0]=23;
marks[1][0]=45;
marks[1][1]=22;
marks[2][0]=33;
marks[2][1]=55;
marks[2][2]=12;


for(int row=0;row<marks.length;row++)
{
    for(int col=0;col<marks[row].length;col++)
    {
        System.out.print(marks[row][col]+" ");
    }
    System.out.println();
}
}
}
