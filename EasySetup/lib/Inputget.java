import java.util.Scanner;
public class Inputget{
	private static String[] lsOptions= new String[10]; //make 10 empty places
 	public static void main(String[] args) {
 		list();
 		Scanner user = new Scanner(System.in);

 			try{
				int option = user.nextInt();

				if( ((option>7)) || ((option<0)) ){
					System.out.println("echo 'error : option invalid !'");
					return;
				}
				//when package name required make user write it
				if((option==3) || (option==4)){
					String pkgName = user.next();
					System.out.println(finalResult(lsOptions[option],pkgName));// run command pkgName required
					return;
				}
				System.out.println(lsOptions[option]);// run command normal one

			}catch(Exception e1){System.out.println("echo 'error java :"+" "+e1+"'");}

 	}//methods

 	public static void list(){
		//make list of item from title.txt to commands
		lsOptions[1]= "sudo dnf update";
		lsOptions[2]= "sudo dnf upgrade";
		lsOptions[3]= "sudo dnf install pkg";
		lsOptions[4]= "sudo dnf remove pkg";
		lsOptions[5]= "sudo dnf autoremove";
		lsOptions[6]= "neofetch";
		
	}
	public static String finalResult(String code , String pkName){
		String fiNAl=(code.replace("pkg",pkName));
		return fiNAl;
	}
}
