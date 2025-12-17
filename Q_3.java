public class Q_3{
   public static void main(String[] args){
       String[] stu={"Saroj","Ujjwal","Rabina","Sandesh"};
       System.out.println("The Students are:");
       for(int i=0; i<stu.length;i++){
           System.out.print(stu[i]+"/t");
       }
       System.out.println("/nThe third student is::"+stu[2]);
       stu[4]="Akhilesh";
       System.out.println("The updated student is::"+stu[4]);
       
   }   
}
    
