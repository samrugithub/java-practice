public class Arr1 {
    
public static void main(String[]args)
{
int[][] marks =new int[3][3];
marks[0][0]=23;
marks[0][1]=45;
marks[0][2]=22;

marks[1][0]=33;
marks[1][1]=55;
marks[1][2]=12;

marks[2][0]=43;
marks[2][1]=65;
marks[2][2]=82;

// for(int row=0;row<3;row++)
// {
//     for(int col=0;col<3;col++)
//     {
//         System.out.print(marks[row][col]+" ");
//     }
//     System.out.println();
// }


//using .length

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
