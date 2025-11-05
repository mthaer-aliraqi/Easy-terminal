public class GetString extends Inputget{
 	public static void main(String[] args) {
 		list();
 		Scanner user = new Scanner(System.in);
 			try{
				//when package name required make user write it
				if((option==3) || (option==4)){
					String pkgName = user.next();
					System.out.println(finalResult(lsOptions[option],pkgName));// run command pkgName required
					return;
				}
				System.out.println(lsOptions[option]);// run command normal one

			}catch(Exception e1){System.out.println("echo 'error java :"+" "+e1+"'");}

 	}//methods

 	
	public static String finalResult(String code , String pkName){
		String fiNAl=(code.replace("pkg",pkName));
		return fiNAl;
	}
}
