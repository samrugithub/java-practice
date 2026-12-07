public class Arr3 {
    public static void main(String[] args) {
        // //1 d array
        // int [ ] rollnum ={2,4,5};
        // for(int i=0; i<rollnum.length; i++)
        // {
        //     System.out.print(rollnum[i]+" ");
        // }
        


        //2 -D array

        int [] []marks ={
            {2 ,3,5},
            {2,4,5},
            {4,6,7}
        };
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
