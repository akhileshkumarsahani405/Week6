public class t_6{
    public static void main(String[] args){
        int[] age; // declaring an array
        age = new int[5]; // constructing an array
        System.out.println(age.length); //length of an array
        
        age[0]= 10;
        age[1]= 20;
        age[2]= 30;
        age[3]= 40;
        age[4]= 50;
        int firstElement= age[0];
        System.out.println(firstElement);
        
        int[] agr= {5,10,15,20,25};
        int start= 0;
        int end= agr.length-1;
        int[][] matrix= { {1,2,3}, {4,5,6},{7,8,9} };
        System.out.println(matrix[0][1]);
        System.out.println(matrix[1][1]);
        for(int i=0; i <= matrix.length-1; i++){
            for(int j=0; j<= matrix[i].length - 1; j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
            
        }
        
    }
}